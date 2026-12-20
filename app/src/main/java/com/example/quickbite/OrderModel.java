package com.example.quickbite;

public class OrderModel {

    private String orderId;
    private String customerName;
    private String foodMenu;
    private String diningOption;
    private String extraNotes;
    private int quantity;

    public OrderModel() {
    }

    public OrderModel(
            String orderId,
            String customerName,
            String foodMenu,
            String diningOption,
            String extraNotes,
            int quantity
    ) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.foodMenu = foodMenu;
        this.diningOption = diningOption;
        this.extraNotes = extraNotes;
        this.quantity = quantity;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getFoodMenu() {
        return foodMenu;
    }

    public void setFoodMenu(String foodMenu) {
        this.foodMenu = foodMenu;
    }

    public String getDiningOption() {
        return diningOption;
    }

    public void setDiningOption(String diningOption) {
        this.diningOption = diningOption;
    }

    public String getExtraNotes() {
        return extraNotes;
    }

    public void setExtraNotes(String extraNotes) {
        this.extraNotes = extraNotes;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
