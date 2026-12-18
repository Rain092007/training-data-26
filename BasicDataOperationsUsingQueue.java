import java.time.Duration;
import java.util.Queue;
import java.util.Arrays;
import java.util.concurrent.ConcurrentLinkedQueue;

/**
 * Клас BasicDataOperationsUsingQueue реалізує роботу з колекціями типу Queue для Duration.
 *
 * <p>Основні функції класу:</p>
 * <ul>
 *   <li>{@link #runDataProcessing()} - Запускає комплекс операцій з даними.</li>
 *   <li>{@link #findInQueue()} - Пошук значення в черзі Duration.</li>
 *   <li>{@link #locateMinMaxInQueue()} - Знаходить граничні значення в черзі.</li>
 *   <li>{@link #performQueueOperations()} - Виконує операції peek і poll з чергою.</li>
 * </ul>
 *
 */
public class BasicDataOperationsUsingQueue {
    private Duration valueToSearch;
    private Queue<Duration> valueQueue;

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     *
     * @param valueToSearch Значення для пошуку
     * @param valueArray Масив Duration
     */
    BasicDataOperationsUsingQueue(Duration valueToSearch, Duration[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.valueQueue = new ConcurrentLinkedQueue<>(Arrays.asList(valueArray));
    }

    /**
     * Запускає комплексну обробку даних з використанням черги.
     *
     * Метод виконує пошук і визначення граничних значень у черзі Duration,
     * а потім операції peek і poll.
     */
    public void runDataProcessing() {
        findInQueue();
        locateMinMaxInQueue();

        // зберігаємо до файлу відсортовані значення з ConcurrentLinkedQueue (з повторами);
        // черга зберігає порядок надходження, а не зростання, тому сортуємо копію її вмісту
        Duration[] sortedQueueValues = valueQueue.stream()
                .sorted()
                .toArray(Duration[]::new);
        DataFileHandler.writeArrayToFile(sortedQueueValues, BasicDataOperations.SORTED_FILE_PREFIX + ".queue.data");

        // Вилучення виконуємо після пошуку і запису файлу, щоб вони працювали з повним складом черги.
        performQueueOperations();
    }

    /**
     * Здійснює пошук конкретного значення в черзі тривалостей.
     */
    private void findInQueue() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + valueToSearch + "' в ConcurrentLinkedQueue<Duration>";
        // вимірюємо час пошуку в черзі
        long timeStart = System.nanoTime();

        // ConcurrentLinkedQueue — потокобезпечний однозв'язний список вузлів у порядку надходження (FIFO).
        // Індексів і впорядкованості немає, тому бінарний пошук неможливий: anyMatch() йде від голови
        // по вузлах і перевіряє кожен елемент через equals(), доки не знайде збіг. Це лінійний пошук, O(n).
        boolean elementExists = valueQueue.stream()
                .anyMatch(value -> value.equals(valueToSearch));

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (elementExists) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в Queue");
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в Queue.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в черзі Duration.
     */
    private void locateMinMaxInQueue() {
        if (valueQueue == null || valueQueue.isEmpty()) {
            System.out.println("Черга є пустою або не ініціалізованою.");
            return;
        }

        // відстежуємо час пошуку граничних значень
        long timeStart = System.nanoTime();

        // min() і max() потоку обходять усі елементи черги
        // і порівнюють їх через Duration::compareTo, тому кожен виклик займає O(n).
        // Черга FIFO не впорядкована за значенням, тому і мінімум, і максимум
        // можуть бути будь-де — без повного перегляду не обійтися.
        Duration minValue = valueQueue.stream()
                .min(Duration::compareTo)
                .orElseThrow();
        Duration maxValue = valueQueue.stream()
                .max(Duration::compareTo)
                .orElseThrow();

        PerformanceTracker.displayOperationTime(timeStart, "визначення мiнiмальної i максимальної тривалості в ConcurrentLinkedQueue<Duration>");

        System.out.println("Найменше значення в Queue: " + minValue);
        System.out.println("Найбільше значення в Queue: " + maxValue);
    }

    /**
     * Виконує операції peek і poll з чергою Duration.
     */
    private void performQueueOperations() {
        if (valueQueue == null || valueQueue.isEmpty()) {
            System.out.println("Черга є пустою або не ініціалізованою.");
            return;
        }

        // peek() повертає голову черги — перший доданий елемент, не видаляючи його; O(1).
        Duration headElement = valueQueue.peek();
        System.out.println("Головний елемент черги (peek): " + headElement);

        // poll() видаляє голову черги; новою головою стає наступний за порядком надходження елемент; O(1).
        headElement = valueQueue.poll();
        System.out.println("Видалений елемент черги (poll): " + headElement);

        headElement = valueQueue.peek();
        System.out.println("Новий головний елемент черги: " + headElement);
    }
}
