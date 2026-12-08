package by.gstu.computer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Коллекция компьютеров с операциями поиска и подсчета.
 */
public class ComputerCatalog {

    /** Компьютеры каталога. */
    private final List<Computer> computers = new ArrayList<>();

    /**
     * Создает пустой каталог.
     */
    public ComputerCatalog() {
        // пустой каталог
    }

    /**
     * Добавляет компьютер в каталог.
     *
     * @param computer компьютер
     * @throws IllegalArgumentException если компьютер не задан
     */
    public void add(Computer computer) {
        if (computer == null) {
            throw new IllegalArgumentException("Компьютер не задан");
        }
        computers.add(computer);
    }

    /**
     * Возвращает копию списка всех компьютеров.
     *
     * @return список компьютеров
     */
    public List<Computer> getAll() {
        return new ArrayList<>(computers);
    }

    /**
     * Возвращает компьютеры, собранные вручную.
     *
     * @return список компьютеров ручной сборки
     */
    public List<Computer> findAssembledManually() {
        return computers.stream().filter(Computer::isManual).toList();
    }

    /**
     * Находит самый выгодный компьютер (максимальное отношение производительности к цене).
     *
     * @return самый выгодный компьютер или пустой {@link Optional}, если каталог пуст
     */
    public Optional<Computer> findBestValue() {
        return computers.stream().max(Comparator.comparingDouble(Computer::getValue));
    }
}