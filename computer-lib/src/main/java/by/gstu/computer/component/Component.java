package by.gstu.computer.component;

/**
 * Комплектующее компьютера: общий родитель для винчестера, дисковода и ОЗУ.
 */
public abstract class Component {

    /** Название модели. */
    private String name;

    /** Цена. */
    private double price;

    /**
     * Создает комплектующее.
     *
     * @param name  название модели
     * @param price цена
     */
    public Component(String name, double price) {
        this.name = name;
        this.price = price;
    }

    /**
     * Возвращает название модели.
     *
     * @return название
     */
    public String getName() {
        return name;
    }

    /**
     * Возвращает цену.
     *
     * @return цена
     */
    public double getPrice() {
        return price;
    }

    /**
     * Возвращает описание комплектующего.
     *
     * @return строка с описанием
     */
    public abstract String getDescription();
}
