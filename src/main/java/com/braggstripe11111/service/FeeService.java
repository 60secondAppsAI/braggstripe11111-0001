package com.braggstripe11111.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggstripe11111.domain.Fee;
import com.braggstripe11111.dto.FeeDTO;
import com.braggstripe11111.dto.FeeSearchDTO;
import com.braggstripe11111.dto.FeePageDTO;
import com.braggstripe11111.dto.FeeConvertCriteriaDTO;
import com.braggstripe11111.service.GenericService;
import com.braggstripe11111.dto.common.RequestDTO;
import com.braggstripe11111.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface FeeService extends GenericService<Fee, Integer> {

	List<Fee> findAll();

	ResultDTO addFee(FeeDTO feeDTO, RequestDTO requestDTO);

	ResultDTO updateFee(FeeDTO feeDTO, RequestDTO requestDTO);

    Page<Fee> getAllFees(Pageable pageable);

    Page<Fee> getAllFees(Specification<Fee> spec, Pageable pageable);

	ResponseEntity<FeePageDTO> getFees(FeeSearchDTO feeSearchDTO);
	
	List<FeeDTO> convertFeesToFeeDTOs(List<Fee> fees, FeeConvertCriteriaDTO convertCriteria);

	FeeDTO getFeeDTOById(Integer feeId);







}





