package String_Bulider_Buffer;

import java.util.Scanner;

public class String_Rotation_Manipulation {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

        // TODO: Ask user for input string
        String input = scanner.nextLine();

        // TODO: Ask user for the number of positions
        int positions = scanner.nextInt();
        scanner.nextLine(); // consume newline

        // TODO: Ask user for direction (left or right)
        String direction = scanner.nextLine();

        String result = "";

        int length = input.length();
        positions = positions % length; // handle rotations greater than length

        // TODO: Rotate the string
        if (direction.equalsIgnoreCase("left")) {
            result = input.substring(positions) + input.substring(0, positions);
        } else if (direction.equalsIgnoreCase("right")) {
            result = input.substring(length - positions) + input.substring(0, length - positions);
        }

        // TODO: Print the rotated string
        System.out.println("Rotated String: " + result);

        scanner.close();

	}

}
