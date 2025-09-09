package com.ft2.apiservice.repository;

import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.UserModel;

@Transactional
public interface UserRepo extends JpaRepository<UserModel, Long> {

        @Query(value = "SELECT mb.fullname, mb.id, mu.role_id, mu.login_attempt, is_locked, last_login, mu.is_delete " +
                        " FROM m_user mu " +
                        " JOIN m_biodata mb ON mb.id = mu.biodata_id " +
                        " where mu.email=:em and mu.password=:pw ", nativeQuery = true)
        Map<String, Object> getlogin(String em, String pw);

        // @Query(value = "SELECT mb.fullname, mb.id, mu.role_id" +
        //                 " FROM m_biodata mb " +
        //                 " JOIN m_user mu ON mb.id = mu.biodata_id " +
        //                 " where mu.email=:em and mu.password=:pw ", nativeQuery = true)
        // Map<String, Object> getlogin(String em, String pw);

        @Modifying
        @Query(value = "UPDATE m_user SET login_attempt = CASE " +
                        "WHEN login_attempt < 3 THEN login_attempt + 1 " +
                        "ELSE 3 END " +
                        "WHERE email = :email ", nativeQuery = true)
        void updateLoginAttempt(String email);

        @Modifying
        @Query(value = "UPDATE m_user SET is_locked = true WHERE (email = :email OR password = :password) AND login_attempt >= 3", nativeQuery = true)
        void updateLockStatus(String email, String password);

        @Query(value = "select * from m_user where id = :id order by id", nativeQuery = true)
        UserModel getuserById(long id);

        @Modifying
        @Query(value = "update m_user set email=:em, password=:passw where id=:id", nativeQuery = true)
        void edtUser(String em, String passw, long id);

        @Modifying // Jika query merubah data tambahan anotation ini
        @Query(value = "insert into m_user (email, password) " +
                        "values (:em ,:ps) ", nativeQuery = true)
        void addRegister(String em, String ps);

        @Query(value = "SELECT * FROM m_user  WHERE email = :email", nativeQuery = true)
        Map<String, Object> findByEmail(String email);

        @Query(value = "select * from m_user where password= :pw", nativeQuery = true)
        Map<String, Object> finebyPassword(String pw);

        @Query(value = "SELECT * FROM m_user mu WHERE mu.email = :email", nativeQuery = true)
        Map<String, Object> findByEmail2(String email);

        @Modifying
        @Query(value = "insert into t_reset_password (old_password) " + 
                        "values (:pass) " , nativeQuery = true)
        void addoldpass(String pass);

        @Modifying
        @Query(value = "update t_reset_password set new_password = :pass, created_by = :c where id = :id ", nativeQuery = true)
        void addnewpass(String pass, long id,long c);

        @Query(value = "select max(id) from t_reset_password", nativeQuery = true)
        Long getidResetPass();

        @Modifying
        @Query(value = "UPDATE m_user SET password = :pass, modified_by = :m, modified_on = now() WHERE id = :id", nativeQuery = true)
        void editPass(String pass, Long id, Long m);



}
