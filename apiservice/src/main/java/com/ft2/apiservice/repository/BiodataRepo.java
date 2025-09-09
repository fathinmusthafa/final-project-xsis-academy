package com.ft2.apiservice.repository;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.BiodataModel;


@Transactional
public interface BiodataRepo extends JpaRepository<BiodataModel, Long> {

  @Query(value = "select * from m_biodata where is_delete = false order by id", nativeQuery = true)
  List<BiodataModel> getBiodata();

  @Query(value = "select * from m_biodata mb where id = :id and is_delete = false order by id", nativeQuery = true)
  BiodataModel getBiodataById(long id);

  @Modifying
  @Query(value = "update m_biodata set fullname=:nama, mobile_phone=:mp where id=:id", nativeQuery = true)
  Map<String,Object> edtBio(String nama, String mp, long id);

  @Modifying
  @Query(value = "update m_biodata set image=:img, image_path= :imgpath, modified_on=now(), modified_by= :mb where id=:id", nativeQuery = true)
  void edtImg(byte[] img, String imgpath, Long mb, long id);

  // @Modifying
  // @Query(value = "select m_biodata.id, m_biodata.fullname, extract(year from
  // age(now(), m_customer.dob)) as umur, m_customer_relation.\"name\", count
  // (t_appointment.appointment_date) as jumlah_janji,
  // count(t_customer_chat_history.chat_content) as jumlah_chat "
  // +"from m_biodata join m_user on m_biodata.id = m_user.biodata_id join
  // m_customer on m_biodata.id = m_customer.biodata_id "
  // +"join t_customer_chat on m_customer.id = t_customer_chat.customer_id join
  // m_customer_member on m_customer.id = m_customer_member.customer_id "
  // +"join m_customer_relation on m_customer_member.customer_relation_id =
  // m_customer_relation.id "
  // +"join t_customer_chat_history on
  // t_customer_chat.id=t_customer_chat_history.customer_chat_id "
  // +"join t_appointment on m_customer.id = t_appointment.customer_id group by
  // m_biodata.id,m_customer.dob, m_customer_relation.\"name\"", nativeQuery =
  // true)
  // List<Map<Object,Object>> getAllPasien();

  @Modifying
  @Query(value = "select m_biodata.id, m_biodata.fullname, extract(year from age(now(), m_customer.dob)) as umur, m_customer_relation.\"name\", count (t_appointment.appointment_date) as jumlah_janji, count(t_customer_chat_history.chat_content) as jumlah_chat "
      + "from m_biodata join m_user on m_biodata.id = m_user.biodata_id join m_customer on m_biodata.id = m_customer.biodata_id "
      + "join t_customer_chat on m_customer.id = t_customer_chat.customer_id join m_customer_member on m_customer.id = m_customer_member.customer_id "
      + "join m_customer_relation on m_customer_member.customer_relation_id = m_customer_relation.id "
      + "join t_customer_chat_history on t_customer_chat.id=t_customer_chat_history.customer_chat_id "
      + "join t_appointment on m_customer.id = t_appointment.customer_id "
      + "where ( fullname ilike %:cari% ) group by m_biodata.id,m_customer.dob, m_customer_relation.\"name\"", nativeQuery = true)
  List<Map<Object, Object>> getAllPasien(String cari);

  @Modifying
  @Query(value = "WITH daftar as ( " +
      " insert into m_biodata (fullname, mobile_phone) " +
      " values (:name, :phone) " +
      " returning id " +
      " ) " +
      " insert into m_user (biodata_id, email, password, role_id) " +
      " values ((select daftar.id from daftar), :email, :password, :roleId) ", nativeQuery = true)
  void pendaftaran(String name, String phone, String email, String password, Long roleId);

  @Modifying
  @Query(value = "insert into m_biodata(fullname) values(:fullname)", nativeQuery = true)
  void addPasi(String fullname);

  @Query(value = "select max(id) from m_biodata ",nativeQuery = true)
  Long getidBioNew();

}
