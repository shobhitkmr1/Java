package collectionsutils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Groups anagram strings together preserving encounter order via sorted character keys.
 */
public class GroupAnagrams {

    public static List<List<String>> group(String[] words) {
        if (words == null || words.length == 0) {
            return List.of();
        }
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            if (word == null) continue;
            char[] chars = word.toLowerCase(Locale.ROOT).toCharArray();
            Arrays.sort(chars);
            groups.computeIfAbsent(new String(chars), k -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        String[] sample = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println("Grouped anagrams: " + group(sample));
    }
}
