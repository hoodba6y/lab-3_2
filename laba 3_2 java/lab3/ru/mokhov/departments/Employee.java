package ru.mokhov.departments;  // Пакет для классов сотрудников

import java.util.List;  // Импорт интерфейса списка

// Класс сотрудника (Задание 1.2 и 8)
public class Employee {
    private String name;  // Имя сотрудника
    Department department;  // Отдел сотрудника (package-private для задания 8)

    // Конструктор сотрудника
    public Employee(String name, Department department) {
        this.name = name;  // Устанавливаем имя
        this.department = department;  // Устанавливаем отдел
        department.addEmployee(this);  // Автоматически добавляем сотрудника в отдел
    }

    // Геттер для имени сотрудника
    public String getName() {
        return name;  // Возвращаем имя
    }

    // Геттер для отдела сотрудника
    public Department getDepartment() {
        return department;  // Возвращаем отдел
    }

    // Преобразование сотрудника в строку
    @Override
    public String toString() {
        if (department.manager == this) {  // Проверяем, является ли сотрудник начальником
            return name + " начальник отдела " + department.getName();  // Формат для начальника
        } else {
            return name + " работает в отделе " + department.getName() +  // Формат для обычного сотрудника
                    ", начальник которого " + department.manager.getName();
        }
    }

    // Метод для получения списка всех сотрудников отдела
    public List<Employee> getDepartmentEmployees() {
        return department.getEmployees();  // Делегируем запрос отделу
    }
}