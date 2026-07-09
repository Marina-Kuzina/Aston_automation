public class Собака extends Животное {
    private static int счетчикСобак = 0;

    public Собака(String имя) {
        super(имя, 500, 10);
        счетчикСобак++;
    }

    public static int getСчетчикСобак() {
        return счетчикСобак;
    }
}
