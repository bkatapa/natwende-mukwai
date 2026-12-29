/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mweka.natwende.user.entity;

import com.mweka.natwende.base.BaseEntity;
import com.mweka.natwende.types.RoleType;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.persistence.UniqueConstraint;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

@Entity
@Table(name = "Roles", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"role_type"})})
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = Role.QUERY_FIND_ALL, query = "SELECT r FROM Role r"),
    @NamedQuery(name = Role.QUERY_FIND_BY_ID, query = "SELECT r FROM Role r WHERE r.id = :_id"),
    @NamedQuery(name = Role.QUERY_FIND_BY_ROLETYPE, query = "SELECT r FROM Role r WHERE r.roleType = :_roleType"),
    @NamedQuery(name = Role.QUERY_FIND_BY_USER_ID_AND_STATUS, query = "SELECT r FROM Role r JOIN r.userRoleLinkList url WHERE url.status = :status and url.user.id = :_userId"),
    @NamedQuery(name = Role.QUERY_FIND_FROM_USER_ROLE_LINK_BY_USER_ID_AND_STATUS, query = "SELECT url.role FROM UserRoleLink url WHERE url.role.status = :_status and url.user.id = :_userId")
})
public class Role extends BaseEntity {

    @Transient
	private static final long serialVersionUID = 1L;
    
    // Named Query Constants
    public static final transient String QUERY_FIND_ALL = "Role.findAll";
    public static final transient String QUERY_FIND_BY_ID = "Role.findById";
    public static final transient String QUERY_FIND_BY_ROLETYPE = "Role.findByRoleType";
    public static final transient String QUERY_FIND_BY_USER_ID_AND_STATUS = "Role.findByUserIdAndStatus";
    public static final transient String QUERY_FIND_FROM_USER_ROLE_LINK_BY_USER_ID_AND_STATUS = "Role.findFromUserRoleLinkByUserIdAndStatus";
    
    // Query Parameters
    public static final transient String PARAM_ROLE_ID = "roleId";
    public static final transient String PARAM_USER_ID = "_userId";
    public static final transient String PARAM_ROLE_TYPE = "_roleType";
    public static final transient String PARAM_STATUS = "_status";

    @Enumerated(EnumType.STRING)
    @Column(name = "role_type")
    private RoleType roleType;
    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "role", fetch = FetchType.LAZY)
    private List<UserRoleLink> userRoleLinkList;

    public Role() {
    }

    public Role(Integer id) {
        this.id = id;
    }

    public RoleType getRoleType() {
        return roleType;
    }

    public void setRoleType(RoleType roleType) {
        this.roleType = roleType;
    }

    @XmlTransient
    public List<UserRoleLink> getUserRoleLinkList() {
        return userRoleLinkList;
    }

    public void setUserRoleLinkList(List<UserRoleLink> userRoleLinkList) {
        this.userRoleLinkList = userRoleLinkList;
    }

    @Override
    public String toString() {
        return "com.mweka.natwende.entity.Roles[ id=" + id + " ]";
    }

}
