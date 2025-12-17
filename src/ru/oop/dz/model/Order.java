package ru.oop.dz.model;

import ru.oop.dz.itf.Identifiable;
import ru.oop.dz.itf.Validatable;
import ru.oop.dz.util.IdGenerator;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order implements Identifiable, Validatable {
    private Long id;   // УНИКАЛЬНЫЙ НОМЕР ЗАКАЗА
    private int userId;   // КТО СДЕЛАЛ ЗАКАЗ
    private int slotId;   // ЧТО ЗАБРОНИРОВАНО
    private LocalDateTime createdAt;   // КОГДА СОЗДАН ЗАКАЗ (дата и время создания)
    private int priceCents;   // СКОЛЬКО СТОИТ
    private OrderStatus status;   // ТЕКУЩЕЕ СОСТОЯНИЕ ЗАКАЗА

    public Order() {
    }

    public Order(int userId, int slotId, LocalDateTime createdAt, int priceCents) {
        this.userId = userId;
        this.slotId = slotId;
        this.createdAt = createdAt;
        this.priceCents = priceCents;
        this.status = OrderStatus.CREATED;
        this.id = IdGenerator.nextId();

    }
@Override
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getSlotId() {
        return slotId;
    }

    public void setSlotId(int slotId) {
        this.slotId = slotId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public int getPriceCents() {
        return priceCents;
    }

    public void setPriceCents(int priceCents) {
        this.priceCents = priceCents;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
@Override
    public List<String> validate() {
        List<String> errors = new ArrayList<>();
        if (userId <= 0) {
            errors.add("ID пользователя должен быть положительным числом");
        }
        if (slotId <= 0) {
            errors.add("ID слота должен быть положительным числом");
        }
        if (createdAt == null) {
            errors.add("Дата создания заказа не может быть пустой");
        } else if (createdAt.isAfter(LocalDateTime.now())) {  // Проверяет что дата не может быть установлена в будущем
            errors.add("Дата создания заказа не может быть в будущем");
        }

        if (priceCents < 0) {
            errors.add("Цена заказа не может быть отрицательной");
        }
        if (status == null) {
            errors.add("Статус заказа не может быть пустым");
        }

        return errors;
    }

}

