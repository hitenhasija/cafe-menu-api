package com.example.menu.service;
import com.example.menu.dto.MenuItemRequestDTO;
import com.example.menu.entity.MenuItem;

import java.awt.*;
import java.util.List;
public interface MenuService {
    MenuItem createMenuItem(MenuItemRequestDTO dto);
    List<MenuItem> getAllMenuItems();
    MenuItem getMenuItemById(Long id);
    void deleteMenuItem(Long id);
}
