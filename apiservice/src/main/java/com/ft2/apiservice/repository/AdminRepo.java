package com.ft2.apiservice.repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.AdminModel;

@Transactional
public interface AdminRepo extends JpaRepository<AdminModel, Long> {
    
    @Modifying
    @Query(value = " insert into m_admin (biodata_id, code, created_by) " + 
                   " values (:bioid, :code, :cBy) ", nativeQuery = true)
    void daftarAdmin(long bioid, String code, long cBy);


}
