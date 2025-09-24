
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class SpellCheck {

    // Helper to generate all words at edit distance 1 that exist in the dictionary
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter words to check spelling:");
        String[] inputWords = scanner.nextLine().trim().toLowerCase().split("\\s+");

        long startTime = System.currentTimeMillis();
        String csvFile = "unigram_freq.csv";
        Map<String, Long> wordFrequency = new HashMap<>();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(csvFile))) {
            bufferedReader.readLine();
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String word = parts[0].toLowerCase().trim();
                    long freq = Long.parseLong(parts[1].trim());
                    wordFrequency.put(word, freq);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        for(String inputWord : inputWords){
            if (wordFrequency.containsKey(inputWord)) {
                System.out.println(inputWord+" "+inputWord);
            } else {
                //System.out.println("The word is misspelled or not in the dictionary");
                Set<String> candidates_LDistance_1 = calculateLevenshteinDistance(inputWord);
                Set<String> suggestions = new HashSet<>();
                for (String cand : candidates_LDistance_1) {
                    if (wordFrequency.containsKey(cand)) suggestions.add(cand);
                }
                if (suggestions.isEmpty()) {
                    Set<String> candidates_LDistance2 = new HashSet<>();
                    for (String cand1 : candidates_LDistance_1) {
                        candidates_LDistance2.addAll(calculateLevenshteinDistance(cand1));
                    }
                    for (String cand : candidates_LDistance2) {
                        if (wordFrequency.containsKey(cand)) suggestions.add(cand);
                    }
                }

                if (!suggestions.isEmpty()) {
                    String bestSuggestion = null;
                    long maxFreq = -1;
                    for (String suggestion : suggestions) {
                        long freq = wordFrequency.getOrDefault(suggestion, 0L);
                        if (freq > maxFreq) {
                            maxFreq = freq;
                            bestSuggestion = suggestion;
                        }
                    }
                    //System.out.println("Did you mean?");
                    System.out.println(inputWord+ " " + bestSuggestion);
                } else {
                    System.out.println("No suggestions found.");
                }
            }
        }
        long endTime = System.currentTimeMillis();
        long elapsedMillis = endTime - startTime;
        double elapsedSeconds = elapsedMillis / 1000.0;
        double wordsPerSecond = inputWords.length / elapsedSeconds;

        System.out.println("Total time taken: " + elapsedMillis + " ms");
        System.out.printf("Words per second: %.2f\n", wordsPerSecond);
    }


    // Helper to generate all words at edit distance 1
    private static Set<String> calculateLevenshteinDistance(String word) {
        Set<String> result = new HashSet<>();
        int len = word.length();

        // Deletion
        for (int i = 0; i < len; i++) {
            result.add(word.substring(0, i) + word.substring(i + 1));
        }
        // Insertion
        for (int i = 0; i <= len; i++) {
            for (char c = 'a'; c <= 'z'; c++) {
                result.add(word.substring(0, i) + c + word.substring(i));
            }
        }
        // Transposition
        for (int i = 0; i < len - 1; i++) {
            char[] chars = word.toCharArray();
            char temp = chars[i];
            chars[i] = chars[i + 1];
            chars[i + 1] = temp;
            result.add(new String(chars));
        }
        // Replacement
        for (int i = 0; i < len; i++) {
            for (char c = 'a'; c <= 'z'; c++) {
                if (c != word.charAt(i)) {
                    result.add(word.substring(0, i) + c + word.substring(i + 1));
                }
            }
        }
        return result;
    }


}
