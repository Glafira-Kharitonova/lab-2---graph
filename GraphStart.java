import java.util.NoSuchElementException;

/**
 * Cписок на основе массива
 */
class CustomList<T> {
    private static final int INITIAL_CAPACITY = 10;
    private Object[] elements;
    private int size;
    public CustomList() {
        this.elements = new Object[INITIAL_CAPACITY];
        this.size = 0;
    }
    /**
     * Добавление элемента в список
     */
    public void add(T element) {
        ensureCapacity();
        elements[size++] = element;
    }
    /**
     * Получение элемента по индексу
     */
    @SuppressWarnings("unchecked")
    public T get(int index) {
        checkIndex(index);
        return (T) elements[index];
    }
    /**
     * Удаление элемента по индексу
     */
    @SuppressWarnings("unchecked")
    public T remove(int index) {
        checkIndex(index);
        T removedElement = (T) elements[index];
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[--size] = null; // Помогаем GC
        return removedElement;
    }
    /**
     * Размер списка
     */
    public int size() {
        return size;
    }
    private void ensureCapacity() {
        if (size == elements.length) {
            int newCapacity = elements.length * 2;
            Object[] newElements = new Object[newCapacity];
            System.arraycopy(elements, 0, newElements, 0, size);
            elements = newElements;
        }
    }
    /**
     * Проверка корректности индекса
     */
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(elements[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}

/**
 * На основе массива
 */
class CustomSet<T> {
    private static final int INITIAL_CAPACITY = 10;
    private Object[] elements;
    private int size;

    public CustomSet() {
        this.elements = new Object[INITIAL_CAPACITY];
        this.size = 0;
    }
    /**
     * Добавление элемента в множество
     */
    public boolean add(T element) {
        if (contains(element)) {
            return false;
        }

        ensureCapacity();
        elements[size++] = element;
        return true;
    }
    /**
     * Проверка наличия элемента
     */
    public boolean contains(T element) {
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(element)) {
                return true;
            }
        }
        return false;
    }
    /**
     * Обеспечение достаточной емкости
     */
    private void ensureCapacity() {
        if (size == elements.length) {
            int newCapacity = elements.length * 2;
            Object[] newElements = new Object[newCapacity];
            System.arraycopy(elements, 0, newElements, 0, size);
            elements = newElements;
        }
    }
}

/**
 * Очередь на основе массива
 */
class CustomQueue<T> {
    private static final int INITIAL_CAPACITY = 10;
    private Object[] elements;
    private int head;
    private int tail;
    private int size;

    public CustomQueue() {
        this.elements = new Object[INITIAL_CAPACITY];
        this.head = 0;
        this.tail = 0;
        this.size = 0;
    }
    /**
     * Добавление элемента в очередь
     */
    public void offer(T element) {
        ensureCapacity();
        elements[tail] = element;
        tail = (tail + 1) % elements.length;
        size++;
    }
    /**
     * Извлечение элемента из очереди
     */
    @SuppressWarnings("unchecked")
    public T poll() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        T element = (T) elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return element;
    }
    /**
     * Проверка на пустоту
     */
    public boolean isEmpty() {
        return size == 0;
    }
    private void ensureCapacity() {
        if (size == elements.length) {
            int newCapacity = elements.length * 2;
            Object[] newElements = new Object[newCapacity];

            for (int i = 0; i < size; i++) {
                newElements[i] = elements[(head + i) % elements.length];
            }

            elements = newElements;
            head = 0;
            tail = size;
        }
    }
}

/**
 * Map на основе массива
 */
class CustomMap<K, V> {
    private static final int INITIAL_CAPACITY = 10;
    /**
     * Внутренний класс для хранения пар ключ-значение
     */
    private static class Entry<K, V> {
        K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private Entry<K, V>[] entries;
    private int size;

