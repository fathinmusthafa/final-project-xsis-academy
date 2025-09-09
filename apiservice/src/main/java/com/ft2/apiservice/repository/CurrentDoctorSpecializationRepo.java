package com.ft2.apiservice.repository;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.CurrentDoctorSpecialization;

@Transactional
public interface CurrentDoctorSpecializationRepo extends JpaRepository<CurrentDoctorSpecialization, Long> {

    @Query(value = "select * from t_current_doctor_specialization tcds "+
    "join m_doctor md on md.id = tcds.doctor_id "+
    "join m_biodata mb on md.biodata_id = mb.id where tcds.is_delete = false", nativeQuery = true)
    List<CurrentDoctorSpecialization> getAll();

    @Query(value = "select ms.name, tcds.id from m_doctor md join m_biodata mb on md.biodata_id = mb.id "+
    "left join t_current_doctor_specialization tcds on tcds.doctor_id = md.id "+
    "left join m_specialization ms on ms.id = tcds.specialization_id "+
    "where mb.id = :id", nativeQuery = true)
    Map<String, Object> getById(long id);

    @Modifying
    @Query(value = "insert into t_current_doctor_specialization (doctor_id, specialization_id, created_by, created_on) values (:doctorId, :spsId, :cb, now())", nativeQuery = true)
    void add(long doctorId, long spsId, Long cb);

    @Modifying
    @Query(value = "update t_current_doctor_specialization set doctor_id = :doctorId, specialization_id = :spsId, modified_by = :mb, modified_on = now() where id = :id ", nativeQuery = true)
    void edit(long doctorId, long spsId, Long mb, long id);

}
