import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/**
 * Клас BasicDataOperationsUsingMap реалізує операції з колекціями типу Map для зберігання пар ключ-значення.
 *
 * <p>Ключ - record {@link Willow} з характеристиками верби, значення - місце зростання верби.</p>
 *
 * <p>Операції, які виконуються для кожного типу Map:</p>
 * <ul>
 *   <li>пошук за ключем;</li>
 *   <li>пошук за значенням (сортування списку пар + binarySearch);</li>
 *   <li>виведення пар ключ-значення на консоль до і після сортування;</li>
 *   <li>сортування за ключами;</li>
 *   <li>визначення найменшого й найбільшого ключа;</li>
 *   <li>додавання пари ключ-значення;</li>
 *   <li>видалення за ключем;</li>
 *   <li>видалення за значенням.</li>
 * </ul>
 */
public class BasicDataOperationsUsingMap {
    private static final Willow KEY_TO_SEARCH_AND_DELETE = new Willow("Верба біла", 5.6);
    private static final Willow KEY_TO_ADD = new Willow("Верба сіра", 2.6);

    private static final String VALUE_TO_SEARCH_AND_DELETE = "берег Дніпра";
    private static final String VALUE_TO_ADD = "берег Росі";

    /**
     * Компаратор для сортування Map.Entry за значеннями String (місцем зростання).
     * Використовує природний порядок рядків - String.compareTo().
     */
    private static final Comparator<Map.Entry<Willow, String>> CUSTOM_COMPARATOR = Map.Entry.comparingByValue();

    private Hashtable<Willow, String> hashtable;
    private TreeMap<Willow, String> treeMap;

    /**
     * Record Willow зберігає характеристики верби: вид (species) і довжину гілок, м (branchLength).
     *
     * <p>Record автоматично генерує:</p>
     * <ul>
     *   <li>приватні final поля species і branchLength та канонічний конструктор;</li>
     *   <li>методи доступу species() і branchLength();</li>
     *   <li>equals() і hashCode(), які враховують усі компоненти record (species і branchLength).</li>
     * </ul>
     *
     * <p>Вручну реалізовано:</p>
     * <ul>
     *   <li>compareTo() - природний порядок: вид за спаданням, потім довжина гілок за зростанням;</li>
     *   <li>toString() - формат Willow{species='...', branchLength=...}, доповнений хеш-кодом.</li>
     * </ul>
     *
     * @param species вид верби, наприклад "Верба плакуча"
     * @param branchLength довжина гілок, м
     */
    public record Willow(String species, Double branchLength) implements Comparable<Willow> {

        /**
         * Компактний конструктор перевіряє, що характеристики задані.
         * Завдяки цьому в compareTo() не потрібно окремо обробляти значення null.
         */
        public Willow {
            Objects.requireNonNull(species, "species не може бути null");
            Objects.requireNonNull(branchLength, "branchLength не може бути null");
        }

        /**
         * Порівнює цю вербу з іншою для визначення природного порядку сортування.
         *
         * <p>Критерій порівняння: вид (species) за спаданням, а для однакових видів - довжина гілок (branchLength) за зростанням.</p>
         *
         * <p>Метод використовується:</p>
         * <ul>
         *   <li>TreeMap - для автоматичного впорядкування ключів;</li>
         *   <li>Collections.sort() - для сортування списку ключів.</li>
         * </ul>
         *
         * <p>Метод узгоджений з equals(): compareTo() повертає 0 тоді й лише тоді,
         * коли species і branchLength однакові, тобто коли equals() повертає true.</p>
         *
         * @param other верба для порівняння
         * @return від'ємне число, якщо ця верба йде раніше за other; 0, якщо вони рівні;
         *         додатне число, якщо ця верба йде пізніше за other
         */
        @Override
        public int compareTo(Willow other) {
            // Спочатку порівнюємо за видом (за спаданням - other порівнюється з this)
            int speciesComparison = other.species.compareTo(this.species);
            if (speciesComparison != 0) {
                return speciesComparison;
            }
            // Якщо види однакові, порівнюємо за довжиною гілок (за зростанням)
            return this.branchLength.compareTo(other.branchLength);
        }

        /**
         * Повертає рядкове представлення верби.
         * Хеш-код додано, щоб у логах було видно, від чого залежить порядок елементів у Hashtable.
         *
         * @return рядок у форматі Willow{species='...', branchLength=..., hashCode=...}
         */
        @Override
        public String toString() {
            return "Willow{species='" + species + "', branchLength=" + branchLength + ", hashCode=" + hashCode() + "}";
        }
    }

