import java.util.*;

public class TokenBucketRateLimiter {
    private Map<String, Integer> requestCounts = new HashMap<>();
    private int maxRequests = 5;

    public boolean checkRateLimit(String clientId) {
        int count = requestCounts.getOrDefault(clientId, 0);
        if (count < maxRequests) {
            requestCounts.put(clientId, count + 1);
            return true;
        } else return false;
    }

    public static void main(String[] args) {
        TokenBucketRateLimiter rl = new TokenBucketRateLimiter();
        for (int i = 0; i < 7; i++)
            System.out.println(rl.checkRateLimit("clientA")); // true x5, false x2
    }
}