package com.ft2.apiservice.models;



public class RegisterModel {

    private BiodataModel biodata;
    private UserModel user;
    

    public BiodataModel getBiodata() {
        return biodata;
    }
    public void setBiodata(BiodataModel biodata) {
        this.biodata = biodata;
    }
    public UserModel getUser() {
        return user;
    }
    public void setUser(UserModel user) {
        this.user = user;
    }

    
}
