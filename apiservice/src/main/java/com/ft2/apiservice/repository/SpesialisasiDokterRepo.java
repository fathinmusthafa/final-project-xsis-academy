package com.ft2.apiservice.repository;

import javax.transaction.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import com.ft2.apiservice.models.SpecializationModel;

@Transactional
public interface SpesialisasiDokterRepo extends JpaRepository<SpecializationModel, Long> {
     @Query(value = "select * from m_specialization where is_delete=false and ( name ilike %:cari%) order by id", nativeQuery = true)
    Page<SpecializationModel> getAllSD(Pageable pageable,String cari);

    @Query(value = "select * from m_specialization where id = :id and is_delete=false order by id", nativeQuery = true)
    SpecializationModel getRelationSDById(long id);

    @Modifying
    @Query(value = "insert into m_specialization(name,created_by) values(:name,:cb)", nativeQuery = true)
    void addSDrelation(String name, long cb);

    @Modifying // jika query merubah data tambahkan anotation berikut
    @Query(value = "update m_specialization set name=:name, modified_on=now(), modified_by=:mb where id=:id", nativeQuery = true)
    void editSDrelation( String name, long id, long mb);

    @Modifying // jika query merubah data tambahkan anotation berikut
    @Query(value = "update m_specialization set is_delete=true, deleted_on=now() where id=:id", nativeQuery = true)
    void dltSDrelation(long id);
}
