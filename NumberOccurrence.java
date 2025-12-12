package program.learn.com;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class NumberOccurrence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int array[]= {10, 15, 16, 10, 13, 15, 15, 16, 20};

		LinkedHashMap<Integer, Integer> hm = new LinkedHashMap<Integer, Integer>();

		for(int  c: array) {
			//hm.put(c, hm.getOrDefault(c, 0)+1);	
			if (hm.containsKey(c)) {
				hm.put(c, hm.get(c)+1);
			}
			else {
				hm.put(c, 1);
			}

		}
		System.out.println("Number occurrences: "+ hm);
		
		//More than one occurrence
		for (Entry<Integer, Integer>  entry :hm.entrySet()) {
			
			if(entry.getValue()>1) {
				System.out.println(entry.getKey()+ ": having "+ entry.getValue() + " times in given array");
			}

		};


	}

}
