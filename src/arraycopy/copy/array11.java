package arraycopy.copy;

public class array11 {

	public static void main(String[] args) {
		int arr[]= {100,200,300,400,500,600,700,800,900,1000};
		int NegNumCount=0;
		//Count Negative Numbers
	    for (int i = 0; i < arr.length; i++) {
		    if (arr[i]<0) {
		    	
		    	NegNumCount+=1;
		         
		    }}
		    System.out.println("Count negative Numbers : "+ NegNumCount);
	}

}
