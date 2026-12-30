// Problem: Bonus Question (BonusQuestion)
// Rating: Contest  271
// Link: https://www.codechef.com/START271D/problems/BONUSQ
import java.util.Scanner;

public class BonusQuestion {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int N = sc.nextInt();
            int M = sc.nextInt();
            int K = sc.nextInt();
            int passCount = 0;
            int[] wrong = new int[M];
            for (int i = 0; i < N; i++) {
                String s = sc.next();
                int score = 0;
                for (int j = 0; j < M; j++) {
                    if (s.charAt(j) == '1')
                        score++;
                }
                if (score >= K) {
                    passCount++;
                } else if (score == K - 1) {
                    for (int j = 0; j < M; j++) {
                        if (s.charAt(j) == '0')
                            wrong[j]++;
                    }
                }
            }
            int bestBonus = 0;
            for (int w : wrong)
                bestBonus = Math.max(bestBonus, w);
            System.out.println(passCount + bestBonus);
        }

    }
}
