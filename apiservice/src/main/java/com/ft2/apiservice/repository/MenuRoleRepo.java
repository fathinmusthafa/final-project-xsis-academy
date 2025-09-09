package com.ft2.apiservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.MenuRoleModel;

public interface MenuRoleRepo extends JpaRepository<MenuRoleModel, Long>{
    
    @Query(value = "select * from m_menu_role order by id", nativeQuery = true)
    List<MenuRoleModel> getAll();
}
