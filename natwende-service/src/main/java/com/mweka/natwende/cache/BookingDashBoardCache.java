package com.mweka.natwende.cache;

import java.time.LocalDate;
import java.time.LocalDateTime;
//import java.util.Calendar;
import java.util.Date;
//import java.util.Locale;

import jakarta.enterprise.context.ApplicationScoped;
import io.quarkus.scheduler.Scheduled;

import org.jboss.logging.Logger;

@ApplicationScoped
public class BookingDashBoardCache {
	private Logger log = Logger.getLogger(this.getClass());
	private Date lastUpdate;
	private boolean timerEnabled;

	public void prepareDashboard() {
		LocalDateTime dateTime = LocalDate.now().atStartOfDay();
		//Calendar startDate = dateTime.toCalendar(Locale.ENGLISH);
		dateTime = dateTime.plusHours(24);
		//Calendar endDate = dateTime.toCalendar(Locale.ENGLISH);
		//loadBookingListForGivenTimeInterval(new BookingPeriodVO(startDate, endDate));
		lastUpdate = new Date();
	}	
	
	@Scheduled(every = "5m", timeZone = "Africa/Johannesburg", concurrentExecution = Scheduled.ConcurrentExecution.SKIP)
	public void executeTimer() {
		if (timerEnabled) {
			log.debug("Refreshing booking dashboard cache at " + new Date());
			prepareDashboard();
		}
	}
	
	public void cancelAllTimers() {
	    timerEnabled = false;
	}

	public void createTimer() {
		timerEnabled = true;
	}

	public boolean isTimerEnabled() {
		return timerEnabled;
	}

	public Date getLastUpdate() {
		return lastUpdate;
	}	
}
