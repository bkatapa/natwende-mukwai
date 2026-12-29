package com.mweka.natwende.service.util;

import jakarta.inject.Inject;

import jakarta.enterprise.context.ApplicationScoped;

import com.mweka.natwende.cdi.StretchHelperInstance;
import com.mweka.natwende.dashboard.facade.BookingDashboardFacade;
import com.mweka.natwende.location.facade.AddressDataFacade;
import com.mweka.natwende.log.facade.ActivityLogDataFacade;
import com.mweka.natwende.service.mail.MailerFacade;
import com.mweka.natwende.media.facade.MediaDataFacade;
import com.mweka.natwende.media.facade.MediaFacade;
import com.mweka.natwende.notification.facade.MessageDataFacade;
import com.mweka.natwende.notification.facade.NotificationDataFacade;
import com.mweka.natwende.operator.facade.BusDataFacade;
import com.mweka.natwende.operator.facade.BusFacade;
import com.mweka.natwende.operator.facade.OperatorDataFacade;
import com.mweka.natwende.operator.facade.OperatorFacade;
import com.mweka.natwende.operator.facade.OperatorRouteLinkDataFacade;
import com.mweka.natwende.operator.facade.OperatorRouteLinkFacade;
import com.mweka.natwende.operator.facade.OperatorSettingsDataFacade;
import com.mweka.natwende.operator.facade.OperatorSettingsFacade;
import com.mweka.natwende.operator.facade.SeatDataFacade;
import com.mweka.natwende.operator.facade.SeatFacade;
import com.mweka.natwende.payment.facade.CardDataFacade;
import com.mweka.natwende.payment.facade.CardFacade;
import com.mweka.natwende.payment.facade.PaymentDataFacade;
import com.mweka.natwende.payment.facade.PaymentFacade;
import com.mweka.natwende.report.ReportFacade;
import com.mweka.natwende.route.facade.FareDataFacade;
import com.mweka.natwende.route.facade.FareFacade;
import com.mweka.natwende.route.facade.RouteDataFacade;
import com.mweka.natwende.route.facade.RouteFacade;
import com.mweka.natwende.route.facade.StretchDataFacade;
import com.mweka.natwende.route.facade.StretchFacade;
import com.mweka.natwende.route.facade.RouteStopLinkDataFacade;
import com.mweka.natwende.route.facade.RouteStopLinkFacade;
import com.mweka.natwende.route.facade.RouteStretchLinkDataFacade;
import com.mweka.natwende.route.facade.RouteStretchLinkFacade;
import com.mweka.natwende.route.facade.StopDataFacade;
import com.mweka.natwende.route.facade.StopFacade;
import com.mweka.natwende.trip.facade.BookingDataFacade;
import com.mweka.natwende.trip.facade.BookingFacade;
import com.mweka.natwende.trip.facade.BusTripScheduleLinkDataFacade;
import com.mweka.natwende.trip.facade.BusTripScheduleLinkFacade;
import com.mweka.natwende.trip.facade.ReservationDataFacade;
import com.mweka.natwende.trip.facade.TempBookingDataFacade;
import com.mweka.natwende.trip.facade.TripDataFacade;
import com.mweka.natwende.trip.facade.TripFacade;
import com.mweka.natwende.trip.facade.TripScheduleDataFacade;
import com.mweka.natwende.trip.facade.TripScheduleFacade;
import com.mweka.natwende.user.facade.RoleDataFacade;
import com.mweka.natwende.user.facade.RoleFacade;
import com.mweka.natwende.user.facade.UserDataFacade;
import com.mweka.natwende.user.facade.UserFacade;
import com.mweka.natwende.user.facade.UserPasswordResetDataFacade;
import com.mweka.natwende.user.facade.UserPasswordResetFacade;
import com.mweka.natwende.user.facade.UserRoleLinkDataFacade;
import com.mweka.natwende.user.facade.UserRoleLinkFacade;
import com.mweka.natwende.util.StretchHelper;

@ApplicationScoped

public class ServiceLocator {

	@Inject
	private UserFacade userFacade;

	@Inject
	private UserDataFacade userDataFacade;

	@Inject
	private MailerFacade mailerFacade;
	
	@Inject
	private OperatorFacade operatorFacade;

	@Inject
	private OperatorDataFacade operatorDataFacade;
	
	@Inject
	private OperatorRouteLinkFacade operatorRouteLinkFacade;

	@Inject
	private OperatorRouteLinkDataFacade operatorRouteLinkDataFacade;
	
