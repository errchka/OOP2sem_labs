public class Computer {

    private String cpu;     // процессор
    private int ram;        // оперативка гб
    private int storage;    // накопитель гб
    private String gpu;     // видеокарта
    private String os;      // операц сист

    public Computer(String cpu, int ram, int storage, String gpu, String os) {
        setCpu(cpu);
        setRam(ram);
        setStorage(storage);
        setGpu(gpu);
        setOs(os);
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    public String getCpu() { return cpu; }
    public int getRam() { return ram; }
    public int getStorage() { return storage; }
    public String getGpu() { return gpu; }
    public String getOs() { return os; }

    public void setCpu(String cpu) {
        if (!isValidText(cpu))
            throw new IllegalArgumentException("CPU cannot be empty.");
        this.cpu = cpu.trim();
    }

    public void setRam(int ram) {
        if (ram <= 0)
            throw new IllegalArgumentException("RAM must be positive.");
        this.ram = ram;
    }

    public void setStorage(int storage) {
        if (storage <= 0)
            throw new IllegalArgumentException("Storage must be positive.");
        this.storage = storage;
    }

    public void setGpu(String gpu) {
        if (!isValidText(gpu))
            throw new IllegalArgumentException("GPU cannot be empty.");
        this.gpu = gpu.trim();
    }

    public void setOs(String os) {
        if (!isValidText(os))
            throw new IllegalArgumentException("OS cannot be empty.");
        this.os = os.trim();
    }

    public String getDescription() {
        return String.format(
            "Computer: CPU=%s, RAM=%d ГБ, SSD=%d ГБ, GPU=%s, OS=%s",
            cpu, ram, storage, gpu, os
        );
    }

    public boolean isGamingReady() {
        return ram >= 16 && !gpu.equalsIgnoreCase("built-in");
    }

    public void upgradeRam(int extraGb) {
        if (extraGb <= 0) {
            throw new IllegalArgumentException(
                "The volume must be positive."
            );
        }
        this.ram += extraGb;
    }

    // переопр опис обьекта
    @Override
    public String toString() {
        return getDescription();
    }
}