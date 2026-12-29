// Problem: Jenga Night (JENGA)
// Rating: 613
// Approach: Valid if X >= N and X % N == 0
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/JENGA

import java.util.Scanner;

public class JENGA {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int N = sc.nextInt();
            int X = sc.nextInt();
            if (X % N == 0)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
        sc.close();
    }
}