	@Inject
	private BusFacade busFacade;

	@Inject
	private BusDataFacade busDataFacade;
	
	@Inject
	private SeatFacade seatFacade;

	@Inject
	private SeatDataFacade seatDataFacade;
	
	@Inject
	private RouteFacade routeFacade;

	@Inject
	private RouteDataFacade routeDataFacade;
	
	@Inject
	private StopFacade stopFacade;

	@Inject
	private StopDataFacade stopDataFacade;
	
	@Inject
	private FareFacade fareFacade;
	
	@Inject
	private FareDataFacade fareDataFacade;
	
	@Inject
	private RouteStopLinkFacade routeStopLinkFacade;

	@Inject
	private RouteStopLinkDataFacade routeStopLinkDataFacade;

	@Inject
	private MediaDataFacade mediaDataFacade;

	@Inject
	private MediaFacade mediaFacade;

	@Inject
	private RoleFacade roleFacade;

	@Inject
	private RoleDataFacade roleDataFacade;
	
	@Inject
	private ReportFacade reportFacade;

	@Inject
	private AddressDataFacade addressDataFacade;

	@Inject
	private UserRoleLinkFacade userRoleLinkFacade;

	@Inject
	private UserRoleLinkDataFacade userRoleLinkDataFacade;

	@Inject
	private UserPasswordResetDataFacade userPasswordResetDataFacade;

	@Inject
	private UserPasswordResetFacade userPasswordResetFacade;

	@Inject
	private SystemConfigurationBean systemConfigurationBean;

	@Inject
	private NotificationDataFacade notificationDataFacade;
	
	@Inject
	private BookingDashboardFacade bookingDashboardFacade;
	
	@Inject
	private OperatorSettingsFacade operatorSettingsFacade;
	
	@Inject
	private OperatorSettingsDataFacade operatorSettingsDataFacade;
	
	@Inject
	private BookingFacade bookingFacade;
	
	@Inject
	private BookingDataFacade bookingDataFacade;
	
	@Inject
	private TripFacade tripFacade;
	
	@Inject
	private TripDataFacade tripDataFacade;
	
	@Inject
	private PaymentFacade paymentFacade;
	
	@Inject
	private PaymentDataFacade paymentDataFacade;
	
	@Inject
	private StretchDataFacade stretchDataFacade;
	
	@Inject
	private StretchFacade stretchFacade;
	
	@Inject
	private RouteStretchLinkFacade routeStretchLinkFacade;
	
	@Inject
	private RouteStretchLinkDataFacade routeStretchLinkDataFacade;
	
	@Inject
	private TripScheduleFacade tripScheduleFacade;
	
	@Inject
	private TripScheduleDataFacade tripScheduleDataFacade;
	
	@Inject
	private BusTripScheduleLinkFacade busTripScheduleLinkFacade;
	
	@Inject
	private BusTripScheduleLinkDataFacade busTripScheduleLinkDataFacade;
	
	@Inject
	private CardFacade cardFacade;
	
	@Inject
	private CardDataFacade cardDataFacade;
	
	@Inject
	private ReservationDataFacade reservationDataFacade;
	
	@Inject
	private MessageDataFacade messageDataFacade;
	
	@Inject
	private ActivityLogDataFacade activityLogDataFacade;
	
	@Inject
	private TempBookingDataFacade tempBookingDataFacade;
	
	@Inject
	@StretchHelperInstance
	private StretchHelper stretchHelper;

	public UserFacade getUserFacade() {
		return userFacade;
	}

	public UserDataFacade getUserDataFacade() {
		return userDataFacade;
	}

	public MailerFacade getMailerFacade() {
		return mailerFacade;
	}
	
	public OperatorFacade getOperatorFacade() {
		return operatorFacade;
	}

	public OperatorDataFacade getOperatorDataFacade() {
		return operatorDataFacade;
	}
	
	public OperatorRouteLinkFacade getOperatorRouteLinkFacade() {
		return operatorRouteLinkFacade;
	}

	public OperatorRouteLinkDataFacade getOperatorRouteLinkDataFacade() {
		return operatorRouteLinkDataFacade;
	}
	
	public BusFacade getBusFacade() {
		return busFacade;
	}
	
	public BusDataFacade getBusDataFacade() {
		return busDataFacade;
	}

	public MediaDataFacade getMediaDataFacade() {
		return mediaDataFacade;
	}

	public MediaFacade getMediaFacade() {
		return mediaFacade;
	}

	public RoleFacade getRoleFacade() {
		return roleFacade;
	}

