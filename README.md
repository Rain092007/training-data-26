Практична робота №4 "Функціональне програмування в Java" — Розпутній Богдан, КІ-26

Гілка lesson-4 = lesson-3 (Map, варіант 17) перенесена на lesson-2 (файли й колекції, варіант Duration).
Цикли, Arrays.sort(), Collections.sort()/min()/max() замінено конвеєрами Stream API.

## Програма BasicDataOperations (варіант ПР2)
- Тип: `Duration`, дані `list/Duration.data`
- List: `ArrayList`, Set: `LinkedHashSet`, Queue: `ConcurrentLinkedQueue`
- Точне значення: `PT0H3M28S`; умова вибірки: тривалості, більші за `PT2M`

## Програма BasicDataOperationsUsingMap (варіант 17 ПР3)
- Record `Willow` (вид `String species`, довжина гілок `Double branchLength`)
- Сортування: вид - за спаданням, довжина гілок - за зростанням
- Порівняння: `Hashtable` і `TreeMap`

## Запуск
```powershell
chcp 65001
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
javac -encoding UTF-8 *.java
java BasicDataOperations "PT0H3M28S" "PT2M"
java BasicDataOperationsUsingMap
```

Логи виконання - у звіті до практичної роботи №4.
