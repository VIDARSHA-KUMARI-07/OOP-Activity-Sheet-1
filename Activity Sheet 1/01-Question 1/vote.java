import java.util.Scanner;
public class vote{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter age: ");
        
        int age = scanner.nextInt();
        int passingage = 18;

        if (age<passingage) {
            System.out.println("Not eligible to vote.");
        } 
        else if (age>= passingage) {
            System.out.println("Eligible to vote");
        }
        else {
            System.out.println("Invalid age.");
        }

        scanner.close();
    }
        
        
    }