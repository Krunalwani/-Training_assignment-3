package arraycopy.copy;
import java.util.Scanner;

public class array12 {

	public static void main(String[] args) {
		int arr[]= {100,200,300,400,500,600,700,800,900,1000};
		
		//Search an Element (Linear Search)
	    System.out.println("enter the input for Search an Element:");
	    Scanner s=new Scanner(System.in);
	    int a=s.nextInt();
	    for (int i = 0; i < arr.length; i++) {
		    if (arr[i]==a) {
		    	
		    	System.out.println(" Element is Found :"+a);
		         
		    }
		    
		    }
	    
	    	System.out.println("Element is not Found !");

	}

}
