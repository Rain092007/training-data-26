Практична робота №2 з дисципліни "Програмування мовою Java" — варіант Розпутного Богдана (КІ-26):

- Тип: `Duration`
- Дані: `list/Duration.data`
- List: `ArrayList`
- Set: `LinkedHashSet`
- Queue: `ConcurrentLinkedQueue`
- Точне значення для пошуку: `PT0H3M28S`
- Умова вибірки даних: пошук тривалостей, більших за 2 хвилини (PT2M)
- Параметри вибірки даних: threshold = PT2M

## Як запустити

```powershell
chcp 65001
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8

javac -encoding UTF-8 *.java
java BasicDataOperations "PT0H3M28S" "PT2M"
```

Перший аргумент — точне значення для пошуку, другий — поріг (вибираються тривалості, більші за нього).
Необов'язковий третій — шлях до файлу даних. Формат — ISO-8601 (PnDTnHnMn.nS), як у `list/Duration.data`.

Результати: `list/Duration.sorted.list.data`, `list/Duration.sorted.set.data`, `list/Duration.sorted.queue.data`.
