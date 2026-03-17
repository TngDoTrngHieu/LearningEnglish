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
@Table(name = "section_types")
@NamedQueries({
    @NamedQuery(name = "SectionTypes.findAll", query = "SELECT s FROM SectionTypes s"),
    @NamedQuery(name = "SectionTypes.findById", query = "SELECT s FROM SectionTypes s WHERE s.id = :id"),
    @NamedQuery(name = "SectionTypes.findByName", query = "SELECT s FROM SectionTypes s WHERE s.name = :name"),
    @NamedQuery(name = "SectionTypes.findBySaveType", query = "SELECT s FROM SectionTypes s WHERE s.saveType = :saveType")})
public class SectionTypes implements Serializable {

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
    @Size(min = 1, max = 6)
    @Column(name = "save_type")
    private String saveType;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "sectionTypeId")
    private Set<Sections> sectionsSet;

    public SectionTypes() {
    }

    public SectionTypes(Long id) {
        this.id = id;
    }

    public SectionTypes(Long id, String name, String saveType) {
        this.id = id;
        this.name = name;
        this.saveType = saveType;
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

    public String getSaveType() {
        return saveType;
    }

    public void setSaveType(String saveType) {
        this.saveType = saveType;
    }

    public Set<Sections> getSectionsSet() {
        return sectionsSet;
    }

    public void setSectionsSet(Set<Sections> sectionsSet) {
        this.sectionsSet = sectionsSet;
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
        if (!(object instanceof SectionTypes)) {
            return false;
        }
        SectionTypes other = (SectionTypes) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.th.pojo.SectionTypes[ id=" + id + " ]";
    }
    
}
