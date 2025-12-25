import java.util.Scanner;

public class ChristmasTreeApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Christmas Tree Drawer!");
        System.out.println("Choose an option:");
        System.out.println("1. Draw a single tree");
        System.out.println("2. Draw multiple trees");

        int choice = scanner.nextInt();

        if (choice == 1) {
            int segments, size, positionX;

            System.out.println("Enter number of segments:");
            segments = scanner.nextInt();

            System.out.println("Enter segment size:");
            size = scanner.nextInt();

            System.out.println("Enter horizontal position:");
            positionX = scanner.nextInt();

            // Uyarı ver ama ağaçları yine de çiz
            if (positionX < size) {
                System.out.println("Warning: Horizontal position is smaller than the segment size. The tree may not be aligned properly.");
            }

            drawTree(segments, size, positionX);
        } else if (choice == 2) {
            System.out.println("Enter number of trees:");
            int numberOfTrees = scanner.nextInt();

            int[][] parameters = new int[numberOfTrees][3];
            for (int i = 0; i < numberOfTrees; i++) {
                int segments, size, positionX;

                System.out.println("Enter parameters for tree " + (i + 1) + " (segments, size, position):");

                System.out.println("Segments:");
                segments = scanner.nextInt();

                System.out.println("Size:");
                size = scanner.nextInt();

                System.out.println("Horizontal position:");
                positionX = scanner.nextInt();

                // Uyarı ver ama ağaçları yine de çiz
                if (positionX < size) {
                    System.out.println("Warning: Horizontal position is smaller than the segment size. The tree may not be aligned properly.");
                }

                parameters[i][0] = segments;
                parameters[i][1] = size;
                parameters[i][2] = positionX;
            }

            drawMultipleTrees(numberOfTrees, parameters);
        } else {
            System.out.println("Invalid choice!");
        }

        scanner.close();
    }

    // Drawing a single tree in text mode
    public static void drawTree(int segments, int size, int positionX) {
        for (int i = 0; i < segments; i++) {
            for (int j = 0; j < size; j++) {
                // Print leading spaces for horizontal position and segment alignment
                System.out.print(" ".repeat(Math.max(0, positionX + size - j - 1)));

                // Print stars for tree segment
                System.out.print("*".repeat(2 * j + 1));
                System.out.println();
            }
            positionX--; // Adjust horizontal position for each segment
        }

        // Draw the trunk
        System.out.print(" ".repeat(Math.max(0, positionX + size - 1)));
        System.out.println("|");
    }

    // Drawing multiple trees in text mode
    public static void drawMultipleTrees(int numberOfTrees, int[][] parameters) {
        for (int i = 0; i < numberOfTrees; i++) {
            System.out.println("\nTree " + (i + 1) + ":");
            drawTree(parameters[i][0], parameters[i][1], parameters[i][2]);
        }
    }
}
