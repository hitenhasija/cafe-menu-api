package com.example.menu.dto;
import com.example.menu.model.DrinkType;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.List;


public class MenuItemRequestDTO {
    @NotBlank
    private String name;
    private String description;

    @NotNull
    @Positive
    private Double price;

    @NotEmpty
    private List<String> availableServSize;

    @NotNull
    private DrinkType drinkType;
    private int calories;

    public String getName(){
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Double getPrice() {
        return price;
    }

    public List<String> getAvailableServSize() {
        return availableServSize;
    }

    public DrinkType getDrinkType() {
        return drinkType;
    }

    public int getCalories() {
        return calories;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setAvailableServSize(List<String> availableServSize) {
        this.availableServSize = availableServSize;
    }

    public void setDrinkType(DrinkType drinkType) {
        this.drinkType = drinkType;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }
}
