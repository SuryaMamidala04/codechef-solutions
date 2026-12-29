// Problem: Discus Throw (DISCUS)
// Rating: 622
// Approach: Print the maximum of A, B, and C using Math.max
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/DISCUS

import java.util.Scanner;

public class DISCUS {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int A = sc.nextInt();
            int B = sc.nextInt();
            int C = sc.nextInt();
            if (A >= B && A >= C)
                System.out.println(A);
            else if (B >= C)
                System.out.println(B);
            else
                System.out.println(C);
        }
        sc.close();
    }
}
