import java.util.Scanner;;

public class ATM {
    public static void main(String[] args) {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        int X = sc.nextInt();
        double Y = sc.nextDouble();
        double fee = 0.50;
        if (X % 5 == 0 && (X + fee) <= Y) {
            Y = Y - X - fee;
        }

        System.out.printf("%.2f\n", Y);

    }
}
