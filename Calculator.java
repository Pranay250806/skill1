package skill1;

public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return a / b;
    }

    public double pow(double a, double b) {
        return Math.pow(a, b);
    }

    public double mod(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Modulo by zero");
        }
        return a % b;
    }

    // Simple demonstration
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("2 + 3 = " + calc.add(2, 3));
        System.out.println("5 - 2 = " + calc.subtract(5, 2));
        System.out.println("4 * 3 = " + calc.multiply(4, 3));
        System.out.println("10 / 2 = " + calc.divide(10, 2));
        System.out.println("2 ^ 8 = " + calc.pow(2, 8));
        System.out.println("10 % 3 = " + calc.mod(10, 3));
    }
}
