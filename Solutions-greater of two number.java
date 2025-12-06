import java.util.*;

public class Solutions {
    public static int getGreater(int a, int b){
        System.out.println("Your Greater Number is: ");
        if(a>b){
            return a;
        }
        else{
            return b;
        }
    }
    
	public static  void main (String[] args) {
	    System.out.println("Enter value of a: ");
	    //input from user
	    Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		
		System.out.println("Enter value of b: ");
		int b = sc.nextInt();
		
		System.out.println(getGreater(a,b)); // calling function
	}
}