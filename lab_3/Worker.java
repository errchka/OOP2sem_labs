import java.util.EnumSet;
import java.util.Set;

public abstract class Worker {
    public enum Skill { PICKING, DELIVERY }

    private static final int RATE_PER_HOUR = 300;

    private final String name;
    private final Set<Skill> skills;
    private long shiftStart;
    private long shiftEnd;
    private long busyUntil;
    private boolean shiftStarted;
    private boolean salaryPaid;
    private int balance;

    protected Worker(String name, Set<Skill> skills) {
        if (name == null || name.isBlank() || skills == null || skills.isEmpty()) {
            throw new IllegalArgumentException("Некорректные данные работника");
        }
        this.name = name;
        this.skills = EnumSet.copyOf(skills);
    }

    public void startShift(Clock clock, int hours) {
        if (hours <= 0) throw new IllegalArgumentException("Смена должна быть длиннее нуля");
        collectSalary(clock);
        if (shiftStarted && clock.now() < shiftEnd) {
            throw new IllegalStateException("Предыдущая смена ещё не закончилась");
        }
        if (clock.now() < busyUntil) {
            throw new IllegalStateException("Работник ещё занят");
        }

        shiftStart = clock.now();
        shiftEnd = shiftStart + hours * 3600L;
        shiftStarted = true;
        salaryPaid = false;
    }

    public boolean canWork(Skill skill, long start, long duration) {
        return shiftStarted
                && skills.contains(skill)
                && duration >= 0
                && start >= shiftStart
                && start >= busyUntil
                && start + duration <= shiftEnd;
    }

    public void assign(long start, long duration) {
        if (start < busyUntil) throw new IllegalStateException("Работник занят");
        busyUntil = start + duration;
    }

    public void collectSalary(Clock clock) {
        if (shiftStarted && !salaryPaid && clock.now() >= shiftEnd) {
            long workedSeconds = shiftEnd - shiftStart;
            balance += (int) (workedSeconds * RATE_PER_HOUR / 3600L);
            salaryPaid = true;
        }
    }

    public String getName() {
        return name;
    }

    public long getBusyUntil() {
        return busyUntil;
    }

    public long getShiftEnd() {
        return shiftEnd;
    }

    public int getBalance() {
        return balance;
    }
}