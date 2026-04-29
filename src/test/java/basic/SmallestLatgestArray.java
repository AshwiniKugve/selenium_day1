package basic;

public class SmallestLatgestArray {

	public static void main(String[] args) {
	
		int[] arr= {2, 26, 14, 30, 1};
		
		int largest = arr[0];
		int smallest= arr[0];
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>largest) {
				largest=arr[i];
			}
			if(arr[i]<smallest) {
				smallest=arr[i];
			}
		}
		
		System.out.println("largest element: " + largest);
		System.out.println("Smallest element: " + smallest);

	}

}
