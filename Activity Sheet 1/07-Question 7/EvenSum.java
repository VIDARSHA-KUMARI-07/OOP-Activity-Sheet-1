import java.util.Scanner;
public class EvenSum{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int sum=0;
        System.out.print("Enter a number: ");
        int n = scanner.nextInt();
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }
        System.out.println("Sum of even numbers from 1 to " + n + " is: " + sum);
    }
}