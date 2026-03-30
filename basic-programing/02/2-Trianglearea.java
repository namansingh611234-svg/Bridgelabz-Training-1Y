

public cimpolass TriangleArea {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input: base and height in cm
        System.out.print("Enter the base of the triangle (in cm): ");
        double base = scanner.nextDouble();

        System.out.print("Enter the height of the triangle (in cm): ");
        double height = scanner.nextDouble();

        // Area in square centimeters
        double areaCm = 0.5 * base * height;

        // Conversion: 1 inch = 2.54 cm → 1 sq inch = (2.