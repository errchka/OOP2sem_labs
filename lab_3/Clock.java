public class Clock {
    private long seconds;

    public long now() {
        return seconds;
    }

    public void advanceTo(long newTime) {
        if (newTime < seconds) {
            throw new IllegalArgumentException("Нельзя перемотать время назад");
        }
        seconds = newTime;
    }

    public void advanceBy(long duration) {
        if (duration < 0) {
            throw new IllegalArgumentException("Отрицательная длительность");
        }
        seconds += duration;
    }
}