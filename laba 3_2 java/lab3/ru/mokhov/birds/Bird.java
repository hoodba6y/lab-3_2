package ru.mokhov.birds;  // Пакет для классов птиц

// Абстрактный класс птицы (Задание 4)
public abstract class Bird {
    protected String name;  // Имя птицы

    // Конструктор птицы
    public Bird(String name) {
        this.name = name;  // Устанавливаем имя
    }

    // Геттер для имени птицы
    public String getName() {
        return name;  // Возвращаем имя
    }

    // Абстрактный метод пения
    public abstract void sing();

    // Преобразование птицы в строку
    @Override
    public String toString() {
        return name; // Возвращаем имя птицы
    }
}