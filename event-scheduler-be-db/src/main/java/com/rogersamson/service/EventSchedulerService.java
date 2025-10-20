package com.rogersamson.service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Order;
import org.springframework.stereotype.Service;

import com.rogersamson.entity.SessionEntity;
import com.rogersamson.repository.SessionEntityRepository;
import com.rogersamson.utility.EventSchedulerUtility;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class EventSchedulerService {
	
	@Value("${thread-pool-number}") // Get Thread Pool Number form Property File
	private int threadNumber;

	
	@Autowired
	private SessionEntityRepository sessionEntityRepository;
	
	@Autowired
	private EventSchedulerUtility eventSchedulerUtility;
	
	public Iterable<SessionEntity> createSession(SessionEntity session) throws Exception {
		Iterable<SessionEntity> sessions = sessionEntityRepository.findAll(Sort.by(Sort.Direction.ASC, "startTime"));
		boolean conflict = checkSchedule(session, sessions);;
		if (conflict) {
			log.info("CONFLICT is {}", conflict);
			throw new BadRequestException("Start and End Time Error/Conflict");
		} else {
			sessionEntityRepository.save(session);
			sessions = sessionEntityRepository.findAll(Sort.by(Sort.Direction.ASC, "startTime"));
			log.info("SESSIONS : {}", sessions);
		}
		return sessions;
	}

	private boolean checkSchedule(SessionEntity session, Iterable<SessionEntity> sessions) throws Exception {
		
		
		boolean conflict = false;
		try {
			log.info("NUMBER OF THREAD : {}", threadNumber);
			ExecutorService executorService = Executors.newFixedThreadPool(threadNumber);
			Future<Boolean> future = executorService.submit(() -> eventSchedulerUtility.checkConflict(session, sessions));
			conflict = future.get();
		} catch (InterruptedException e) {
			throw new Exception();
		} catch (ExecutionException e) {
			throw new Exception();
		}
		return conflict;
	}


	public Iterable<SessionEntity> fetchAllOrderBy(String columnName, String startDateTime, String endDateTime) {
		List<SessionEntity> sessions = null;
		log.info("START : {} , END: {}",startDateTime,endDateTime);
		
		log.info("COLUMN : {}, START : {}", columnName, startDateTime);
		if(columnName!=null) {
			if(startDateTime!=null) {
				if(columnName.equalsIgnoreCase("STARTTIME")) {
					columnName="START_TIME";
				}
				System.out.println("COLUMN TIME");
				
				if(columnName.equalsIgnoreCase("VIP")) {
					List<Order> orders = new ArrayList<>();
					orders.add(new Order(Sort.Direction.DESC, "vip"));
				    orders.add(new Order(Sort.Direction.ASC, "priority"));
				    orders.add(new Order(Sort.Direction.ASC, "startTime"));
				    Sort sort = Sort.by(orders);
					sessions = sessionEntityRepository.findAll(sort);
				}else {
					sessions = sessionEntityRepository.findAllByStartDate(startDateTime, endDateTime,Sort.by(Sort.Direction.ASC, columnName));
				}
				
			}else {
				System.out.println("COLUMN");
				if(columnName.equalsIgnoreCase("STARTTIME")) {
					columnName="startTime";
				}
				
				if(columnName.equalsIgnoreCase("VIP")) {
					List<Order> orders = new ArrayList<>();
					orders.add(new Order(Sort.Direction.DESC, "vip"));
				    orders.add(new Order(Sort.Direction.ASC, "priority"));
				    orders.add(new Order(Sort.Direction.ASC, "startTime"));
				    Sort sort = Sort.by(orders);
					sessions = sessionEntityRepository.findAll(sort);
				}else {
					sessions = sessionEntityRepository.findAll(Sort.by(Sort.Direction.ASC, columnName));
				}
			}
			
		}else {
			if(startDateTime!=null) {
				System.out.println("TIME");
				sessions = sessionEntityRepository.findAllByStartDate(startDateTime, endDateTime,null);
			}else {
				System.out.println("NONE");
				sessions = sessionEntityRepository.findAll();
			}
		}
		return sessions;
		

	}

}
