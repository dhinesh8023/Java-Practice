import java.util.Scanner;
public class BinarytoDecimalwithoutparseInt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter binary number: ");
        String bin = sc.next();
        int decimal = 0;
        int power = 1;
        for (int i = bin.length()-1; i >= 0; i--) {
            decimal += (bin.charAt(i)-'0') * power;
            power *= 2;
        }
        System.out.println("Decimal = " + decimal);
    }
}
