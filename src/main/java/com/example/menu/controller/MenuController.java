package com.example.menu.controller;
import com.example.menu.dto.MenuItemRequestDTO;
import com.example.menu.entity.MenuItem;
import com.example.menu.service.MenuService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
public class MenuController {
    private final MenuService menuService;

    @PostMapping
    public ResponseEntity<MenuItem> createMenu(@Valid @RequestBody MenuItemRequestDTO dto){
        return new ResponseEntity<>(menuService.createMenuItem(dto), HttpStatus.CREATED);
    }

    @GetMapping()
    public List<MenuItem> getAllMenus(){
        return menuService.getAllMenuItems();
    }

    @GetMapping("/{id}")
    public MenuItem getMenu(@PathVariable Long id){
        return menuService.getMenuItemById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMenu(@PathVariable Long id){
        menuService.deleteMenuItem(id);
        return ResponseEntity.ok("Menu item deleted");
    }
}
