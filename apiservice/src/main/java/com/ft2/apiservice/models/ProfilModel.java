package com.ft2.apiservice.models;

import java.time.LocalDate;

public interface ProfilModel {
    Long getId();

    String getMobile_phone();

    String getFullname();

    LocalDate getDob();

    String getEmail();

    String getPassword();
}
