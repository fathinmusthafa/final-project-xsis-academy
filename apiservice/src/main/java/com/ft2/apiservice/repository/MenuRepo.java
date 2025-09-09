package com.ft2.apiservice.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ft2.apiservice.models.MenuByRoleModel;
import com.ft2.apiservice.models.MenuModel;
// import com.ft2.apiservice.models.SubmenuModel;

public interface MenuRepo extends JpaRepository<MenuModel,Long>{
    
    @Query(value = "select * from m_menu order by id", nativeQuery = true)
    List<MenuModel> getAll();

    @Query(value = "select mm.name as menu_name, mm.url , mm.big_icon , mm.small_icon , " +
    "mmr.role_id, mr.name as role_name "+
    "from m_menu mm join m_menu_role mmr on mm.id = mmr.menu_id join m_role mr on mmr.role_id  = mr.id ", nativeQuery = true)
    List<MenuByRoleModel> getAllByRole();

    @Query(value = "select mm.name as menu_name, mm.url , mm.big_icon , mm.small_icon , mmr.role_id, mm.parent_id, mr.name as role_name, mmr.menu_id "+
    "from m_menu mm join m_menu_role mmr on mm.id = mmr.menu_id join m_role mr on mmr.role_id  = mr.id "+
    "where mr.id  = :idr and mm.parent_id isnull and mm.is_delete = false", nativeQuery = true)
    List<MenuByRoleModel> getByRole(long idr);

    @Query(value = "select mm.name as menu_name, mm.url , mm.big_icon , mm.small_icon , mmr.role_id, mm.parent_id, mr.name as role_name, mmr.menu_id "+
    "from m_menu mm join m_menu_role mmr on mm.id = mmr.menu_id join m_role mr on mmr.role_id  = mr.id "+
    "where mr.id  = :idr and mm.is_delete = false", nativeQuery = true)
    List<MenuByRoleModel> getSubmenuById(long idr);

    @Query(value = "select distinct mm.name as menu_name, mm2.parent_id "+
    "from m_menu mm left join m_menu mm2 on mm2.parent_id = mm.id join m_menu_role mmr on mm.id = mmr.menu_id join m_role mr on mmr.role_id  = mr.id "+
    "where mm2.parent_id = mm.id and mr.id  = :idr and mm.is_delete = false", nativeQuery = true)
    List<Map<String,Object>> getToggleParent(long idr);

}
