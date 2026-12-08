package by.gstu.computer;

import by.gstu.computer.component.HardDrive;
import by.gstu.computer.component.OpticalDrive;
import by.gstu.computer.component.Ram;

import java.util.ArrayList;
import java.util.List;

/**
 * Компьютер. Состоит из винчестеров, дисководов и модулей ОЗУ (композиция).
 */
public class Computer {

    /** Название компьютера. */
    private String name;

    /** Собран ли компьютер вручную. */
    private boolean manual;

    /** Включен ли компьютер. */
    private boolean on;

    /** Есть ли на компьютере вирус. */
    private boolean infected;

    /** Винчестеры. */
    private List<HardDrive> hardDrives = new ArrayList<>();

    /** Дисководы. */
    private List<OpticalDrive> drives = new ArrayList<>();

    /** Модули ОЗУ. */
    private List<Ram> rams = new ArrayList<>();

    /**
     * Создает компьютер с одним винчестером, одним дисководом и одним модулем ОЗУ.
     *
     * @param name   название компьютера
     * @param manual {@code true}, если компьютер собран вручную
     * @param hdd    винчестер
     * @param drive  дисковод
     * @param ram    модуль ОЗУ
     */
    public Computer(String name, boolean manual, HardDrive hdd, OpticalDrive drive, Ram ram) {
        this.name = name;
        this.manual = manual;
        hardDrives.add(hdd);
        drives.add(drive);
        rams.add(ram);
    }

    /**
     * Возвращает название компьютера.
     *
     * @return название
     */
    public String getName() {
        return name;
    }

    /**
     * Показывает, собран ли компьютер вручную.
     *
     * @return {@code true}, если собран вручную
     */
    public boolean isManual() {
        return manual;
    }

    /**
     * Включает компьютер.
     */
    public void turnOn() {
        if (on) {
            System.out.println("Компьютер уже включен");
        } else {
            on = true;
            System.out.println("Компьютер " + name + " включен");
        }
    }

    /**
     * Выключает компьютер.
     */
    public void turnOff() {
        if (on) {
            on = false;
            System.out.println("Компьютер " + name + " выключен");
        } else {
            System.out.println("Компьютер уже выключен");
        }
    }

    /**
     * Заражает компьютер вирусом (для демонстрации проверки).
     */
    public void infect() {
        infected = true;
        System.out.println("Компьютер " + name + " заражен вирусом");
    }

    /**
     * Проверяет компьютер на вирусы. Работает только на включенном компьютере.
     */
    public void checkViruses() {
        if (!on) {
            System.out.println("Сначала включите компьютер");
        } else if (infected) {
            infected = false;
            System.out.println("Вирус найден и удален");
        } else {
            System.out.println("Вирусов не найдено");
        }
    }

    /**
     * Возвращает общий размер винчестеров.
     *
     * @return размер в гигабайтах
     */
    public int getHddSize() {
        int sum = 0;
        for (HardDrive h : hardDrives) {
            sum += h.getSizeGb();
        }
        return sum;
    }

    /**
     * Выводит на консоль размер винчестера.
     */
    public void printHddSize() {
        System.out.println("Размер винчестера: " + getHddSize() + " ГБ");
    }

    /**
     * Докупает винчестер.
     *
     * @param hdd винчестер
     */
    public void addHardDrive(HardDrive hdd) {
        hardDrives.add(hdd);
    }

    /**
     * Докупает дисковод.
     *
     * @param drive дисковод
     */
    public void addDrive(OpticalDrive drive) {
        drives.add(drive);
    }

    /**
     * Докупает модуль ОЗУ.
     *
     * @param ram модуль ОЗУ
     */
    public void addRam(Ram ram) {
        rams.add(ram);
    }

    /**
     * Считает общую стоимость всех комплектующих.
     *
     * @return стоимость
     */
    public double getPrice() {
        double sum = 0;
        for (HardDrive h : hardDrives) {
            sum += h.getPrice();
        }
        for (OpticalDrive d : drives) {
            sum += d.getPrice();
        }
        for (Ram r : rams) {
            sum += r.getPrice();
        }
        return sum;
    }

    /**
     * Считает условную мощность: 10 очков за гигабайт ОЗУ, 0,01 за гигабайт
     * винчестера и 5 за каждый дисковод.
     *
     * @return мощность
     */
    public double getPower() {
        int ramSize = 0;
        for (Ram r : rams) {
            ramSize += r.getSizeGb();
        }
        return ramSize * 10 + getHddSize() * 0.01 + drives.size() * 5;
    }

    /**
     * Считает выгодность: мощность на один рубль. Чем больше, тем выгоднее.
     *
     * @return выгодность
     */
    public double getValue() {
        return getPower() / getPrice();
    }

    /**
     * Выводит на консоль всю информацию о компьютере.
     */
    public void printInfo() {
        System.out.println("Компьютер: " + name + (manual ? " (собран вручную)" : " (заводская сборка)")
                + ", " + (on ? "включен" : "выключен"));
        for (HardDrive h : hardDrives) {
            System.out.println("  " + h.getDescription());
        }
        for (OpticalDrive d : drives) {
            System.out.println("  " + d.getDescription());
        }
        for (Ram r : rams) {
            System.out.println("  " + r.getDescription());
        }
        System.out.printf("  Цена: %.2f руб., мощность: %.1f, выгодность: %.4f%n",
                getPrice(), getPower(), getValue());
    }
}
