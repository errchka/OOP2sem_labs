public class ComputerBuilder {
    private String cpu;
    private int ram;
    private int storage;
    private String gpu;
    private String os;

    private int steps = 0;              // счетчик шагов
    private final String builderVersion; // версия строителя

    public ComputerBuilder() {
        this.builderVersion = "1.0";
    }

    public ComputerBuilder setCpu(String cpu) {
        this.cpu = cpu;
        steps++;
        return this;
    }

    public ComputerBuilder setRam(int ram) {
        if (ram <= 0) throw new IllegalArgumentException("RAM > 0");
        this.ram = ram;
        steps++;
        return this;
    }

    public ComputerBuilder setStorage(int storage) {
        if (storage <= 0) throw new IllegalArgumentException("Storage > 0");
        this.storage = storage;
        steps++;
        return this;
    }

    public ComputerBuilder setGpu(String gpu) {
        this.gpu = gpu;
        steps++;
        return this;
    }

    public ComputerBuilder setOs(String os) {
        this.os = os;
        steps++;
        return this;
    }

    public Computer build() {
        if (cpu == null || ram == 0 || storage == 0) {
            throw new IllegalStateException(
                "The required parameters (CPU, RAM, Storage) are not set."
            );
        }
        return new Computer(cpu, ram, storage, gpu, os);
    }

    public int getStepsCount() {
        return steps;
    }

    public ComputerBuilder reset() {
        cpu = null;
        ram = 0;
        storage = 0;
        gpu = null;
        os = null;
        steps = 0;
        return this;
    }

    public String getBuilderVersion() { return builderVersion; }
}