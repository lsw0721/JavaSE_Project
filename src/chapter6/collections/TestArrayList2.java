package chapter6.collections;

import java.util.*;

public class TestArrayList2 {

	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		addValues(list);
		printValues(list);

		ArrayList oldList = new ArrayList();
		oldList.add("hello");
		// oldList.add(10); // autoboxing int => Integer

		for (int i = 0; i < oldList.size(); i++) {
			String value = (String) oldList.get(i);
			System.out.println(value);
		}

		ArrayList<String> newList = new ArrayList();
		newList.add("hello");
		newList.add("world"); // autoboxing int => Integer
		newList.add("hello"); // 중복 허용

		for (String value : newList) {
			System.out.println(value);
		}

		Set<String> mySet = new HashSet<>();
		mySet.add("Java");
		mySet.add("Java");
		mySet.add("Spring");
		mySet.add("Boot");
		
		System.out.println("enhanced for loop set");
		for (String string : mySet) {
			System.out.println(string);
		}
	}

	public static void addValues(List<String> values) {
		values.add("고길동");
		values.add("둘리");
		values.add("희동이");
	}

	public static void printValues(List<String> values) {
		for (String value : values) {
			System.out.println(value);
		} // for
	}

}
