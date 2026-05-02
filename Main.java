public class Main {
    public static void main(String[] args) {

        UserService service = new UserService();

        // First call: Cache MISS -> fetches from DB and stores in cache
        User user1 = service.getUser(1);
        System.out.println("User: " + user1.getName());
        System.out.print("Orders: ");
        user1.getOrders().forEach(o -> System.out.print(o.getProductName() + " "));
        System.out.println();

        System.out.println();

        // Second call: Cache HIT -> served directly from cache
        User user2 = service.getUser(1);
        System.out.println("User: " + user2.getName());
        System.out.print("Orders: ");
        user2.getOrders().forEach(o -> System.out.print(o.getProductName() + " "));
        System.out.println();
    }
}