	public RoleDataFacade getRoleDataFacade() {
		return roleDataFacade;
	}

	public UserRoleLinkFacade getUserRoleLinkFacade() {
		return userRoleLinkFacade;
	}

	public UserRoleLinkDataFacade getUserRoleLinkDataFacade() {
		return userRoleLinkDataFacade;
	}

	public AddressDataFacade getAddressDataFacade() {
		return addressDataFacade;
	}

	public NotificationDataFacade getNotificationDataFacade() {
		return notificationDataFacade;
	}

	public UserPasswordResetDataFacade getUserPasswordResetDataFacade() {
		return userPasswordResetDataFacade;
	}

	public UserPasswordResetFacade getUserPasswordResetFacade() {
		return userPasswordResetFacade;
	}

	public SystemConfigurationBean getSystemConfigurationBean() {
		return systemConfigurationBean;
	}

	public ReportFacade getReportFacade() {
		return reportFacade;
	}

	public void setReportFacade(ReportFacade reportFacade) {
		this.reportFacade = reportFacade;
	}

	public BookingDashboardFacade getBookingDashboardFacade() {
		return bookingDashboardFacade;
	}

	public OperatorSettingsFacade getOperatorSettingsFacade() {
		return operatorSettingsFacade;
	}

	public OperatorSettingsDataFacade getOperatorSettingsDataFacade() {
		return operatorSettingsDataFacade;
	}
	
	public SeatFacade getSeatFacade() {
		return seatFacade;
	}

	public SeatDataFacade getSeatDataFacade() {
		return seatDataFacade;
	}
	
	public RouteFacade getRouteFacade() {
		return routeFacade;
	}

	public RouteDataFacade getRouteDataFacade() {
		return routeDataFacade;
	}
	
	public StretchFacade getStretchFacade() {
		return stretchFacade;
	}

	public StretchDataFacade getStretchDataFacade() {
		return stretchDataFacade;
	}
	
	public StretchHelper getStretchHelper() {
		return stretchHelper;
	}
	
	public RouteStopLinkFacade getRouteStopLinkFacade() {
		return routeStopLinkFacade;
	}

	public RouteStopLinkDataFacade getRouteStopLinkDataFacade() {
		return routeStopLinkDataFacade;
	}
	
	public StopFacade getStopFacade() {
		return stopFacade;
	}

	public StopDataFacade getStopDataFacade() {
		return stopDataFacade;
	}
	
	public FareFacade getFareFacade() {
		return fareFacade;
	}
	
	public FareDataFacade getFareDataFacade() {
		return fareDataFacade;
	}
	
	public BookingFacade getBookingFacade() {
		return bookingFacade;
	}

	public BookingDataFacade getBookingDataFacade() {
		return bookingDataFacade;
	}
	
	public TripFacade getTripFacade() {
		return tripFacade;
	}

	public TripDataFacade getTripDataFacade() {
		return tripDataFacade;
	}
	
	public PaymentFacade getPaymentFacade() {
		return paymentFacade;
	}

	public PaymentDataFacade getPaymentDataFacade() {
		return paymentDataFacade;
	}
	
	public RouteStretchLinkFacade getRouteStretchLinkFacade() {
		return routeStretchLinkFacade;
	}
	
	public RouteStretchLinkDataFacade getRouteStretchLinkDataFacade() {
		return routeStretchLinkDataFacade;
	}

	public TripScheduleFacade getTripScheduleFacade() {
		return tripScheduleFacade;
	}

	public TripScheduleDataFacade getTripScheduleDataFacade() {
		return tripScheduleDataFacade;
	}

	public BusTripScheduleLinkFacade getBusTripScheduleLinkFacade() {
		return busTripScheduleLinkFacade;
	}

	public BusTripScheduleLinkDataFacade getBusTripScheduleLinkDataFacade() {
		return busTripScheduleLinkDataFacade;
	}
	
	public CardFacade getCardFacade() {
		return cardFacade;
	}
	
	public CardDataFacade getCardDataFacade() {
		return cardDataFacade;
	}
	
	public ReservationDataFacade getReservationDataFacade() {
		return reservationDataFacade;
	}
	
	public MessageDataFacade getMessageDataFacade() {
		return messageDataFacade;
	}
	
	public ActivityLogDataFacade getActivityLogDataFacade() {
		return activityLogDataFacade;
	}
	
	public TempBookingDataFacade getTempBookingDataFacade() {
		return tempBookingDataFacade;
	}
}
