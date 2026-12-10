import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Serves the ShopSmart frontend and exposes Java product data as JSON. */
public class ShopSmartApiServer {
    private static final int PORT = 8090;
    private static final Path FRONTEND = Paths.get("frontend").toAbsolutePath().normalize();
    private static final SearchProducts SEARCH = new SearchProducts();
    private static final SortProducts SORT = new SortProducts();

    public static void main(String[] args) throws IOException {
        if (!Files.isDirectory(FRONTEND)) {
            System.err.println("Frontend folder not found. Run this command from C:\\OnlineShopping.");
            return;
        }
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);
        server.createContext("/api/health", ShopSmartApiServer::handleHealth);
        server.createContext("/api/products", ShopSmartApiServer::handleProducts);
        server.createContext("/", ShopSmartApiServer::handleStaticFiles);
        server.setExecutor(null);
        server.start();
        System.out.println("ShopSmart backend is running at http://localhost:" + PORT);
        System.out.println("Open http://localhost:" + PORT + " in your browser.");
        System.out.println("API: http://localhost:" + PORT + "/api/products");
    }

    private static void handleHealth(HttpExchange exchange) throws IOException {
        if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
            sendJson(exchange, 405, "{\"error\":\"Method not allowed\"}"); return;
        }
        sendJson(exchange, 200, "{\"status\":\"ok\",\"application\":\"ShopSmart Java Backend\"}");
    }

    private static void handleProducts(HttpExchange exchange) throws IOException {
        if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
            sendJson(exchange, 405, "{\"error\":\"Method not allowed\"}"); return;
        }
        try {
            Map<String, String> params = queryParams(exchange.getRequestURI().getRawQuery());
            List<Product> result = new ArrayList<>(ProductCatalog.getAllProducts());
            String search = params.get("search");
            if (search != null && !search.trim().isEmpty()) result = SEARCH.searchByName(result, search);
            String sort = params.get("sort");
            if ("price".equalsIgnoreCase(sort)) result = SORT.sortByPrice(result);
            else if ("name".equalsIgnoreCase(sort)) result = SORT.sortByName(result);

            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < result.size(); i++) {
                Product p = result.get(i);
                if (i > 0) json.append(',');
                json.append("{\"id\":").append(p.getId())
                    .append(",\"name\":\"").append(jsonEscape(p.getName())).append('"')
                    .append(",\"category\":\"").append(jsonEscape(p.getCategory())).append('"')
                    .append(",\"price\":").append(p.getPrice()).append('}');
            }
            json.append(']');
            sendJson(exchange, 200, json.toString());
        } catch (Exception ex) {
            sendJson(exchange, 500, "{\"error\":\"Unable to load products from Java catalogue\"}");
        }
    }

    private static Map<String, String> queryParams(String rawQuery) throws IOException {
        Map<String, String> result = new LinkedHashMap<>();
        if (rawQuery == null || rawQuery.isEmpty()) return result;
        for (String pair : rawQuery.split("&")) {
            String[] parts = pair.split("=", 2);
            String key = URLDecoder.decode(parts[0], "UTF-8");
            String value = parts.length > 1 ? URLDecoder.decode(parts[1], "UTF-8") : "";
            result.put(key, value);
        }
        return result;
    }

    private static String jsonEscape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"")
                    .replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
    }

    private static void handleStaticFiles(HttpExchange exchange) throws IOException {
        if (!"GET".equalsIgnoreCase(exchange.getRequestMethod())) {
            sendText(exchange, 405, "Method not allowed", "text/plain; charset=UTF-8"); return;
        }
        String requestPath = exchange.getRequestURI().getPath();
        if (requestPath == null || "/".equals(requestPath)) requestPath = "/index.html";
        Path file = FRONTEND.resolve(requestPath.substring(1)).normalize();
        if (!file.startsWith(FRONTEND) || !Files.isRegularFile(file)) {
            sendText(exchange, 404, "Page not found", "text/plain; charset=UTF-8"); return;
        }
        byte[] bytes = Files.readAllBytes(file);
        exchange.getResponseHeaders().set("Content-Type", contentType(file.getFileName().toString()));
        exchange.getResponseHeaders().set("Cache-Control", "no-store");
        exchange.sendResponseHeaders(200, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) { out.write(bytes); }
    }

    private static String contentType(String name) {
        String lower = name.toLowerCase();
        if (lower.endsWith(".html")) return "text/html; charset=UTF-8";
        if (lower.endsWith(".css")) return "text/css; charset=UTF-8";
        if (lower.endsWith(".js")) return "application/javascript; charset=UTF-8";
        if (lower.endsWith(".json")) return "application/json; charset=UTF-8";
        if (lower.endsWith(".png")) return "image/png";
        if (lower.endsWith(".jpg") || lower.endsWith(".jpeg")) return "image/jpeg";
        if (lower.endsWith(".svg")) return "image/svg+xml";
        if (lower.endsWith(".webp")) return "image/webp";
        return "application/octet-stream";
    }

    private static void sendJson(HttpExchange exchange, int status, String body) throws IOException {
        sendText(exchange, status, body, "application/json; charset=UTF-8");
    }
    private static void sendText(HttpExchange exchange, int status, String body, String type) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        Headers headers = exchange.getResponseHeaders();
        headers.set("Content-Type", type);
        headers.set("Cache-Control", "no-store");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream out = exchange.getResponseBody()) { out.write(bytes); }
    }
}
