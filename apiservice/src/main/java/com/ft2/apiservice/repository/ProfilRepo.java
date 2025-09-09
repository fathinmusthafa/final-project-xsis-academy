package com.ft2.apiservice.repository;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.BiodataModel;
import com.ft2.apiservice.models.ProfilModel;

@Transactional
public interface ProfilRepo extends JpaRepository<BiodataModel, Long> {
    @Query(value = "select mb.id,mb.mobile_phone, mb.image, mb.fullname, mc.dob, mu.email, mu.password\n" + //
            "from m_biodata mb join m_customer mc on  mb.id = mc.biodata_id\n" + //
            "join m_user mu on mu.biodata_id = mb.id where mb.id = :id", nativeQuery = true)
    ProfilModel getById(long id);
}
