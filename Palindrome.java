import java.util.Scanner;

public class Palindrome{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int OriginalNumber = in.nextInt();
        in.close();

        int num = OriginalNumber;
        int ReversedNumber = 0;

        while (num != 0) {
            int digit = num % 10;
            ReversedNumber = ReversedNumber * 10 + digit; 
            num /= 10; 
        }

        if (OriginalNumber == ReversedNumber) {
            System.out.println(OriginalNumber + " is a palindrome.");
        } else {
            System.out.println(OriginalNumber + " is not a palindrome.");
        }
    }
}