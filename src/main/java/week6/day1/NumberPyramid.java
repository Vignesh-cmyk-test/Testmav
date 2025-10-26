package week6.day1;
public class NumberPyramid {
    public static void main(String[] args) {
        int rows = 5; // You can change this value to print more or fewer rows

        for (int i = 1; i <= rows; i++) {
            // Print spaces
            for (int j = i; j < rows; j++) {
                System.out.print(" ");
            }

            // Print numbers from 1 to i
            for (int k = 1; k <= i; k++) {
                System.out.print(k + " ");
            }

            // Move to next line
            System.out.println();
        }
    }
}
