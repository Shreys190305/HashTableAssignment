import java.util.*;

public class PlagiarismDetector {
    private Map<String, Set<String>> nGramMap = new HashMap<>();
    private int n = 5; // 5-grams

    private List<String> getNGrams(String text) {
        String[] words = text.split(" ");
        List<String> ngrams = new ArrayList<>();
        for (int i = 0; i <= words.length - n; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < n; j++) sb.append(words[i + j]).append(" ");
            ngrams.add(sb.toString().trim());
        }
        return ngrams;
    }

    public Map<String, Integer> analyzeDocument(String docId, String text) {
        Map<String, Integer> matches = new HashMap<>();
        for (String ng : getNGrams(text)) {
            Set<String> docs = nGramMap.getOrDefault(ng, new HashSet<>());
            for (String d : docs) matches.put(d, matches.getOrDefault(d, 0) + 1);
            docs.add(docId);
            nGramMap.put(ng, docs);
        }
        return matches;
    }

    public static void main(String[] args) {
        PlagiarismDetector pd = new PlagiarismDetector();
        System.out.println(pd.analyzeDocument("essay1", "this is a simple example essay for testing plagiarism"));
        System.out.println(pd.analyzeDocument("essay2", "this is a simple example essay to test plagiarism detection"));
    }
}