import java.util.*;

public class AnalyticsDashboard {
    private Map<String, Integer> pageViews = new HashMap<>();
    private Map<String, Set<String>> uniqueVisitors = new HashMap<>();
    private Map<String, Integer> trafficSource = new HashMap<>();

    public void processEvent(String url, String userId, String source) {
        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);
        uniqueVisitors.computeIfAbsent(url, k -> new HashSet<>()).add(userId);
        trafficSource.put(source, trafficSource.getOrDefault(source, 0) + 1);
    }

    public void displayTopPages() {
        pageViews.entrySet().stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .forEach(e -> System.out.println(e.getKey() + " - " + e.getValue() + " views (" + uniqueVisitors.get(e.getKey()).size() + " unique)"));
    }

    public void displayTrafficSources() {
        trafficSource.forEach((k,v) -> System.out.println(k + ": " + v));
    }

    public static void main(String[] args) {
        AnalyticsDashboard dash = new AnalyticsDashboard();
        dash.processEvent("/home", "user1", "Google");
        dash.processEvent("/home", "user2", "Facebook");
        dash.processEvent("/news", "user3", "Google");
        dash.displayTopPages();
        dash.displayTrafficSources();
    }
}