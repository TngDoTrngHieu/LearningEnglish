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
import jakarta.persistence.Lob;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Set;

/**
 *
 * @author hieu
 */
@Entity
@Table(name = "vip_packages")
@NamedQueries({
    @NamedQuery(name = "VipPackages.findAll", query = "SELECT v FROM VipPackages v"),
    @NamedQuery(name = "VipPackages.findById", query = "SELECT v FROM VipPackages v WHERE v.id = :id"),
    @NamedQuery(name = "VipPackages.findByName", query = "SELECT v FROM VipPackages v WHERE v.name = :name"),
    @NamedQuery(name = "VipPackages.findByMonths", query = "SELECT v FROM VipPackages v WHERE v.months = :months"),
    @NamedQuery(name = "VipPackages.findByPrice", query = "SELECT v FROM VipPackages v WHERE v.price = :price"),
    @NamedQuery(name = "VipPackages.findByIsActive", query = "SELECT v FROM VipPackages v WHERE v.isActive = :isActive")})
public class VipPackages implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Long id;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 150)
    @Column(name = "name")
    private String name;
    @Lob
    @Size(max = 65535)
    @Column(name = "description")
    private String description;
    @Basic(optional = false)
    @NotNull
    @Column(name = "months")
    private int months;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "price")
    private BigDecimal price;
    @Basic(optional = false)
    @NotNull
    @Column(name = "is_active")
    private boolean isActive;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "vipPackageId")
    private Set<UserVips> userVipsSet;

    public VipPackages() {
    }

    public VipPackages(Long id) {
        this.id = id;
    }

    public VipPackages(Long id, String name, int months, BigDecimal price, boolean isActive) {
        this.id = id;
        this.name = name;
        this.months = months;
        this.price = price;
        this.isActive = isActive;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getMonths() {
        return months;
    }

    public void setMonths(int months) {
        this.months = months;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

    public Set<UserVips> getUserVipsSet() {
        return userVipsSet;
    }

    public void setUserVipsSet(Set<UserVips> userVipsSet) {
        this.userVipsSet = userVipsSet;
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
        if (!(object instanceof VipPackages)) {
            return false;
        }
        VipPackages other = (VipPackages) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.th.pojo.VipPackages[ id=" + id + " ]";
    }
    
}
