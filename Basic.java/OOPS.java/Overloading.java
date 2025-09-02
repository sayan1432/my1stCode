class Calculator {

    // Method 1: adds two integers
    public int add(int a, int b) {
        return a + b;
    }

    // Method 2: adds three integers (same name, different parameters)
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // Method 3: adds two doubles (same name, different type)
    public double add(double a, double b) {
        return a + b;
    }
}

public class Overloading {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Call method with 2 integers
        int result1 = calc.add(5, 10);
        System.out.println("Sum of 2 integers: " + result1);

        // Call method with 3 integers
        int result2 = calc.add(1, 2, 3);
        System.out.println("Sum of 3 integers: " + result2);

        // Call method with 2 doubles
        double result3 = calc.add(3.5, 2.5);
        System.out.println("Sum of 2 doubles: " + result3);
    }
}
