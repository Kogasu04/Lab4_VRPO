package by.gstu.computer.component;

/**
 * Тип оптического дисковода.
 */
public enum OpticalDriveType {
    /** Дисковод CD. */
    CD("CD"),
    /** Дисковод DVD. */
    DVD("DVD"),
    /** Дисковод Blu-ray. */
    BLU_RAY("Blu-ray");

    /** Отображаемое название типа. */
    private final String title;

    OpticalDriveType(String title) {
        this.title = title;
    }

    /**
     * Возвращает отображаемое название типа.
     *
     * @return название типа
     */
    public String getTitle() {
        return title;
    }
}
