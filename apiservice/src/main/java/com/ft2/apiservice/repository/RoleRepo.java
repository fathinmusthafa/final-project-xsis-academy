package com.ft2.apiservice.repository;


import java.util.List;


import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.RoleModel;

@Transactional
public interface RoleRepo extends JpaRepository<RoleModel, Long>{
    
    @Query(value = "select * from m_role where name not like  'Public'", nativeQuery = true)
    List<RoleModel> getAllRole();
}
