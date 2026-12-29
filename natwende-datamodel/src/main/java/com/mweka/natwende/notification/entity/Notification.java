package com.mweka.natwende.notification.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.mweka.natwende.base.BaseEntity;
import com.mweka.natwende.types.NotificationStatus;
import com.mweka.natwende.types.NotificationType;

@Entity
@Table(name="Notification")
@XmlRootElement
@NamedQueries({
	@NamedQuery(name = "Notification.findById", query = " SELECT n FROM Notification n WHERE n.id = :id ")
})
public class Notification extends BaseEntity {	
	private static final long serialVersionUID = 1L;	
	
	@JdbcTypeCode(SqlTypes.TIMESTAMP)
	private Date submitDate;
	
	@Enumerated(EnumType.STRING) @Column(length=32, nullable=false)
	@NotNull
	private NotificationStatus notitifcationStatus;
	
	@Enumerated(EnumType.STRING) @Column(length=32, nullable=false)
	@NotNull
	private NotificationType notitifcationType;
	
	@Column(length=255)
	@NotNull @Size(max=255)
	private String subject;
	
	@OneToOne
	@JoinColumn(name = "message_id")
	private Message message;

	public Date getSubmitDate() {
		return submitDate;
	}

	public void setSubmitDate(Date submitDate) {
		this.submitDate = submitDate;
	}

	public NotificationStatus getNotitifcationStatus() {
		return notitifcationStatus;
	}

	public void setNotitifcationStatus(NotificationStatus notitifcationStatus) {
		this.notitifcationStatus = notitifcationStatus;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public Message getMessage() {
		return message;
	}

	public void setMessage(Message message) {
		this.message = message;
	}

	public NotificationType getNotitifcationType() {
		return notitifcationType;
	}

	public void setNotitifcationType(NotificationType notitifcationType) {
		this.notitifcationType = notitifcationType;
	}	
	
}
