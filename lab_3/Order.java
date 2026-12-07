import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Order {
    public enum Status { CREATED, ASSEMBLED, DELIVERED }

    private final String id;
    private final User user;
    private final Map<Product, Integer> items;
    private Status status;

    public Order(String id, User user, Map<Product, Integer> items) {
        this.id = id;
        this.user = user;
        this.items = Collections.unmodifiableMap(new LinkedHashMap<>(items));
        this.status = Status.CREATED;
    }

    public Map<Product, Integer> getItems() {
        return items;
    }

    public Status getStatus() {
        return status;
    }

    public User getUser() {
        return user;
    }

    void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return id + ", пользователь: " + user.getName()
                + ", товары: " + items + ", статус: " + status;
    }
}