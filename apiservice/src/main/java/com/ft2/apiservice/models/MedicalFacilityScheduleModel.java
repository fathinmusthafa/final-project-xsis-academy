package com.ft2.apiservice.models;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "mMedicalFacilitySchedule")
public class MedicalFacilityScheduleModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private long medical_facility_id;

    @Column(length = 10)
    private String day;

    @Column(length = 10)
    private String time_schedule_start;

    @Column(length = 10)
    private String time_schedule_end;

    @Column(columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdOn;

    private Long createdBy;

    private LocalDateTime modifiedOn;

    private Long modifiedBy;

    private LocalDateTime deletedOn;

    private Long deletedBy;

    @Column(columnDefinition = "BOOLEAN DEFAULT false") //set defaul menjadi false
    private boolean isDelete;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getMedical_facility_id() {
        return medical_facility_id;
    }

    public void setMedical_facility_id(long medical_facility_id) {
        this.medical_facility_id = medical_facility_id;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getTime_schedule_start() {
        return time_schedule_start;
    }

    public void setTime_schedule_start(String time_schedule_start) {
        this.time_schedule_start = time_schedule_start;
    }

    public String getTime_schedule_end() {
        return time_schedule_end;
    }

    public void setTime_schedule_end(String time_schedule_end) {
        this.time_schedule_end = time_schedule_end;
    }

    public LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(LocalDateTime createdOn) {
        this.createdOn = createdOn;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public LocalDateTime getModifiedOn() {
        return modifiedOn;
    }

    public void setModifiedOn(LocalDateTime modifiedOn) {
        this.modifiedOn = modifiedOn;
    }

    public Long getModifiedBy() {
        return modifiedBy;
    }

    public void setModifiedBy(Long modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public LocalDateTime getDeletedOn() {
        return deletedOn;
    }

    public void setDeletedOn(LocalDateTime deletedOn) {
        this.deletedOn = deletedOn;
    }

    public Long getDeletedBy() {
        return deletedBy;
    }

    public void setDeletedBy(Long deletedBy) {
        this.deletedBy = deletedBy;
    }

    public boolean isDelete() {
        return isDelete;
    }

    public void setDelete(boolean isDelete) {
        this.isDelete = isDelete;
    }
    
}
