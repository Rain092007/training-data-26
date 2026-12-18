import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Клас BasicDataOperationsUsingList реалізує операції з колекціями типу ArrayList для даних Duration.
 * 
 * <p>Методи класу:</p>
 * <ul>
 *   <li>{@link #executeDataOperations(Duration)} - Виконує комплекс операцій з даними.</li>
 *   <li>{@link #performArraySorting()} - Упорядковує масив елементів Duration.</li>
 *   <li>{@link #findInArray()} - Здійснює пошук елемента в масиві Duration.</li>
 *   <li>{@link #locateMinMaxInArray()} - Визначає найменше і найбільше значення в масиві.</li>
 *   <li>{@link #sortList()} - Сортує колекцію List з Duration.</li>
 *   <li>{@link #findInList()} - Пошук конкретного значення в списку.</li>
 *   <li>{@link #locateMinMaxInList()} - Пошук мінімального і максимального значення в списку.</li>
 * </ul>
 */
public class BasicDataOperationsUsingList {
    private boolean listSorted = false;
    private boolean arraySorted = false;
    private Duration valueToSearch;
    private Duration[] valueArray;
    private List<Duration> valueList;

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     * 
     * @param valueToSearch Значення для пошуку
     * @param valueArray Масив Duration
     */
    BasicDataOperationsUsingList(Duration valueToSearch, Duration[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.valueArray = valueArray.clone();
        this.valueList = new ArrayList<>(Arrays.asList(valueArray));
    }
    
    /**
     * Виконує комплексні операції з структурами даних.
     * 
     * Метод завантажує масив і список об'єктів Duration, 
     * здійснює сортування та пошукові операції.
     */
    public void executeDataOperations(Duration threshold) {
        // спочатку працюємо з колекцією List
        System.out.println("List: до сортування");
        analyzeCondition(valueList, listSorted, threshold);
        findInList();
        locateMinMaxInList();
        
        sortList();
        System.out.println("List: після сортування");
        analyzeCondition(valueList, listSorted, threshold);
        
        findInList();
        locateMinMaxInList();

        // потім обробляємо масив тривалостей
        System.out.println("Масив: до сортування");
        analyzeCondition(valueArray, arraySorted, threshold);
        findInArray();
        locateMinMaxInArray();

        performArraySorting();
        System.out.println("Масив: після сортування");
        analyzeCondition(valueArray, arraySorted, threshold);
        
        findInArray();
        locateMinMaxInArray();

        // зберігаємо до окремого файлу відсортований вміст ArrayList
        DataFileHandler.writeArrayToFile(valueList.toArray(new Duration[0]), BasicDataOperations.SORTED_FILE_PREFIX + ".list.data");
    }

    /**
     * Упорядковує масив об'єктів Duration за зростанням.
     * Фіксує та виводить тривалість операції сортування в наносекундах.
     */
    void performArraySorting() {
        long timeStart = System.nanoTime();

        // sorted() - проміжна операція, toArray() збирає елементи потоку в новий масив
        valueArray = Arrays.stream(valueArray)
                .sorted()
                .toArray(Duration[]::new);
        arraySorted = true;

        PerformanceTracker.displayOperationTime(timeStart, "сортування масиву Duration[]");
    }

    /**
     * Здійснює пошук конкретного значення в масиві тривалостей.
     */
    void findInArray() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + valueToSearch + "' в масивi Duration[], " + (arraySorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        int position;
        if (arraySorted) {
            position = Arrays.binarySearch(valueArray, valueToSearch);
        } else {
            // потік індексів масиву: findFirst() зупиняє перебір на першому збігу
            position = IntStream.range(0, valueArray.length)
                    .filter(index -> valueArray[index].compareTo(valueToSearch) == 0)
                    .findFirst()
                    .orElse(-1);
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (position >= 0) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в масивi за позицією: " + position);
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в масиві.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в масиві тривалостей.
     */
    void locateMinMaxInArray() {
        if (valueArray == null || valueArray.length == 0) {
            System.out.println("Масив є пустим або не ініціалізованим.");
            return;
        }

        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "визначення мiнiмальної i максимальної тривалості в масивi Duration[], " + (arraySorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        Duration minValue;
        Duration maxValue;

        if (arraySorted) {
            // у відсортованому масиві граничні значення лежать на його кінцях
            minValue = valueArray[0];
            maxValue = valueArray[valueArray.length - 1];
        } else {
            // min() і max() повертають Optional<Duration>; масив не порожній, тому значення є
            minValue = Arrays.stream(valueArray)
                    .min(Duration::compareTo)
                    .orElseThrow();
            maxValue = Arrays.stream(valueArray)
                    .max(Duration::compareTo)
                    .orElseThrow();
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        System.out.println("Найменше значення в масивi: " + minValue);
        System.out.println("Найбільше значення в масивi: " + maxValue);
    }

    /**
     * Шукає конкретне значення тривалостей в колекції ArrayList.
     */
    void findInList() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + valueToSearch + "' в ArrayList<Duration>, " + (listSorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        int position;
        if (listSorted) {
            position = Collections.binarySearch(valueList, valueToSearch);
        } else {
            // takeWhile() пропускає елементи до першого збігу, count() рахує їх:
            // кількість елементів перед шуканим і є його позицією
            long elementsBeforeMatch = valueList.stream()
                    .takeWhile(value -> value.compareTo(valueToSearch) != 0)
                    .count();
            position = elementsBeforeMatch < valueList.size() ? (int) elementsBeforeMatch : -1;
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (position >= 0) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в ArrayList за позицією: " + position);
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в ArrayList.");
        }
    }

    /**
     * Визначає найменше і найбільше значення в колекції ArrayList з тривалостями.
     */
    void locateMinMaxInList() {
        if (valueList == null || valueList.isEmpty()) {
            System.out.println("Колекція ArrayList є пустою або не ініціалізованою.");
            return;
        }

        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "визначення мiнiмальної i максимальної тривалості в ArrayList<Duration>, " + (listSorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        Duration minValue;
        Duration maxValue;

        if (listSorted) {
            // у відсортованому списку граничні значення лежать на його кінцях
            minValue = valueList.get(0);
            maxValue = valueList.get(valueList.size() - 1);
        } else {
            minValue = valueList.stream()
                    .min(Duration::compareTo)
                    .orElseThrow();
            maxValue = valueList.stream()
                    .max(Duration::compareTo)
                    .orElseThrow();
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        System.out.println("Найменше значення в List: " + minValue);
        System.out.println("Найбільше значення в List: " + maxValue);
    }

    /**
     * Упорядковує колекцію List з об'єктами Duration за зростанням.
     * Відстежує та виводить час виконання операції сортування.
     */
    void sortList() {
        long timeStart = System.nanoTime();

        // Collectors.toCollection(ArrayList::new) збирає відсортований потік у новий ArrayList
        valueList = valueList.stream()
                .sorted()
                .collect(Collectors.toCollection(ArrayList::new));
        listSorted = true;

        PerformanceTracker.displayOperationTime(timeStart, "сортування ArrayList<Duration>");
    }

    // BEGIN CONDITION
    /** вибірка даних: тривалості, більші за поріг; sorted=true лише для даних, упорядкованих за зростанням. */
    public int analyzeCondition(Duration[] values, boolean sorted, Duration threshold) {
        if (threshold == null) throw new IllegalArgumentException("Поріг не задано");
        String conditionDescription = "тривалості, більші за " + threshold;
        String phase = sorted ? "після сортування" : "до сортування";
        System.out.println("Масив: вибірка даних " + phase + ". Умова: " + conditionDescription);
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "вибірка даних: масив Duration[], " + phase + ", умова: " + conditionDescription;
        long timeStart = System.nanoTime();
        Duration[] matches;
        if (!sorted) {
            // Невпорядковані дані: filter() перевіряє кожне входження.
            matches = Arrays.stream(values)
                    .filter(value -> value.compareTo(threshold) > 0)
                    .toArray(Duration[]::new);
        } else {
            // Впорядковані дані: dropWhile() відкидає початкові значення, не більші за поріг;
            // усі наступні значення вже більші за поріг.
            matches = Arrays.stream(values)
                    .dropWhile(value -> value.compareTo(threshold) <= 0)
                    .toArray(Duration[]::new);
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        // Друк результатів не входить у виміряний час пошуку.
        Arrays.stream(matches).forEach(System.out::println);
        int count = matches.length;
        System.out.println("У масиві знайдено " + count + " входжень (повтори враховано). Умова: " + conditionDescription + ".");
        return count;
    }

    /** вибірка даних: тривалості, більші за поріг; sorted=true лише для даних, упорядкованих за зростанням. */
    public int analyzeCondition(List<Duration> values, boolean sorted, Duration threshold) {
        if (threshold == null) throw new IllegalArgumentException("Поріг не задано");
        String conditionDescription = "тривалості, більші за " + threshold;
        String phase = sorted ? "після сортування" : "до сортування";
        System.out.println("List: вибірка даних " + phase + ". Умова: " + conditionDescription);
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "вибірка даних: ArrayList<Duration>, " + phase + ", умова: " + conditionDescription;
        long timeStart = System.nanoTime();
        List<Duration> matches;
        if (!sorted) {
            // Невпорядковані дані: filter() перевіряє кожне входження.
            matches = values.stream()
                    .filter(value -> value.compareTo(threshold) > 0)
                    .toList();
        } else {
            // Впорядковані дані: dropWhile() відкидає початкові значення, не більші за поріг.
            matches = values.stream()
                    .dropWhile(value -> value.compareTo(threshold) <= 0)
                    .toList();
        }
        PerformanceTracker.displayOperationTime(timeStart, operationName);
        // Друк результатів не входить у виміряний час пошуку.
        matches.forEach(System.out::println);
        int count = matches.size();
        System.out.println("У List знайдено " + count + " входжень (повтори враховано). Умова: " + conditionDescription + ".");
        return count;
    }
    // END CONDITION
}
