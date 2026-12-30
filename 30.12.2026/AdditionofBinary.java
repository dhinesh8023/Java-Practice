
public class AdditionofBinary {
    public static void main(String[] args) {
        String a = "1011", b = "1101";
        int i = a.length()-1, j = b.length()-1;
        int carry = 0;
        String sum = "";

        while (i >= 0 || j >= 0 || carry > 0) {
            int n = carry;

            if (i >= 0) n += a.charAt(i--) - '0';
            if (j >= 0) n += b.charAt(j--) - '0';

            sum = (n % 2) + sum;
            carry = n / 2;
        }
System.out.println("Binary Number 1: " + a);
System.out.println("Binary Number 2: " + b);
        System.out.println("Sum of  Two Binary Numbers:" + sum);
    }
}
