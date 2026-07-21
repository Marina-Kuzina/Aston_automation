import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
public class Student {
    private String имя;
    private String группа;
    private int курс;
    private List<Double> оценки;

    // Конструктор
    public Student(String имя, String группа, int курс, List<Double> оценки) {
        this.имя = имя;
        this.группа = группа;
        this.курс = курс;
        this.оценки = new ArrayList<>(оценки); // копируем список
    }

    // Геттеры
    public String getИмя() {
        return имя;
    }

    public String getГруппа() {
        return группа;
    }

    public int getКурс() {
        return курс;
    }

    public List<Double> getОценки() {
        return оценки;
    }

    // Метод для вычисления среднего балла
    public double getСреднийБалл() {
        if (оценки.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (double оценка : оценки) {
            sum += оценка;
        }
        return sum / оценки.size();
    }

    // Метод для перевода на следующий курс
    public void перевестиНаСледующийКурс() {
        if (getСреднийБалл() >= 3.0) {
            курс++;
            System.out.println(имя + " переведен на " + курс + " курс.");
        } else {
            System.out.println(имя + " не переведен (средний балл < 3).");
        }
    }

    // Переопределяем equals и hashCode для корректной работы в HashSet
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return курс == student.курс &&
                Objects.equals(имя, student.имя) &&
                Objects.equals(группа, student.группа) &&
                Objects.equals(оценки, student.оценки);
    }

    @Override
    public int hashCode() {
        return Objects.hash(имя, группа, курс, оценки);
    }

    @Override
    public String toString() {
        return "Student{" +
                "имя='" + имя + '\'' +
                ", группа='" + группа + '\'' +
                ", курс=" + курс +
                ", средний балл=" + getСреднийБалл() +
                '}';
    }
}
