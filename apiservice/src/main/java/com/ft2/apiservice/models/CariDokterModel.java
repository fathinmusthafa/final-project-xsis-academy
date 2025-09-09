package com.ft2.apiservice.models;


public interface CariDokterModel {
    Long getId();
    String getFullname();
    String getSpesialisasi();
    String getLokasi();
    int getPengalaman();
    String getImage_path();
    byte[] getImage();
    

    // String getFullname();
    // List<Map<String,Object>> getSpesialisasi();
    // List<Map<String,Object>> getTindakan();
    // List<Map<String,Object>> getFaskes();
    // List<Map<String,Object>> getLokasi();
    // int getPengalaman();
    // String getImage_path();
    
}
