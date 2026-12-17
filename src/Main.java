import java.io.IOException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new ATMService(scanner).run();
        } catch (IOException e) {
            System.out.println("Could not start ATM: " + e.getMessage());
        } finally {
            System.out.println("Application closed.");
        }
    }
}



// this is a comment