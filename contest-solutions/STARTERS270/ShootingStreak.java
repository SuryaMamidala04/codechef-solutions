import java.util.Scanner;

public class ShootingStreak {
    public static void main(String[] args) throws java.lang.Exception {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int N = sc.nextInt();
            String str = sc.next();
            int s = 0;
            for (int i = 0; i < N; i++) {
                if (str.charAt(i) == '1') {
                    s++;
                    if (i > 0 && str.charAt(i - 1) == '1')
                        s++;
                }
            }
            System.out.println(s);
        }

    }
}
