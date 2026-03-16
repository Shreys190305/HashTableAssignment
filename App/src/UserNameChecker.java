import java.util.*;

public class UserNameChecker {
    private Map<String, String> usernameMap = new HashMap<>();
    private Map<String, Integer> attemptFrequency = new HashMap<>();


    public boolean checkAvailability(String username) {
        attemptFrequency.put(username, attemptFrequency.getOrDefault(username, 0) + 1);
        return !usernameMap.containsKey(username);
    }


    public List<String> suggestAlternatives(String username) {
        List<String> suggestions = new ArrayList<>();
        for (int i = 1; i <= 3; i++) {
            String alt = username + i;
            if (!usernameMap.containsKey(alt)) suggestions.add(alt);
        }
        suggestions.add(username.replace("_", "."));
        return suggestions;
    }

    public String getMostAttempted() {
        return attemptFrequency.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey).orElse(null);
    }

    public static void main(String[] args) {
        UserNameChecker checker = new UserNameChecker();
        checker.usernameMap.put("john_doe", "user1"); // taken
        System.out.println(checker.checkAvailability("john_doe")); // false
        System.out.println(checker.checkAvailability("jane_smith")); // true
        System.out.println(checker.suggestAlternatives("john_doe")); // [john_doe1, john_doe2, john.doe]
        System.out.println(checker.getMostAttempted()); // john_doe
    }
}