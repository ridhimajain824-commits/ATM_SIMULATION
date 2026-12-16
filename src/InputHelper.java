import java.util.Scanner;
public class InputHelper {
    private final Scanner scanner;
    public InputHelper(Scanner scanner){this.scanner=scanner;}
    public String text(String prompt){System.out.print(prompt);return scanner.nextLine().trim();}
    public int integer(String prompt){while(true){System.out.print(prompt);try{return Integer.parseInt(scanner.nextLine().trim());}catch(NumberFormatException e){System.out.println("Enter a valid whole number.");}}}
    public double amount(String prompt){while(true){System.out.print(prompt);try{return Double.parseDouble(scanner.nextLine().trim());}catch(NumberFormatException e){System.out.println("Enter a valid amount.");}}}
}
