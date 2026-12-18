import java.time.Duration;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Клас BasicDataOperationsUsingSet реалізує операції з множиною LinkedHashSet для Duration.
 *
 * <p>Методи класу:</p>
 * <ul>
 *   <li>{@link #executeDataAnalysis()} - Запускає аналіз даних.</li>
 *   <li>{@link #findInSet()} - Пошук значення в множині Duration.</li>
 *   <li>{@link #locateMinMaxInSet()} - Знаходить мінімальне і максимальне значення в множині.</li>
 *   <li>{@link #analyzeDuplicates()} - Порівнює кількість вхідних значень і елементів множини.</li>
 * </ul>
 */
public class BasicDataOperationsUsingSet {
    Duration valueToSearch;
    int sourceValueCount;
    Set<Duration> valueSet = new LinkedHashSet<>();

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     *
     * @param valueToSearch Значення для пошуку
     * @param valueArray Масив Duration
     */
    BasicDataOperationsUsingSet(Duration valueToSearch, Duration[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.sourceValueCount = valueArray.length;
        this.valueSet = new LinkedHashSet<>(Arrays.asList(valueArray));
    }

    /**
     * Запускає комплексний аналіз даних з використанням множини LinkedHashSet.
     *
     * Метод виконує пошук, визначення граничних значень і аналіз повторів у множині Duration.
     */
    public void executeDataAnalysis() {
        findInSet();
        locateMinMaxInSet();
        analyzeDuplicates();

        // зберігаємо до файлу відсортовані унікальні значення з LinkedHashSet (без повторів)
        Duration[] sortedSetValues = valueSet.stream()
                .sorted()
                .toArray(Duration[]::new);
        DataFileHandler.writeArrayToFile(sortedSetValues, BasicDataOperations.SORTED_FILE_PREFIX + ".set.data");
    }

    /**
     * Здійснює пошук конкретного значення в множині тривалостей.
     */
    private void findInSet() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + valueToSearch + "' в LinkedHashSet<Duration>";
        long timeStart = System.nanoTime();

        // anyMatch() перебирає елементи потоку, доки предикат не поверне true.
        // Це лінійний пошук O(n), тоді як contains() у LinkedHashSet знаходив елемент
        // за хеш-кодом у середньому за O(1).
        boolean elementExists = valueSet.stream()
                .anyMatch(value -> value.equals(valueToSearch));

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (elementExists) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в LinkedHashSet");
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в LinkedHashSet.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в множині Duration.
     */
    private void locateMinMaxInSet() {
        if (valueSet == null || valueSet.isEmpty()) {
            System.out.println("LinkedHashSet є пустим або не ініціалізованим.");
            return;
        }

        long timeStart = System.nanoTime();

        // LinkedHashSet зберігає порядок вставлення, а не порядок зростання, тому найменша
        // і найбільша тривалості можуть лежати будь-де. min() і max() потоку
        // обходять усю множину і порівнюють елементи через compareTo(); кожен виклик O(n).
        Duration minValue = valueSet.stream()
                .min(Duration::compareTo)
                .orElseThrow();
        Duration maxValue = valueSet.stream()
                .max(Duration::compareTo)
                .orElseThrow();

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмальної i максимальної тривалості в LinkedHashSet<Duration>");

        System.out.println("Найменше значення в LinkedHashSet: " + minValue);
        System.out.println("Найбільше значення в LinkedHashSet: " + maxValue);
    }

    /**
     * Порівнює кількість вхідних значень і елементів множини: різниця — це відкинуті повтори.
     */
    private void analyzeDuplicates() {
        System.out.println("Кiлькiсть вхiдних значень: " + sourceValueCount);
        System.out.println("Кiлькiсть елементiв в LinkedHashSet: " + valueSet.size());
        System.out.println("Повторних входжень, вiдкинутих LinkedHashSet: " + (sourceValueCount - valueSet.size()));
    }
}
