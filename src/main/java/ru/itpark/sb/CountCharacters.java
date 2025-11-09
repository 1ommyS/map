package ru.itpark.sb;

import java.util.HashMap;

/*
класс который говорит сколько раз буковка встречается в тексте
 */
public class CountCharacters {
    static String text = """
            В Java Collections Framework (JCF) сложность операций с коллекциями разных типов (списками, множествами, картами, очередями) отличается. Это связано с особенностями реализаций интерфейсов, которые определяют типы коллекций. Ниже приведены примеры сложностей для разных типов коллекций. learn-it-university.comstruchkov.devwiki.rakovets.by
            Lists (списки)
                ArrayList. Доступ к элементу по индексу выполняется за O(1) — моментально, независимо от размера списка. Однако вставка или удаление элемента в середине требует сдвига всех последующих элементов, что для больших списков может быть затратно (O(n)).
                LinkedList. Вставка и удаление в середине происходят быстро (O(1)), но только если уже известна позиция — иначе придётся пройти по цепочке до нужного места (O(n)). Доступ к произвольному элементу тоже требует прохода по списку.
             kurshub.rusky.pro
            Sets (множества)
                HashSet. Операции add(), remove(), contains() и size() выполняются за константное время — O(1) благодаря внутренней реализации на основе хэш-таблицы. habr.comblog.duyidong.com
                TreeSet. Временная сложность базовых операций add(), remove(), contains() — O(log(n)) благодаря структуре дерева. learn-it-university.comhabr.com
            Maps (карты)
                HashMap. Вставка, получение и удаление — O(1) в среднем случае. Однако плохо спроектированная хеш-функция может ухудшить производительность до O(n).
                TreeMap. Вставка, получение и удаление — O(log n) благодаря структуре дерева.
             kurshub.rusky.pro
            Queues (очереди)
                PriorityQueue. Сложность операций получения элементов (peek, element, size) — O(1), операций вставки и извлечения (offer, poll, remove(), add) — O(log(n)). Сложность операций доступа к конкретному элементу (remove(Object), contains(Object)) — O(n).
                ArrayDeque. Сложность операций добавления и извлечения элементов в оба конца очереди — O(1), сложность операций для работы с конкретным элементом (remove(Object), contains, iterator.remove()) — O(n).
             fors.ru
            Важно не полагаться только на теоретическую сложность — в реальном мире многое зависит от конкретных сценариев использования, размера данных и особенностей JVM. Например, для небольших списков разница между ArrayList и LinkedList может быть несущественной или даже противоположной теоретическим ожиданиям из-за лучшей локальности кэша у ArrayList.\s
            """;

    public static void main(String[] args) {
        HashMap<Character, Integer> charactersCount = new HashMap<>();

        for (char c : text.toLowerCase().toCharArray()) {
            if (charactersCount.containsKey(c)) {
                // кладем в мапу по этому же ключу значение равное старое + 1
                charactersCount.put(c, charactersCount.get(c) + 1);
            } else {
                charactersCount.put(c, 1);
            }
        }

        for (var entry : charactersCount.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // nums = [2,7,11,15], target = 9.
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        for (int i = 0; i < nums.length; i++) {
            int ostatok = target - nums[i];

            if (map.containsKey(ostatok)) {
                System.out.println(ostatok + ":" + nums[i]);
            } else {
                map.put(nums[i], 1);
            }
        }
    }
}
