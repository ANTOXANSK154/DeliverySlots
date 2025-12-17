package ru.oop.dz.model;

import ru.oop.dz.itf.Identifiable;
import ru.oop.dz.itf.Validatable;
import ru.oop.dz.util.IdGenerator;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Slot implements Identifiable, Validatable {
    private Long id;
    private LocalDateTime startAt;
    private LocalDateTime endAt;
    private int basePriceCents;
    private SlotStatus status;

    public Slot() {
    }

    public Slot(LocalDateTime startAt, LocalDateTime endAt, int basePriceCents) {
        this.startAt = startAt;   // Устанавливаем время начала
        this.endAt = endAt;   // Устанавливаем время окончания
        this.basePriceCents = basePriceCents;   // Устанавливаем цену
        this.status = SlotStatus.AVAILABLE;// Устанавливаем статус
        this.id = IdGenerator.nextId();
    }

    @Override
    public Long getId() {  //геттеры возвращают значение
        return id;
    }

    public void setId(Long id) {  //Сеттеры — устанавливают значение (ничего не возвращают)
        this.id = id;
    }

    public LocalDateTime getStartAt() {
        return startAt;
    }

    public void setStartAt(LocalDateTime startAt) {
        this.startAt = startAt;
    }

    public LocalDateTime getEndAt() {
        return endAt;
    }

    public void setEndAt(LocalDateTime endAt) {
        this.endAt = endAt;
    }

    public int getBasePriceCents() {
        return basePriceCents;
    }

    public void setBasePriceCents(int basePriceCents) {
        this.basePriceCents = basePriceCents;
    }

    public SlotStatus getStatus() {
        return status;
    }

    public void setStatus(SlotStatus status) {
        this.status = status;
    }


    @Override
    public List<String> validate() {
        List<String> errors = new ArrayList<>();
        if (startAt == null) {
            errors.add("Время начала слота обязательно для заполнения");
        }
        if (endAt == null) {
            errors.add("Время окончания слота обязательно для заполнения");
        }
        if (startAt != null && endAt != null) {   //Время начала не должно быть позже времени окончания
            if (startAt.isAfter(endAt))
                errors.add("Время начала не может быть позже времени окончания");
        }
        if (basePriceCents < 0) {
            errors.add("Цена не может быть меньше нуля");
        }
        if (status == null) {
            errors.add("Статус слота обязателен для заполнения");
        }


        return errors;

    }

}