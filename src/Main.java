public class Main {

    // Основной метод, который обрабатывает массив
    public static int sumArray(String[][] array) throws MyArraySizeException, MyArrayDataException {
        // Проверка размера массива
        if (array.length != 4) {
            throw new MyArraySizeException("Неверный размер массива: ожидается 4x4, получено " + array.length + " строк.");
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i].length != 4) {
                throw new MyArraySizeException("Неверный размер массива: строка " + i + " имеет длину " + array[i].length + ", ожидается 4.");
            }
        }

        int sum = 0;

        // Проход по всем элементам и преобразование в int
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                try {
                    sum += Integer.parseInt(array[i][j]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException("Неверные данные в ячейке [" + i + "][" + j + "]: '" + array[i][j] + "' не является числом.");
                }
            }
        }

        return sum;
    }

    public static void main(String[] args) {
        // ====== ПРИМЕР 1: КОРРЕКТНЫЙ МАССИВ ======
        System.out.println("=== Пример 1: Корректный массив ===");
        String[][] correctArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        try {
            int result = sumArray(correctArray);
            System.out.println("Сумма всех элементов: " + result);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println();

        // ====== ПРИМЕР 2: НЕПРАВИЛЬНЫЙ РАЗМЕР ======
        System.out.println("=== Пример 2: Неправильный размер массива ===");
        String[][] wrongSizeArray = {
                {"1", "2", "3"},
                {"4", "5", "6"},
                {"7", "8", "9"},
                {"10", "11", "12"}
        };

        try {
            int result = sumArray(wrongSizeArray);
            System.out.println("Сумма всех элементов: " + result);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println();

        // ====== ПРИМЕР 3: НЕКОРРЕКТНЫЕ ДАННЫЕ ======
        System.out.println("=== Пример 3: Некорректные данные в ячейке ===");
        String[][] invalidDataArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "abc", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        try {
            int result = sumArray(invalidDataArray);
            System.out.println("Сумма всех элементов: " + result);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        System.out.println();

        // ====== ПРИМЕР 4: ArrayIndexOutOfBoundsException (демонстрация) ======
        System.out.println("=== Пример 4: ArrayIndexOutOfBoundsException ===");
        String[][] outOfBoundsArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        try {
            // Попытка обратиться к несуществующему индексу
            String value = outOfBoundsArray[4][0]; // строка 4 не существует (индексы 0-3)
            System.out.println(value);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Поймано ArrayIndexOutOfBoundsException: попытка доступа к несуществующему индексу.");
            // Можно вывести детали
            System.out.println("Детали: " + e.getMessage());
        }

        System.out.println();

        // ====== ПРИМЕР 5: Демонстрация ArrayIndexOutOfBoundsException в цикле ======
        System.out.println("=== Пример 5: ArrayIndexOutOfBoundsException в цикле ===");
        try {
            String[][] smallArray = {
                    {"1", "2"},
                    {"3", "4"}
            };

            for (int i = 0; i <= smallArray.length; i++) { // Ошибка: i <= длина (должно быть <)
                for (int j = 0; j <= smallArray[i].length; j++) { // Ошибка: j <= длина
                    System.out.print(smallArray[i][j] + " ");
                }
                System.out.println();
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Поймано ArrayIndexOutOfBoundsException при обходе массива!");
            System.out.println("Подробности: попытка выйти за границы массива.");
        }

        System.out.println("\nПрограмма завершена успешно.");
    }
}
