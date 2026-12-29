// Problem: Flip the cards (FLIPCARDS)
// Rating: 641
// Approach: Flip the smaller side -> Math.min(X, N - X)
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/FLIPCARDS

import java.util.Scanner;

public class FLIPCARDS {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int N = sc.nextInt();
            int X = sc.nextInt();
            System.out.println(Math.min(X, (N - X)));
        }
        sc.close();
    }
}
