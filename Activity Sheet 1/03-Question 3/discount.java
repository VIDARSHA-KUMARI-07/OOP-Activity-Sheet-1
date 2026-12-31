import java.util.Scanner;
public class discount{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter amount: ");
        
        int amount = scanner.nextInt();

        if (amount>1000) {
            System.out.println("Discount Applicable.");
        } 
        else if ((amount<1000) && (amount>0)) {
            System.out.println("Discount not applicable.");
        }
        else {
            System.out.println("Enter a valid amount.");
        }

        scanner.close();
    }
        
        
    }