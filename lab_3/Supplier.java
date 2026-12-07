import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Supplier {
    private final String name;
    private final Map<String, Integer> available = new HashMap<>();

    public Supplier(String name) {
        this.name = Objects.requireNonNull(name);
    }

    public void addSupply(String productId, int quantity) {
        if (quantity < 0) throw new IllegalArgumentException("Количество не может быть отрицательным");
        available.merge(productId, quantity, Integer::sum);
    }

    public int deliver(String productId, int requested) {
        if (requested < 0) throw new IllegalArgumentException("Некорректный запрос");
        int have = available.getOrDefault(productId, 0);
        int delivered = Math.min(requested, have);
        available.put(productId, have - delivered);
        return delivered;
    }

    public String getName() {
        return name;
    }
}