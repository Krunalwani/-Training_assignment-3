package arraycopy.copy;

public class array14 {

	public static void main(String[] args) {
		int arr[]= {100,200,300,400,500,600,700,800,900,1000};
		int sum=0;
		
		//Sum of Even Indexed Elements
		for (int i = 0; i < arr.length; i++) {
		    if (i%2==0) {
		    	
		    	
		    	sum += arr[i];
		         System.out.print("sum of even indexed elements :"+sum);
		    }
		}

	}

}
