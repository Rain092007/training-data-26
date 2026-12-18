import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * Клас DataFileHandler управляє роботою з файлами даних Duration.
 */
public class DataFileHandler {
    /**
     * Завантажує масив об'єктів Duration з файлу (кодування UTF-8) за допомогою потоку рядків.
     *
     * @param filePath Шлях до файлу з даними.
     * @return Масив об'єктів Duration.
     */
    public static Duration[] loadArrayFromFile(String filePath) {
        try (BufferedReader fileReader = new BufferedReader(new FileReader(filePath, StandardCharsets.UTF_8))) {
            return fileReader.lines()
                    // видаляємо можливі невидимі символи та BOM
                    .map(currentLine -> currentLine.trim().replaceAll("^\\uFEFF", ""))
                    // пропускаємо порожні рядки
                    .filter(currentLine -> !currentLine.isEmpty())
                    // перетворюємо рядок на значення Duration (помилка формату - DateTimeParseException)
                    .map(Duration::parse)
                    // збираємо елементи потоку в масив
                    .toArray(Duration[]::new);
        } catch (IOException ioException) {
            throw new java.io.UncheckedIOException("Не вдалося прочитати " + filePath, ioException);
        }
    }

    /**
     * Зберігає масив об'єктів Duration у файл (кодування UTF-8).
     *
     * @param valueArray Масив об'єктів Duration.
     * @param filePath Шлях до файлу для збереження.
     */
    public static void writeArrayToFile(Duration[] valueArray, String filePath) {
        try (BufferedWriter fileWriter = new BufferedWriter(new FileWriter(filePath, StandardCharsets.UTF_8))) {
            // перетворюємо кожне значення на рядок і з'єднуємо рядки розділювачем
            String content = Arrays.stream(valueArray)
                    .map(Duration::toString)
                    .collect(Collectors.joining(System.lineSeparator()));
            fileWriter.write(content);
            // для порожнього масиву файл лишається порожнім
            if (valueArray.length > 0) {
                fileWriter.newLine();
            }
        } catch (IOException ioException) {
            throw new java.io.UncheckedIOException("Не вдалося записати " + filePath, ioException);
        }
    }
}
