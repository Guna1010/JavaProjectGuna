package program.learn.com;

import java.util.Arrays;
import java.util.Iterator;

public class SecondLargestNumberInArray {

	
	
	
	static void arrayMethod() {
		
		int arr[]= {10,20, 30, 20,10,50};
		Arrays.sort(arr);      //[10,10, 20, 20, 30,50];
		int Max=arr[arr.length-1]; //returns arr[5]=50;
		
		int secondLarge=Integer.MIN_VALUE;
		 for( int i=arr.length-2; i>=0; i--) {
			 
			 if ( arr[i]!=Max) {
				 secondLarge=arr[i];
				 break;
			 }
		 }
		
		System.out.println("second large usimg sorting: "+secondLarge);
		
	}
	
		
	
	static void multiloopWithoutSort() {
		
		int[] arr= {1,4, 5, 10, 7};
		
		int maxalue=Integer.MIN_VALUE;
		int secondvalue=Integer.MIN_VALUE;
		
		for (int num : arr) {
			if (num>maxalue) {
				maxalue=num;
			}
		}
		
		for(int num :arr ) {
			if (num>secondvalue && num!=maxalue) {
				secondvalue=num;
			}
			
			
		}
		
		System.out.println("Second Large using multi loop: "+secondvalue);	
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		arrayMethod();
		multiloopWithoutSort();
	}

}
