package test;

import java.util.HashSet;
import java.util.Set;

public class Test01 {

	public static void main(String[] args) {

		Set<Integer> number1 = new HashSet<>();
		Set<Integer> number2 = new HashSet<>();
		Set<Integer> list1 = new HashSet<>();
		Set<Integer> list2 = new HashSet<>();
		Set<Integer> list3 = new HashSet<>();
		
		number1.add(1);
		number1.add(2);
		number1.add(3);
		number1.add(4);
		
		number2.add(3);
		number2.add(4);
		number2.add(5);
		number2.add(6);
		
		for(int num : number1) {
			for(int number : number2) {
				list1.add(num);
				list1.add(number);
			}
		}
		System.out.println("합집합 : " + list1);
		
		
		for(int num : number1) {
			for(int number : number2) {
				
					
			}
		}
		System.out.println("차집합 : " + list2);
		
		
		for(int num : number1) {
			for(int number : number2) {
				if(num == number) {
					list3.add(num);
				}
				
			}
		}
		System.out.println("교집합 : " + list3);
		
		
		
		
		
		
	}

}
