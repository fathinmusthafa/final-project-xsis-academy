package com.ft2.apiservice.repository;

import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.AppointmentModel;

public interface AppointmentRepo extends JpaRepository<AppointmentModel, Long>{

    @Query(value = "select count(ta.appointment_date) as janji from m_doctor md " + 
            "left join t_doctor_office tdo on md.id = tdo.doctor_id " + 
            "left join t_appointment ta on tdo.id = ta.doctor_office_id " + 
            "where ta.is_delete = false and md.id = :id", nativeQuery = true)
    Map<String, Object> getJanji(long id);
}
