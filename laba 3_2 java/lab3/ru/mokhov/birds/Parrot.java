package ru.mokhov.birds;  // Пакет для классов птиц

// Класс попугая (Задание 4)
public class Parrot extends Bird {
    private String text; // Текст, который знает попугай

    // Конструктор попугая
    public Parrot(String text) {
        super("Попугай");  // Вызываем конструктор родителя с именем "Попугай"
        if (text == null || text.trim().isEmpty()) { // Проверяем, что текст не пустой
            throw new IllegalArgumentException("Текст для попугая не может быть пустым"); // Выбрасываем исключение
        }
        this.text = text; // Устанавливаем текст
    }

    // Реализация метода пения для попугая
    @Override
    public void sing() {
        int n = (int) (Math.random() * text.length()) + 1;  // Генерируем случайное число от 1 до длины текста
        System.out.println(text.substring(0, n)); // Выводим первые n символов текста
    }
}