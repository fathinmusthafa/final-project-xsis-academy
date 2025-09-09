package com.ft2.apiservice.models;

public interface MenuByRoleModel {
    Long getRole_id();
    Long getMenu_id();
    Long getParent_id();
    String getMenu_name();
    String getUrl();
    String getRole_name();
    String getBig_icon();
    String getSmall_icon();
}
