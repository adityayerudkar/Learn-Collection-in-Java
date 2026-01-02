package com.learnCollections;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class WordOccuranceProgram {

	public static void main(String[] args) {
		
		System.out.println("Enter a String Line: ");
		Scanner sc = new Scanner(System.in);
		
		String input = sc.nextLine();
		
		calculateWordOccance(input);
	}

	public static void calculateWordOccance(String input) {
		String[] words = input.split(" ");
		
		HashMap<String, Integer> wordsMap = new HashMap<>();
		
		for(String word: words) {
			if(!wordsMap.containsKey(word))
			{
				wordsMap.put(word, 1);
			}
			else {
				int oldValue = wordsMap.get(word);
				wordsMap.put(word, oldValue+1);
			}
		}
		System.out.println(wordsMap);
	}
}