    @SuppressWarnings("unchecked")
    public CustomMap() {
        this.entries = (CustomMap.Entry<K, V>[]) new CustomMap.Entry[INITIAL_CAPACITY];
        this.size = 0;
    }

    /**
     * Добавление пары ключ-значение
     */
    public void put(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }

        // Проверяем, существует ли уже ключ
        for (int i = 0; i < size; i++) {
            if (entries[i].key.equals(key)) {
                entries[i].value = value;
                return;
            }
        }

        // Добавляем новую запись
        ensureCapacity();
        entries[size++] = new Entry<>(key, value);
    }
    /**
     * Получение значения по ключу
     */
    public V get(K key) {
        for (int i = 0; i < size; i++) {
            if (entries[i].key.equals(key)) {
                return entries[i].value;
            }
        }
        return null;
    }
    /**
     * Проверка наличия ключа
     */
    public boolean containsKey(K key) {
        for (int i = 0; i < size; i++) {
            if (entries[i].key.equals(key)) {
                return true;
            }
        }
        return false;
    }
    /**
     * Удаление по ключу
     */
    public V remove(K key) {
        for (int i = 0; i < size; i++) {
            if (entries[i].key.equals(key)) {
                V removedValue = entries[i].value;

                for (int j = i; j < size - 1; j++) {
                    entries[j] = entries[j + 1];
                }
                entries[--size] = null;
                return removedValue;
            }
        }
        return null;
    }
    /**
     * Получение ключей
     */
    public CustomList<K> keySet() {
        CustomList<K> keys = new CustomList<>();
        for (int i = 0; i < size; i++) {
            keys.add( entries[i].key);
        }
        return keys;
    }
    /**
     * Обеспечение достаточной емкости
     */
    @SuppressWarnings("unchecked")
    private void ensureCapacity() {
        if (size == entries.length) {
            int newCapacity = entries.length * 2;
            Entry<K, V>[] newEntries = (Entry<K, V>[]) new Entry[newCapacity];
            System.arraycopy(entries, 0, newEntries, 0, size);
            entries = newEntries;
        }
    }
}

/**
 * Класс для представления ориентированного или неориентированного графа
 * @param <V> тип данных вершин графа
 */
class Graph<V> {
    private final CustomMap<V, CustomList<Edge<V>>> adjacencyList;
    private final boolean isDirected;

    /**
     * Внутренний класс для представления ребра графа
     */
    private static class Edge<V> {
        V destination;
        int weight;

        Edge(V destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Edge<?> edge = (Edge<?>) obj;
            return destination.equals(edge.destination);
        }
    }

    /**
     * Конструктор графа
     * @param isDirected true - ориентированный граф, false - неориентированный
     */
    public Graph(boolean isDirected) {
        this.adjacencyList = new CustomMap<>();
        this.isDirected = isDirected;
    }

    /**
     * Добавление вершины в граф
     * @param v вершина для добавления
     */
    public void addVertex(V v) {
        if (v == null) {
            throw new IllegalArgumentException("Вершина не может быть null");
        }
        if (adjacencyList.containsKey(v)) {
            return;
        }
        adjacencyList.put(v, new CustomList<>());
    }

    /**
     * Добавление ребра между вершинами
     * @param from начальная вершина
     * @param to конечная вершина
     * @param weight вес ребра
     */
    public void addEdge(V from, V to, int weight) {
        validateVerticesExist(from, to);

        // Добавляем ребро from -> to
        CustomList<Edge<V>> edgesFrom = adjacencyList.get(from);
        Edge<V> edge = new Edge<>(to, weight);

        // Удаляем существующее ребро, если оно есть (обновляем вес)
        removeEdgeFromList(edgesFrom, edge);
        edgesFrom.add(edge);

        // Если граф неориентированный, добавляем обратное ребро
        if (!isDirected) {
            CustomList<Edge<V>> edgesTo = adjacencyList.get(to);
            Edge<V> reverseEdge = new Edge<>(from, weight);
            removeEdgeFromList(edgesTo, reverseEdge);
            edgesTo.add(reverseEdge);
        }
    }

