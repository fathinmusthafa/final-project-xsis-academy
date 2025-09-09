package com.ft2.apiservice.repository;

import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.CustomerChatModel;

public interface CustomerChatRepo extends JpaRepository<CustomerChatModel, Long>{
    
    // @Query(value = "select md.id, count(tcch.chat_content) as chat from t_customer_chat tcc " +
    //         "join m_doctor md on md.id = tcc.doctor_id " +
    //         "join t_customer_chat_history tcch on tcch.customer_chat_id = tcc.id " +
    //         "where md.id = :id and tcc.is_delete = false", nativeQuery = true)
    // CustomerChatModel getChatById(long id);

    @Query(value = "select count(tcc.id) as chat from m_doctor md " +
        "join t_customer_chat tcc on md.id = tcc.doctor_id "+
        "where md.id = :id ", nativeQuery = true)
    Map<String, Object> getById(long id);
}
