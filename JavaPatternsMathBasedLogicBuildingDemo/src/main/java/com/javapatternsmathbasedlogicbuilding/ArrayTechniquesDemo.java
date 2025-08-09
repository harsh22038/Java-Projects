package com.javapatternsmathbasedlogicbuilding;
import java.util.*;

public class ArrayTechniquesDemo {
	public void twoSum(int[] arr,int target) {
		Set<Integer> seen = new HashSet<>();
		for(int num: arr) {
			if(seen.contains(target - num)) {
				System.out.println("Pair: "+num+" & "+(target-num));
				return;
			}
			seen.add(num);
		}
		System.out.println("no valid Pair found..");
	}

}
