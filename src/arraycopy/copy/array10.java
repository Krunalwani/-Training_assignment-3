package arraycopy.copy;

public class array10 {

	public static void main(String[] args) {
		int arr[]= {100,200,300,400,500,600,700,800,900,1000};
		int PosNumCount=0;
		//Count Positive Numbers
		
				for (int i = 0; i < arr.length; i++) {
				    if (arr[i]>0) {
				    	
				    	PosNumCount+=1;
				         
				    }}
				    System.out.println("Count Positive Numbers : "+ PosNumCount);

	}

}