    /**
     * Удаление ребра из списка ребер
     */
    private void removeEdgeFromList(CustomList<Edge<V>> edges, Edge<V> edgeToRemove) {
        for (int i = 0; i < edges.size(); i++) {
            if (edges.get(i).equals(edgeToRemove)) {
                edges.remove(i);
                break;
            }
        }
    }

    /**
     * Удаление вершины из графа
     * @param v вершина для удаления
     */
    public void removeVertex(V v) {
        if (!adjacencyList.containsKey(v)) {
            throw new IllegalArgumentException("Вершина " + v + " не существует в графе");
        }

        // Удаляем все ребра, ведущие к этой вершине
        CustomList<V> vertices = adjacencyList.keySet();
        for (int i = 0; i < vertices.size(); i++) {
            V vertex = vertices.get(i);
            if (!vertex.equals(v)) {
                removeEdgesToVertex(adjacencyList.get(vertex), v);
            }
        }

        // Удаляем саму вершину
        adjacencyList.remove(v);
    }

    /**
     * Удаление всех ребер, ведущих к указанной вершине
     */
    private void removeEdgesToVertex(CustomList<Edge<V>> edges, V targetVertex) {
        for (int i = edges.size() - 1; i >= 0; i--) {
            if (edges.get(i).destination.equals(targetVertex)) {
                edges.remove(i);
            }
        }
    }

    /**
     * Удаление ребра между вершинами
     * @param from начальная вершина
     * @param to конечная вершина
     */
    public void removeEdge(V from, V to) {
        validateVerticesExist(from, to);

        // Удаляем ребро from -> to
        CustomList<Edge<V>> edgesFrom = adjacencyList.get(from);
        removeEdgeToVertex(edgesFrom, to);

        // Если граф неориентированный, удаляем обратное ребро
        if (!isDirected) {
            CustomList<Edge<V>> edgesTo = adjacencyList.get(to);
            removeEdgeToVertex(edgesTo, from);
        }
    }

    /**
     * Удаление ребра к конкретной вершине
     */
    private void removeEdgeToVertex(CustomList<Edge<V>> edges, V targetVertex) {
        for (int i = edges.size() - 1; i >= 0; i--) {
            if (edges.get(i).destination.equals(targetVertex)) {
                edges.remove(i);
                break;
            }
        }
    }

    /**
     * Получение списка смежных вершин
     * @param v вершина, для которой ищем смежные
     * @return список смежных вершин
     */
    public CustomList<V> getAdjacent(V v) {
        if (!adjacencyList.containsKey(v)) {
            throw new IllegalArgumentException("Вершина " + v + " не существует в графе");
        }

        CustomList<V> adjacentVertices = new CustomList<>();
        CustomList<Edge<V>> edges = adjacencyList.get(v);

        for (int i = 0; i < edges.size(); i++) {
            adjacentVertices.add(edges.get(i).destination);
        }

        return adjacentVertices;
    }

    /**
     * Обход графа в глубину (DFS)
     * @param start начальная вершина для обхода
     * @return список вершин в порядке посещения
     */
    public CustomList<V> dfs(V start) {
        validateVertexExists(start);

        CustomList<V> result = new CustomList<>();
        CustomSet<V> visited = new CustomSet<>();
        dfsRecursive(start, visited, result);
        return result;
    }

