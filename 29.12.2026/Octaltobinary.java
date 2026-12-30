public class Octaltobinary {
    public static void main(String[] args) {
        String octal = "25";
        String binary = "";
        for (int i = 0; i < octal.length(); i++) {
            int n = octal.charAt(i) - '0';
            String temp = "";
            for (int j = 0; j < 3; j++) {
                temp = (n % 2) + temp;
                n = n / 2;
            }
            binary = binary + temp;
        }

        System.out.println("Binary: " + binary);
    }
}