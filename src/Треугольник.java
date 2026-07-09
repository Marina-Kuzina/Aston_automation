public class Треугольник implements Фигура {
    private double сторонаA;
    private double сторонаB;
    private double сторонаC;
    private String цветЗаливки;
    private String цветГраницы;

    public Треугольник(double сторонаA, double сторонаB, double сторонаC,
                       String цветЗаливки, String цветГраницы) {
        this.сторонаA = сторонаA;
        this.сторонаB = сторонаB;
        this.сторонаC = сторонаC;
        this.цветЗаливки = цветЗаливки;
        this.цветГраницы = цветГраницы;
    }

    @Override
    public double рассчитатьПериметр() {
        return сторонаA + сторонаB + сторонаC;
    }

    @Override
    public double рассчитатьПлощадь() {
        double p = рассчитатьПериметр() / 2;
        return Math.sqrt(p * (p - сторонаA) * (p - сторонаB) * (p - сторонаC));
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
