import java.util.*;

public class AutocompleteSystem {

    private HashMap<String, Integer> queryFreq = new HashMap<>();

    public void addQuery(String query) {
        queryFreq.put(query, queryFreq.getOrDefault(query, 0) + 1);
    }

    public List<String> search(String prefix) {

        PriorityQueue<Map.Entry<String,Integer>> pq =
                new PriorityQueue<>((a,b)->b.getValue()-a.getValue());

        for (Map.Entry<String,Integer> e : queryFreq.entrySet()) {

            if (e.getKey().startsWith(prefix)) {
                pq.add(e);
            }
        }

        List<String> results = new ArrayList<>();

        for(int i=0;i<10 && !pq.isEmpty();i++)
            results.add(pq.poll().getKey());

        return results;
    }

    public static void main(String[] args) {

        AutocompleteSystem ac = new AutocompleteSystem();

        ac.addQuery("java tutorial");
        ac.addQuery("javascript tutorial");
        ac.addQuery("java download");

        System.out.println(ac.search("jav"));
    }
}