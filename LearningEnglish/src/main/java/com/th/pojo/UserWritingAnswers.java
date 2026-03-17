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
import jakarta.persistence.Lob;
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
@Table(name = "user_writing_answers")
@NamedQueries({
    @NamedQuery(name = "UserWritingAnswers.findAll", query = "SELECT u FROM UserWritingAnswers u"),
    @NamedQuery(name = "UserWritingAnswers.findById", query = "SELECT u FROM UserWritingAnswers u WHERE u.id = :id"),
    @NamedQuery(name = "UserWritingAnswers.findByTaskScore", query = "SELECT u FROM UserWritingAnswers u WHERE u.taskScore = :taskScore"),
    @NamedQuery(name = "UserWritingAnswers.findByCoherenceScore", query = "SELECT u FROM UserWritingAnswers u WHERE u.coherenceScore = :coherenceScore"),
    @NamedQuery(name = "UserWritingAnswers.findByLexicalScore", query = "SELECT u FROM UserWritingAnswers u WHERE u.lexicalScore = :lexicalScore"),
    @NamedQuery(name = "UserWritingAnswers.findByGrammarScore", query = "SELECT u FROM UserWritingAnswers u WHERE u.grammarScore = :grammarScore"),
    @NamedQuery(name = "UserWritingAnswers.findByOverallScore", query = "SELECT u FROM UserWritingAnswers u WHERE u.overallScore = :overallScore"),
    @NamedQuery(name = "UserWritingAnswers.findByDurationSeconds", query = "SELECT u FROM UserWritingAnswers u WHERE u.durationSeconds = :durationSeconds"),
    @NamedQuery(name = "UserWritingAnswers.findByCreatedAt", query = "SELECT u FROM UserWritingAnswers u WHERE u.createdAt = :createdAt"),
    @NamedQuery(name = "UserWritingAnswers.findByUpdatedAt", query = "SELECT u FROM UserWritingAnswers u WHERE u.updatedAt = :updatedAt")})
public class UserWritingAnswers implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Long id;
    @Basic(optional = false)
    @NotNull
    @Lob
    @Size(min = 1, max = 2147483647)
    @Column(name = "content")
    private String content;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "feedback")
    private String feedback;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "task_score")
    private BigDecimal taskScore;
    @Column(name = "coherence_score")
    private BigDecimal coherenceScore;
    @Column(name = "lexical_score")
    private BigDecimal lexicalScore;
    @Column(name = "grammar_score")
    private BigDecimal grammarScore;
    @Column(name = "overall_score")
    private BigDecimal overallScore;
    @Basic(optional = false)
    @NotNull
    @Column(name = "duration_seconds")
    private int durationSeconds;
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
    @JoinColumn(name = "lesson_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Lessons lessonId;
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Users userId;

    public UserWritingAnswers() {
    }

    public UserWritingAnswers(Long id) {
        this.id = id;
    }

    public UserWritingAnswers(Long id, String content, int durationSeconds, Date createdAt, Date updatedAt) {
        this.id = id;
        this.content = content;
        this.durationSeconds = durationSeconds;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public BigDecimal getTaskScore() {
        return taskScore;
    }

    public void setTaskScore(BigDecimal taskScore) {
        this.taskScore = taskScore;
    }

    public BigDecimal getCoherenceScore() {
        return coherenceScore;
    }

    public void setCoherenceScore(BigDecimal coherenceScore) {
        this.coherenceScore = coherenceScore;
    }

    public BigDecimal getLexicalScore() {
        return lexicalScore;
    }

    public void setLexicalScore(BigDecimal lexicalScore) {
        this.lexicalScore = lexicalScore;
    }

    public BigDecimal getGrammarScore() {
        return grammarScore;
    }

    public void setGrammarScore(BigDecimal grammarScore) {
        this.grammarScore = grammarScore;
    }

    public BigDecimal getOverallScore() {
        return overallScore;
    }

    public void setOverallScore(BigDecimal overallScore) {
        this.overallScore = overallScore;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public void setDurationSeconds(int durationSeconds) {
        this.durationSeconds = durationSeconds;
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
        if (!(object instanceof UserWritingAnswers)) {
            return false;
        }
        UserWritingAnswers other = (UserWritingAnswers) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.th.pojo.UserWritingAnswers[ id=" + id + " ]";
    }
    
}
