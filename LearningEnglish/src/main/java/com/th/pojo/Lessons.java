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
import java.util.Date;
import java.util.Set;

/**
 *
 * @author hieu
 */
@Entity
@Table(name = "lessons")
@NamedQueries({
    @NamedQuery(name = "Lessons.findAll", query = "SELECT l FROM Lessons l"),
    @NamedQuery(name = "Lessons.findById", query = "SELECT l FROM Lessons l WHERE l.id = :id"),
    @NamedQuery(name = "Lessons.findByTitle", query = "SELECT l FROM Lessons l WHERE l.title = :title"),
    @NamedQuery(name = "Lessons.findByImageUrl", query = "SELECT l FROM Lessons l WHERE l.imageUrl = :imageUrl"),
    @NamedQuery(name = "Lessons.findByCreatedAt", query = "SELECT l FROM Lessons l WHERE l.createdAt = :createdAt"),
    @NamedQuery(name = "Lessons.findByUpdatedAt", query = "SELECT l FROM Lessons l WHERE l.updatedAt = :updatedAt")})
public class Lessons implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Long id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "title")
    private String title;
    @Size(max = 1024)
    @Column(name = "image_url")
    private String imageUrl;
    @Lob
    @Size(max = 2147483647)
    @Column(name = "content")
    private String content;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "lessonId")
    private Set<UserSpeakingAnswers> userSpeakingAnswersSet;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "lessonId")
    private Set<Sections> sectionsSet;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "lessonId")
    private Set<PracticeSessions> practiceSessionsSet;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "lessonId")
    private Set<UserWritingAnswers> userWritingAnswersSet;
    @JoinColumn(name = "category_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Categories categoryId;
    @JoinColumn(name = "lesson_type_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private LessonTypes lessonTypeId;

    public Lessons() {
    }

    public Lessons(Long id) {
        this.id = id;
    }

    public Lessons(Long id, String title, Date createdAt, Date updatedAt) {
        this.id = id;
        this.title = title;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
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

    public Set<UserSpeakingAnswers> getUserSpeakingAnswersSet() {
        return userSpeakingAnswersSet;
    }

    public void setUserSpeakingAnswersSet(Set<UserSpeakingAnswers> userSpeakingAnswersSet) {
        this.userSpeakingAnswersSet = userSpeakingAnswersSet;
    }

    public Set<Sections> getSectionsSet() {
        return sectionsSet;
    }

    public void setSectionsSet(Set<Sections> sectionsSet) {
        this.sectionsSet = sectionsSet;
    }

    public Set<PracticeSessions> getPracticeSessionsSet() {
        return practiceSessionsSet;
    }

    public void setPracticeSessionsSet(Set<PracticeSessions> practiceSessionsSet) {
        this.practiceSessionsSet = practiceSessionsSet;
    }

    public Set<UserWritingAnswers> getUserWritingAnswersSet() {
        return userWritingAnswersSet;
    }

    public void setUserWritingAnswersSet(Set<UserWritingAnswers> userWritingAnswersSet) {
        this.userWritingAnswersSet = userWritingAnswersSet;
    }

    public Categories getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Categories categoryId) {
        this.categoryId = categoryId;
    }

    public LessonTypes getLessonTypeId() {
        return lessonTypeId;
    }

    public void setLessonTypeId(LessonTypes lessonTypeId) {
        this.lessonTypeId = lessonTypeId;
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
        if (!(object instanceof Lessons)) {
            return false;
        }
        Lessons other = (Lessons) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.th.pojo.Lessons[ id=" + id + " ]";
    }
    
}