    /**
     * Конструктор, який ініціалізує об'єкт готовими даними.
     *
     * @param hashtable Hashtable з початковими даними (ключ: Willow, значення: місце зростання)
     * @param treeMap TreeMap з початковими даними (ключ: Willow, значення: місце зростання)
     */
    BasicDataOperationsUsingMap(Hashtable<Willow, String> hashtable, TreeMap<Willow, String> treeMap) {
        this.hashtable = hashtable;
        this.treeMap = treeMap;
    }

    /**
     * Виконує комплекс операцій з Hashtable і TreeMap: пошук, виведення, сортування, додавання, видалення.
     */
    public void executeDataOperations() {
        // Спочатку працюємо з Hashtable
        System.out.println("========= Операції з Hashtable =========");
        System.out.println("Початковий розмір Hashtable: " + hashtable.size());

        // Пошук до сортування
        findByKeyInHashtable();
        findByValueInHashtable();
        findMinMaxKeyInHashtable();

        printHashtable();
        sortHashtable();
        printHashtable();

        // Пошук після сортування
        findByKeyInHashtable();
        findByValueInHashtable();
        findMinMaxKeyInHashtable();

        addEntryToHashtable();

        removeByKeyFromHashtable();
        removeByValueFromHashtable();

        System.out.println("Кінцевий розмір Hashtable: " + hashtable.size());

        // Потім обробляємо TreeMap
        System.out.println("\n\n========= Операції з TreeMap =========");
        System.out.println("Початковий розмір TreeMap: " + treeMap.size());

        findByKeyInTreeMap();
        findByValueInTreeMap();
        findMinMaxKeyInTreeMap();

        printTreeMap();

        addEntryToTreeMap();

        removeByKeyFromTreeMap();
        removeByValueFromTreeMap();

        System.out.println("Кінцевий розмір TreeMap: " + treeMap.size());
    }

    // ===== Методи для Hashtable =====

