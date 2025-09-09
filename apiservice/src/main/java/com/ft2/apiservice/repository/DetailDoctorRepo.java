package com.ft2.apiservice.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.DetailDoctorModel;
import com.ft2.apiservice.models.DoctorModel;

public interface DetailDoctorRepo extends JpaRepository<DoctorModel,Long>{
    
    @Query(value = "select md.id, mb.fullname, mb.image_path, mb.image, ms.name as specialization, "+
    "(extract('year' from max(coalesce(tdo.end_date, now()))) - extract('year' from min(tdo.start_date))) as experience from m_doctor md "+
    "join m_biodata mb on mb.id = md.biodata_id "+
    "join t_doctor_office tdo on tdo.doctor_id = md.id "+
    "join t_current_doctor_specialization tcds on tcds.doctor_id = md.id "+
    "join m_specialization ms on ms.id = tcds.specialization_id where md.id = :id and mb.is_delete = false "+
    "group by md.id, mb.fullname, mb.image_path, mb.image, ms.name", nativeQuery = true)
    DetailDoctorModel getByDoctorId(long id);

    @Query(value = "select tdt.name as tindakan from t_doctor_treatment tdt where is_delete = false and doctor_id = :id", nativeQuery = true)
    List<Map<String, String>> getTindakanById(long id);

    @Query(value = "select mde.institution_name, mde.major, mde.end_year from m_doctor md "+
            "join m_biodata mb on md.biodata_id = mb.id " +
            "join m_doctor_education mde on mde.doctor_id = md.id "+
            "join m_education_level mel on mel.id = mde.education_level_id " +
            "where md.id = :id and mde.is_delete = false order by mel.id", nativeQuery = true)
    List<Map<String, Object>> getPendidikanById(long id);

    @Query(value = "select mmf.name, tdo.specialization, ml.name as lokasi, "+
            "extract('year' from tdo.start_date) as start_date, "+
            "extract('year' from coalesce(tdo.end_date, now())) as end_date " +
            "from m_doctor md " +
            "join t_doctor_office tdo on tdo.doctor_id = md.id " +
            "join m_medical_facility mmf on mmf.id = tdo.medical_facility_id " +
            "left join m_location ml on ml.id = mmf.location_id where md.id = :id and tdo.is_delete = false", nativeQuery = true)
    List<Map<String, Object>> getPraktekById(long id);

    @Query(value = "select mmf.id, mmf.name as faskes, mmf.full_address, tdo.specialization, min(tdotp.price_start_from) "+
    "from t_doctor_office tdo join m_doctor md on tdo.doctor_id = md.id "+
    "join m_medical_facility mmf on tdo.medical_facility_id = mmf.id "+
    "join t_doctor_office_treatment tdot on tdot.doctor_office_id = tdo.id "+
    "join t_doctor_office_treatment_price tdotp on tdotp.doctor_office_treatment_id = tdot.id "+
    "where md.id = :id and tdo.end_date isnull and mmf.is_delete = false "+
    "group by mmf.id, mmf.name, mmf.full_address , tdo.specialization ", nativeQuery = true)
    List<Map<String, Object>> getLokasiPraktek(long id);

    @Query(value = "select mmfs.day, mmfs.time_schedule_start, mmfs.time_schedule_end "+
    "from m_medical_facility_schedule mmfs "+
    "join t_doctor_office_schedule tdos on mmfs.id = tdos.medical_facility_schedule_id "+
    "where mmfs.medical_facility_id = :idmed and tdos.doctor_id = :id and mmfs.is_delete = false", nativeQuery = true)
    List<Map<String, Object>> getJadwal(long id, long idmed);

    @Query(value = "select tdos.doctor_id, mmfs.day , mmfs.time_schedule_start , mmfs.time_schedule_end, mmf.name as faskes, mmf.id "+
    "from t_doctor_office_schedule tdos join m_medical_facility_schedule mmfs on tdos.medical_facility_schedule_id = mmfs.id "+
    "join m_medical_facility mmf on mmf.id = mmfs.medical_facility_id "+
    "where tdos.doctor_id =:id and mmf.id = 9 and mmfs.is_delete = false", nativeQuery = true)
    List<Map<String, Object>> jadwalOnline(long id);

    @Query(value = "select mmf.id, mmf.name as faskes, tdt.name, tdotp.price "+
    "from t_doctor_office tdo "+
    "join m_medical_facility mmf on tdo.medical_facility_id = mmf.id "+
    "join t_doctor_office_treatment tdot on tdot.doctor_office_id = tdo.id "+
    "join t_doctor_treatment tdt on tdt.id = tdot.doctor_treatment_id "+
    "join t_doctor_office_treatment_price tdotp on tdotp.doctor_office_treatment_id = tdot.id "+
    "where tdo.doctor_id = :id and mmf.id = 9 and tdt.is_delete = false" , nativeQuery = true)
    Map<String, Object> getHargaByFaskes(long id);
}
