package com.ft2.apiservice.repository;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import com.ft2.apiservice.models.DoctorTreatmentModel;

@Transactional
public interface DoctorTreatmentRepo extends JpaRepository<DoctorTreatmentModel, Long>{
    
    @Query(value = "select tdt.name from t_doctor_treatment tdt where is_delete = false group by tdt.name", nativeQuery = true)
    List<Map<Object,String>> getAll();

    @Query(value = "select tdt.name, tdt.id as id_tindakan from m_doctor md join m_biodata mb on md.biodata_id = mb.id " +
    "join t_doctor_treatment tdt on tdt.doctor_id = md.id where md.id = :id and tdt.is_delete = false", nativeQuery = true)
    List<Map<String, String>> getById(long id);

    @Query(value = "select * from t_doctor_treatment where is_delete = false and id = :id", nativeQuery = true)
    Map<String, Object> getTindakanForDel(long id);

    @Modifying
    @Query(value = "insert into t_doctor_treatment(doctor_id, name, created_by, created_on) values (:doctorId, :name, :cb, now())", nativeQuery = true)
    void add(long doctorId, String name, long cb);

    @Modifying
    @Query(value = "update t_doctor_treatment set doctor_id = :doctorId, name = :name, modified_by = :mb, modified_on = now() where id = :id ", nativeQuery = true)
    void edit(long doctorId, String name, long mb, long id);

    @Modifying //ditambahkan jika query merubah data
    @Query(value = "update t_doctor_treatment set is_delete = true, deleted_on = now(), deleted_by = :db where id = :id", nativeQuery = true)
    void delete(long db, long id);

}
