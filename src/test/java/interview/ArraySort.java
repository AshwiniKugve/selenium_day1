package interview;

import java.util.Arrays;
import java.util.Collections;

public class ArraySort {

	public static void main(String[] args) {
		
		Integer[] arr = {2, 17, 20, 14, 5};
		
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
			                             
		Arrays.sort(arr, Collections.reverseOrder());
		System.out.println(Arrays.toString(arr));

	}

}
