import java.util.Scanner;
public class Hexadecimalevenorodd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter hexadecimal number: ");
        String hex = sc.next();
        char last = hex.charAt(hex.length()-1);
        if ("02468ACEace".indexOf(last) != -1)
            System.out.println("Even");
        else
            System.out.println("Odd");
    }
}
