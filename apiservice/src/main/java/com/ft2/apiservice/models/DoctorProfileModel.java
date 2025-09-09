package com.ft2.apiservice.models;


public interface DoctorProfileModel {
    
    String getFullname();
    String getImage_path();
    byte[] getImage();
    String getSpecialization();
    long getDoctor_id();
}
