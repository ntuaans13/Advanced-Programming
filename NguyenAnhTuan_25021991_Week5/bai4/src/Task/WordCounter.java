package Task;

import java.util.*;

public class WordCounter {
    private Map<String, Integer> wordMap;

    public WordCounter() {
        this.wordMap = new HashMap<>();
    }

    public void analyze(String text) {
        if (text == null || text.isEmpty()) {
            return;
        }

        String[] words = text.toLowerCase()
                .replaceAll("[^a-z0-9 ]", "")
                .split("\\s+");

        for (String word : words) {
            if (word.isEmpty())
                continue;

            wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
        }
    }

    public void displayResult() {
        System.out.println("--- Word Frequency Statistics ---");
        String mostFrequentWord = null;
        int maxCount = 0;

        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());

            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostFrequentWord = entry.getKey();
            }
        }

        if (mostFrequentWord != null) {
            System.out
                    .println("Keyword (Most Frequent): '" + mostFrequentWord + "' with " + maxCount + " occurrences.");
        }
    }

    public static void main(String[] args) {
        WordCounter counter = new WordCounter();
        String input = "Hello world. This is a java program. Hello java, hello world.";

        counter.analyze(input);
        counter.displayResult();
    }
}