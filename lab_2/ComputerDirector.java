public class ComputerDirector {
    private final ComputerBuilder builder;
    private String presetName = "none";
    private int buildCount = 0;

    public ComputerDirector(ComputerBuilder builder) {
        this.builder = builder;
    }

    public Computer buildOfficePc() {
        presetName = "Office";
        buildCount++;
        return builder.reset()
                .setCpu("Intel Core i3")
                .setRam(8)
                .setStorage(256)
                .setGpu("built‑in")
                .setOs("Windows 11 Home")
                .build();
    }

    public Computer buildGamingPc() {
        presetName = "Gaming";
        buildCount++;
        return builder.reset()
                .setCpu("AMD Ryzen 7")
                .setRam(32)
                .setStorage(1000)
                .setGpu("NVIDIA RTX 4070")
                .setOs("Windows 11 Pro")
                .build();
    }

    public Computer buildWorkstation() {
        presetName = "Workstation";
        buildCount++;
        return builder.reset()
                .setCpu("Intel Xeon W")
                .setRam(64)
                .setStorage(2000)
                .setGpu("NVIDIA Quadro RTX")
                .setOs("Ubuntu 24.04 LTS")
                .build();
    }

    public int getBuildCount() {
        return buildCount;
    }

    public String getPresetName() { return presetName; }
}