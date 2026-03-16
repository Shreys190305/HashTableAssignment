import java.util.*;

public class AutocompleteSystem {
    private Map<String, Integer> freq = new HashMap<>();

    public void addQuery(String query) {
        freq.put(query, freq.getOrDefault(query, 0) + 1);
    }

    public List<String> suggest(String prefix) {
        List<String> results = new ArrayList<>();
        for (String q : freq.keySet()) {
            if (q.startsWith(prefix)) results.add(q);
        }
        results.sort((a, b) -> freq.get(b) - freq.get(a));
        return results.size() > 10 ? results.subList(0, 10) : results;
    }

    public static void main(String[] args) {
        AutocompleteSystem ac = new AutocompleteSystem();
        ac.addQuery("java");
        ac.addQuery("javascript");
        ac.addQuery("java tutorial");
        System.out.println(ac.suggest("jav"));
    }
}