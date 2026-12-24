import java.util.Scanner;

public class JASSIGNMENTS {
    	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
		while(T-->0){
		    int X = sc.nextInt();
		    if((X+3)<=10){
		        System.out.println("Yes");
		    }
		    else System.out.println("No");
		}

	}
}
