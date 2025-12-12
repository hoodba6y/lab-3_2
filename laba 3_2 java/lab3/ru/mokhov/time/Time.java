package ru.mokhov.time; // Пакет для классов времени

// Класс для времени
public class Time {
    private int totalSeconds; // Время в секундах с начала суток

    // Конструктор из секунд
    public Time(int totalSeconds) {
        setTotalSeconds(totalSeconds); // Устанавливаем значение с проверкой
    }

    // Конструктор из часов, минут, секунд
    public Time(int hours, int minutes, int seconds) {
        this(hours * 3600 + minutes * 60 + seconds); // Преобразуем в секунды и вызываем другой конструктор
    }

    // Геттер для общего количества секунд
    public int getTotalSeconds() {
        return totalSeconds; // Возвращаем значение
    }

    // Сеттер с проверкой корректности. Задание 1.1
    public void setTotalSeconds(int totalSeconds) {
        if (totalSeconds < 0) { // Проверяем, что время не отрицательное
            throw new IllegalArgumentException("Время не может быть отрицательным"); // Выбрасываем исключение
        }
        this.totalSeconds = totalSeconds % (24 * 3600); // Обеспечиваем корректность времени (не более 24 часов)
    }

    // Метод для получения часов
    public int getHours() {
        return totalSeconds / 3600; // Вычисляем часы
    }

    // Метод для получения минут с начала часа
    public int getMinutes() {
        return (totalSeconds % 3600) / 60; // Вычисляем минуты из остатка секунд
    }

    // Метод для получения секунд с начала минуты
    public int getSeconds() {
        return totalSeconds % 60;  // Вычисляем секунды из остатка
    }

    // Преобразование времени в строку
    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", getHours(), getMinutes(), getSeconds());  // Форматируем вывод
    }
}