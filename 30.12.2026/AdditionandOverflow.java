
import java.util.Scanner;
public class AdditionandOverflow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first binary number: ");
        String a = sc.next();
        System.out.print("Enter second binary number: ");
        String b = sc.next();
        int carry = 0;
        String sum = "";
        for (int i = a.length()-1; i >= 0; i--) {
            int n = (a.charAt(i)-'0') +
                    (b.charAt(i)-'0') + carry;
            sum = (n % 2) + sum;
            carry = n / 2;
        }
        System.out.println("Sum = " + sum);
        if (carry == 1)
            System.out.println("Overflow occurred");
        else
            System.out.println("No overflow");
    }
}