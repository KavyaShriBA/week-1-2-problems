import java.util.*;

public class PlagiarismDetectionSystem {

    // n-gram size
    private static final int N = 5;

    // ngram -> set of document IDs
    private HashMap<String, Set<String>> ngramIndex = new HashMap<>();

    // documentId -> list of its ngrams
    private HashMap<String, List<String>> documentNgrams = new HashMap<>();

    // Add document to database
    public void addDocument(String docId, String text) {

        List<String> ngrams = generateNgrams(text);
        documentNgrams.put(docId, ngrams);

        for (String ngram : ngrams) {
            ngramIndex.putIfAbsent(ngram, new HashSet<>());
            ngramIndex.get(ngram).add(docId);
        }
    }

    // Analyze a new document
    public void analyzeDocument(String docId, String text) {

        List<String> ngrams = generateNgrams(text);

        System.out.println("Extracted " + ngrams.size() + " n-grams");

        HashMap<String, Integer> matchCount = new HashMap<>();

        for (String ngram : ngrams) {

            if (ngramIndex.containsKey(ngram)) {

                for (String existingDoc : ngramIndex.get(ngram)) {

                    matchCount.put(existingDoc,
                            matchCount.getOrDefault(existingDoc, 0) + 1);
                }
            }
        }

        for (String doc : matchCount.keySet()) {

            int matches = matchCount.get(doc);
            double similarity = (matches * 100.0) / ngrams.size();

            System.out.println("Found " + matches +
                    " matching n-grams with \"" + doc + "\"");

            System.out.println("Similarity: " +
                    String.format("%.2f", similarity) + "%");

            if (similarity > 50) {
                System.out.println("PLAGIARISM DETECTED");
            } else if (similarity > 10) {
                System.out.println("Suspicious similarity");
            }

            System.out.println();
        }
    }

    // Generate n-grams
    private List<String> generateNgrams(String text) {

        String[] words = text.toLowerCase().split("\\s+");
        List<String> ngrams = new ArrayList<>();

        for (int i = 0; i <= words.length - N; i++) {

            StringBuilder sb = new StringBuilder();

            for (int j = 0; j < N; j++) {
                sb.append(words[i + j]).append(" ");
            }

            ngrams.add(sb.toString().trim());
        }

        return ngrams;
    }

    // Test program
    public static void main(String[] args) {

        PlagiarismDetectionSystem detector = new PlagiarismDetectionSystem();

        String essay1 = "Artificial intelligence is transforming the world with advanced technologies and machine learning systems";
        String essay2 = "Machine learning systems and artificial intelligence are transforming the world rapidly";
        String newEssay = "Artificial intelligence is transforming the world with powerful machine learning systems";

        detector.addDocument("essay_089.txt", essay1);
        detector.addDocument("essay_092.txt", essay2);

        detector.analyzeDocument("essay_123.txt", newEssay);
    }
}