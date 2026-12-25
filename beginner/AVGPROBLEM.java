// Problem: Greater Average (AVGPROBLEM)
// Rating: ~500
// Approach: Check if (A + B) > 2 * C (avoids floating-point division)
// Link: https://www.codechef.com/problems/AVGPROBLEM

import java.util.Scanner;

public class AVGPROBLEM {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int A = sc.nextInt();
            int B = sc.nextInt();
            int C = sc.nextInt();
            double D = (A + B) / 2.0;
            if (D > C) {
                System.out.println("Yes");
            } else
                System.out.println("No");
        }
        sc.close();
    }
}