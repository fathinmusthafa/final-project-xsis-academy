package com.ft2.apiservice.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.ft2.apiservice.models.SpecializationModel;

@Transactional
public interface SpecializationRepo extends JpaRepository<SpecializationModel, Long>{
    
    @Query(value = "select * from m_specialization where is_delete = false", nativeQuery = true)
    List<SpecializationModel> getAll();
}
