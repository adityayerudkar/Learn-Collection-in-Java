package com.learnCollections.Generics;

import java.util.ArrayList;
import java.util.HashSet;

public class BoundInGenerics {

	public static void main(String[] args) {
		
		BoxWithGenerics<Integer> b1 = new  BoxWithGenerics<>();
		BoxWithGenerics<Object> b2 = new  BoxWithGenerics<>();
		BoxWithGenerics<String> b3 = new  BoxWithGenerics<>();
		
		BoxWithGenerics<? super Integer> b4 = new BoxWithGenerics();
		
		Number n = 10;
		Integer o = 20;
		b4.setObject(o);
		
		
		HashSet<String> set2 = new HashSet();
		set2.add("aaa");
		set2.add("bbb");
		
		
		HashSet<Integer> set1 = new HashSet();
		set1.add(123);
		set1.add(345);
		set1.add(567);
		
		ArrayList<Number> list = new ArrayList();
		System.out.println(list.addAll(set1));
	}
}
