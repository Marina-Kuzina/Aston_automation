public class Прямоугольник implements Фигура {
    private double ширина;
    private double высота;
    private String цветЗаливки;
    private String цветГраницы;

    public Прямоугольник(double ширина, double высота, String цветЗаливки, String цветГраницы) {
        this.ширина = ширина;
        this.высота = высота;
        this.цветЗаливки = цветЗаливки;
        this.цветГраницы = цветГраницы;
    }

    @Override
    public double рассчитатьПериметр() {
        return 2 * (ширина + высота);
    }

    @Override
    public double рассчитатьПлощадь() {
        return ширина * высота;
    }

    @Override
    public String getЦветЗаливки() {
        return цветЗаливки;
    }

    @Override
    public String getЦветГраницы() {
        return цветГраницы;
    }
}
