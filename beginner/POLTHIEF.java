// Problem: Police and Thief (POLTHIEF)
// Rating: 639
// Approach: Relative speed is 1 unit/sec, so time = Math.abs(X - Y)
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/POLTHIEF

import java.util.Scanner;

public class POLTHIEF {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int X = sc.nextInt();
            int Y = sc.nextInt();
            System.out.println(Math.abs(X - Y));
        }
        sc.close();
    }
}
