package com.mweka.natwende.alert;

import com.mweka.natwende.base.BaseEntity;
import com.mweka.natwende.media.entity.Media;
import com.mweka.natwende.operator.entity.Operator;

import java.util.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "SystemNotification")
@NamedQueries({
		@NamedQuery(name = SystemNotification.NAMED_QUERY_FIND_BY_PARKINGSITE_ID, query = "select s from SystemNotification s WHERE s.operator.id = :_operatorId")})
public class SystemNotification extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@Transient
	public static final String NAMED_QUERY_FIND_BY_PARKINGSITE_ID = "SystemNotification.findByParkingSiteId";
	@Transient
	public static final String NAMED_PARAMETER_PARKINGSITE_ID = "_parkingSiteId";
	
	
	@JdbcTypeCode(SqlTypes.DATE)
	private Date notificationDate;
	
	@Size(max = 255)
	private String subject;
	
	@Lob
	private String message;
	
	@OneToOne
	@JoinColumn(name = "Attachement_id")
	private Media attachment;
	
	@ManyToOne
	@JoinColumn(name = "Operator_id")
	private Operator operator;

	public Date getNotificationDate() {
		return notificationDate;
	}

	public void setNotificationDate(Date notificationDate) {
		this.notificationDate = notificationDate;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Media getAttachment() {
		return attachment;
	}

	public void setAttachment(Media attachment) {
		this.attachment = attachment;
	}	

	public Operator getOperator() {
		return operator;
	}

	public void setOperator(Operator operator) {
		this.operator = operator;
	}

	@Override
	public String toString() {
		return "SystemNotification{" + "notificationDate=" + notificationDate + ", subject=" + subject + ", message=" + message + ", attachment=" + attachment + ", operator=" + operator + '}';
	}
		
}
