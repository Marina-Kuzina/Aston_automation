import java.util.*;

public class Main {

    // ==================== ЗАДАНИЕ 1 ====================
    public static void удалитьСтудентовССреднимБалломМеньшеТрех(Set<Student> students) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getСреднийБалл() < 3.0) {
                System.out.println("Удален студент: " + student.getИмя() + " (средний балл: " + student.getСреднийБалл() + ")");
                iterator.remove();
            }
        }
    }

    public static void перевестиСтудентовНаСледующийКурс(Set<Student> students) {
        for (Student student : students) {
            student.перевестиНаСледующийКурс();
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        System.out.println("\n=== Студенты на " + course + " курсе ===");
        boolean found = false;
        for (Student student : students) {
            if (student.getКурс() == course) {
                System.out.println("  - " + student.getИмя() + " (группа: " + student.getГруппа() + ")");
                found = true;
            }
        }
        if (!found) {
            System.out.println("  Студентов на " + course + " курсе не найдено.");
        }
    }

    // ==================== ЗАДАНИЕ 2 ====================
    public static void демонстрацияТелефонногоСправочника() {
        System.out.println("\n=== ЗАДАНИЕ 2: Телефонный справочник ===\n");

        ТелефонныйСправочник справочник = new ТелефонныйСправочник();

        // Добавляем записи
        справочник.add("Иванов", "+7-999-123-45-67");
        справочник.add("Петров", "+7-999-234-56-78");
        справочник.add("Иванов", "+7-999-345-67-89");
        справочник.add("Сидоров", "+7-999-456-78-90");
        справочник.add("Петров", "+7-999-567-89-01");
        справочник.add("Иванов", "+7-999-678-90-12");

        // Вывод всех записей
        справочник.printAll();

        // Поиск по фамилиям
        System.out.println("\n=== Поиск номеров ===");
        System.out.println("Номера для фамилии 'Иванов': " + справочник.get("Иванов"));
        System.out.println("Номера для фамилии 'Петров': " + справочник.get("Петров"));
        System.out.println("Номера для фамилии 'Сидоров': " + справочник.get("Сидоров"));
        System.out.println("Номера для фамилии 'Смирнов' (не найдена): " + справочник.get("Смирнов"));
    }

    // ==================== MAIN ====================
    public static void main(String[] args) {
        // ===== ЗАДАНИЕ 1 =====
        System.out.println("=== ЗАДАНИЕ 1: Студенты ===\n");

        Set<Student> students = new HashSet<>();

        students.add(new Student("Анна", "Группа А", 1, Arrays.asList(4.5, 3.5, 4.0, 5.0)));
        students.add(new Student("Борис", "Группа Б", 2, Arrays.asList(2.0, 2.5, 1.5, 3.0)));
        students.add(new Student("Виктория", "Группа А", 1, Arrays.asList(3.0, 3.5, 4.0, 4.5)));
        students.add(new Student("Геннадий", "Группа Б", 3, Arrays.asList(5.0, 5.0, 5.0, 5.0)));
        students.add(new Student("Дарья", "Группа А", 2, Arrays.asList(2.0, 2.0, 2.0, 2.0)));

        System.out.println("=== ВСЕ СТУДЕНТЫ ДО ИЗМЕНЕНИЙ ===");
        for (Student s : students) {
            System.out.println(s);
        }

        printStudents(students, 1);

        System.out.println("\n=== ПЕРЕВОД СТУДЕНТОВ ===");
        перевестиСтудентовНаСледующийКурс(students);

        printStudents(students, 2);

        System.out.println("\n=== УДАЛЕНИЕ СТУДЕНТОВ СО СРЕДНИМ БАЛЛОМ < 3 ===");
        удалитьСтудентовССреднимБалломМеньшеТрех(students);

        System.out.println("\n=== ОСТАВШИЕСЯ СТУДЕНТЫ ===");
        for (Student s : students) {
            System.out.println(s);
        }

        printStudents(students, 3);

        // ===== ЗАДАНИЕ 2 =====
        демонстрацияТелефонногоСправочника();
    }
}