package com.ft2.apiservice.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "tAppointment")
public class AppointmentModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private long customerId;
    private long doctorOfficeId;
    private long doctorOfficeScheduleId;
    private long doctorOfficeTreatmentId;
    private LocalDate appointmentDate;

    @Column(columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdOn;

    private Long createdBy;

    private LocalDateTime modifiedOn;

    private Long modifiedBy;

    private LocalDateTime deletedOn;

    private Long deletedBy;

    @Column(columnDefinition = "BOOLEAN DEFAULT false") //set defaul menjadi false
    private boolean isDelete;

    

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

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(long customerId) {
        this.customerId = customerId;
    }

    public long getDoctorOfficeId() {
        return doctorOfficeId;
    }

    public void setDoctorOfficeId(long doctorOfficeId) {
        this.doctorOfficeId = doctorOfficeId;
    }

    public long getDoctorOfficeScheduleId() {
        return doctorOfficeScheduleId;
    }

    public void setDoctorOfficeScheduleId(long doctorOfficeScheduleId) {
        this.doctorOfficeScheduleId = doctorOfficeScheduleId;
    }

    public long getDoctorOfficeTreatmentId() {
        return doctorOfficeTreatmentId;
    }

    public void setDoctorOfficeTreatmentId(long doctorOfficeTreatmentId) {
        this.doctorOfficeTreatmentId = doctorOfficeTreatmentId;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

}
