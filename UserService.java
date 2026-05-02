import java.util.HashMap;
import java.util.Map;

public class UserService {

    // Cache: stores User objects by their ID
    private Map<Integer, User> cache = new HashMap<>();

    public User getUser(int id) {
        if (cache.containsKey(id)) {
            // Cache HIT
            System.out.println("Fetching from Cache");
        } else {
            // Cache MISS - simulate DB fetch
            System.out.println("Fetching from Database");

            // Create dummy user with 2 orders
            User user = new User(id, "Yash");
            user.addOrder(new Order(101, "Mobile"));
            user.addOrder(new Order(102, "Laptop"));

            // Store in cache
            cache.put(id, user);
        }

        return cache.get(id);
    }
}
