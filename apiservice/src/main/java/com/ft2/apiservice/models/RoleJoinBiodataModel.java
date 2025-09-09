package com.ft2.apiservice.models;

import java.time.LocalDateTime;

public interface RoleJoinBiodataModel {

    Long getid();

    String getname();

    String getfullname();

    String getcode();

    Long createdBy();

    LocalDateTime createdOn();

    Boolean delete();

    Long deletedBy();

    LocalDateTime deletedOn();

    Long modifiedBy();

    Long modifiedOn();

}
