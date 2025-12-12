package program.learn.com;


import java.util.HashSet;
import java.util.LinkedHashSet;

public class UniqueElementsInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {10,15,16,10, 8, 5, 4};
		LinkedHashSet<Integer> set=new LinkedHashSet<Integer>();
		for(int num: arr) {
			
			set.add(num);
			
					}
		System.out.println(set);

	}

}
