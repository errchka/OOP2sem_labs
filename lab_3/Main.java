import java.util.*;

public class Main {
    public static void main(String[] args) {
        Clock clock = new Clock();

        Product milk = new Product("P1", "Молоко");
        Product bread = new Product("P2", "Хлеб");
        Product apples = new Product("P3", "Яблоки");

        Supplier supplier = new Supplier("Поставщик №1");
        supplier.addSupply("P1", 10);
        supplier.addSupply("P2", 5);
        supplier.addSupply("P3", 2);

        Warehouse warehouse = new Warehouse(50, 50);
        warehouse.restock(supplier, milk, 8);
        warehouse.restock(supplier, bread, 8);
        warehouse.restock(supplier, apples, 5);

        WarehouseWorker picker = new WarehouseWorker(
                "Анна", EnumSet.of(Worker.Skill.PICKING));
        WarehouseWorker courier = new WarehouseWorker(
                "Иван", EnumSet.of(Worker.Skill.DELIVERY));

        picker.startShift(clock, 4);
        courier.startShift(clock, 4);

        warehouse.addWorker(picker);
        warehouse.addWorker(courier);

        User user = new User("U1", "Мария", 60, 70);

        Map<Product, Integer> requested = new LinkedHashMap<>();
        requested.put(milk, 2);
        requested.put(bread, 1);
        requested.put(apples, 4); 

        Order order = warehouse.createOrder(user, requested, clock);

        assert order.getStatus() == Order.Status.DELIVERED;
        assert order.getItems().get(milk) == 2;
        assert order.getItems().get(bread) == 1;
        assert order.getItems().get(apples) == 2;
        assert warehouse.getStock("P1") == 6;
        assert warehouse.getStock("P2") == 4;
        assert warehouse.getStock("P3") == 0;
        assert picker.getBusyUntil() <= clock.now();
        assert courier.getBusyUntil() == clock.now();

        clock.advanceTo(Math.max(picker.getShiftEnd(), courier.getShiftEnd()));
        picker.collectSalary(clock);
        courier.collectSalary(clock);

        assert picker.getBalance() == 1200;
        assert courier.getBalance() == 1200;

        System.out.println();
        System.out.println("Заказ: " + order);
        System.out.println("Остаток молока: " + warehouse.getStock("P1"));
        System.out.println("Остаток хлеба: " + warehouse.getStock("P2"));
        System.out.println("Остаток яблок: " + warehouse.getStock("P3"));
        System.out.println("Зарплата сборщика: " + picker.getBalance() + " руб.");
        System.out.println("Зарплата курьера: " + courier.getBalance() + " руб.");
        System.out.println("Время симуляции: " + clock.now() + " сек.");
        System.out.println("Все проверки assert пройдены.");
    }
}