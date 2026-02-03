package com.example.menu.service.impl;


import com.example.menu.dto.MenuItemRequestDTO;
import com.example.menu.entity.MenuItem;
import com.example.menu.exception.ItemNotFoundException;
import com.example.menu.repository.MenuRepository;
import com.example.menu.service.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuServiceImpl implements MenuService{

    private final MenuRepository menuRepository;
    @Override
    public MenuItem createMenuItem(MenuItemRequestDTO dto) {
        MenuItem item = new MenuItem();
        item.setName(dto.getName());
        item.setDescription(dto.getDescription());
        item.setPrice(dto.getPrice());
        item.setAvailableServSize(dto.getAvailableServSize());
        item.setDrinkType(dto.getDrinkType());
        item.setCalories(dto.getCalories());
        return menuRepository.save(item);
    }



    @Override
    public MenuItem getMenuItemById(Long id){
        return menuRepository.findById(id).orElseThrow(() -> new
                    ItemNotFoundException("menu item not found")
                );
    }
    @Override
    public void deleteMenuItem(Long id){
        MenuItem item = getMenuItemById(id);
        menuRepository.delete(item);
    }

    public List<MenuItem> getAllMenuItems(){
        return menuRepository.findAll();
    }

}
