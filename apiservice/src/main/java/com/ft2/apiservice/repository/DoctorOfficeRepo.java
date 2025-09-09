package com.ft2.apiservice.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.DoctorOfficeModel;

public interface DoctorOfficeRepo extends JpaRepository<DoctorOfficeModel, Long>{

    @Query(value = "select specialization from t_doctor_office where is_delete = false group by specialization", nativeQuery = true)
    List<Map<String, Object>> getAll();

}
