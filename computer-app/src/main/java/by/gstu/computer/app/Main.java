package by.gstu.computer.app;

import by.gstu.computer.Computer;
import by.gstu.computer.component.HardDrive;
import by.gstu.computer.component.OpticalDrive;
import by.gstu.computer.component.Ram;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Консольное приложение с меню для работы с компьютерами.
 */
public class Main {

    /** Все компьютеры. */
    private static List<Computer> computers = new ArrayList<>();

    /** Чтение ввода с клавиатуры. */
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Точка входа: создает компьютеры и показывает меню.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        createComputers();
        int choice = -1;
        while (choice != 0) {
            printMenu();
            choice = readInt("Ваш выбор: ");
            System.out.println();
            if (choice == 1) {
                showAll();
            } else if (choice == 2) {
                chooseComputer().turnOn();
            } else if (choice == 3) {
                chooseComputer().turnOff();
            } else if (choice == 4) {
                chooseComputer().checkViruses();
            } else if (choice == 5) {
                chooseComputer().printHddSize();
            } else if (choice == 6) {
                buyComponent();
            } else if (choice == 7) {
                showManual();
            } else if (choice == 8) {
                showBest();
            } else if (choice == 9) {
                chooseComputer().infect();
            } else if (choice != 0) {
                System.out.println("Нет такого пункта меню");
            }
            System.out.println();
        }
        System.out.println("Работа завершена");
    }

    /**
     * Выводит меню.
     */
    private static void printMenu() {
        System.out.println("===== МЕНЮ =====");
        System.out.println("1 - Показать все компьютеры");
        System.out.println("2 - Включить компьютер");
        System.out.println("3 - Выключить компьютер");
        System.out.println("4 - Проверить на вирусы");
        System.out.println("5 - Показать размер винчестера");
        System.out.println("6 - Докупить компонент");
        System.out.println("7 - Показать компьютеры ручной сборки");
        System.out.println("8 - Найти самый выгодный компьютер");
        System.out.println("9 - Заразить компьютер вирусом");
        System.out.println("0 - Выход");
    }

    /**
     * Читает целое число с клавиатуры. Если введено не число, спрашивает снова.
     *
     * @param text подсказка для пользователя
     * @return введенное число
     */
    private static int readInt(String text) {
        while (true) {
            System.out.print(text);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Введите число!");
            }
        }
    }

    /**
     * Показывает список компьютеров и просит выбрать один из них.
     *
     * @return выбранный компьютер
     */
    private static Computer chooseComputer() {
        for (int i = 0; i < computers.size(); i++) {
            System.out.println((i + 1) + " - " + computers.get(i).getName());
        }
        int number = readInt("Номер компьютера: ");
        while (number < 1 || number > computers.size()) {
            number = readInt("Такого номера нет, повторите: ");
        }
        return computers.get(number - 1);
    }

    /**
     * Выводит информацию обо всех компьютерах.
     */
    private static void showAll() {
        for (Computer c : computers) {
            c.printInfo();
            System.out.println();
        }
    }

    /**
     * Выводит компьютеры, собранные вручную.
     */
    private static void showManual() {
        System.out.println("Компьютеры ручной сборки:");
        for (Computer c : computers) {
            if (c.isManual()) {
                System.out.println("  " + c.getName());
            }
        }
    }

    /**
     * Находит и выводит самый выгодный компьютер.
     */
    private static void showBest() {
        Computer best = computers.get(0);
        for (Computer c : computers) {
            if (c.getValue() > best.getValue()) {
                best = c;
            }
        }
        System.out.println("Самый выгодный компьютер:");
        best.printInfo();
    }

    /**
     * Докупает выбранный компонент выбранному компьютеру.
     */
    private static void buyComponent() {
        Computer c = chooseComputer();
        System.out.println("1 - Винчестер");
        System.out.println("2 - Дисковод");
        System.out.println("3 - ОЗУ");
        int type = readInt("Что докупить: ");
        if (type < 1 || type > 3) {
            System.out.println("Нет такого компонента");
            return;
        }
        System.out.print("Название модели: ");
        String name = scanner.nextLine();
        int price = readInt("Цена, руб.: ");
        if (type == 1) {
            c.addHardDrive(new HardDrive(name, price, readInt("Размер, ГБ: ")));
        } else if (type == 2) {
            System.out.print("Тип (CD, DVD, Blu-ray): ");
            c.addDrive(new OpticalDrive(name, price, scanner.nextLine()));
        } else {
            c.addRam(new Ram(name, price, readInt("Объем, ГБ: ")));
        }
        System.out.println("Компонент установлен");
    }

    /**
     * Создает 10 компьютеров.
     */
    private static void createComputers() {
        add("Офисный-1", false, 500, 95, "DVD", 40, 4, 55);
        add("Офисный-2", false, 1000, 130, "DVD", 40, 8, 80);
        add("Домашний", false, 1000, 150, "DVD", 45, 16, 160);
        add("Игровой-Pro", true, 2000, 320, "Blu-ray", 90, 32, 380);
        add("Игровой-Lite", true, 1000, 160, "DVD", 45, 16, 190);
        add("Сервер", false, 4000, 520, "CD", 25, 64, 720);
        add("Мини-ПК", true, 256, 70, "CD", 20, 8, 90);
        add("Редактор", true, 2000, 260, "DVD", 45, 32, 330);
        add("Ноутбук-стенд", false, 512, 85, "DVD", 45, 8, 85);
        add("Ретро", true, 120, 30, "CD", 15, 2, 25);
    }

    /**
     * Создает компьютер из комплектующих и добавляет его в список.
     *
     * @param name      название компьютера
     * @param manual    собран ли вручную
     * @param hddSize   размер винчестера, ГБ
     * @param hddPrice  цена винчестера
     * @param driveType тип дисковода
     * @param drivePrice цена дисковода
     * @param ramSize   объем ОЗУ, ГБ
     * @param ramPrice  цена ОЗУ
     */
    private static void add(String name, boolean manual, int hddSize, int hddPrice,
                            String driveType, int drivePrice, int ramSize, int ramPrice) {
        HardDrive hdd = new HardDrive("HDD-" + hddSize, hddPrice, hddSize);
        OpticalDrive drive = new OpticalDrive("Drive-" + driveType, drivePrice, driveType);
        Ram ram = new Ram("RAM-" + ramSize, ramPrice, ramSize);
        computers.add(new Computer(name, manual, hdd, drive, ram));
    }
}
