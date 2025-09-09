package com.ft2.apiservice.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.CustomerRelationModel;

@Transactional
public interface CustomerRelationRepo extends JpaRepository<CustomerRelationModel, Long> {
    
    @Query(value = "select * from m_customer_relation where is_delete=false and ( name ilike %:cari%) order by id", nativeQuery = true)
    List<CustomerRelationModel> getAllSearch(String cari);

    @Query(value = "select * from  m_customer_relation where is_delete=false order by id", nativeQuery = true)
    List<CustomerRelationModel>getRelasiPasien();

    @Query(value = "select * from m_customer_relation where id = :id and is_delete=false order by id", nativeQuery = true)
    CustomerRelationModel getRelationById(long id);

    @Modifying
    @Query(value = "insert into m_customer_relation(name,created_by) values(:name,:cb)", nativeQuery = true)
    void addrelation(String name,long cb);

    // @Modifying
    // @Query(value = "update m_customer_relation set name=:name, modified_on=now(), modified_by=:mb where id=:id", nativeQuery = true)
    // void edt(String name, long id, long mb);

    @Modifying // jika query merubah data tambahkan anotation berikut
    @Query(value = "update m_customer_relation set name=:name, modified_on=now(), modified_by=:mb where id=:id", nativeQuery = true)
    void editrelation( String name, long id, long mb);

    @Modifying // jika query merubah data tambahkan anotation berikut
    @Query(value = "update m_customer_relation set is_delete=true, deleted_on=now() where id=:id", nativeQuery = true)
    void dltrelation(long id);

}
