package by.gstu.computer.component;

/**
 * Оперативная память (ОЗУ).
 */
public class Ram extends Component {

    /** Объем в гигабайтах. */
    private int sizeGb;

    /**
     * Создает модуль ОЗУ.
     *
     * @param name   название модели
     * @param price  цена
     * @param sizeGb объем в гигабайтах
     */
    public Ram(String name, double price, int sizeGb) {
        super(name, price);
        this.sizeGb = sizeGb;
    }

    /**
     * Возвращает объем ОЗУ.
     *
     * @return объем в гигабайтах
     */
    public int getSizeGb() {
        return sizeGb;
    }

    @Override
    public String getDescription() {
        return "ОЗУ " + getName() + ", " + sizeGb + " ГБ, " + getPrice() + " руб.";
    }
}
