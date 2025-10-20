import java.util.*;

 class Lab7Complete {

    // ===== ЗАДАНИЕ 1: Основные операции с коллекциями =====
    public static void task1() {
        System.out.println("=== Задание 1 ===");

        // a) Создайте массив из N чисел
        int n = 10;
        Integer[] array = new Integer[n];
        for (int i = 0; i < n; i++) {
            array[i] = (int) (Math.random() * 100);
        }
        System.out.println("a) Исходный массив: " + Arrays.toString(array));

        // b) На основе массива создайте список List
        List<Integer> list = new ArrayList<>(Arrays.asList(array));
        System.out.println("b) Список из массива: " + list);

        // c) Отсортируйте список в натуральном порядке
        Collections.sort(list);
        System.out.println("c) Отсортированный в натуральном порядке: " + list);

        // d) Отсортируйте список в обратном порядке
        Collections.sort(list, Collections.reverseOrder());
        System.out.println("d) Отсортированный в обратном порядке: " + list);

        // e) Перемешайте список
        Collections.shuffle(list);
        System.out.println("e) Перемешанный список: " + list);

        // f) Выполните циклический сдвиг на 1 элемент
        Collections.rotate(list, 1);
        System.out.println("f) После циклического сдвига на 1: " + list);

        // g) Оставьте в списке только уникальные элементы
        Set<Integer> uniqueSet = new LinkedHashSet<>(list);
        List<Integer> uniqueList = new ArrayList<>(uniqueSet);
        System.out.println("g) Только уникальные элементы: " + uniqueList);

        // h) Оставьте в списке только дублирующиеся элементы
        List<Integer> duplicates = new ArrayList<>();
        Set<Integer> seen = new HashSet<>();
        for (Integer num : list) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }
        System.out.println("h) Только дублирующиеся элементы: " + duplicates);

        // i) Из списка получите массив
        Integer[] newArray = list.toArray(new Integer[0]);
        System.out.println("i) Массив из списка: " + Arrays.toString(newArray));
    }

    // ===== ЗАДАНИЕ 2: Генератор простых чисел =====
    static class PrimesGenerator implements Iterator<Integer> {
        private int count;
        private int current = 2;
        private int generated = 0;

        public PrimesGenerator(int count) {
            this.count = count;
        }

        @Override
        public boolean hasNext() {
            return generated < count;
        }

        @Override
        public Integer next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            while (!isPrime(current)) {
                current++;
            }

            int prime = current;
            current++;
            generated++;
            return prime;
        }

        private boolean isPrime(int number) {
            if (number < 2) return false;
            if (number == 2) return true;
            if (number % 2 == 0) return false;

            for (int i = 3; i * i <= number; i += 2) {
                if (number % i == 0) {
                    return false;
                }
            }
            return true;
        }
    }

    public static void task2() {
        int n = 10;
        PrimesGenerator generator = new PrimesGenerator(n);

        List<Integer> primes = new ArrayList<>();
        while (generator.hasNext()) {
            primes.add(generator.next());
        }

        System.out.println("\n=== Задание 2 ===");
        System.out.println("Простые числа в прямом порядке: " + primes);

        List<Integer> reversed = new ArrayList<>(primes);
        Collections.reverse(reversed);
        System.out.println("Простые числа в обратном порядке: " + reversed);
    }

    // ===== ЗАДАНИЕ 3: Класс Human и компараторы =====
    static class Human implements Comparable<Human> {
        private String fName;
        private String lName;
        private int age;

        public Human(String fName, String lName, int age) {
            this.fName = fName;
            this.lName = lName;
            this.age = age;
        }

        public String getfName() { return fName; }
        public String getlName() { return lName; }
        public int getAge() { return age; }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Human human = (Human) obj;
            return age == human.age &&
                    Objects.equals(fName, human.fName) &&
                    Objects.equals(lName, human.lName);
        }

        @Override
        public int hashCode() {
            return Objects.hash(fName, lName, age);
        }

        @Override
        public int compareTo(Human o) {
            if (this.equals(o))
                return 0;
            int rez = fName.compareToIgnoreCase(o.getfName());
            if (rez != 0)
                return rez;
            rez = lName.compareToIgnoreCase(o.getlName());
            if (rez != 0)
                return rez;
            else
                return age - o.getAge();
        }

        @Override
        public String toString() {
            return fName + " " + lName + " (" + age + ")";
        }
    }

    static class HumanComparatorByLName implements Comparator<Human> {
        @Override
        public int compare(Human h1, Human h2) {
            return h1.getlName().compareToIgnoreCase(h2.getlName());
        }
    }

    public static void task3() {
        System.out.println("\n=== Задание 3 ===");

        // a) Создайте коллекцию на основе HashSet
        Set<Human> s = new HashSet<>();
        s.add(new Human("Алексей", "Кузнецов", 25));
        s.add(new Human("Дмитрий", "Волков", 30));
        s.add(new Human("Ольга", "Морозова", 22));
        s.add(new Human("Екатерина", "Новикова", 25));
        s.add(new Human("Сергей", "Павлов", 28));
        s.add(new Human("Анна", "Семенова", 35));
        s.add(new Human("Максим", "Федоров", 27));

        System.out.println("a) HashSet коллекция:");
        for (Human human : s) {
            System.out.println("  " + human);
        }

        // b) Создайте коллекцию LinkedHashSet на основе существующей коллекции s
        Set<Human> linkedHashSet = new LinkedHashSet<>(s);
        System.out.println("\nb) LinkedHashSet коллекция:");
        for (Human human : linkedHashSet) {
            System.out.println("  " + human);
        }

        // c) Создайте коллекцию TreeSet на основе существующей коллекции s
        Set<Human> treeSet = new TreeSet<>(s);
        System.out.println("\nc) TreeSet коллекция (сортировка по Comparable):");
        for (Human human : treeSet) {
            System.out.println("  " + human);
        }

        // d) Создайте пустую коллекцию TreeSet с компаратором HumanComparatorByLName
        Set<Human> treeSetByLName = new TreeSet<>(new HumanComparatorByLName());
        treeSetByLName.addAll(s);
        System.out.println("\nd) TreeSet с компаратором по фамилии:");
        for (Human human : treeSetByLName) {
            System.out.println("  " + human);
        }

        // e) Создайте пустую коллекцию TreeSet с анонимным компаратором по возрасту
        Set<Human> treeSetByAge = new TreeSet<>(new Comparator<Human>() {
            @Override
            public int compare(Human h1, Human h2) {
                return Integer.compare(h1.getAge(), h2.getAge());
            }
        });
        treeSetByAge.addAll(s);
        System.out.println("\ne) TreeSet с анонимным компаратором по возрасту:");
        for (Human human : treeSetByAge) {
            System.out.println("  " + human);
        }
    }

    // ===== ЗАДАНИЕ 4: Подсчет частоты слов =====
    public static void task4() {
        System.out.println("\n=== Задание 4 ===");

        String text = "The quick brown fox jumps over the lazy dog. " +
                "The quick brown fox is very quick and the lazy dog is very lazy. " +
                "Fox and dog are animals.";

        Map<String, Integer> wordFrequency = countWordFrequency(text);

        System.out.println("Частота встречаемости слов:");
        for (Map.Entry<String, Integer> entry : wordFrequency.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }
    }

    public static Map<String, Integer> countWordFrequency(String text) {
        Map<String, Integer> frequencyMap = new HashMap<>();

        // Разделяем текст на слова, учитывая только буквы и апострофы
        String[] words = text.split("[^a-zA-Z']+");

        for (String word : words) {
            if (!word.isEmpty()) {
                frequencyMap.put(word, frequencyMap.getOrDefault(word, 0) + 1);
            }
        }

        return frequencyMap;
    }

    // ===== ЗАДАНИЕ 5: Метод для обращения Map =====
    public static void task5() {
        System.out.println("\n=== Задание 5 ===");

        Map<String, Integer> originalMap = new HashMap<>();
        originalMap.put("one", 1);
        originalMap.put("two", 2);
        originalMap.put("three", 3);
        originalMap.put("another_one", 1);
        originalMap.put("another_two", 2);

        System.out.println("Исходная Map: " + originalMap);

        Map<Integer, Collection<String>> reversedMap = reverseMap(originalMap);
        System.out.println("Обращенная Map: " + reversedMap);
    }

    public static <K, V> Map<V, Collection<K>> reverseMap(Map<K, V> originalMap) {
        Map<V, Collection<K>> reversedMap = new HashMap<>();

        for (Map.Entry<K, V> entry : originalMap.entrySet()) {
            V value = entry.getValue();
            K key = entry.getKey();

            // Если значения еще нет в новой Map, создаем новую коллекцию
            if (!reversedMap.containsKey(value)) {
                reversedMap.put(value, new ArrayList<>());
            }

            // Добавляем ключ в коллекцию для данного значения
            reversedMap.get(value).add(key);
        }

        return reversedMap;
    }

    // ===== ГЛАВНЫЙ МЕТОД =====
    public static void main(String[] args) {
        System.out.println("ЛАБОРАТОРНАЯ РАБОТА 7: КОЛЛЕКЦИИ");
        System.out.println("================================\n");

        // Задание 1: Основные операции с коллекциями
        task1();

        // Задание 2: Генератор простых чисел
        task2();

        // Задание 3: Класс Human и компараторы
        task3();

        // Задание 4: Подсчет частоты слов
        task4();

        // Задание 5: Метод для обращения Map
        task5();
    }
}