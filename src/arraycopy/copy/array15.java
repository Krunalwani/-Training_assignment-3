package arraycopy.copy;

public class array15 {

	public static void main(String[] args) {
		int arr[]= {100,200,300,400,500,600,700,800,900,1000};
		int max = arr[0];
		int min = arr[0];
		int diff=0;
		//Difference Between Max and Min
		
		for (int i = 0; i < arr.length; i++) {
		    if (arr[i] > max) {
		        max = arr[i];   
		    }
		}

		System.out.println("Maximum number is: " + max);
		

		for (int i = 0; i < arr.length; i++) {
		    if (arr[i] < min) {
		        min = arr[i];   
		    }
		}

		System.out.println("Minimum number is: " + min);
		diff=max-min;
		System.out.println("diffrance  is: " + diff);
		


	}

}
