package org.example.model;

public class WashingMachine {

    private int id;
    private String brand;
    private String modelName;
    private int capacityKg;
    private double price;

    public WashingMachine(
        int id,
        String brand,
        String modelName,
        int capacityKg,
        double price
    ) {
        this.id = id;
        this.brand = brand;
        this.modelName = modelName;
        this.capacityKg = capacityKg;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public String getModelName() {
        return modelName;
    }

    public int getCapacityKg() {
        return capacityKg;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
