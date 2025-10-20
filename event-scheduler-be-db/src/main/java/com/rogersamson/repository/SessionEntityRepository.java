package com.rogersamson.repository;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.rogersamson.entity.SessionEntity;

@Repository
public interface SessionEntityRepository extends JpaRepository<SessionEntity, Long> {
	
	//Function for Filtering and Sorting
	@Query(value = "SELECT * FROM Sessions WHERE start_Time between :startTime AND :endTime ", nativeQuery = true)
	List<SessionEntity> findAllByStartDate(@Param("startTime") String startDateTime,
			@Param("endTime") String endDateTime, Sort by);

}
