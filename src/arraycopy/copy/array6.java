package arraycopy.copy;

public class array6 {

	public static void main(String[] args) {
		
		int arr[]= {100,200,300,400,500,600,700,800,900,1000};
		int min = arr[0];
		for (int i = 0; i < arr.length; i++) {
		    if (arr[i] < min) {
		        min = arr[i];   
		    }
		}

		System.out.println("Minimum number is: " + min);

	}

}
