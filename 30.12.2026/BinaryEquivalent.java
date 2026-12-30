
import java.util.Scanner;
public class BinaryEquivalent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        String bin = "";
        int count = 0;
        while (n > 0) {
            int r = n % 2;
            bin = r + bin;
            if (r == 1)
                count++;
            n = n / 2;
        }
        System.out.println("Binary = " + bin);
        if (count % 2 == 0)
            System.out.println("Even");
        else
            System.out.println("Odd");
    }
}
