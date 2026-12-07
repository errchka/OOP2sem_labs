public class User {
    private final String id;
    private final String name;
    private final double x;
    private final double y;

    public User(String id, String name, double x, double y) {
        if (id == null || id.isBlank() || name == null || name.isBlank()
                || x < 1 || x > 100 || y < 1 || y > 100) {
            throw new IllegalArgumentException("Некорректные данные пользователя");
        }
        this.id = id;
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double distanceTo(double otherX, double otherY) {
        return Math.hypot(x - otherX, y - otherY);
    }
}