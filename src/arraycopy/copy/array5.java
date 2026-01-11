package arraycopy.copy;

public class array5 {
public static void main(String[] args) {
		
	
		int arr[]= {100,200,300,400,500,600,700,800,900,1000};
		int max = arr[0];
	// Find Maximum Element
	
			for (int i = 0; i < arr.length; i++) {
			    if (arr[i] > max) {
			        max = arr[i];   
			    }
			}

			System.out.println("Maximum number is: " + max);
}
}