    /**
     * Виводить вміст Hashtable.
     * Hashtable не гарантує жодного порядку елементів: він залежить від hashCode() ключів.
     */
    private void printHashtable() {
        System.out.println("\n=== Пари ключ-значення в Hashtable ===");
        long timeStart = System.nanoTime();

        for (Map.Entry<Willow, String> entry : hashtable.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        PerformanceTracker.displayOperationTime(timeStart, "виведення пар ключ-значення в Hashtable");
    }

    /**
     * Сортує Hashtable за ключами.
     * Використовує Collections.sort() з природним порядком Willow (Willow.compareTo())
     * і перезаписує hashtable новою Hashtable, заповненою у відсортованому порядку.
     *
     * <p>Увага: Hashtable не зберігає порядок додавання, тому після сортування порядок
     * виведення не стане впорядкованим за ключами. Зберегти відсортований порядок може LinkedHashtable.</p>
     */
    private void sortHashtable() {
        long timeStart = System.nanoTime();

        // Створюємо список ключів і сортуємо за природним порядком Willow
        List<Willow> sortedKeys = new ArrayList<>(hashtable.keySet());
        Collections.sort(sortedKeys);

        // Створюємо нову Hashtable і додаємо пари у порядку відсортованих ключів
        Hashtable<Willow, String> sortedHashtable = new Hashtable<>();
        for (Willow key : sortedKeys) {
            sortedHashtable.put(key, hashtable.get(key));
        }

        // Перезаписуємо оригінальну hashtable
        hashtable = sortedHashtable;

        PerformanceTracker.displayOperationTime(timeStart, "сортування Hashtable за ключами");
    }

    /**
     * Здійснює пошук елемента за ключем в Hashtable.
     * Використовує Willow.hashCode() для вибору кошика та Willow.equals() для порівняння ключів.
     */
    void findByKeyInHashtable() {
        long timeStart = System.nanoTime();

        boolean found = hashtable.containsKey(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "пошук за ключем в Hashtable");

        if (found) {
            String value = hashtable.get(KEY_TO_SEARCH_AND_DELETE);
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' знайдено. Місце зростання: " + value);
        } else {
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' відсутній в Hashtable.");
        }
    }

    /**
     * Здійснює пошук елемента за значенням в Hashtable.
     * Сортує список Map.Entry за значеннями та використовує бінарний пошук.
     */
    void findByValueInHashtable() {
        long timeStart = System.nanoTime();

        // Створюємо список пар та сортуємо його за значеннями
        List<Map.Entry<Willow, String>> entries = new ArrayList<>(hashtable.entrySet());
        Collections.sort(entries, CUSTOM_COMPARATOR);

        // Тимчасова пара для пошуку: ключ не потрібен, порівнюється лише значення.
        // До Hashtable вона не додається, тому null як ключ тут допустимий
        Map.Entry<Willow, String> searchEntry = new AbstractMap.SimpleEntry<>(null, VALUE_TO_SEARCH_AND_DELETE);

        int position = Collections.binarySearch(entries, searchEntry, CUSTOM_COMPARATOR);

        PerformanceTracker.displayOperationTime(timeStart, "бінарний пошук за значенням в Hashtable");

        if (position >= 0) {
            Map.Entry<Willow, String> foundEntry = entries.get(position);
            System.out.println("Місце зростання '" + VALUE_TO_SEARCH_AND_DELETE + "' знайдено. Верба: " + foundEntry.getKey());
        } else {
            System.out.println("Місце зростання '" + VALUE_TO_SEARCH_AND_DELETE + "' відсутнє в Hashtable.");
        }
    }

    /**
     * Визначає найменший і найбільший ключі в Hashtable.
     * Hashtable не зберігає порядок ключів, тому потрібен перебір усіх ключів - O(n),
     * і сортування Hashtable цього не змінює.
     */
    void findMinMaxKeyInHashtable() {
        if (hashtable.isEmpty()) {
            System.out.println("Hashtable порожня: найменшого й найбільшого ключа немає.");
            return;
        }

        long timeStart = System.nanoTime();

        Willow minKey = Collections.min(hashtable.keySet());
        Willow maxKey = Collections.max(hashtable.keySet());

        PerformanceTracker.displayOperationTime(timeStart, "визначення найменшого й найбільшого ключа в Hashtable");

        System.out.println("Найменший ключ: " + minKey + ", найбільший ключ: " + maxKey);
    }

    /**
     * Додає новий запис до Hashtable.
     */
    void addEntryToHashtable() {
        long timeStart = System.nanoTime();

        hashtable.put(KEY_TO_ADD, VALUE_TO_ADD);

        PerformanceTracker.displayOperationTime(timeStart, "додавання запису до Hashtable");

        System.out.println("Додано новий запис: верба='" + KEY_TO_ADD + "', місце зростання='" + VALUE_TO_ADD + "'");
    }

    /**
     * Видаляє запис з Hashtable за ключем.
     */
    void removeByKeyFromHashtable() {
        long timeStart = System.nanoTime();

        String removedValue = hashtable.remove(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "видалення за ключем з Hashtable");

        if (removedValue != null) {
            System.out.println("Видалено запис з ключем '" + KEY_TO_SEARCH_AND_DELETE + "'. Місце зростання було: " + removedValue);
        } else {
            System.out.println("Ключ '" + KEY_TO_SEARCH_AND_DELETE + "' не знайдено для видалення.");
        }
    }

    /**
     * Видаляє записи з Hashtable за значенням.
     */
    void removeByValueFromHashtable() {
        long timeStart = System.nanoTime();

        List<Willow> keysToRemove = new ArrayList<>();
        for (Map.Entry<Willow, String> entry : hashtable.entrySet()) {
            if (VALUE_TO_SEARCH_AND_DELETE.equals(entry.getValue())) {
                keysToRemove.add(entry.getKey());
            }
        }

        for (Willow key : keysToRemove) {
            hashtable.remove(key);
        }

        PerformanceTracker.displayOperationTime(timeStart, "видалення за значенням з Hashtable");

        System.out.println("Видалено " + keysToRemove.size() + " записів з місцем зростання '" + VALUE_TO_SEARCH_AND_DELETE + "'");
    }

    // ===== Методи для TreeMap =====

    /**
     * Виводить вміст TreeMap.
     * TreeMap завжди впорядкована за ключами (вид за спаданням, довжина гілок за зростанням).
     */
    private void printTreeMap() {
        System.out.println("\n=== Пари ключ-значення в TreeMap ===");
        long timeStart = System.nanoTime();

        for (Map.Entry<Willow, String> entry : treeMap.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        PerformanceTracker.displayOperationTime(timeStart, "виведення пар ключ-значення в TreeMap");
    }

    /**
     * Здійснює пошук елемента за ключем в TreeMap.
     * Використовує Willow.compareTo() для навігації по червоно-чорному дереву.
     */
    void findByKeyInTreeMap() {
        long timeStart = System.nanoTime();

        boolean found = treeMap.containsKey(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "пошук за ключем в TreeMap");

        if (found) {
            String value = treeMap.get(KEY_TO_SEARCH_AND_DELETE);
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' знайдено. Місце зростання: " + value);
        } else {
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' відсутній в TreeMap.");
        }
    }

    /**
     * Здійснює пошук елемента за значенням в TreeMap.
     * Сортує список Map.Entry за значеннями та використовує бінарний пошук.
     */
    void findByValueInTreeMap() {
        long timeStart = System.nanoTime();

        List<Map.Entry<Willow, String>> entries = new ArrayList<>(treeMap.entrySet());
        Collections.sort(entries, CUSTOM_COMPARATOR);

        Map.Entry<Willow, String> searchEntry = new AbstractMap.SimpleEntry<>(null, VALUE_TO_SEARCH_AND_DELETE);

        int position = Collections.binarySearch(entries, searchEntry, CUSTOM_COMPARATOR);

        PerformanceTracker.displayOperationTime(timeStart, "бінарний пошук за значенням в TreeMap");

        if (position >= 0) {
            Map.Entry<Willow, String> foundEntry = entries.get(position);
            System.out.println("Місце зростання '" + VALUE_TO_SEARCH_AND_DELETE + "' знайдено. Верба: " + foundEntry.getKey());
        } else {
            System.out.println("Місце зростання '" + VALUE_TO_SEARCH_AND_DELETE + "' відсутнє в TreeMap.");
        }
    }

    /**
     * Визначає найменший і найбільший ключі в TreeMap.
     * TreeMap реалізує SequencedMap (Java 21) і впорядкована за Willow.compareTo(),
     * тому перший і останній записи - це найменший і найбільший ключі; перебір не потрібен.
     */
    void findMinMaxKeyInTreeMap() {
        if (treeMap.isEmpty()) {
            System.out.println("TreeMap порожня: найменшого й найбільшого ключа немає.");
            return;
        }

        long timeStart = System.nanoTime();

        Willow minKey = treeMap.firstEntry().getKey();
        Willow maxKey = treeMap.lastEntry().getKey();

        PerformanceTracker.displayOperationTime(timeStart, "визначення найменшого й найбільшого ключа в TreeMap");

        System.out.println("Найменший ключ: " + minKey + ", найбільший ключ: " + maxKey);
    }

    /**
     * Додає новий запис до TreeMap.
     */
    void addEntryToTreeMap() {
        long timeStart = System.nanoTime();

        treeMap.put(KEY_TO_ADD, VALUE_TO_ADD);

        PerformanceTracker.displayOperationTime(timeStart, "додавання запису до TreeMap");

        System.out.println("Додано новий запис: верба='" + KEY_TO_ADD + "', місце зростання='" + VALUE_TO_ADD + "'");
    }

    /**
     * Видаляє запис з TreeMap за ключем.
     */
    void removeByKeyFromTreeMap() {
        long timeStart = System.nanoTime();

        String removedValue = treeMap.remove(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "видалення за ключем з TreeMap");

        if (removedValue != null) {
            System.out.println("Видалено запис з ключем '" + KEY_TO_SEARCH_AND_DELETE + "'. Місце зростання було: " + removedValue);
        } else {
            System.out.println("Ключ '" + KEY_TO_SEARCH_AND_DELETE + "' не знайдено для видалення.");
        }
    }

    /**
     * Видаляє записи з TreeMap за значенням.
     */
    void removeByValueFromTreeMap() {
        long timeStart = System.nanoTime();

        List<Willow> keysToRemove = new ArrayList<>();
        for (Map.Entry<Willow, String> entry : treeMap.entrySet()) {
            if (VALUE_TO_SEARCH_AND_DELETE.equals(entry.getValue())) {
                keysToRemove.add(entry.getKey());
            }
        }

        for (Willow key : keysToRemove) {
            treeMap.remove(key);
        }

        PerformanceTracker.displayOperationTime(timeStart, "видалення за значенням з TreeMap");

        System.out.println("Видалено " + keysToRemove.size() + " записів з місцем зростання '" + VALUE_TO_SEARCH_AND_DELETE + "'");
    }

    /**
     * Головний метод для запуску програми.
     */
    public static void main(String[] args) {
        // Початкові дані (ключ: Willow, значення: місце зростання).
        // Map.of() створює незмінну Map, тому з неї створюються копії, які можна змінювати.
        Map<Willow, String> willows = Map.of(
            new Willow("Верба плакуча", 6.5), "берег Дніпра",
            new Willow("Верба біла", 4.2), "берег Росі",
            new Willow("Верба козяча", 2.8), "берег Тясмину",
            new Willow("Верба плакуча", 8.1), "озеро Світязь",
            new Willow("Верба ламка", 3.9), "берег Дніпра",
            new Willow("Верба вавилонська", 7.4), "берег Десни",
            new Willow("Верба біла", 5.6), "берег Південного Бугу",
            new Willow("Верба пурпурова", 1.9), "берег Сули",
            new Willow("Верба корзинна", 2.3), "берег Ворскли",
            new Willow("Верба козяча", 3.1), "берег Інгульця"
        );

        Hashtable<Willow, String> hashtable = new Hashtable<>(willows);
        TreeMap<Willow, String> treeMap = new TreeMap<>(willows);

        // Створюємо об'єкт і виконуємо операції
        BasicDataOperationsUsingMap operations = new BasicDataOperationsUsingMap(hashtable, treeMap);
        operations.executeDataOperations();
    }
}
