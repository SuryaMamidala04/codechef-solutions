// Problem: Minimum Pizzas (MINPIZZA)
// Rating: ~546
// Approach: Total slices = N * X; ceiling division by 4 -> (N * X + 3) / 4
// Link: https://www.codechef.com/problems/MINPIZZA

import java.util.Scanner;

public class MINPIZZA {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int N = sc.nextInt();
            int X = sc.nextInt();
            int totalSlices = N * X;
            System.out.println((int) Math.ceil(totalSlices / 4.0));
        }
        sc.close();
    }
}
