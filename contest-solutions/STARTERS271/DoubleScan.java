// Problem: Double Scan (DoubleScan)
// Rating: Contest 271
// Link: https://www.codechef.com/START271D/problems/DBLSCAN

import java.util.Scanner;

public class DoubleScan {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int N = sc.nextInt();
            int X = sc.nextInt();
            int[] arr = new int[N];
            int sum = 0;
            for (int i = 0; i < N; i++) {
                arr[i] = sc.nextInt();
                sum += arr[i];
            }
            int rep = X - sum;
            int c = 0;
            for (int i : arr) {
                if (i == rep)
                    c++;
            }
            if (c <= 1)
                System.out.println("YES");
            else
                System.out.println("NO");
        }

    }
}
