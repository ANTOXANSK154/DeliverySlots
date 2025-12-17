package ru.oop.dz.util;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        String email1 = "user@gmail.com"; // Верный Email
        String email2 = "user.gmail.com"; // Нет @

        System.out.println("Email1 valid: " + ValidationUtils.containsEmail(email1));  // true
        System.out.println("Email2 valid: " + ValidationUtils.containsEmail(email2));  // false

        String name1 = "Антон Алексеев";  // 14 символов -> true
        String name2 = "Юра";  // 3 символа -> false

        System.out.println("Name1 valid: " + ValidationUtils.lengthFullName(name1));  // true
        System.out.println("Name2 valid: " + ValidationUtils.lengthFullName(name2));  // false

        LocalDateTime pastTime = LocalDateTime.now().minusDays(1);  // Имя может быть создано в прошлом
        LocalDateTime futureTime = LocalDateTime.now().plusDays(1); // Нельзя создать имя в будущем

        System.out.println("Past time: " + ValidationUtils.isValidCreatedAt(pastTime));  // true
        System.out.println("Future time: " + ValidationUtils.isValidCreatedAt(futureTime));  // false

        String promoCode1 = "SALE123";  // Промокод 9 символов
        String promoCode2 = "NON";  // Промокод 3 символа (мин 5)
        String promoCode3 = " ";  // Промокода может не быть
        String promoCode4 = null;  // false

        System.out.println("PromoCode1: " + ValidationUtils.isValidPromoCode(promoCode1));  // true
        System.out.println("PromoCode2: " + ValidationUtils.isValidPromoCode(promoCode2));  // false
        System.out.println("PromoCode3: " + ValidationUtils.isValidPromoCode(promoCode3));  // false
        System.out.println("PromoCode4: " + ValidationUtils.isValidPromoCode(null));  // false


    }
}
