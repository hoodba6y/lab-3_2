package ru.mokhov.main;  // Пакет для главного класса

import ru.mokhov.time.Time;
import ru.mokhov.departments.Department;
import ru.mokhov.departments.Employee;
import ru.mokhov.tree.TreeNode;
import ru.mokhov.birds.Bird;
import ru.mokhov.birds.Sparrow;
import ru.mokhov.birds.Cuckoo;
import ru.mokhov.birds.Parrot;

import java.util.Scanner; // Класс для ввода данных
import java.util.List; // Интерфейс списка
import java.util.ArrayList;  // Класс списка

// Интерфейс для заданий 5 и 7.2
interface BirdMarket {
    void makeBirdsSing(List<Bird> birds);  // Метод для демонстрации пения птиц
}

// Класс, реализующий интерфейс BirdMarket
class BirdMarketImpl implements BirdMarket {
    // Реализация метода из интерфейса (Задание 5)
    @Override
    public void makeBirdsSing(List<Bird> birds) {
        System.out.println("\nПТИЧИЙ ХОР "); // Заголовок вывода
        for (Bird bird : birds) {  // Перебираем всех птиц в списке
            System.out.print(bird.getName() + " поет: ");  // Выводим имя птицы
            bird.sing(); // Вызываем метод пения (полиморфизм)
        }
    }
}

// Главный класс программы
public class Main {
    private static Scanner scanner = new Scanner(System.in); // Создаем сканер для ввода данных

    // Метод для возведения в степень (Задание 7.3)
    public static double power(String xStr, String yStr) {
        int x = Integer.parseInt(xStr); // Преобразуем первую строку в число
        int y = Integer.parseInt(yStr); // Преобразуем вторую строку в число
        return Math.pow(x, y); // Возвращаем результат возведения в степень
    }

    // Метод для безопасного ввода целого числа
    public static int getIntInput(String prompt) {
        while (true) { // Бесконечный цикл до получения правильного ввода
            System.out.print(prompt); // Выводим подсказку
            try {
                return Integer.parseInt(scanner.nextLine());  // Пробуем преобразовать ввод в число
            } catch (NumberFormatException e) {  // Если ввод не число
                System.out.println("Ошибка! Пожалуйста, введите целое число.");  // Сообщение об ошибке
            }
        }
    }

    // Метод для безопасного ввода строки
    public static String getStringInput(String prompt) {
        System.out.print(prompt);  // Выводим подсказку
        return scanner.nextLine();  // Возвращаем введенную строку
    }

