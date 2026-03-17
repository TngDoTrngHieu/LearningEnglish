/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.th.pojo;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author hieu
 */
@Entity
@Table(name = "progress_trackers")
@NamedQueries({
    @NamedQuery(name = "ProgressTrackers.findAll", query = "SELECT p FROM ProgressTrackers p"),
    @NamedQuery(name = "ProgressTrackers.findById", query = "SELECT p FROM ProgressTrackers p WHERE p.id = :id"),
    @NamedQuery(name = "ProgressTrackers.findBySkill", query = "SELECT p FROM ProgressTrackers p WHERE p.skill = :skill"),
    @NamedQuery(name = "ProgressTrackers.findByScore", query = "SELECT p FROM ProgressTrackers p WHERE p.score = :score"),
    @NamedQuery(name = "ProgressTrackers.findByCreatedAt", query = "SELECT p FROM ProgressTrackers p WHERE p.createdAt = :createdAt"),
    @NamedQuery(name = "ProgressTrackers.findByUpdatedAt", query = "SELECT p FROM ProgressTrackers p WHERE p.updatedAt = :updatedAt")})
public class ProgressTrackers implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Long id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 9)
    @Column(name = "skill")
    private String skill;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "score")
    private BigDecimal score;
    @Basic(optional = false)
    @NotNull
    @Column(name = "created_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    @Basic(optional = false)
    @NotNull
    @Column(name = "updated_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt;
    @JoinColumn(name = "study_plan_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private StudyPlans studyPlanId;
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Users userId;

    public ProgressTrackers() {
    }

    public ProgressTrackers(Long id) {
        this.id = id;
    }

    public ProgressTrackers(Long id, String skill, BigDecimal score, Date createdAt, Date updatedAt) {
        this.id = id;
        this.skill = skill;
        this.score = score;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    public BigDecimal getScore() {
        return score;
    }

    public void setScore(BigDecimal score) {
        this.score = score;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public StudyPlans getStudyPlanId() {
        return studyPlanId;
    }

    public void setStudyPlanId(StudyPlans studyPlanId) {
        this.studyPlanId = studyPlanId;
    }

    public Users getUserId() {
        return userId;
    }

    public void setUserId(Users userId) {
        this.userId = userId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ProgressTrackers)) {
            return false;
        }
        ProgressTrackers other = (ProgressTrackers) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.th.pojo.ProgressTrackers[ id=" + id + " ]";
    }
    
}
