import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class MultiExceptionHandler {

    public static void main(String[] args) {

        try {
            File file = new File("nonexistent_data.txt");
            Scanner inputFile = new Scanner(file);
            String input = "Hello";
            int number = Integer.parseInt(input);
            System.out.println("Successfully parsed number: " + number);
            inputFile.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index out of bounds" + e.getMessage());
        } finally {
            System.out.println("Finally executed");
        }

        System.out.println("\nExecution continues after try-catch block.");
    }

}