    /**
     * Рекурсивный метод для DFS
     */
    private void dfsRecursive(V current, CustomSet<V> visited, CustomList<V> result) {
        visited.add(current);
        result.add(current);

        CustomList<Edge<V>> edges = adjacencyList.get(current);
        for (int i = 0; i < edges.size(); i++) {
            V neighbor = edges.get(i).destination;
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor, visited, result);
            }
        }
    }

    /**
     * Обход графа в ширину (BFS)
     * @param start начальная вершина для обхода
     * @return список вершин в порядке посещения
     */
    public CustomList<V> bfs(V start) {
        validateVertexExists(start);

        CustomList<V> result = new CustomList<>();
        CustomSet<V> visited = new CustomSet<>();
        CustomQueue<V> queue = new CustomQueue<>();

        visited.add(start);
        queue.offer(start);

        while (!queue.isEmpty()) {
            V current = queue.poll();
            result.add(current);

            CustomList<Edge<V>> edges = adjacencyList.get(current);
            for (int i = 0; i < edges.size(); i++) {
                V neighbor = edges.get(i).destination;
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }

        return result;
    }
    /**
     * Проверка существования вершины
     * @param v вершина для проверки
     */
    private void validateVertexExists(V v) {
        if (!adjacencyList.containsKey(v)) {
            throw new IllegalArgumentException("Вершина " + v + " не существует в графе");
        }
    }

    /**
     * Проверка существования обеих вершин
     */
    private void validateVerticesExist(V from, V to) {
        validateVertexExists(from);
        validateVertexExists(to);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Graph (").append(isDirected ? "directed" : "undirected").append("):\n");

        CustomList<V> vertices = adjacencyList.keySet();
        for (int i = 0; i < vertices.size(); i++) {
            V vertex = vertices.get(i);
            sb.append(vertex).append(" -> ");

            CustomList<Edge<V>> edges = adjacencyList.get(vertex);
            for (int j = 0; j < edges.size(); j++) {
                Edge<V> edge = edges.get(j);
                sb.append(edge.destination).append("(").append(edge.weight).append(") ");
            }
            sb.append("\n");
        }

        return sb.toString();
    }
}

/**
 * Класс для взаимодействия с пользователем
 */
class GraphUserInterface {
    private java.util.Scanner scanner;
    private Graph<Integer> graph;

    public GraphUserInterface() {
        this.scanner = new java.util.Scanner(System.in);
    }

