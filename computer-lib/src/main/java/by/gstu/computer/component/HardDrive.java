package by.gstu.computer.component;

/**
 * Винчестер.
 */
public class HardDrive extends Component {

    /** Размер в гигабайтах. */
    private int sizeGb;

    /**
     * Создает винчестер.
     *
     * @param name   название модели
     * @param price  цена
     * @param sizeGb размер в гигабайтах
     */
    public HardDrive(String name, double price, int sizeGb) {
        super(name, price);
        this.sizeGb = sizeGb;
    }

    /**
     * Возвращает размер винчестера.
     *
     * @return размер в гигабайтах
     */
    public int getSizeGb() {
        return sizeGb;
    }

    @Override
    public String getDescription() {
        return "Винчестер " + getName() + ", " + sizeGb + " ГБ, " + getPrice() + " руб.";
    }
}
