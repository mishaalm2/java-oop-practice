public class ArrayBoundsHandler {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};

        try {
            for (int i = 0; i <= 3; i++) {
                System.out.println("Element #" + i + " is " + numbers[i]);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of bounds" + e.getMessage());
        }

        System.out.println("Program finished.");
    }
}
