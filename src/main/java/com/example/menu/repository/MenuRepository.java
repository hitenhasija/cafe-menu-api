package com.example.menu.repository;
import com.example.menu.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MenuRepository extends JpaRepository<MenuItem, Long>{

}
