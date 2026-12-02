public class ComputerDirector {

    private final ComputerBuilder builder;      // строитель-сборщик компьютеров
    private String presetName = "none";     // последняя выбранная конфигурация
    private int buildCount = 0;     // кол-во собранных компьютеров

    // получение конструктора
    public ComputerDirector(ComputerBuilder builder) {
        if (builder == null)
            throw new IllegalArgumentException("Builder cannot be null.");

        this.builder = builder;
    }

    public ComputerBuilder getBuilder() {
        return builder;
    }

    public String getPresetName() {
        return presetName;
    }

    public int getBuildCount() {
        return buildCount;
    }

    public void setBuilder(ComputerBuilder builder) {
        if (builder == null)
            throw new IllegalArgumentException("Builder cannot be null.");

        throw new UnsupportedOperationException(
            "Builder cannot be changed."
        );
    }

    public void setPresetName(String presetName) {
        if (presetName == null || presetName.isBlank())
            throw new IllegalArgumentException("Preset name cannot be empty.");

        this.presetName = presetName.trim();
    }

    public void setBuildCount(int buildCount) {
        if (buildCount < 0)
            throw new IllegalArgumentException("Build count cannot be negative.");

        this.buildCount = buildCount;
    }

    // сборка офисного компьютера
    public Computer buildOfficePc() {
        Computer result = builder.reset()
                .setCpu("Intel Core i3")
                .setRam(8)
                .setStorage(256)
                .setGpu("built-in")
                .setOs("Windows 11 Home")
                .build();

        presetName = "Office";
        buildCount++;
        return result;
    }

    // сборка игрового компьютера
    public Computer buildGamingPc() {
        Computer result = builder.reset()
                .setCpu("AMD Ryzen 7")
                .setRam(32)
                .setStorage(1000)
                .setGpu("NVIDIA RTX 4070")
                .setOs("Windows 11 Pro")
                .build();

        presetName = "Gaming";
        buildCount++;
        return result;
    }

    // сборка рабочей станции
    public Computer buildWorkstation() {
        Computer result = builder.reset()
                .setCpu("Intel Xeon W")
                .setRam(64)
                .setStorage(2000)
                .setGpu("NVIDIA Quadro RTX")
                .setOs("Ubuntu 24.04 LTS")
                .build();

        presetName = "Workstation";
        buildCount++;
        return result;
    }
}