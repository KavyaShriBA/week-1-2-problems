import java.util.*;

public class UsernameAvailabilityChecker {

    // Stores username -> userId
    private HashMap<String, Integer> usernameToUserId;

    // Stores username -> number of attempts
    private HashMap<String, Integer> attemptFrequency;

    public UsernameAvailabilityChecker() {
        usernameToUserId = new HashMap<>();
        attemptFrequency = new HashMap<>();
    }

    // Check if username is available
    public boolean checkAvailability(String username) {

        // Increase attempt count
        attemptFrequency.put(username,
                attemptFrequency.getOrDefault(username, 0) + 1);

        // Check existence
        return !usernameToUserId.containsKey(username);
    }

    // Register username
    public void registerUsername(String username, int userId) {
        usernameToUserId.put(username, userId);
    }

    // Suggest alternatives if username is taken
    public List<String> suggestAlternatives(String username) {

        List<String> suggestions = new ArrayList<>();

        // Append numbers
        for (int i = 1; i <= 5; i++) {
            String suggestion = username + i;

            if (!usernameToUserId.containsKey(suggestion)) {
                suggestions.add(suggestion);
            }
        }

        // Replace underscore with dot
        String modified = username.replace("_", ".");
        if (!usernameToUserId.containsKey(modified)) {
            suggestions.add(modified);
        }

        return suggestions;
    }

    // Find most attempted username
    public String getMostAttempted() {

        String mostAttempted = null;
        int max = 0;

        for (Map.Entry<String, Integer> entry : attemptFrequency.entrySet()) {

            if (entry.getValue() > max) {
                max = entry.getValue();
                mostAttempted = entry.getKey();
            }
        }

        return mostAttempted;
    }

    // Test program
    public static void main(String[] args) {

        UsernameAvailabilityChecker checker = new UsernameAvailabilityChecker();

        // Pre-existing users
        checker.registerUsername("john_doe", 1001);
        checker.registerUsername("admin", 1002);

        // Check availability
        System.out.println("john_doe available: "
                + checker.checkAvailability("john_doe"));

        System.out.println("jane_smith available: "
                + checker.checkAvailability("jane_smith"));

        // Suggestions
        System.out.println("Suggestions for john_doe: "
                + checker.suggestAlternatives("john_doe"));

        // Simulate multiple attempts
        checker.checkAvailability("admin");
        checker.checkAvailability("admin");
        checker.checkAvailability("admin");

        // Most attempted
        System.out.println("Most attempted username: "
                + checker.getMostAttempted());
    }
}