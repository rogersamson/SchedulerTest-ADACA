package com.rogersamson.utility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.rogersamson.entity.SessionEntity;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class EventSchedulerUtility {
	
	private  DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

	// Checker Function for Schedule Conflict
	public  synchronized boolean checkConflict(SessionEntity sessionNew, Iterable<SessionEntity> sessions) {
		boolean conflict = false;
		LocalDateTime startDateTimeNew = LocalDateTime.parse(sessionNew.getStartTime(), formatter);
		LocalDateTime endDateTimeNew = LocalDateTime.parse(sessionNew.getEndTime(), formatter);
		
		
		//Check if the End Time is before the Start Time
		if(startDateTimeNew.isEqual(endDateTimeNew) || endDateTimeNew.isBefore(startDateTimeNew)) {
			conflict = true;
			return conflict;
		}
		
		log.info("START : {}. END : {})", startDateTimeNew, endDateTimeNew);
		for (SessionEntity session : sessions) {

			//Check if the New Session is Before the Record to Compare and End Time is not Overlapping
			if (startDateTimeNew.isBefore(LocalDateTime.parse(session.getStartTime(), formatter))) {
				log.info("IS BEFORE");
				if (endDateTimeNew.isAfter(LocalDateTime.parse(session.getStartTime(), formatter))) {
					conflict = true;
					return conflict;
				}
			}

			//Check if the New Session is After the Record to Compare and End Time is not Overlapping
			if (startDateTimeNew.isAfter(LocalDateTime.parse(session.getStartTime(), formatter))) {
				log.info("IS AFTER");
				if (startDateTimeNew.isBefore(LocalDateTime.parse(session.getEndTime(), formatter))
						|| startDateTimeNew.isEqual(LocalDateTime.parse(session.getEndTime(), formatter))) {
					conflict = true;
					return conflict;
				}
			}

			//Check if the New Session is Equal to the Record to Compare
			if (startDateTimeNew.isEqual(LocalDateTime.parse(session.getStartTime(), formatter))) {
				log.info("IS EQUAL");
				conflict = true;
				return conflict;
			}
			log.info("SESSION : {} ",session);
		}
		return conflict;
	}


}
