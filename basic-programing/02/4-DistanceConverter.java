

public class DistanceConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input: distance in feet
        System.out.print("Enter the distance in feet: ");
        double distanceInFeet = scanner.nextDouble();

        // Conversion: 1 yard = 3 feet
        double distanceInYards = distanceInFeet / 3.0;

        // Conversion: 1 mile = 1760 yards
        double distanceInMiles = distanceInYards / 1760.0;

        // Output
        System.out.println("The distance in yards is " + distanceInYards +
                           " while the distance in miles is " + distanceInMiles);

        scanner.close();
    }
}