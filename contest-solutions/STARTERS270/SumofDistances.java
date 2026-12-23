import  java.util.*;

public class SumofDistances {
    	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		while(T-->0){
		    long A = sc.nextLong();
		    long B = sc.nextLong();
		    long D = sc.nextLong();
		    
		    long L = Math.min(A,B);
		    long R = Math.max(A,B);
		    long span = R - L;
		    long C = 0;
		    if(D < span) C = 0;
		    else if(D == span) C = R-L+1;
		    else if((D-span)%2 == 0) C = 2;
		    else C = 0;
		    System.out.println(C);
		}

	}
}
