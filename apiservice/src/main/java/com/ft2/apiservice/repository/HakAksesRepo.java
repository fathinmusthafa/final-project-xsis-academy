package com.ft2.apiservice.repository;

import javax.transaction.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.RoleJoinBiodataModel;
import com.ft2.apiservice.models.RoleModel;

@Transactional
public interface  HakAksesRepo extends JpaRepository<RoleModel, Long>  {
    

    // @Query(value = "select * from m_role where is_delete=false and ( name ilike %:cari%) order by id", nativeQuery = true)
    // Page<RoleModel> getAllRole(Pageable pageable,String cari);

    @Query(value = "select mb.fullname, mr.code , mr.name, mr.id, mr.created_by, mr.created_on, mr.deleted_by, mr.deleted_on, mr.is_delete, mr.modified_by, mr.modified_on  from m_role mr " + 
                    " left join m_biodata mb on mb.id= mr.modified_by  " + 
                    " where (mr.name ilike %:cari%) order by mr.id " , nativeQuery = true)
    Page<RoleJoinBiodataModel> getAllRole(Pageable pageable,String cari);

    @Query(value = "select * from m_role where id=:id and is_delete=false order by id", nativeQuery = true)
    RoleModel getRelationRoleById(long id);

    @Modifying
    @Query(value = "insert into m_role (name,code,created_by) values (:name , :code, :createdBy) ", nativeQuery = true)
    void addRole(String name, String code, Long createdBy);
    
    @Modifying
    @Query(value = "update m_role set name=:name, code=:code, modified_on=now(), modified_by=:mb where id=:id",nativeQuery = true)
    void editRole(String name, String code, Long id, long mb);
    
    @Modifying
    @Query(value = "update m_role set is_delete=true, deleted_on=now(), deleted_by=:dl where id=:id", nativeQuery = true)
    void dltByid(Long id, long dl);

}
