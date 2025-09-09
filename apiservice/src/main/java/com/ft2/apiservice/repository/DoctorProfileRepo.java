package com.ft2.apiservice.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.DoctorModel;
import com.ft2.apiservice.models.DoctorProfileModel;

public interface DoctorProfileRepo extends JpaRepository<DoctorModel, Long>{
    
    @Query(value = "select mb.fullname, mb.image_path, mb.image, ms.name as specialization, md.id as doctor_id from m_doctor md " +
            "join m_biodata mb on mb.id = md.biodata_id " +
            "left join t_current_doctor_specialization tcds on tcds.doctor_id = md.id "+
            "left join m_specialization ms on ms.id = tcds.specialization_id where mb.id = :id and mb.is_delete = false", nativeQuery = true)
    DoctorProfileModel getProfileDoctor(Long id);

    @Query(value = "select mmf.name, tdo.specialization, "+
            "(tdo.start_date) as start_date, "+
            "(tdo.end_date) as end_date " +
            "from m_doctor md join m_biodata mb on md.biodata_id = mb.id " +
            "join t_doctor_office tdo on tdo.doctor_id = md.id " +
            "join m_medical_facility mmf on mmf.id = tdo.medical_facility_id " +
            "join m_location ml on ml.id = mmf.location_id where md.id = :id and tdo.is_delete = false", nativeQuery = true)
    List<Map<String, Object>> getPraktekDokterById(long id);

    @Query(value = "select mde.institution_name, mde.major, mde.end_year, mel.name from m_doctor md "+
            "join m_biodata mb on md.biodata_id = mb.id " +
            "join m_doctor_education mde on mde.doctor_id = md.id "+
            "join m_education_level mel on mel.id = mde.education_level_id " +
            "where md.id = :id and mde.is_delete = false order by mel.id desc", nativeQuery = true)
    List<Map<String, Object>> getPendidikanDokterById(long id);
    
//     @Query(name = "select tcch.chat_content from t_customer_chat tcc " +
//             "join m_doctor md on md.id = tcc.doctor_id " +
//             "join t_customer_chat_history tcch on tcch.customer_chat_id = tcc.id " +
//             "where tcc.is_delete = false and md.id = :id ", nativeQuery = true)
//     Map<String, Object> getChatById(long id);


}
