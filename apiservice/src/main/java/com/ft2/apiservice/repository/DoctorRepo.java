package com.ft2.apiservice.repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.DoctorModel;

@Transactional
public interface DoctorRepo extends JpaRepository<DoctorModel, Long> {

    @Modifying
    @Query(value = " insert into m_doctor  (biodata_id, created_by) " +
                   " values (:bioid, :cBy) ", nativeQuery = true)
    void daftarDoctor(long bioid, long cBy);

}
