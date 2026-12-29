package com.mweka.natwende.route.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.mweka.natwende.base.BaseEntity;

@Entity
@Table(name = "RouteStopLink", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"route_id", "stop_id"})
})
@XmlRootElement
@NamedQueries({
	@NamedQuery(name = RouteStopLink.QUERY_FIND_ALL, query = " SELECT rsl FROM RouteStopLink rsl "),
	@NamedQuery(name = RouteStopLink.QUERY_FIND_ALL_BY_STATUS, query = " SELECT rsl FROM RouteStopLink rsl WHERE rsl.status = :status "),
	@NamedQuery(name = RouteStopLink.QUERY_FIND_ALL_BY_ROUTE_ID, query = " SELECT rsl FROM RouteStopLink rsl WHERE rsl.route.id = :routeId "),
	@NamedQuery(name = RouteStopLink.QUERY_FIND_BY_ROUTE_ID_AND_TOWN, query = " SELECT rsl FROM RouteStopLink rsl WHERE rsl.route.id = :routeId AND rsl.stop.town = :town "),
	@NamedQuery(name = RouteStopLink.QUERY_FIND_BY_ROUTE_ID_AND_STATION_INDEX_RANGE, query = " SELECT rsl FROM RouteStopLink rsl WHERE rsl.route.id = :routeId AND rsl.stationIndex BETWEEN :index1 AND :index2 "),
	@NamedQuery(name = RouteStopLink.QUERY_COUNT_BY_ROUTE_ID, query = " SELECT COUNT(rsl) FROM RouteStopLink rsl WHERE rsl.route.id = :routeId "),
	@NamedQuery(name = RouteStopLink.QUERY_FIND_BY_ROUTE_ID_AND_STOP_ID, query = " SELECT rsl FROM RouteStopLink rsl WHERE rsl.route.id = :routeId AND rsl.stop.id = :stopId ")
})
public class RouteStopLink extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6674045925578462506L;
	
	/**
	 * Named queries
	 */
	public static final String QUERY_FIND_ALL = "RouteStopLink.findAll";
	public static final String QUERY_FIND_ALL_BY_STATUS = "RouteStopLink.findAllByStatus";
	public static final String QUERY_FIND_ALL_BY_ROUTE_ID = "RouteStopLink.findAllByRouteId";
	public static transient final String QUERY_FIND_BY_ROUTE_ID_AND_STOP_ID = "RouteStopLink.findByRouteIdAndStopId";
	public static transient final String QUERY_FIND_BY_ROUTE_ID_AND_TOWN = "RouteStopLink.findByRouteIdAndTown";
	public static transient final String QUERY_FIND_BY_ROUTE_ID_AND_STATION_INDEX_RANGE = "RouteStopLink.findByRouteIdAndStationIndexRange";
	public static transient final String QUERY_COUNT_BY_ROUTE_ID = "RouteStopLink.countByRouteId";
	
	/**
	 * Query parameters
	 */
	public static transient final String PARAM_ROUTE_STOP_LINK_ID = "routeStopLinkId";
	
	@Column(nullable = false)
	private int stationIndex = 0;
	
	@JoinColumn(name = "route_id", referencedColumnName = "id", nullable = false)
	@ManyToOne(optional = false, fetch = FetchType.EAGER)
	private Route route;
	 
    @JoinColumn(name = "stop_id", referencedColumnName = "id", nullable = false)
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private Stop stop;

    public int getStationIndex() {
		return stationIndex;
	}

	public void setStationIndex(int stationIndex) {
		this.stationIndex = stationIndex;
	}
    
	public Route getRoute() {
		return route;
	}

	public void setRoute(Route route) {
		this.route = route;
	}

	public Stop getStop() {
		return stop;
	}

	public void setStop(Stop stop) {
		this.stop = stop;
	}
    
}
