import java.util.Scanner;
public class positiveornegative{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number: ");
        
        int num = scanner.nextInt();

        if (num>0) {
            System.out.println("Positive number.");
        } 
        else if (num<0) {
            System.out.println("Negative number.");
        }
        else {
            System.out.println("Zero.");
        }

        scanner.close();
    }
        
        
    }