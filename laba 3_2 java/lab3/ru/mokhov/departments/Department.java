package ru.mokhov.departments;  // Пакет для классов отделов

import java.util.ArrayList; // Класс списка
import java.util.List; // Интерфейс списка

// Класс отдела (Задание 1.2 и 8)
public class Department {
    private String name; // Название отдела
    Employee manager; // Начальник отдела (package-private для задания 8)
    private List<Employee> employees;  // Список сотрудников отдела

    // Конструктор отдела
    public Department(String name) {
        this.name = name;  // Устанавливаем название
        this.employees = new ArrayList<>();  // Создаем пустой список сотрудников
    }

    // Геттер для названия отдела
    public String getName() {
        return name;  // Возвращаем название
    }

    // Геттер для начальника отдела
    public Employee getManager() {
        return manager;  // Возвращаем начальника
    }

    // Сеттер для начальника отдела с проверкой (Задание 1.2)
    public void setManager(Employee manager) {
        if (manager != null && manager.department != this) {  // Проверяем, что начальник работает в этом отделе
            throw new IllegalArgumentException("Начальник должен работать в этом отделе");  // Выбрасываем исключение
        }
        this.manager = manager;  // Устанавливаем начальника
    }

    // Метод для добавления сотрудника в отдел (package-private для задания 8)
    void addEmployee(Employee employee) {
        if (!employees.contains(employee)) {  // Проверяем, что сотрудника еще нет в списке
            employees.add(employee);  // Добавляем сотрудника в список
        }
    }

    // Геттер для списка сотрудников
    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);  // Возвращаем копию списка для безопасности
    }

    // Преобразование отдела в строку
    @Override
    public String toString() {
        return "Отдел: " + name + (manager != null ?  // Формируем строковое представление
                ", начальник: " + manager.getName() : ", начальник не назначен");
    }
}