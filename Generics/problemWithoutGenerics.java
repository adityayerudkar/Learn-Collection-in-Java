package com.learnCollections.Generics;

import java.util.ArrayList;

public class problemWithoutGenerics {

	public static void main(String[] args) {
		ArrayList<String> words = new ArrayList();
		
		words.add("Hii");
		words.add("Hello");
		words.add("Pro-Wings");
		
		
		System.out.println("Input list: " +words);
		
		ArrayList wordLengthList= calculateLengthofEachWord(words);
		System.out.println(wordLengthList);
	}

	public static ArrayList calculateLengthofEachWord(ArrayList<String> words) {
		
		ArrayList wordLengthCount = new ArrayList();
		
		for(String word:words) {
			int wordLength = word.length();
			wordLengthCount.add(wordLength);
		}
		return wordLengthCount;
		
	}
}
