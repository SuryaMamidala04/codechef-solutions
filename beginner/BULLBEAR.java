import java.util.Scanner;

public class BULLBEAR {
    public static void main(String[] args) throws java.lang.Exception {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int X = sc.nextInt();
            int Y = sc.nextInt();
            if (Y > X) {
                System.out.println("PROFIT");
            } else if (Y == X)
                System.out.println("NEUTRAL");
            else
                System.out.println("LOSS");
        }

    }
}
