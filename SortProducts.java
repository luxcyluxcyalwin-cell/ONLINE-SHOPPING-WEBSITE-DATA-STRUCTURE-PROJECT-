
import java.util.ArrayList;
import java.util.List;

public class SortProducts {

    // Sort products by price using Merge Sort
    public List<Product> sortByPrice(List<Product> products) {
        List<Product> result = new ArrayList<>();

        if (products == null || products.isEmpty()) {
            return result;
        }

        result.addAll(products);
        mergeSort(result, 0, result.size() - 1, true);
        return result;
    }

    // Sort products by name using Merge Sort
    public List<Product> sortByName(List<Product> products) {
        List<Product> result = new ArrayList<>();

        if (products == null || products.isEmpty()) {
            return result;
        }

        result.addAll(products);
        mergeSort(result, 0, result.size() - 1, false);
        return result;
    }

    // Divide the list into smaller parts
    private void mergeSort(
            List<Product> products, int left, int right, boolean byPrice) {

        if (left >= right) {
            return;
        }

        int middle = left + (right - left) / 2;

        mergeSort(products, left, middle, byPrice);
        mergeSort(products, middle + 1, right, byPrice);

        merge(products, left, middle, right, byPrice);
    }

    // Merge the sorted parts
    private void merge(
            List<Product> products,
            int left,
            int middle,
            int right,
            boolean byPrice) {

        List<Product> temp = new ArrayList<>();

        int i = left;
        int j = middle + 1;

        while (i <= middle && j <= right) {
            Product first = products.get(i);
            Product second = products.get(j);

            if (comesBefore(first, second, byPrice)) {
                temp.add(first);
                i++;
            } else {
                temp.add(second);
                j++;
            }
        }

        while (i <= middle) {
            temp.add(products.get(i));
            i++;
        }

        while (j <= right) {
            temp.add(products.get(j));
            j++;
        }

        for (int k = 0; k < temp.size(); k++) {
            products.set(left + k, temp.get(k));
        }
    }

    // Compare products by price or name
    private boolean comesBefore(
            Product first, Product second, boolean byPrice) {

        if (byPrice) {
            int comparison =
                    Double.compare(first.getPrice(), second.getPrice());

            if (comparison == 0) {
                return first.getId() <= second.getId();
            }

            return comparison < 0;
        }

        return String.CASE_INSENSITIVE_ORDER.compare(
                first.getName(), second.getName()) <= 0;
    }
}
