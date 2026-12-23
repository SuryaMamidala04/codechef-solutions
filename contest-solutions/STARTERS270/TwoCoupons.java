import java.util.Scanner;

public class TwoCoupons {
    public static void main(String[] args) throws java.lang.Exception {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        int X = sc.nextInt();
        int Y = sc.nextInt();
        int d = X / 10;
        System.out.println(X - d - Y);
    }
}