    /**
     * Запуск пользовательского интерфейса
     */
    public void start() {
        System.out.println("РАБОТА С ГРАФАМИ");

        // Выбор типа графа
        boolean isDirected = selectGraphType();

        // Выбор начального графа
        selectInitialGraph(isDirected);

        // Основной цикл меню
        boolean running = true;
        while (running) {
            printMenu();
            int choice = getIntInput("Выберите действие: ");

            switch (choice) {
                case 1:
                    addVertex();
                    break;
                case 2:
                    addEdge();
                    break;
                case 3:
                    removeVertex();
                    break;
                case 4:
                    removeEdge();
                    break;
                case 5:
                    showAdjacent();
                    break;
                case 6:
                    performDFS();
                    break;
                case 7:
                    performBFS();
                    break;
                case 8:
                    showGraph();
                    break;
                case 0:
                    running = false;
                    System.out.println("Выход из программы.");
                    break;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }

        scanner.close();
    }

    /**
     * Выбор типа графа
     */
    private boolean selectGraphType() {
        System.out.println("\nВыберите тип графа:");
        System.out.println("1 - Ориентированный");
        System.out.println("2 - Неориентированный");

        int choice;
        do {
            choice = getIntInput("Ваш выбор (1-2): ");
        } while (choice != 1 && choice != 2);

        boolean isDirected = (choice == 1);
        System.out.println("Создан " + (isDirected ? "ориентированный" : "неориентированный") + " граф");
        return isDirected;
    }

    /**
     * Выбор начального графа
     */
    private void selectInitialGraph(boolean isDirected) {
        System.out.println("\nВыберите начальный граф:");
        System.out.println("1 - Пустой граф");
        System.out.println("2 - Пример графа по умолчанию");

        int choice;
        do {
            choice = getIntInput("Ваш выбор (1-2): ");
        } while (choice != 1 && choice != 2);

        if (choice == 1) {
            graph = new Graph<>(isDirected);
            System.out.println("Создан пустой граф");
        } else {
            graph = createDefaultGraph(isDirected);
            System.out.println("Создан граф по умолчанию");
        }
    }

    /**
     * Создание графа по умолчанию для демонстрации
     */
    private Graph<Integer> createDefaultGraph(boolean isDirected) {
        Graph<Integer> defaultGraph = new Graph<>(isDirected);

        for (int i = 1; i <= 6; i++) {
            defaultGraph.addVertex(i);
        }
        // Добавляем ребра
        defaultGraph.addEdge(1, 2, 1);
        defaultGraph.addEdge(1, 3, 1);
        defaultGraph.addEdge(2, 4, 1);
        defaultGraph.addEdge(2, 5, 1);
        defaultGraph.addEdge(3, 6, 1);
        defaultGraph.addEdge(4, 5, 1);
        return defaultGraph;
    }
    /**
     * Вывод меню действий
     */
    private void printMenu() {
        System.out.println("\nМЕНЮ:");
        System.out.println("1 - Добавить вершину");
        System.out.println("2 - Добавить ребро");
        System.out.println("3 - Удалить вершину");
        System.out.println("4 - Удалить ребро");
        System.out.println("5 - Показать смежные вершины");
        System.out.println("6 - Обход в глубину (DFS)");
        System.out.println("7 - Обход в ширину (BFS)");
        System.out.println("8 - Показать граф");
        System.out.println("0 - Выход");
    }
    /**
     * Добавление вершины
     */
    private void addVertex() {
        int vertex = getIntInput("Введите номер вершины: ");
        try {
            graph.addVertex(vertex);
            System.out.println("Вершина " + vertex + " добавлена");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
    /**
     * Добавление ребра
     */
    private void addEdge() {
        int from = getIntInput("Введите начальную вершину: ");
        int to = getIntInput("Введите конечную вершину: ");
        int weight = getIntInput("Введите вес ребра: ");

        try {
            graph.addEdge(from, to, weight);
            System.out.println("Ребро " + from + " -> " + to + " (вес: " + weight + ") добавлено");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
    /**
     * Удаление вершины
     */
    private void removeVertex() {
        int vertex = getIntInput("Введите номер вершины для удаления: ");
        try {
            graph.removeVertex(vertex);
            System.out.println("Вершина " + vertex + " удалена");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
    /**
     * Удаление ребра
     */
    private void removeEdge() {
        int from = getIntInput("Введите начальную вершину: ");
        int to = getIntInput("Введите конечную вершину: ");

        try {
            graph.removeEdge(from, to);
            System.out.println("Ребро " + from + " -> " + to + " удалено");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
    /**
     * Показать смежные вершины
     */
    private void showAdjacent() {
        int vertex = getIntInput("Введите вершину: ");
        try {
            CustomList<Integer> adjacent = graph.getAdjacent(vertex);
            System.out.println("Смежные с " + vertex + ": " + adjacent);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
    /**
     * Выполнить обход в глубину
     */
    private void performDFS() {
        int start = getIntInput("Введите начальную вершину для DFS: ");
        try {
            CustomList<Integer> result = graph.dfs(start);
            System.out.println("DFS результат: " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
    /**
     * Выполнить обход в ширину
     */
    private void performBFS() {
        int start = getIntInput("Введите начальную вершину для BFS: ");
        try {
            CustomList<Integer> result = graph.bfs(start);
            System.out.println("BFS результат: " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
    /**
     * Показать текущий граф
     */
    private void showGraph() {
        System.out.println("\nТекущий граф:");
        System.out.println(graph);
    }
    /**
     * Ввод целого числа с проверкой
     */
    private int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число");
            }
        }
    }
}

/**
 * Класс для запуска программы
 */
public class GraphStart {
    public static void main(String[] args) {
        GraphUserInterface ui = new GraphUserInterface();
        ui.start();
    }
}