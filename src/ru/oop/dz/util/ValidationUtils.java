package ru.oop.dz.util;

import ru.oop.dz.model.SlotStatus;

import java.time.LocalDateTime;

public class ValidationUtils {

    // Class User

    public static boolean containsEmail(String email) {
        return email.contains("@") && email.contains(".");   // Проверяет: есть ли @ в email
    }

    public static boolean lengthFullName(String fullName) {
        return fullName != null && fullName.length() >= 4 && fullName.length() <= 50;
        // Проверяет что длина полного имени не меньше нуля и не больше 50
    }

    public static boolean isValidCreatedAt(LocalDateTime createdAt) {
        return createdAt != null && !createdAt.isAfter(LocalDateTime.now());
        // Проверяет что время создания корректно, не null и не в будущем
    }

    public static boolean isValidPromoCode(String promoCode) {
        if (promoCode == null) return false;
        // Проверяет что промокод не null (не пустой)
        String trimmed = promoCode.trim();
        int length = trimmed.length();
        return !trimmed.isEmpty() && length >= 5 && length <= 20;
        // Проверяет что длина промокода от 5 до 20 символов

    }
    // Class Slot

    public static boolean isValidStartAt(LocalDateTime startAt) {
        return startAt != null && startAt.isBefore(LocalDateTime.now());
        // Проверяет что время создания слота корректно, не null и не в будущем
    }

    public static boolean isValidEndAt(LocalDateTime endAt) {
        return endAt != null && endAt.isAfter(LocalDateTime.now());
        // Проверяет что время окончания слота корректно, не null и не в прошлом
    }

    public static boolean validateBasePriceCents(int basePriceCents) {
        return basePriceCents >= 0 && basePriceCents <= 1000000000;
    }

    public static boolean isValidStatus(SlotStatus status) {
        return status != null;
        // Статус слота не может быть нулевым
    }


}

/*
ОПИСАНИЕ КЛАССА:

 В этом классе ValidationUtils мы создавали утилиту для проверки обязательных
методов которые могут меняться в зависимости от введённых данных пользователя
--------------------------------------------------------------------------------------
ДЛЯ ЧЕГО МЫ ЕГО СОЗДАЛИ?

Этот класс - наша библиотека проверок (валидации). Мы создали его, чтобы:

1. Не повторять один и тот же код проверок в разных местах программы

2. Централизовать все правила валидации в одном месте

3. Сделать код чище и понятнее - вместо сложных условий используем понятные названия методов

4. Легко изменять правила - если нужно изменить проверку email, меняем в одном месте
-------------------------------------------------------------------------------------
ЧТО МЫ СДЕЛАЛИ В ЭТОМ КЛАССЕ:
 1. Метод containsEmail(String email)

// ЧТО ДЕЛАЕТ: Проверяет, что email содержит "@"
// ПРИМЕР: "user@gmail.com" → true, "user.gmail.com" → false
// ДЛЯ ЧЕГО: Чтобы пользователи вводили реальные email адреса
-------------------------------------------------------------------------------------
 2. Метод lengthFullName(String fullName)

// ЧТО ДЕЛАЕТ: Проверяет длину имени (от 4 до 50 символов)
// ПРИМЕР: "Антон Алексеев" → true, "Юра" → false, "Очень длинное имя..." → true
// ДЛЯ ЧЕГО: Чтобы имена были адекватной длины (не слишком короткие и не слишком длинные)
-------------------------------------------------------------------------------------
 3. Метод isValidCreatedAt(LocalDateTime createdAt)

// ЧТО ДЕЛАЕТ: Проверяет, что время создания не в будущем и не null
// ПРИМЕР: Вчерашняя дата → true, Завтрашняя дата → false
// ДЛЯ ЧЕГО: Чтобы заказы не создавались с датой из будущего
-------------------------------------------------------------------------------------
 4. Метод isValidPromoCode(String promoCode)

// ЧТО ДЕЛАЕТ: Проверяет промокод (5-20 символов)
// ПРИМЕР: "SALE123" → true, "NON" → false, "..." → false, null → false
// ДЛЯ ЧЕГО: Чтобы промокоды были нормальной длины
-------------------------------------------------------------------------------------
*/