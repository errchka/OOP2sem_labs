public class Main {

    public static void main(String[] args) {

        // создаем строителя и директора
        ComputerBuilder builder = new ComputerBuilder();
        ComputerDirector director = new ComputerDirector(builder);

        // создаем офисный компьютер
        Computer office = director.buildOfficePc();

        // выводим характеристики и проверяем готовность к играм
        System.out.println(office.getDescription());
        System.out.println("Gaming? " + office.isGamingReady());

        // создаём игровой компьютер
        Computer gaming = director.buildGamingPc();

        // выводим характеристики игрового компьютера
        System.out.println(gaming.getDescription());
        System.out.println("Gaming? " + gaming.isGamingReady());

        // выводим количество операций последней сборки
        System.out.println("Assembly steps: " + builder.getStepsCount());

        // сам билдер
        builder.reset();

        Computer custom = builder
                .setCpu("Apple M3")
                .setRam(16)
                .setStorage(512)
                .setGpu("built-in")
                .setOs("macOS")
                .build();

        // выводим характеристики 
        System.out.println(custom.getDescription());

        // увеличиваем оперативку на 16 ГБ
        custom.upgradeRam(16);

        // выводим характеристики после обновления
        System.out.println("After the upgrade: " + custom.getDescription());

        // общее количество сборок через директора
        System.out.println(
            "Total computers built by director: " + director.getBuildCount()
        );
    }
}