package com.mweka.natwende.route.entity;
/*
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.xml.bind.annotation.XmlRootElement;
*/
import com.mweka.natwende.base.BaseEntity;
/*
@Entity
@Table(name = "FareRouteLink", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"fare_id", "route_id"})
})
@XmlRootElement
@NamedQueries({
	@NamedQuery(name = FareRouteLink.QUERY_FIND_ALL, query = "SELECT frl FROM FareRouteLink frl"),
	@NamedQuery(name = FareRouteLink.QUERY_FIND_ALL_BY_STATUS, query = "SELECT frl FROM FareRouteLink frl WHERE frl.status = :status"),
	@NamedQuery(name = FareRouteLink.QUERY_FIND_LIST_BY_ROUTE_ID, query = "SELECT frl FROM FareRouteLink frl WHERE frl.route.id = :routeId")
})*/
public class FareRouteLink extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8055030293728832260L;
	/**
	 * Named queries
	 */
	/*
	public static final String QUERY_FIND_ALL = "FareRouteLink.findAll";
	public static final String QUERY_FIND_ALL_BY_STATUS = "FareRouteLink.findAllByStatus";
	public static final String QUERY_FIND_LIST_BY_ROUTE_ID = "FareRouteLink.findListByRouteId";
	*/
	/**
	 * Query parameters
	 */
	/*
	public static transient final String PARAM_FARE_ROUTE_LINK_ID = "fareRouteLinkId";
	
	@JoinColumn(name = "fare_id", referencedColumnName = "id", nullable = false)
	@ManyToOne(optional = false, fetch = FetchType.EAGER)
	private Fare fare;
	 
    @JoinColumn(name = "route_id", referencedColumnName = "id", nullable = false)
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private Route route;

	public Fare getFare() {
		return fare;
	}

	public void setFare(Fare fare) {
		this.fare = fare;
	}

	public Route getRoute() {
		return route;
	}

	public void setRoute(Route route) {
		this.route = route;
	}
	*/
}
