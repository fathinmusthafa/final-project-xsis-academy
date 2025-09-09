package com.ft2.apiservice.models;

import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

// @SqlResultSetMapping(
//     name = "doctorMapping",
//     classes = {
//         @ConstructorResult(
//             targetClass = ModelCari.class,
//             columns = {
//                 @ColumnResult(name = "fullname"),
//                 @ColumnResult(name = "faskes", type = Array.class ),
//                 @ColumnResult(name = "tindakan", type = Array.class ),
//                 @ColumnResult(name = "lokasi", type = Array.class ),
//                 @ColumnResult(name = "spesialisasi", type = Array.class ),
//             }
//         )
//     }
// )

// @NamedNativeQuery(
//     name = "DoctorModel.getAllDoctors",
//     query = "select mb.fullname, array_agg(tdo.specialization) as spesialisasi, array_agg(tdt.name) as tindakan," +
//     " array_agg(mmf.name) as faskes , array_agg(ml.name) as lokasi " +
//     " from m_biodata mb join m_doctor md on mb.id = md.biodata_id" +
//     " join t_doctor_office tdo on tdo.doctor_id = md.id" +
//     " join t_doctor_treatment tdt on tdt.doctor_id = md.id" +
//     " join m_medical_facility mmf on mmf.id = tdo.medical_facility_id" +
//     " join m_location ml on ml.id = mmf.location_id group by mb.fullname",
//     resultSetMapping = "doctorMapping",
//     resultClass = ModelCari.class
// )

@Entity
@Table(name = "mDoctor")
public class DoctorModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private long biodataId;

    @Column(length = 50)
    private String str;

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

    public long getBiodataId() {
        return biodataId;
    }

    public void setBiodataId(long biodataId) {
        this.biodataId = biodataId;
    }

    public String getStr() {
        return str;
    }

    public void setStr(String str) {
        this.str = str;
    }

    
}
