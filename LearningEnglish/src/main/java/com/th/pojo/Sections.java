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
@Table(name = "sections")
@NamedQueries({
    @NamedQuery(name = "Sections.findAll", query = "SELECT s FROM Sections s"),
    @NamedQuery(name = "Sections.findById", query = "SELECT s FROM Sections s WHERE s.id = :id"),
    @NamedQuery(name = "Sections.findByPosition", query = "SELECT s FROM Sections s WHERE s.position = :position"),
    @NamedQuery(name = "Sections.findByCreatedAt", query = "SELECT s FROM Sections s WHERE s.createdAt = :createdAt"),
    @NamedQuery(name = "Sections.findByUpdatedAt", query = "SELECT s FROM Sections s WHERE s.updatedAt = :updatedAt")})
public class Sections implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Long id;
    @Basic(optional = false)
    @NotNull
    @Column(name = "position")
    private int position;
    @Lob
    @Size(max = 1073741824)
    @Column(name = "content")
    private String content;
    @Lob
    @Size(max = 1073741824)
    @Column(name = "question")
    private String question;
    @Lob
    @Size(max = 1073741824)
    @Column(name = "options")
    private String options;
    @Lob
    @Size(max = 1073741824)
    @Column(name = "answer")
    private String answer;
    @Lob
    @Size(max = 1073741824)
    @Column(name = "correct_answer")
    private String correctAnswer;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "sectionId")
    private Set<UserAnswers> userAnswersSet;
    @JoinColumn(name = "lesson_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Lessons lessonId;
    @JoinColumn(name = "section_type_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private SectionTypes sectionTypeId;

    public Sections() {
    }

    public Sections(Long id) {
        this.id = id;
    }

    public Sections(Long id, int position, Date createdAt, Date updatedAt) {
        this.id = id;
        this.position = position;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getOptions() {
        return options;
    }

    public void setOptions(String options) {
        this.options = options;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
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

    public SectionTypes getSectionTypeId() {
        return sectionTypeId;
    }

    public void setSectionTypeId(SectionTypes sectionTypeId) {
        this.sectionTypeId = sectionTypeId;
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
        if (!(object instanceof Sections)) {
            return false;
        }
        Sections other = (Sections) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.th.pojo.Sections[ id=" + id + " ]";
    }
    
}
