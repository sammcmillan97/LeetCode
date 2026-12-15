package Hashmap.Easy;

import java.util.HashMap;
import java.util.Map;

public class WordPattern {

    public boolean wordPattern(String pattern, String s) {
		
		String[] map = new String[100];
		String[] wordsInS = s.split(" ");
        Map<String, Character> wordsToLetters = new HashMap<>();
		
		if (wordsInS.length != pattern.length()) {
			return false; 
		}
		
		for(int i = 0; i < pattern.length(); i++) {

			Character c = pattern.charAt(i);
            String str = wordsInS[i];

			if (map[c - ' '] == null && !wordsToLetters.containsKey(str)) {

				map[c - ' '] = str;
                wordsToLetters.put(str, c);

			} else if (map[c - ' '] != null && wordsToLetters.containsKey(str)) {

				if (!map[c - ' '].equals(str) || !wordsToLetters.get(str).equals(c) ) {
					return false; 
				}

			} else {
                return false; 
            }
		}

		return true; 
    }

    public static void main(String[] args) {
        WordPattern solution = new WordPattern();
        String pattern = "abba";
        String s = "dog cat cat fish";
        System.out.println(solution.wordPattern(pattern, s));
    }


}
