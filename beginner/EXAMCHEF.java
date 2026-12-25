// Problem: Exams (EXAMCHEF)
// Rating: ~519
// Approach: Check if passed students * 2 > total students (2 * Z > X * Y)
// Link: https://www.codechef.com/problems/EXAMCHEF

import java.util.Scanner;

public class EXAMCHEF {
    public static void main(String[] args) throws java.lang.Exception {

        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int X = sc.nextInt();
            int Y = sc.nextInt();
            int Z = sc.nextInt();
            int total = X * Y;
            double passPercent = ((double) Z / total) * 100.0;
            if (passPercent > 50) {
                System.out.println("YES");
            } else
                System.out.println("NO");
        }
        sc.close();
    }
}
