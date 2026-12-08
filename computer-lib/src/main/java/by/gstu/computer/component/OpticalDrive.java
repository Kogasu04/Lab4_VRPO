package by.gstu.computer.component;

/**
 * Дисковод.
 */
public class OpticalDrive extends Component {

    /** Тип дисковода (CD, DVD, Blu-ray). */
    private String type;

    /**
     * Создает дисковод.
     *
     * @param name  название модели
     * @param price цена
     * @param type  тип дисковода
     */
    public OpticalDrive(String name, double price, String type) {
        super(name, price);
        this.type = type;
    }

    /**
     * Возвращает тип дисковода.
     *
     * @return тип
     */
    public String getType() {
        return type;
    }

    @Override
    public String getDescription() {
        return "Дисковод " + getName() + ", " + type + ", " + getPrice() + " руб.";
    }
}
