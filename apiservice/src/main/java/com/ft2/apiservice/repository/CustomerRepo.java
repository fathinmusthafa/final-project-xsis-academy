package com.ft2.apiservice.repository;

import java.time.LocalDate;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.CustomerModel;

@Transactional
public interface CustomerRepo extends JpaRepository<CustomerModel, Long> {

    @Query(value = "select * from m_customer where id = :id order by id", nativeQuery = true)
    CustomerModel getCustomerById(long id);

     @Modifying
    @Query(value = "update m_customer set dob=:dob where id=:id", nativeQuery = true)
    void edtCustomer(LocalDate dob, long id);

    @Modifying
    @Query(value = "insert into m_customer(biodata_id,dob,gender,blood_group_id,rhesus_type,height,weight) values(:biodata_id,:dob,:gender,:blood_group_id,:rhesus_type,:height,:weight)", nativeQuery = true)
    void addPasien2(long biodata_id, LocalDate dob, String gender, long blood_group_id, String rhesus_type, double height, double weight);

    @Modifying
    @Query(value = "insert into m_customer (biodata_id, created_by) " + 
                   " values (:bioid, :cBy) ", nativeQuery = true)
    void daftarCustomer(long bioid, long cBy);
    
}
