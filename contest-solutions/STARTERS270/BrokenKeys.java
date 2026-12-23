import java.util.*;;

public class BrokenKeys {
    public static void main(String[] args) throws java.lang.Exception {
        // your code goes here
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int N = sc.nextInt();
            String S = sc.next();
            boolean[] possible = new boolean[26];
            Arrays.fill(possible, true);
            int i = 0;
            while (i < N) {
                int j = i;
                while (j < N && S.charAt(i) == S.charAt(j))
                    j++;
                int len = j - i;
                if (len % 2 != 0) {
                    possible[S.charAt(i) - 'a'] = false;
                }
                i = j;
            }
            StringBuilder sb = new StringBuilder();
            for (int k = 0; k < 26; k++) {
                if (possible[k]) {
                    sb.append((char) ('a' + k));
                }
            }
            System.out.println(sb.toString());
        }

    }

}