/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.th.pojo;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

/**
 *
 * @author hieu
 */
@Entity
@Table(name = "study_plans")
@NamedQueries({
    @NamedQuery(name = "StudyPlans.findAll", query = "SELECT s FROM StudyPlans s"),
    @NamedQuery(name = "StudyPlans.findById", query = "SELECT s FROM StudyPlans s WHERE s.id = :id"),
    @NamedQuery(name = "StudyPlans.findByDurationDays", query = "SELECT s FROM StudyPlans s WHERE s.durationDays = :durationDays"),
    @NamedQuery(name = "StudyPlans.findByGoalScore", query = "SELECT s FROM StudyPlans s WHERE s.goalScore = :goalScore"),
    @NamedQuery(name = "StudyPlans.findByCreatedAt", query = "SELECT s FROM StudyPlans s WHERE s.createdAt = :createdAt"),
    @NamedQuery(name = "StudyPlans.findByUpdatedAt", query = "SELECT s FROM StudyPlans s WHERE s.updatedAt = :updatedAt")})
public class StudyPlans implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Long id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "duration_days")
    private int durationDays;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "goal_score")
    private BigDecimal goalScore;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "studyPlanId")
    private Set<ProgressTrackers> progressTrackersSet;
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Users userId;

    public StudyPlans() {
    }

    public StudyPlans(Long id) {
        this.id = id;
    }

    public StudyPlans(Long id, int durationDays, Date createdAt, Date updatedAt) {
        this.id = id;
        this.durationDays = durationDays;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(int durationDays) {
        this.durationDays = durationDays;
    }

    public BigDecimal getGoalScore() {
        return goalScore;
    }

    public void setGoalScore(BigDecimal goalScore) {
        this.goalScore = goalScore;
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

    public Set<ProgressTrackers> getProgressTrackersSet() {
        return progressTrackersSet;
    }

    public void setProgressTrackersSet(Set<ProgressTrackers> progressTrackersSet) {
        this.progressTrackersSet = progressTrackersSet;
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
        if (!(object instanceof StudyPlans)) {
            return false;
        }
        StudyPlans other = (StudyPlans) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.th.pojo.StudyPlans[ id=" + id + " ]";
    }
    
}
