public class Decimaltohexadecimal {
    public static void main(String[] args) {
        int n = 29;
        String res = "";
        while (n > 0) {
            int rem = n % 16;
            if (rem == 10) {
                res = 'A' + res;
            } else if (rem == 11) {
                res = 'B' + res;
            } else if (rem == 12) {
                res = 'C' + res;
            } else if (rem == 13) {
                res = 'D' + res;
            } else if (rem == 14) {
                res = 'E' + res;
            } else if (rem == 15) {
                res = 'F' + res;
            } else {
                res = rem + res;
            }
            n = n / 16;
        }
        System.out.println("Hexadecimal: " + res);
    }
}
