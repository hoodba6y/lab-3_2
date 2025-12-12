package ru.mokhov.birds; // Пакет для классов птиц

// Класс воробья
public class Sparrow extends Bird {

    // Конструктор воробья
    public Sparrow() {
        super("Воробей"); // Вызываем конструктор родителя с именем "Воробей"
    }

    // Реализация метода пения для воробья
    @Override
    public void sing() {
        System.out.println("чырык"); // Воробей издает звук "чырык"
    }
}