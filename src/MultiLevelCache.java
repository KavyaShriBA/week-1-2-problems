import java.util.*;

public class MultiLevelCache {

    private LinkedHashMap<String,String> L1 =
            new LinkedHashMap<>(10000,0.75f,true);

    private HashMap<String,String> L2 = new HashMap<>();

    private HashMap<String,String> database = new HashMap<>();

    public String getVideo(String id) {

        if(L1.containsKey(id)) {
            System.out.println("L1 HIT");
            return L1.get(id);
        }

        if(L2.containsKey(id)) {
            System.out.println("L2 HIT");
            String data = L2.get(id);
            L1.put(id,data);
            return data;
        }

        System.out.println("L3 DATABASE HIT");

        String data = database.get(id);

        if(data!=null)
            L2.put(id,data);

        return data;
    }

    public void addVideo(String id,String data) {
        database.put(id,data);
    }

    public static void main(String[] args) {

        MultiLevelCache cache = new MultiLevelCache();

        cache.addVideo("video123","Movie Data");

        cache.getVideo("video123");
        cache.getVideo("video123");
    }
}