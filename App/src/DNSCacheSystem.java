import java.util.*;

public class DNSCacheSystem {
    private static class DNSEntry {
        String ip;
        long expiryTime;
        DNSEntry(String ip, long expiryTime) { this.ip = ip; this.expiryTime = expiryTime; }
    }

    private Map<String, DNSEntry> cache = new HashMap<>();
    private int hits = 0, misses = 0;

    public String resolve(String domain) {
        long now = System.currentTimeMillis();
        DNSEntry entry = cache.get(domain);
        if (entry != null && entry.expiryTime > now) {
            hits++;
            return "Cache HIT → " + entry.ip;
        }
        misses++;
        String ip = "172.217.14." + new Random().nextInt(255); // mock DNS
        cache.put(domain, new DNSEntry(ip, now + 300_000)); // TTL 5 min
        return "Cache MISS → " + ip;
    }

    public void getCacheStats() {
        System.out.println("Hit: " + hits + ", Miss: " + misses);
    }

    public static void main(String[] args) throws InterruptedException {
        DNSCacheSystem dns = new DNSCacheSystem();
        System.out.println(dns.resolve("google.com"));
        System.out.println(dns.resolve("google.com"));
        dns.getCacheStats();
    }
}
