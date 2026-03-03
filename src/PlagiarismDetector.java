import java.util.*;

public class PlagiarismDetector {

    private Map<String, Set<String>> ngramIndex;
    private int N = 5; // 5-grams

    public PlagiarismDetector() {
        ngramIndex = new HashMap<>();
    }

    // Break text into N-grams
    private List<String> generateNGrams(String text) {

        List<String> ngrams = new ArrayList<>();

        String[] words = text.toLowerCase().replaceAll("[^a-z0-9 ]", "")
                .split("\\s+");

        for (int i = 0; i <= words.length - N; i++) {

            StringBuilder sb = new StringBuilder();

            for (int j = 0; j < N; j++) {
                sb.append(words[i + j]).append(" ");
            }

            ngrams.add(sb.toString().trim());
        }

        return ngrams;
    }

    // Add document to index
    public void addDocument(String documentId, String content) {

        List<String> ngrams = generateNGrams(content);

        for (String ngram : ngrams) {

            ngramIndex.putIfAbsent(ngram, new HashSet<>());
            ngramIndex.get(ngram).add(documentId);
        }

        System.out.println("Indexed document: " + documentId +
                " (" + ngrams.size() + " n-grams)");
    }

    // Compare a new document with existing ones
    public void analyzeDocument(String documentId, String content) {

        List<String> ngrams = generateNGrams(content);

        Map<String, Integer> matchCount = new HashMap<>();

        for (String ngram : ngrams) {

            if (ngramIndex.containsKey(ngram)) {

                for (String existingDoc : ngramIndex.get(ngram)) {

                    if (!existingDoc.equals(documentId)) {
                        matchCount.put(existingDoc,
                                matchCount.getOrDefault(existingDoc, 0) + 1);
                    }
                }
            }
        }

        System.out.println("\nAnalysis for: " + documentId);

        for (String doc : matchCount.keySet()) {

            double similarity = (matchCount.get(doc) * 100.0) / ngrams.size();

            System.out.println("Matched with " + doc +
                    " → Similarity: " +
                    String.format("%.2f", similarity) + "%");

            if (similarity > 60) {
                System.out.println("⚠ PLAGIARISM DETECTED with " + doc);
            }
        }
    }
}
