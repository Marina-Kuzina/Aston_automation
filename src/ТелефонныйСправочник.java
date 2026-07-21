import java.util.*;

public class ТелефонныйСправочник {
    // Хранилище: фамилия -> список номеров телефонов
    private Map<String, List<String>> справочник;

    // Конструктор
    public ТелефонныйСправочник() {
        this.справочник = new HashMap<>();
    }

    // Метод для добавления записи (фамилия + номер телефона)
    public void add(String фамилия, String номерТелефона) {
        // Если такой фамилии ещё нет, создаём новый список
        if (!справочник.containsKey(фамилия)) {
            справочник.put(фамилия, new ArrayList<>());
        }
        // Добавляем номер в список для этой фамилии
        справочник.get(фамилия).add(номерТелефона);
        System.out.println("Добавлен: " + фамилия + " -> " + номерТелефона);
    }

    // Метод для поиска номеров по фамилии
    public List<String> get(String фамилия) {
        if (справочник.containsKey(фамилия)) {
            return справочник.get(фамилия);
        } else {
            return new ArrayList<>(); // возвращаем пустой список, если фамилия не найдена
        }
    }

    // Метод для вывода всех записей (для отладки)
    public void printAll() {
        System.out.println("\n=== Весь телефонный справочник ===");
        for (Map.Entry<String, List<String>> entry : справочник.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
