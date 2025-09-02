package com.braggstripe11111.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggstripe11111.domain.Payout;
import com.braggstripe11111.dto.PayoutDTO;
import com.braggstripe11111.dto.PayoutSearchDTO;
import com.braggstripe11111.dto.PayoutPageDTO;
import com.braggstripe11111.dto.PayoutConvertCriteriaDTO;
import com.braggstripe11111.service.GenericService;
import com.braggstripe11111.dto.common.RequestDTO;
import com.braggstripe11111.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PayoutService extends GenericService<Payout, Integer> {

	List<Payout> findAll();

	ResultDTO addPayout(PayoutDTO payoutDTO, RequestDTO requestDTO);

	ResultDTO updatePayout(PayoutDTO payoutDTO, RequestDTO requestDTO);

    Page<Payout> getAllPayouts(Pageable pageable);

    Page<Payout> getAllPayouts(Specification<Payout> spec, Pageable pageable);

	ResponseEntity<PayoutPageDTO> getPayouts(PayoutSearchDTO payoutSearchDTO);
	
	List<PayoutDTO> convertPayoutsToPayoutDTOs(List<Payout> payouts, PayoutConvertCriteriaDTO convertCriteria);

	PayoutDTO getPayoutDTOById(Integer payoutId);







}





