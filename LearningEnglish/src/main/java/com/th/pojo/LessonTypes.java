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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Set;

/**
 *
 * @author hieu
 */
@Entity
@Table(name = "lesson_types")
@NamedQueries({
    @NamedQuery(name = "LessonTypes.findAll", query = "SELECT l FROM LessonTypes l"),
    @NamedQuery(name = "LessonTypes.findById", query = "SELECT l FROM LessonTypes l WHERE l.id = :id"),
    @NamedQuery(name = "LessonTypes.findByName", query = "SELECT l FROM LessonTypes l WHERE l.name = :name"),
    @NamedQuery(name = "LessonTypes.findBySkill", query = "SELECT l FROM LessonTypes l WHERE l.skill = :skill")})
public class LessonTypes implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Long id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "name")
    private String name;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 9)
    @Column(name = "skill")
    private String skill;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "lessonTypeId")
    private Set<Lessons> lessonsSet;

    public LessonTypes() {
    }

    public LessonTypes(Long id) {
        this.id = id;
    }

    public LessonTypes(Long id, String name, String skill) {
        this.id = id;
        this.name = name;
        this.skill = skill;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    public Set<Lessons> getLessonsSet() {
        return lessonsSet;
    }

    public void setLessonsSet(Set<Lessons> lessonsSet) {
        this.lessonsSet = lessonsSet;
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
        if (!(object instanceof LessonTypes)) {
            return false;
        }
        LessonTypes other = (LessonTypes) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.th.pojo.LessonTypes[ id=" + id + " ]";
    }
    
}
