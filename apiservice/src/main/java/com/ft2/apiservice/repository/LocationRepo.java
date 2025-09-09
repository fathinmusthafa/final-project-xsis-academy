package com.ft2.apiservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.LocationModel;

public interface LocationRepo extends JpaRepository<LocationModel, Long>{
    
    @Query(value = "select * from m_location where is_delete = false order by id", nativeQuery = true)
    List<LocationModel> getAll();
}
