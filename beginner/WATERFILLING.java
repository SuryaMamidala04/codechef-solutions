// Problem: Water Filling (WATERFILLING)
// Rating: ~539
// Approach: Count empty bottles (0s); if >= 2 print "Water filling time", else "Not now"
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/WATERFILLING

import java.util.Scanner;

public class WATERFILLING {
    public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		while(T-->0){
		    int C = 0;
		    for(int i=0; i<3; i++){
		        int B = sc.nextInt();
		        if(B == 0) C++;
		    }
		    if(C>1) System.out.println("Water filling time");
		    else System.out.println("Not now");
		}
        sc.close();
	}
}
