package arraycopy.copy;

public class array7 {

	public static void main(String[] args) {
		int arr[]= {100,200,300,400,500,600,700,800,900,1000};
		//Print Elements at Even Index
				System.out.print("Elements at Even Index : ");
				for (int i = 0; i < arr.length; i++) {
				    if (i%2==0) {
				    	
				         System.out.print(arr[i]+" ");
				    }
				}
		
	}

}
