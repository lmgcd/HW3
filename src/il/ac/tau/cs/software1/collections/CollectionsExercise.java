package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		for (Map<Character, Set<String>> dictionary : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : dictionary.entrySet()) {
				Map<String, Integer> stringCounts = counts.computeIfAbsent(entry.getKey(), c -> new HashMap<>());
				for (String s : entry.getValue()) {
					stringCounts.merge(s, 1, Integer::sum);
				}
			}
		}

		Map<Character, Integer> result = new HashMap<>();
		for (Map.Entry<Character, Map<String, Integer>> entry : counts.entrySet()) {
			int max = 0;
			for (int count : entry.getValue().values()) {
				max = Math.max(max, count);
			}
			result.put(entry.getKey(), max);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Comparator<Integer> comparator = (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p));
		Collections.sort(result, comparator);
		return result;
	}
}
