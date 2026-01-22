package com.raiyan.LeatherBackend.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private int price;
    private String description;
    private String materials;
    private String color;
    private int weight;
    private String careInstruction;

    Products(){}

    Products(String name, int price, String description, String materials, String color, int weight, String careInstruction){
        this.name = name;
        this.price = price;
        this.description = description;
        this.materials = materials;
        this.color = color;
        this.weight = weight;
        this.careInstruction = careInstruction;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMaterials() {
        return materials;
    }

    public void setMaterials(String materials) {
        this.materials = materials;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public String getCareInstruction() {
        return careInstruction;
    }

    public void setCareInstruction(String careInstruction) {
        this.careInstruction = careInstruction;
    }
}
