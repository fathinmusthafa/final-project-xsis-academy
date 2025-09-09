package com.ft2.apiservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.tokenModel;

public interface TokenRepo extends JpaRepository<tokenModel, Long> {

    @Query(value = "select * from t_token ", nativeQuery = true)
    List<tokenModel> addToken();

    @Query(value = "select * from t_token ", nativeQuery = true)
    List<tokenModel> addToken2();

    // @Query(value = "SELECT * FROM t_token t WHERE t.email = :e ", nativeQuery = true)
    // tokenModel findByEmailAndUsedFor(String e, String usedfor);

    @Query(value = "SELECT * FROM t_token t WHERE t.email = :e AND t.used_for = :usedfor", nativeQuery = true)
    List<tokenModel> findByEmailAndUsedFor(String e, String usedfor);

}
