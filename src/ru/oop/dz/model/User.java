package ru.oop.dz.model;

import ru.oop.dz.itf.Identifiable;
import ru.oop.dz.itf.Validatable;
import ru.oop.dz.util.IdGenerator;
import ru.oop.dz.util.ValidationUtils;

import java.time.LocalDateTime;
import java.time.temporal.ChronoField;
import java.util.ArrayList;
import java.util.List;


public class User implements Identifiable, Validatable { // Имплементировали интерфейсы Identifiable и Validatable

    private Long id;
    private String email;
    private String fullName;
    private LocalDateTime createdAt;
    private String promoCode;

    public User() {
    }

    public User(String email, String fullName, LocalDateTime createdAt, String promoCode) {
        this.email = email;
        this.fullName = fullName;
        this.createdAt = createdAt;
        this.promoCode = promoCode;
        this.id = IdGenerator.nextId();
    }

    @Override
    public Long getId() {  //Написали реализацию метода интерфейса
        return id;
    }

    public String getEmail() {
        return email;    //метод получения данных поля eMail
    }

    public String getFullName() {
        return fullName;    //метод получения данных поля fullName
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;    //метод получения данных поля createdAt
    }

    public String getPromoCode() {
        return promoCode;    //метод получения данных поля promoCode
    }

    @Override
    public List<String> validate() {   // Реализация метода интерфейса Validatable
        List<String> errors = new ArrayList<>();

        if (email == null || !ValidationUtils.containsEmail(email)) {
            errors.add("Некорректный заполненный Email");

        }
        if (!ValidationUtils.lengthFullName(fullName)) {
            errors.add("Некорректное имя");
        }
        if (createdAt == null || ValidationUtils.isValidCreatedAt(createdAt)) {
            errors.add("Некорректное время создания");

        }
        if (promoCode == null || ValidationUtils.isValidPromoCode(promoCode)) {
            errors.add("Некорректный промокод");
        }
        //        if (email == null || !email.contains("@")) {  //указываем что eMail пустой
//            errors.add("Некорректный заполненный Email");  //Реализация метода eMail

//        if (fullName == null || fullName.length() < 3) {
//            errors.add("Некорректное имя");   //Реализация метода fullName

//        if (createdAt == null || createdAt.get(ChronoField.MILLI_OF_SECOND) > System.currentTimeMillis()) {
//            errors.add("Некорректное время создания");   //Реализация метода createdAt

//        if (promoCode == null || promoCode.length() < 5) {
//            errors.add("Некорректный промокод");   //Реализация метода promoCode

        return errors;

    }

}

