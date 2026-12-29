package com.mweka.natwende.user.entity;

import com.mweka.natwende.base.BaseEntity;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;
import jakarta.xml.bind.annotation.XmlRootElement;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "UserPasswordReset",uniqueConstraints = {
    @UniqueConstraint(columnNames = {"user_id"})
})
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "UserPasswordReset.findByUsername", query = "SELECT upr FROM UserPasswordReset upr JOIN upr.user u WHERE u.username = :username ")
})
public class UserPasswordReset extends BaseEntity {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    
    // Named Queries
    public static final String FIND_BY_USERNAME = "UserPasswordReset.findByUsername";
    
    // Query Parameters
    public static final String PARAM_USERNAME = "username";

    @NotNull
    @JdbcTypeCode(SqlTypes.TIMESTAMP)
    @Column(name = "expiry_date")
    private Date expiryDate;

    private String email;
    
    @Column(name = "reset_pin")
    private String resetPin;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getResetPin() {
	return resetPin;
    }

    public void setResetPin(String resetPin) {
	this.resetPin = resetPin;
    }
}
