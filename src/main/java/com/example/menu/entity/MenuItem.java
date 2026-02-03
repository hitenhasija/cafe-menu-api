package com.example.menu.entity;

import com.example.menu.model.DrinkType;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
@Entity
@Table(name = "menu_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MenuItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false)
    private String name;
    private String description;
    @Column(nullable = false)
    private double price;
    @ElementCollection
    private List<String> availableServSize;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DrinkType drinkType;
    private int calories;
}
