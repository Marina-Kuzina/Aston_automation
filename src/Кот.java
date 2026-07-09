public class Кот extends Животное {
    private static int счетчикКотов = 0;
    private boolean сытость;

    public Кот(String имя) {
        super(имя, 200, 0);
        this.сытость = false;
        счетчикКотов++;
    }

    public void покушать(Миска миска, int количество) {
        if (миска.взятьЕду(количество)) {
            сытость = true;
            System.out.println(имя + " поел и теперь сыт");
        } else {
            System.out.println(имя + " не стал есть, так как в миске мало еды");
        }
    }

    public boolean isСытость() {
        return сытость;
    }

    public static int getСчетчикКотов() {
        return счетчикКотов;
    }
}
