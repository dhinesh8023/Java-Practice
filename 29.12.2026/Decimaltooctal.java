public class Decimaltooctal {
    public static void main(String[] args) {
        int n = 29;
        String res = "";
        while(n>0){
          int rem = n% 8;
          res = rem + res;
          n = n / 8;
        }
        System.out.println("Octal value: " + res);
    }
}