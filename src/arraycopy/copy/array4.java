package arraycopy.copy;

public class array4 {
public static void main(String[] args) {
		
		
		int arr[]= {100,200,300,400,500,600,700,800,900,1000};
		int oddcount=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2!=0) {
				oddcount+=1;
			}
			
			
			
		}
		System.out.println("count of odd numbers of array:" +oddcount);

}}
