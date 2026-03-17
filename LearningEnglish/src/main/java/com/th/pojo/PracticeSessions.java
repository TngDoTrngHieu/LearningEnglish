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
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

/**
 *
 * @author hieu
 */
@Entity
@Table(name = "practice_sessions")
@NamedQueries({
    @NamedQuery(name = "PracticeSessions.findAll", query = "SELECT p FROM PracticeSessions p"),
    @NamedQuery(name = "PracticeSessions.findById", query = "SELECT p FROM PracticeSessions p WHERE p.id = :id"),
    @NamedQuery(name = "PracticeSessions.findByStartAt", query = "SELECT p FROM PracticeSessions p WHERE p.startAt = :startAt"),
    @NamedQuery(name = "PracticeSessions.findByDurationSeconds", query = "SELECT p FROM PracticeSessions p WHERE p.durationSeconds = :durationSeconds"),
    @NamedQuery(name = "PracticeSessions.findByScore", query = "SELECT p FROM PracticeSessions p WHERE p.score = :score"),
    @NamedQuery(name = "PracticeSessions.findByCreatedAt", query = "SELECT p FROM PracticeSessions p WHERE p.createdAt = :createdAt"),
    @NamedQuery(name = "PracticeSessions.findByUpdatedAt", query = "SELECT p FROM PracticeSessions p WHERE p.updatedAt = :updatedAt")})
public class PracticeSessions implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Long id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "start_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date startAt;
    @Basic(optional = false)
    @NotNull
    @Column(name = "duration_seconds")
    private int durationSeconds;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "score")
    private BigDecimal score;
    @Lob
    @Size(max = 65535)
    @Column(name = "feedback")
    private String feedback;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "sessionId")
    private Set<UserAnswers> userAnswersSet;
    @JoinColumn(name = "lesson_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Lessons lessonId;
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Users userId;

    public PracticeSessions() {
    }

    public PracticeSessions(Long id) {
        this.id = id;
    }

    public PracticeSessions(Long id, Date startAt, int durationSeconds, BigDecimal score, Date createdAt, Date updatedAt) {
        this.id = id;
        this.startAt = startAt;
        this.durationSeconds = durationSeconds;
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

    public Date getStartAt() {
        return startAt;
    }

    public void setStartAt(Date startAt) {
        this.startAt = startAt;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public void setDurationSeconds(int durationSeconds) {
        this.durationSeconds = durationSeconds;
    }

    public BigDecimal getScore() {
        return score;
    }

    public void setScore(BigDecimal score) {
        this.score = score;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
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

    public Set<UserAnswers> getUserAnswersSet() {
        return userAnswersSet;
    }

    public void setUserAnswersSet(Set<UserAnswers> userAnswersSet) {
        this.userAnswersSet = userAnswersSet;
    }

    public Lessons getLessonId() {
        return lessonId;
    }

    public void setLessonId(Lessons lessonId) {
        this.lessonId = lessonId;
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
        if (!(object instanceof PracticeSessions)) {
            return false;
        }
        PracticeSessions other = (PracticeSessions) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.th.pojo.PracticeSessions[ id=" + id + " ]";
    }
    
}
