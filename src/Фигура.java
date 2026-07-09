public interface Фигура {
    default double рассчитатьПериметр() {
        return 0;
    }

    default double рассчитатьПлощадь() {
        return 0;
    }

    String getЦветЗаливки();
    String getЦветГраницы();

    default void вывестиИнформацию() {
        System.out.println("Периметр: " + рассчитатьПериметр());
        System.out.println("Площадь: " + рассчитатьПлощадь());
        System.out.println("Цвет заливки: " + getЦветЗаливки());
        System.out.println("Цвет границы: " + getЦветГраницы());
        System.out.println("-----------------------------");
    }
}
