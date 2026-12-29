package com.mweka.natwende.trip.entity;

import java.util.Date;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.persistence.UniqueConstraint;
import jakarta.xml.bind.annotation.XmlRootElement;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.mweka.natwende.base.BaseEntity;
import com.mweka.natwende.operator.entity.Operator;
import com.mweka.natwende.route.entity.Route;
import com.mweka.natwende.types.DaysOfWeek;

@Entity
@Table(name = "TripSchedule", uniqueConstraints = {
	@UniqueConstraint(columnNames = {"operator_id", "route_id", "startDate", "endDate", "scheduledDepartureTime"})
})
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = TripSchedule.QUERY_FIND_ALL, query=" SELECT t FROM Trip t "),
    @NamedQuery(name = TripSchedule.QUERY_FIND_LIST_BY_ROUTE_ID, query = " SELECT t FROM TripSchedule t WHERE t.route.id = :routeId "),
    @NamedQuery(name = TripSchedule.QUERY_FIND_LIST_BY_OPERATORNAME_AND_STATUS, query = " SELECT ts FROM TripSchedule ts WHERE ts.operator.name = :operatorName AND ts.status = :status "),
    @NamedQuery(name = TripSchedule.QUERY_FIND_LIST_BY_ROUTE_STRETCH_AND_TRAVELDATE, query = " SELECT ts FROM TripSchedule ts, RouteStretchLink rsl WHERE ts.route.id = rsl.route.id AND ts.endDate > CURRENT_DATE AND rsl.stretch.from.town = :fromTown AND rsl.stretch.to.town = :toTown ")
})
public class TripSchedule extends BaseEntity {

	/**
	 * 
	 */
	@Transient
	private static final long serialVersionUID = -7999157731498064735L;

	/**
	 * Named queries
	 */
	public static transient final String QUERY_FIND_ALL = "TripSchedule.findAll";
	public static transient final String QUERY_FIND_LIST_BY_ROUTE_ID = "TripSchedule.findListByRouteId";
	public static transient final String QUERY_FIND_LIST_BY_OPERATORNAME_AND_STATUS = "TripSchedule.findListByOperatorNameAndStatus";
	public static transient final String QUERY_FIND_LIST_BY_ROUTE_STRETCH_AND_TRAVELDATE = "TripSchedule.findListByRouteStretchAndTravelDate";
	
	/**
	 * Query parameters
	 */
	public static transient final String PARAM_TRIPSCHEDULE_ID = "tripScheduleId";
	
	@JdbcTypeCode(SqlTypes.DATE)
	private Date startDate;
	
	@JdbcTypeCode(SqlTypes.DATE)
	private Date endDate;
	
	@JdbcTypeCode(SqlTypes.TIME)
	private Date scheduledDepartureTime;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "operator_id")
	private Operator operator;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "route_id")
	private Route route;
	
	@ElementCollection(fetch = FetchType.EAGER, targetClass = DaysOfWeek.class)
	@CollectionTable(name = "DaysOfWeek", joinColumns = @JoinColumn(name = "tripSchedule_id"))
	@Column(name = "dayOfWeek", nullable = false)
	@Enumerated(EnumType.STRING)
	private List<DaysOfWeek> frequency;
	
	@OneToMany(fetch = FetchType.LAZY, mappedBy = "tripSchedule")
	private List<BusTripScheduleLink> busTripScheduleLinkList;

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public Date getScheduledDepartureTime() {
		return scheduledDepartureTime;
	}

	public void setScheduledDepartureTime(Date scheduledDepartureTime) {
		this.scheduledDepartureTime = scheduledDepartureTime;
	}

	public Route getRoute() {
		return route;
	}

	public void setRoute(Route route) {
		this.route = route;
	}

	public Operator getOperator() {
		return operator;
	}

	public void setOperator(Operator operator) {
		this.operator = operator;
	}

	public List<DaysOfWeek> getFrequency() {
		return frequency;
	}

	public void setFrequency(List<DaysOfWeek> frequency) {
		this.frequency = frequency;
	}

	public List<BusTripScheduleLink> getBusTripScheduleLinkList() {
		return busTripScheduleLinkList;
	}

	public void setBusTripScheduleLinkList(List<BusTripScheduleLink> busTripScheduleLinkList) {
		this.busTripScheduleLinkList = busTripScheduleLinkList;
	}
	
}
