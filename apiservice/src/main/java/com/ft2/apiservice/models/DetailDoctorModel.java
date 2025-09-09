package com.ft2.apiservice.models;

public interface DetailDoctorModel {
    
    Long getId();
    String getFullname();
    String getImage_path();
    byte[] getImage();
    String getSpecialization();
    int getExperience();

}
