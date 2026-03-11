import java.util.*;

class Event {
    String url;
    String userId;
    String source;

    public Event(String url, String userId, String source) {
        this.url = url;
        this.userId = userId;
        this.source = source;
    }
}

public class RealTimeAnalyticsDashboard {

    // pageUrl -> visit count
    private HashMap<String, Integer> pageViews = new HashMap<>();

    // pageUrl -> unique visitors
    private HashMap<String, Set<String>> uniqueVisitors = new HashMap<>();

    // traffic source -> count
    private HashMap<String, Integer> trafficSources = new HashMap<>();

    // Process incoming event
    public void processEvent(Event event) {

        // Count page views
        pageViews.put(event.url,
                pageViews.getOrDefault(event.url, 0) + 1);

        // Track unique visitors
        uniqueVisitors.putIfAbsent(event.url, new HashSet<>());
        uniqueVisitors.get(event.url).add(event.userId);

        // Count traffic source
        trafficSources.put(event.source,
                trafficSources.getOrDefault(event.source, 0) + 1);
    }

    // Get top 10 pages
    public void getDashboard() {

        System.out.println("Top Pages:");

        List<Map.Entry<String, Integer>> pages =
                new ArrayList<>(pageViews.entrySet());

        pages.sort((a, b) -> b.getValue() - a.getValue());

        int limit = Math.min(10, pages.size());

        for (int i = 0; i < limit; i++) {

            String url = pages.get(i).getKey();
            int views = pages.get(i).getValue();
            int unique = uniqueVisitors.get(url).size();

            System.out.println((i + 1) + ". " + url +
                    " - " + views + " views (" +
                    unique + " unique)");
        }

        System.out.println("\nTraffic Sources:");

        int total = 0;

        for (int count : trafficSources.values()) {
            total += count;
        }

        for (String source : trafficSources.keySet()) {

            int count = trafficSources.get(source);
            double percent = (count * 100.0) / total;

            System.out.println(source + ": " +
                    String.format("%.1f", percent) + "%");
        }
    }

    // Test program
    public static void main(String[] args) {

        RealTimeAnalyticsDashboard dashboard = new RealTimeAnalyticsDashboard();

        dashboard.processEvent(new Event("/article/breaking-news", "user_123", "Google"));
        dashboard.processEvent(new Event("/article/breaking-news", "user_456", "Facebook"));
        dashboard.processEvent(new Event("/sports/championship", "user_111", "Direct"));
        dashboard.processEvent(new Event("/article/breaking-news", "user_123", "Google"));
        dashboard.processEvent(new Event("/sports/championship", "user_222", "Google"));

        dashboard.getDashboard();
    }
}