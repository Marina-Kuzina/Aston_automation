public class Круг implements Фигура {
    private double радиус;
    private String цветЗаливки;
    private String цветГраницы;

    public Круг(double радиус, String цветЗаливки, String цветГраницы) {
        this.радиус = радиус;
        this.цветЗаливки = цветЗаливки;
        this.цветГраницы = цветГраницы;
    }

    @Override
    public double рассчитатьПериметр() {
        return 2 * Math.PI * радиус;
    }

    @Override
    public double рассчитатьПлощадь() {
        return Math.PI * радиус * радиус;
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
