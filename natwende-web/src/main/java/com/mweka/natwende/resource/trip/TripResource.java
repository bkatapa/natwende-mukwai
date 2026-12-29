package com.mweka.natwende.resource.trip;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.inject.Named;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.GenericEntity;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import org.apache.commons.lang3.StringUtils;

import com.mweka.natwende.resource.AbstractResourceBean;
import com.mweka.natwende.trip.search.vo.TripSearchResultVO;
import com.mweka.natwende.trip.search.vo.TripSearchVO;
import com.mweka.natwende.trip.vo.TripVO;
import com.mweka.natwende.types.Town;

@Named
@Path("/trips")
public class TripResource extends AbstractResourceBean<TripVO> {
	/**
	 * 
	 */
	private static final long serialVersionUID = -4588251857595746399L;
	private static final SimpleDateFormat SDF = new SimpleDateFormat("dd-MM-yyyy");

	@GET
	@Path("from/{fromTown}/to/{toTown}/date/{travelDate}")
	@Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
	public Response scanForAndFetchTrips(@PathParam("fromTown") String from, @PathParam("toTown") String to, @PathParam("travelDate") String date) {
		boolean error = false;
		String errorMsg = StringUtils.EMPTY;
		if (StringUtils.isBlank(from) || StringUtils.isBlank(to) || StringUtils.isBlank(date)) {
			error = true;
			errorMsg = "Parameter(s) missing. fromTown [" + from + "], toTown [" + to + "], travelDate [" + date + "]";
			log.debug(errorMsg);
		}
		if (!error) {
			Town fromTown = Town.valueOf(from.toUpperCase());
			Town toTown = Town.valueOf(to.toUpperCase());
			Date travelDate = null;
			try {
				travelDate = SDF.parse(date);
			}
			catch (ParseException pex) {
				log.debug(pex);
				error = true;
				errorMsg = "Parameter(s) parsing-related error occurred. [" + pex.getMessage() + "]";				
			}
			if (!error) {
				try {
					TripSearchVO searchVO = new TripSearchVO(fromTown, toTown, travelDate);
					List<TripSearchResultVO> resultList = serviceLocator.getTripFacade().scanFetchTrips(
							searchVO, 
							new ArrayList<TripVO>(), 
							new ArrayList<TripSearchResultVO>());
					GenericEntity<List<TripSearchResultVO>> list = new GenericEntity<List<TripSearchResultVO>>(resultList) {};
				
					return Response.status(Response.Status.OK)
							.entity(list)
							.build();
				}
				catch (Exception pex) {
					log.debug(pex);
					error = true;
					errorMsg = "Parameter(s) parsing-related error occurred. [" + pex.getMessage() + "]";				
				}
			}
		}
		return Response.status(Response.Status.EXPECTATION_FAILED)
				.entity(errorMsg)
				.build();
	}
}
