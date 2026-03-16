import java.util.*;

public class MultiLevelVideoCache {
    private LinkedHashMap<String, String> L1 = new LinkedHashMap<>(5, 0.75f, true);
    private Map<String, String> L2 = new HashMap<>();
    private Map<String, String> L3 = new HashMap<>();

    public MultiLevelVideoCache() {
        L3.put("v1", "Video1");
        L3.put("v2", "Video2");
    }

    public String getVideo(String videoId) {
        if (L1.containsKey(videoId)) return "L1 HIT";
        if (L2.containsKey(videoId)) {
            L1.put(videoId, L2.get(videoId));
            return "L2 HIT → promoted to L1";
        }
        if (L3.containsKey(videoId)) {
            L2.put(videoId, L3.get(videoId));
            return "L3 HIT → added to L2";
        }
        return "Video not found";
    }

    public static void main(String[] args) {
        MultiLevelVideoCache cache = new MultiLevelVideoCache();
        System.out.println(cache.getVideo("v1")); // L3 HIT → added to L2
        System.out.println(cache.getVideo("v1")); // L2 HIT → promoted to L1
    }
}