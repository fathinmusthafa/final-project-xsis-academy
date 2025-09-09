package com.ft2.apiservice.repository;


import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.CariDokterModel;
import com.ft2.apiservice.models.DoctorModel;

public interface CariDokterRepo extends JpaRepository<DoctorModel, Long>{
    
    @Query(value = "select md.id, mb.fullname, ms.name as spesialisasi, "+
        "sum(distinct extract('year' from age(tdo.end_date, tdo.start_date))) as pengalaman, " +
        "mb.image_path, mb.image from m_doctor md " +
        "join m_biodata mb on md.biodata_id = mb.id " +
        "left join t_current_doctor_specialization tcds on tcds.doctor_id = md.id " +
        "left join m_specialization ms on ms.id = tcds.specialization_id " +
        "join t_doctor_office tdo on tdo.doctor_id = md.id " +
        "join m_medical_facility mmf on mmf.id = tdo.medical_facility_id " +
        "join m_location ml on ml.id = mmf.location_id " +
        "join t_doctor_treatment tdt on tdt.doctor_id = md.id " +
        "where ms.id = :spesialisasi "+
        "and (:nama IS NULL OR mb.fullname ilike %:nama% ) "+
        "and (:loc IS NULL OR ml.id = :loc) "+
        "and (:tindakan IS NULL OR tdt.name = :tindakan) "+
        "and extract('year' from tdo.end_date) = extract('year' from now()) "+
        "group by md.id,mb.fullname, ms.name , mb.image_path, mb.image " ,nativeQuery = true)
    Page<CariDokterModel> getAll(Pageable pageable, Long spesialisasi, Optional<String> nama, Optional<Long> loc, Optional<String> tindakan);

    // @Query(value = "select md.id, mb.fullname, ms.name as spesialisasi, "+
    //     "sum(distinct extract('year' from age(tdo.end_date, tdo.start_date))) as pengalaman, " +
    //     "mb.image_path, mb.image from m_doctor md " +
    //     "join m_biodata mb on md.biodata_id = mb.id " +
    //     "left join t_current_doctor_specialization tcds on tcds.doctor_id = md.id " +
    //     "left join m_specialization ms on ms.id = tcds.specialization_id " +
    //     "join t_doctor_office tdo on tdo.doctor_id = md.id " +
    //     "join m_medical_facility mmf on mmf.id = tdo.medical_facility_id " +
    //     "join m_location ml on ml.id = mmf.location_id " +
    //     "join t_doctor_treatment tdt on tdt.doctor_id = md.id " +
    //     "where ms.id = :spesialisasi "+
    //     "OR mb.fullname ilike %:nama% "+
    //     "OR ml.id = :loc "+
    //     "OR tdt.name = :tindakan "+
    //     "and extract('year' from tdo.end_date) = extract('year' from now()) "+
    //     "group by md.id,mb.fullname, ms.name , mb.image_path, mb.image " ,nativeQuery = true)
    // Page<CariDokterModel> getAll(Pageable pageable, Long spesialisasi, String nama, Long loc, String tindakan);

    
    @Query(value = "select md.id, mmf.name as rumahsakit, mmf.id as idrs, ml.name as lok_kec, ml2.name as lok_kota "+
            "from t_doctor_office tdo " + 
            "left join m_doctor md on tdo.doctor_id = md.id " + 
            "left join m_medical_facility mmf on mmf.id = tdo.medical_facility_id " +
            "left join m_location ml on ml.id = mmf.location_id " + 
            "left join m_location ml2 on ml.parent_id = ml2.id "+
            "where md.id = :id and extract('year' from tdo.end_date) = extract('year' from now()) "+
            "group by md.id, mmf.name, mmf.id, ml.name, ml2.name order by md.id " , nativeQuery = true)
    List<Map<String, Object>> getOfficeById(long id);

    @Query(value = "select md.id, mmfs.day, mmfs.time_schedule_start, mmfs.time_schedule_end " +
            "from m_medical_facility_schedule mmfs " +
            "right join t_doctor_office_schedule tdos on mmfs.id = tdos.medical_facility_schedule_id " + 
            "right join m_doctor md on md.id = tdos.doctor_id "+
            "where md.id = :id", nativeQuery = true)
    List<Map<String, Object>> getScheduleById(long id);

    @Query(value = "select md.id, "+
            "(extract('year' from max(tdo.end_date)) - extract('year' from min(tdo.start_date))) as pengalaman " + 
            "from m_doctor md join t_doctor_office tdo on tdo.doctor_id = md.id " +
            "where md.id = :id " + 
            "group by md.id order by md.id\n" +
            "", nativeQuery = true)
    Map<String, Object> getExperience(long id);
}
