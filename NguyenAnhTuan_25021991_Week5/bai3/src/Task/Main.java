package Task;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        String longText = "Java is a popular programming language. Java is used for mobile apps, " +
                "web apps, desktop apps, games and much more! Is Java powerful? Yes, Java is great.";

        analyzeText(longText);
    }

    public static void analyzeText(String input) {
        String normalizedText = input.toLowerCase().replaceAll("[^a-zA-Z0-9 ]", "");

        String[] words = normalizedText.split("\\s+");

        Map<String, Integer> wordMap = new HashMap<>();

        for (String word : words) {
            if (word.isEmpty())
                continue;

            wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
        }

        String mostFrequentWord = "";
        int maxCount = 0;
        List<String> uniqueWords = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostFrequentWord = entry.getKey();
            }

            if (entry.getValue() == 1) {
                uniqueWords.add(entry.getKey());
            }
        }

        System.out.println("--- Text Analysis Results ---");
        System.out.println("Total unique words found: " + wordMap.size());
        System.out.println("Most frequent word: '" + mostFrequentWord + "' (Appeared " + maxCount + " times)");

        System.out.println("\nWords that appear only once (Unique words):");
        Collections.sort(uniqueWords);
        System.out.println(uniqueWords);
    }
}