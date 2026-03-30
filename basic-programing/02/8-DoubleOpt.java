

public class DoubleOpt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step a: Input values
        System.out.print("Enter value for a: ");
        double a = scanner.nextDouble();

        System.out.print("Enter value for b: ");
        double b = scanner.nextDouble();

        System.out.print("Enter value for c: ");
        double c = scanner.nextDouble();

        // Step b: Perform double operations
        double result1 = a + b * c;
        double result2 = a * b + c;
        double result3 = c + a / b;
        double result4 = a % b + c;   // % also works with doubles in Java

        // Step c: Output results
        System.out.println("The results of Double Operations are " +
                           result1 + ", " + result2 + ", " + result3 + ", and " + result4);

        scanner.close();
    }
}