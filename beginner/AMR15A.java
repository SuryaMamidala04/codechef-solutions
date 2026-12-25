// Problem: Mahasena (AMR15A)
// Rating: ~533
// Approach: Count even vs odd weapon counts; READY FOR BATTLE if even > odd
// Link: https://www.codechef.com/problems/AMR15A

import java.util.Scanner;

public class AMR15A {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int C = 0;
        for (int i = 0; i < N; i++) {
            int num = sc.nextInt();
            if (num % 2 == 0)
                C++;
        }
        if (C > (N - C)) {
            System.out.println("READY FOR BATTLE");
        } else
            System.out.println("NOT READY");
        sc.close();
    }
}
