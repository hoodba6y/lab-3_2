package ru.mokhov.birds;  // Пакет для классов птиц

// Класс кукушки (Задание 4)
public class Cuckoo extends Bird {

    // Конструктор кукушки
    public Cuckoo() {
        super("Кукушка");  // Вызываем конструктор родителя с именем "Кукушка"
    }

    // Реализация метода пения для кукушки
    @Override
    public void sing() {
        int count = (int) (Math.random() * 10) + 1; // Генерируем случайное число от 1 до 10
        for (int i = 0; i < count; i++) { // Повторяем count раз
            System.out.print("ку-ку "); // Выводим "ку-ку" с пробелом
        }
        System.out.println(); // Переходим на новую строку
    }
}