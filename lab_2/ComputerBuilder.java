public class ComputerBuilder {

    private String cpu;
    private int ram;
    private int storage;
    private String gpu;
    private String os;

    private int steps = 0;      // количество выполненных операций настройки
    private final String builderVersion;    // версия строителя

    // версия строителя
    public ComputerBuilder() {
        this.builderVersion = "1.0";
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    // процессор
    public ComputerBuilder setCpu(String cpu) {
        if (!isValidText(cpu))
            throw new IllegalArgumentException("CPU cannot be empty.");

        this.cpu = cpu.trim();
        steps++;
        return this;
    }

    // оперативка
    public ComputerBuilder setRam(int ram) {
        if (ram <= 0)
            throw new IllegalArgumentException("RAM must be positive.");

        this.ram = ram;
        steps++;
        return this;
    }

    // накопитель
    public ComputerBuilder setStorage(int storage) {
        if (storage <= 0)
            throw new IllegalArgumentException("Storage must be positive.");

        this.storage = storage;
        steps++;
        return this;
    }

    // видеокарта
    public ComputerBuilder setGpu(String gpu) {
        if (!isValidText(gpu))
            throw new IllegalArgumentException("GPU cannot be empty.");

        this.gpu = gpu.trim();
        steps++;
        return this;
    }

    // задает ос
    public ComputerBuilder setOs(String os) {
        if (!isValidText(os))
            throw new IllegalArgumentException("OS cannot be empty.");

        this.os = os.trim();
        steps++;
        return this;
    }

    // создает готовый компьютер
    public Computer build() {
        if (!isValidText(cpu) || ram <= 0 || storage <= 0
                || !isValidText(gpu) || !isValidText(os)) {
            throw new IllegalStateException(
                "All computer parameters must be set."
            );
        }

        return new Computer(cpu, ram, storage, gpu, os);
    }

    // количество выполненных операций настройки
    public int getStepsCount() {
        return steps;
    }

    // сброс настроек для следущ компьютера
    public ComputerBuilder reset() {
        cpu = null;
        ram = 0;
        storage = 0;
        gpu = null;
        os = null;
        steps = 0;
        return this;
    }

    public String getBuilderVersion() {
        return builderVersion;
    }
}