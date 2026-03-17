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
@Table(name = "users")
@NamedQueries({
    @NamedQuery(name = "Users.findAll", query = "SELECT u FROM Users u"),
    @NamedQuery(name = "Users.findById", query = "SELECT u FROM Users u WHERE u.id = :id"),
    @NamedQuery(name = "Users.findByFirstname", query = "SELECT u FROM Users u WHERE u.firstname = :firstname"),
    @NamedQuery(name = "Users.findByLastname", query = "SELECT u FROM Users u WHERE u.lastname = :lastname"),
    @NamedQuery(name = "Users.findByEmail", query = "SELECT u FROM Users u WHERE u.email = :email"),
    @NamedQuery(name = "Users.findByPasswordHash", query = "SELECT u FROM Users u WHERE u.passwordHash = :passwordHash"),
    @NamedQuery(name = "Users.findByRole", query = "SELECT u FROM Users u WHERE u.role = :role"),
    @NamedQuery(name = "Users.findByAvatarUrl", query = "SELECT u FROM Users u WHERE u.avatarUrl = :avatarUrl"),
    @NamedQuery(name = "Users.findByCreatedAt", query = "SELECT u FROM Users u WHERE u.createdAt = :createdAt"),
    @NamedQuery(name = "Users.findByUpdatedAt", query = "SELECT u FROM Users u WHERE u.updatedAt = :updatedAt")})
public class Users implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Long id;
    @Size(max = 100)
    @Column(name = "firstname")
    private String firstname;
    @Size(max = 100)
    @Column(name = "lastname")
    private String lastname;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "email")
    private String email;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "password_hash")
    private String passwordHash;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "role")
    private String role;
    @Size(max = 1024)
    @Column(name = "avatar_url")
    private String avatarUrl;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "userId")
    private Set<ProgressTrackers> progressTrackersSet;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "userId")
    private Set<Vocabularies> vocabulariesSet;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "userId")
    private Set<Payments> paymentsSet;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "userId")
    private Set<UserSpeakingAnswers> userSpeakingAnswersSet;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "userId")
    private Set<UserVips> userVipsSet;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "userId")
    private Set<PracticeSessions> practiceSessionsSet;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "userId")
    private Set<UserWritingAnswers> userWritingAnswersSet;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "userId")
    private Set<StudyPlans> studyPlansSet;

    public Users() {
    }

    public Users(Long id) {
        this.id = id;
    }

    public Users(Long id, String email, String passwordHash, String role, Date createdAt, Date updatedAt) {
        this.id = id;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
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

    public Set<Vocabularies> getVocabulariesSet() {
        return vocabulariesSet;
    }

    public void setVocabulariesSet(Set<Vocabularies> vocabulariesSet) {
        this.vocabulariesSet = vocabulariesSet;
    }

    public Set<Payments> getPaymentsSet() {
        return paymentsSet;
    }

    public void setPaymentsSet(Set<Payments> paymentsSet) {
        this.paymentsSet = paymentsSet;
    }

    public Set<UserSpeakingAnswers> getUserSpeakingAnswersSet() {
        return userSpeakingAnswersSet;
    }

    public void setUserSpeakingAnswersSet(Set<UserSpeakingAnswers> userSpeakingAnswersSet) {
        this.userSpeakingAnswersSet = userSpeakingAnswersSet;
    }

    public Set<UserVips> getUserVipsSet() {
        return userVipsSet;
    }

    public void setUserVipsSet(Set<UserVips> userVipsSet) {
        this.userVipsSet = userVipsSet;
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

    public Set<StudyPlans> getStudyPlansSet() {
        return studyPlansSet;
    }

    public void setStudyPlansSet(Set<StudyPlans> studyPlansSet) {
        this.studyPlansSet = studyPlansSet;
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
        if (!(object instanceof Users)) {
            return false;
        }
        Users other = (Users) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.th.pojo.Users[ id=" + id + " ]";
    }
    
}
