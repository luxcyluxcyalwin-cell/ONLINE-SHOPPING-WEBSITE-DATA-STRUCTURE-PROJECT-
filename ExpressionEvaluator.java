
import java.util.ArrayDeque;
import java.util.Deque;

public class ExpressionEvaluator {

    public double evaluate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be empty.");
        }

        Deque<Double> values = new ArrayDeque<>();
        Deque<Character> operators = new ArrayDeque<>();

        String exp = expression.replaceAll("\\s+", "");
        boolean expectNumber = true;

        for (int i = 0; i < exp.length();) {
            char ch = exp.charAt(i);

            // Read numbers, including decimal values.
            if (Character.isDigit(ch) || ch == '.') {
                if (!expectNumber) {
                    throw new IllegalArgumentException(
                        "Missing operator near position " + i
                    );
                }

                int start = i;
                int dots = 0;

                while (i < exp.length()
                        && (Character.isDigit(exp.charAt(i))
                        || exp.charAt(i) == '.')) {
                    if (exp.charAt(i) == '.') {
                        dots++;
                        if (dots > 1) {
                            throw new IllegalArgumentException(
                                "Invalid number."
                            );
                        }
                    }
                    i++;
                }

                String number = exp.substring(start, i);

                if (number.equals(".")) {
                    throw new IllegalArgumentException("Invalid number.");
                }

                values.push(Double.parseDouble(number));
                expectNumber = false;
                continue;
            }

            if (ch == '(') {
                if (!expectNumber) {
                    throw new IllegalArgumentException(
                        "Missing operator before parentheses."
                    );
                }
                operators.push(ch);
                expectNumber = true;
            } else if (ch == ')') {
                if (expectNumber) {
                    throw new IllegalArgumentException(
                        "Invalid or incomplete parentheses."
                    );
                }

                while (!operators.isEmpty()
                        && operators.peek() != '(') {
                    apply(values, operators.pop());
                }

                if (operators.isEmpty()) {
                    throw new IllegalArgumentException(
                        "Mismatched parentheses."
                    );
                }

                operators.pop();
                expectNumber = false;
            } else if ("+-*/%".indexOf(ch) >= 0) {

                // Support unary plus and minus, e.g. -5 + 2.
                if (expectNumber) {
                    if (ch == '+') {
                        i++;
                        continue;
                    }

                    if (ch == '-') {
                        // Convert unary minus into 0 - number/expression.
                        values.push(0.0);
                        operators.push('-');
                        i++;
                        continue;
                    }

                    throw new IllegalArgumentException(
                        "Operator in an invalid position."
                    );
                }

                while (!operators.isEmpty()
                        && operators.peek() != '('
                        && precedence(operators.peek()) >= precedence(ch)) {
                    apply(values, operators.pop());
                }

                operators.push(ch);
                expectNumber = true;
            } else {
                throw new IllegalArgumentException(
                    "Invalid character: " + ch
                );
            }

            i++;
        }

        if (expectNumber) {
            throw new IllegalArgumentException(
                "Expression ends unexpectedly."
            );
        }

        while (!operators.isEmpty()) {
            char op = operators.pop();

            if (op == '(') {
                throw new IllegalArgumentException(
                    "Mismatched parentheses."
                );
            }

            apply(values, op);
        }

        if (values.size() != 1) {
            throw new IllegalArgumentException("Invalid expression.");
        }

        return values.pop();
    }

    private int precedence(char operator) {
        if (operator == '+' || operator == '-') {
            return 1;
        }

        if (operator == '*' || operator == '/' || operator == '%') {
            return 2;
        }

        return 0;
    }

    private void apply(Deque<Double> values, char operator) {
        if (values.size() < 2) {
            throw new IllegalArgumentException("Invalid expression.");
        }

        double b = values.pop();
        double a = values.pop();
        double result;

        switch (operator) {
            case '+':
                result = a + b;
                break;
            case '-':
                result = a - b;
                break;
            case '*':
                result = a * b;
                break;
            case '/':
                if (b == 0.0) {
                    throw new ArithmeticException("Cannot divide by zero.");
                }
                result = a / b;
                break;
            case '%':
                if (b == 0.0) {
                    throw new ArithmeticException(
                        "Cannot calculate remainder by zero."
                    );
                }
                result = a % b;
                break;
            default:
                throw new IllegalArgumentException("Unknown operator.");
        }

        if (!Double.isFinite(result)) {
            throw new ArithmeticException("Result is outside the valid range.");
        }

        values.push(result);
    }

    public static void main(String[] args) {
        ExpressionEvaluator evaluator = new ExpressionEvaluator();

        String[] tests = {
            "10+5",
            "10+5*2",
            "(10+5)*2",
            "20/4",
            "-5+10",
            "10%3"
        };

        System.out.println("Expression Evaluator Test");
        System.out.println("-------------------------");

        for (String test : tests) {
            try {
                System.out.println(
                    test + " = " + evaluator.evaluate(test)
                );
            } catch (RuntimeException e) {
                System.out.println(test + " -> " + e.getMessage());
            }
        }
    }
}
