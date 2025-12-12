package program.learn.com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class RemoveDuplicatesInArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub



		ArrayList<Integer> alist=new ArrayList<Integer>(Arrays.asList(10, 20, 30, 50, 60, 10, 80, 20));
		HashSet<Integer> set= new HashSet<Integer>(alist);
		alist.clear();
		alist.addAll(set);
		System.out.println(alist);
	}

}
