public class Computer {
    private String cpu;
    private int ram;
    private int storage;
    private String gpu;
    private String os;

    Computer(String cpu, int ram, int storage, String gpu, String os) {
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.gpu = gpu;
        this.os = os;
    }

    public String getCpu() { return cpu; }
    public int getRam() { return ram; }
    public int getStorage() { return storage; }
    public String getGpu() { return gpu; }
    public String getOs() { return os; }

    public void setCpu(String cpu) { this.cpu = cpu; }
    public void setRam(int ram) { this.ram = ram; }
    public void setStorage(int storage) { this.storage = storage; }
    public void setGpu(String gpu) { this.gpu = gpu; }
    public void setOs(String os) { this.os = os; }

    public String getDescription() {
        return String.format(
            "Computer: CPU=%s, RAM=%d ГБ, SSD=%d ГБ, GPU=%s, OS=%s",
            cpu, ram, storage, gpu, os
        );
    }

    public boolean isGamingReady() {
        return ram >= 16 && gpu != null && !gpu.equalsIgnoreCase("встроенная");
    }

    public void upgradeRam(int extraGb) {
        if (extraGb <= 0) {
            throw new IllegalArgumentException("The volume must be positive.");
        }
        this.ram += extraGb;
    }

    @Override
    public String toString() {
        return getDescription();
    }
}