    // Главный метод программы
    public static void main(String[] args) {
        System.out.println("ЛАБОРАТОРНАЯ РАБОТА \n");  // Заголовок программы

        // Задание 1.1 - Демонстрация времени с инкапсуляцией
        System.out.println("Задание 1.1 - Время с инкапсуляцией");
        try {
            Time time1 = new Time(10);  // Создаем время из 10 секунд
            Time time2 = new Time(100000);  // Создаем время из 100000 секунд (больше 24 часов)
            Time time3 = new Time(2, 3, 5); // Создаем время из часов, минут, секунд

            System.out.println("10 секунд: " + time1); // Выводим первое время
            System.out.println("100000 секунд: " + time2); // Выводим второе время (должно быть корректным)
            System.out.println("2:3:5: " + time3); // Выводим третье время

        } catch (IllegalArgumentException e) { // Ловим исключения
            System.out.println("Ошибка времени: " + e.getMessage());  // Выводим сообщение об ошибке
        }

        // Задание 1.2. Отделы с проверками
        System.out.println("\nЗадание 1.2 - Отделы с проверками");
        try {
            Department itDepartment = new Department("IT");  // Создаем отдел IT
            Employee petrov = new Employee("Петров", itDepartment);  // Создаем сотрудника Петрова
            Employee kozlov = new Employee("Козлов", itDepartment);  // Создаем сотрудника Козлова

            itDepartment.setManager(kozlov); // Назначаем Козлова начальником (корректно)
            System.out.println(petrov); // Выводим информацию о Петрове
            System.out.println(kozlov); // Выводим информацию о Козлове

        } catch (IllegalArgumentException e) { // Ловим исключения
            System.out.println("Ошибка отдела: " + e.getMessage()); // Выводим сообщение об ошибке
        }

        // Задание 2. Бинарное дерево
        System.out.println("\nЗадание 2 - Бинарное дерево");
        TreeNode tree = new TreeNode(); // Создаем пустое бинарное дерево
        int[] values = {3, 5, 4, 7, 1, 2}; // Массив значений для добавления в дерево
        for (int value : values) { // Перебираем все значения
            tree.addValue(value); // Добавляем каждое значение в дерево
        }
        System.out.println("Дерево (левосторонний обход): " + tree); // Выводим дерево
        System.out.println("Содержит 4: " + tree.containsValue(4)); // Проверяем наличие значения 4
        System.out.println("Содержит 10: " + tree.containsValue(10)); // Проверяем наличие значения 10

        // Задание 4 и 5. Птицы и полиморфизм с использованием интерфейса
        System.out.println("\nЗадание 4 и 5 - Птицы (демонстрация работы интерфейса BirdMarket)");

        // Создаем список птиц
        List<Bird> birds = new ArrayList<>(); // Создаем список птиц
        birds.add(new Sparrow()); // Добавляем воробья в список
        birds.add(new Cuckoo()); // Добавляем кукушку в список
        birds.add(new Cuckoo()); // Добавляем еще одну кукушку
        birds.add(new Parrot("Привет, как дела?")); // Добавляем попугая с текстом
        birds.add(new Parrot("Java - лучший язык!")); // Добавляем еще одного попугая

        // Создаем объект, реализующий интерфейс BirdMarket
        BirdMarket birdMarket = new BirdMarketImpl(); // Создаем экземпляр класса BirdMarketImpl
        birdMarket.makeBirdsSing(birds); // Вызываем метод через интерфейс

        // Задание 7.3. Возведение в степень из аргументов командной строки
        System.out.println("\nЗадание 7.3 - Возведение в степень");
        if (args.length >= 2) { // Проверяем, что передано достаточно аргументов
            try {
                double result = power(args[0], args[1]); // Вызываем метод возведения в степень
                System.out.println(args[0] + " в степени " + args[1] + " = " + result); // Выводим результат
            } catch (NumberFormatException e) { // Ловим исключения преобразования
                System.out.println("Ошибка: неверный формат чисел в аргументах");  // Сообщение об ошибке
            }
        } else { // Если аргументов недостаточно
            System.out.println("Для возведения в степень укажите два числа как аргументы командной строки");  // Подсказка
        }

        // Интерактивная часть программы
        System.out.println("\nИНТЕРАКТИВНАЯ ЧАСТЬ ");

        // Работа с временем
        System.out.println("Создаем время:");
        int seconds = getIntInput("Введите секунды: ");  // Запрашиваем секунды у пользователя
        Time userTime = new Time(seconds);  // Создаем объект времени
        System.out.println("Создано время: " + userTime);  // Выводим созданное время

        // Добавление значения в дерево
        System.out.println("\nДобавляем значение в дерево:");
        int newValue = getIntInput("Введите число: ");  // Запрашиваем число у пользователя
        tree.addValue(newValue);  // Добавляем число в дерево
        System.out.println("Обновленное дерево: " + tree);  // Выводим обновленное дерево

        // Создание попугая
        System.out.println("\nСоздаем попугая:");
        String text = getStringInput("Введите текст для попугая: ");  // Запрашиваем текст для попугая
        try {
            Parrot userParrot = new Parrot(text);  // Создаем попугая с введенным текстом
            System.out.print("Попугай поет: ");  // Выводим сообщение
            userParrot.sing(); // Заставляем попугая петь
        } catch (IllegalArgumentException e) {  // Ловим исключения
            System.out.println("Ошибка: " + e.getMessage());  // Выводим сообщение об ошибке
        }

        // Дополнительная демонстрация интерфейса BirdMarket
        System.out.println("\nДЕМОНСТРАЦИЯ ИНТЕРФЕЙСА ");
        List<Bird> moreBirds = new ArrayList<>();  // Создаем новый список птиц
        moreBirds.add(new Sparrow());  // Добавляем воробья
        moreBirds.add(new Parrot("Всем привет"));  // Добавляем попугая
        birdMarket.makeBirdsSing(moreBirds);  // Снова вызываем метод через интерфейс

        scanner.close();  // Закрываем сканер
        System.out.println("\nПРОГРАММА ЗАВЕРШЕНА ");  // Финальное сообщение
    }
}