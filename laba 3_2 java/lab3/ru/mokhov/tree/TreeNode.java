package ru.mokhov.tree;  // Пакет для класса дерева

// Класс бинарного дерева (Задание 2)
public class TreeNode {
    private Integer value; // Значение узла
    private TreeNode parent; // Родительский узел
    private TreeNode left; // Левый потомок
    private TreeNode right; // Правый потомок

    // Конструктор без аргументов
    public TreeNode() {
        // Пустой конструктор
    }

    // Метод для добавления значения в дерево
    public void addValue(int newValue) {
        if (value == null) { // Если у текущего узла нет значения
            value = newValue; // Устанавливаем значение
            return; // Завершаем работу
        }

        if (newValue > value) { // Если новое значение больше текущего
            if (right == null) { // Если правого потомка нет
                right = new TreeNode(); // Создаем правого потомка
                right.parent = this; // Устанавливаем родителя
            }
            right.addValue(newValue);  // Добавляем значение в правого потомка
        } else {  // Если новое значение меньше или равно текущему
            if (left == null) {  // Если левого потомка нет
                left = new TreeNode();  // Создаем левого потомка
                left.parent = this;  // Устанавливаем родителя
            }
            left.addValue(newValue);  // Добавляем значение в левого потомка
        }
    }

    // Метод для удаления значения
    public void removeValue(int valueToRemove) {
        TreeNode nodeToRemove = findNode(valueToRemove); // Находим узел с значением
        if (nodeToRemove == null) return; // Если узел не найден, выходим
        nodeToRemove.value = null; // Обнуляем значение (упрощенное удаление)
    }

    // Вспомогательный метод для поиска узла с заданным значением
    private TreeNode findNode(int searchValue) {
        if (value == null) return null; // Если значение отсутствует, возвращаем null

        if (value == searchValue) return this; // Если значение найдено, возвращаем текущий узел

        if (searchValue > value) { // Если искомое значение больше
            return right != null ? right.findNode(searchValue) : null; // Ищем в правом потомке
        } else {  // Если искомое значение меньше
            return left != null ? left.findNode(searchValue) : null; // Ищем в левом потомке
        }
    }

    // Метод для проверки наличия значения в дереве
    public boolean containsValue(int searchValue) {
        if (value == null) return false; // Если значение отсутствует, возвращаем false

        if (value == searchValue) return true; // Если значение найдено, возвращаем true

        if (searchValue > value) {  // Если искомое значение больше
            return right != null && right.containsValue(searchValue);  // Ищем в правом потомке
        } else {  // Если искомое значение меньше
            return left != null && left.containsValue(searchValue);  // Ищем в левом потомке
        }
    }

    // Метод для левостороннего обхода в глубину
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(); // Создаем строитель строк
        inOrderTraversal(sb); // Выполняем обход дерева
        return sb.toString().trim(); // Возвращаем результат обхода
    }

    // Вспомогательный метод для левостороннего обхода
    private void inOrderTraversal(StringBuilder sb) {
        if (left != null) {  // Если есть левый потомок
            left.inOrderTraversal(sb);  // Обходим левого потомка
        }

        if (value != null) {  // Если значение существует
            if (sb.length() > 0) sb.append(" ");  // Добавляем пробел, если уже есть текст
            sb.append(value);  // Добавляем значение
        }

        if (right != null) {  // Если есть правый потомок
            right.inOrderTraversal(sb);  // Обходим правого потомка
        }
    }
}