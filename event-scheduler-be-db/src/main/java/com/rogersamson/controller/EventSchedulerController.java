package com.rogersamson.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rogersamson.entity.SessionEntity;
import com.rogersamson.service.EventSchedulerService;

import lombok.extern.slf4j.Slf4j;

@CrossOrigin
@RestController
@Slf4j
public class EventSchedulerController {

	@Autowired
	private EventSchedulerService eventSchedulerService;

	@PostMapping("/create-session")
	public Iterable<SessionEntity> createSession(@RequestBody SessionEntity session) throws Exception {
		log.debug("REQUEST : {}", session);
		return eventSchedulerService.createSession(session);
	}

	@GetMapping("/fetch-sessions")
	public Iterable<SessionEntity> fetchSessionAll(@RequestParam(name="sortby",required = false) String columnName,
			@RequestParam(name="timefrom",required = false) String startDateTime, @RequestParam(name="timeto",required = false) String endDateTime) {
		return eventSchedulerService.fetchAllOrderBy(columnName, startDateTime, endDateTime);
	}

}
