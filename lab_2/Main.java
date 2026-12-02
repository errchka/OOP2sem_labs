public class Main {
    public static void main(String[] args) {
        ComputerBuilder builder = new ComputerBuilder();
        ComputerDirector director = new ComputerDirector(builder);

        Computer office = director.buildOfficePc();
        System.out.println(office.getDescription());
        System.out.println("Gaming? " + office.isGamingReady());

        Computer gaming = director.buildGamingPc();
        System.out.println(gaming.getDescription());
        System.out.println("Gaming? " + gaming.isGamingReady());
        System.out.println("Assembly steps: " + builder.getStepsCount());

        builder.reset();
        Computer custom = builder
                .setCpu("Apple M3")
                .setRam(16)
                .setStorage(512)
                .setGpu("built‑in")
                .setOs("macOS")
                .build();
        System.out.println(custom.getDescription());

        custom.upgradeRam(16);
        System.out.println("After the upgrade:" + custom.getDescription());

        System.out.println("The total amount collected by the director: " + director.getBuildCount());
    }
}