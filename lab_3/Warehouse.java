import java.util.*;

public class Warehouse {
    private final double x;
    private final double y;
    private final Map<String, Product> products = new HashMap<>();
    private final Map<String, Integer> stock = new HashMap<>();
    private final List<Worker> workers = new ArrayList<>();
    private int nextOrderId = 1;

    public Warehouse(double x, double y) {
        if (x < 1 || x > 100 || y < 1 || y > 100) {
            throw new IllegalArgumentException("Координаты склада должны быть от 1 до 100");
        }
        this.x = x;
        this.y = y;
    }

    public void addWorker(Worker worker) {
        workers.add(Objects.requireNonNull(worker));
    }

    public int getStock(String productId) {
        return stock.getOrDefault(productId, 0);
    }

    public void restock(Supplier supplier, Product product, int requested) {
        if (requested < 0) throw new IllegalArgumentException("Некорректное количество");
        products.put(product.getId(), product);
        int delivered = supplier.deliver(product.getId(), requested);
        stock.merge(product.getId(), delivered, Integer::sum);
        System.out.println(supplier.getName() + " привёз " + delivered
                + " шт. товара «" + product.getName() + "»");
    }

    public Order createOrder(User user, Map<Product, Integer> requested, Clock clock) {
        Map<Product, Integer> accepted = new LinkedHashMap<>();

        for (Map.Entry<Product, Integer> entry : requested.entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();

            if (quantity <= 0) throw new IllegalArgumentException("Количество должно быть положительным");

            int available = stock.getOrDefault(product.getId(), 0);
            int acceptedQuantity = Math.min(quantity, available);
            if (acceptedQuantity > 0) accepted.put(product, acceptedQuantity);
        }

        Order order = new Order("ORD-" + nextOrderId++, user, accepted);
        if (accepted.isEmpty()) {
            System.out.println("Заказ " + order + " не может быть собран: нет товаров на складе");
            return order;
        }

        int itemCount = accepted.values().stream().mapToInt(Integer::intValue).sum();
        long assemblyTime = itemCount * 45L;
        long pickupTime = clock.now() + assemblyTime;

        Worker picker = findWorker(Worker.Skill.PICKING, clock.now(), assemblyTime);
        if (picker == null) {
            throw new IllegalStateException("Нет свободного сборщика на время сборки");
        }

        long oneWayDistance = (long) Math.ceil(user.distanceTo(x, y));
        long walkingTime = oneWayDistance * 30L;
        long deliveryTime = walkingTime + 60L + 60L;
        long returnTime = walkingTime;
        long courierDuration = deliveryTime + returnTime;

        Worker courier = findWorker(Worker.Skill.DELIVERY, pickupTime, courierDuration);
        if (courier == null) {
            throw new IllegalStateException("Нет курьера, который сможет доставить заказ в свою смену");
        }

        for (Map.Entry<Product, Integer> entry : accepted.entrySet()) {
            String productId = entry.getKey().getId();
            stock.put(productId, stock.get(productId) - entry.getValue());
        }

        picker.assign(clock.now(), assemblyTime);
        courier.assign(pickupTime, courierDuration);

        System.out.println("Сборщик " + picker.getName() + " собирает заказ " + order.getId()
                + " (" + itemCount + " шт., " + assemblyTime + " сек)");

        clock.advanceTo(pickupTime);
        order.setStatus(Order.Status.ASSEMBLED);
        System.out.println("Заказ " + order.getId() + " собран к " + clock.now() + " сек");

        clock.advanceBy(deliveryTime);
        order.setStatus(Order.Status.DELIVERED);
        System.out.println("Курьер " + courier.getName() + " доставил заказ " + order.getId()
                + " к " + clock.now() + " сек");

        // Курьер возвращается на склад; до этого момента он остаётся занятым.
        clock.advanceBy(returnTime);
        System.out.println("Курьер " + courier.getName() + " вернулся на склад к " + clock.now() + " сек");

        return order;
    }

    private Worker findWorker(Worker.Skill skill, long start, long duration) {
        for (Worker worker : workers) {
            if (worker.canWork(skill, start, duration)) {
                return worker;
            }
        }
        return null;
    }
}