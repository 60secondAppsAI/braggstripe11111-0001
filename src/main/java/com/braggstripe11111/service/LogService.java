package com.braggstripe11111.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggstripe11111.domain.Log;
import com.braggstripe11111.dto.LogDTO;
import com.braggstripe11111.dto.LogSearchDTO;
import com.braggstripe11111.dto.LogPageDTO;
import com.braggstripe11111.dto.LogConvertCriteriaDTO;
import com.braggstripe11111.service.GenericService;
import com.braggstripe11111.dto.common.RequestDTO;
import com.braggstripe11111.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface LogService extends GenericService<Log, Integer> {

	List<Log> findAll();

	ResultDTO addLog(LogDTO logDTO, RequestDTO requestDTO);

	ResultDTO updateLog(LogDTO logDTO, RequestDTO requestDTO);

    Page<Log> getAllLogs(Pageable pageable);

    Page<Log> getAllLogs(Specification<Log> spec, Pageable pageable);

	ResponseEntity<LogPageDTO> getLogs(LogSearchDTO logSearchDTO);
	
	List<LogDTO> convertLogsToLogDTOs(List<Log> logs, LogConvertCriteriaDTO convertCriteria);

	LogDTO getLogDTOById(Integer logId);







}





