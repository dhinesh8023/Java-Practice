public class Subractionusing2scompliement {
    public static void main(String[] args) {
        String a = "110000", b = "011000";
        int i = a.length()-1, j = b.length()-1;
        int borrow = 0;
        String difference = "";

        while (i >= 0 || j >= 0 || borrow > 0) {
            int n = borrow;

            if (i >= 0) n += a.charAt(i--) - '0';
            if (j >= 0) n -= b.charAt(j--) - '0';

            if (n < 0) {
                n += 2;
                borrow = -1;
            } else {
                borrow = 0;
            }

            difference = (n % 2) + difference;
        }
        System.out.println("Binary Number 1: " + a);
        System.out.println("Binary Number 2: " + b);
        System.out.println("Difference of Two Binary Numbers: " + difference);
    }
}