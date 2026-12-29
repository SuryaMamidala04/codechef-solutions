
// Problem: Minimum Cars required (MINCARS)
// Rating: 608
// Approach: Ceiling division by 4 -> (N + 3) / 4
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/MINCARS

import java.util.Scanner;

public class MINCARS {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int N = sc.nextInt();
            System.out.println(N % 4 == 0 ? N / 4 : (N / 4) + 1);
        }
        sc.close();
    }
}
