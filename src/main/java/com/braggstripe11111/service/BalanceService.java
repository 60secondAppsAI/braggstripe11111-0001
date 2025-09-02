package com.braggstripe11111.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggstripe11111.domain.Balance;
import com.braggstripe11111.dto.BalanceDTO;
import com.braggstripe11111.dto.BalanceSearchDTO;
import com.braggstripe11111.dto.BalancePageDTO;
import com.braggstripe11111.dto.BalanceConvertCriteriaDTO;
import com.braggstripe11111.service.GenericService;
import com.braggstripe11111.dto.common.RequestDTO;
import com.braggstripe11111.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface BalanceService extends GenericService<Balance, Integer> {

	List<Balance> findAll();

	ResultDTO addBalance(BalanceDTO balanceDTO, RequestDTO requestDTO);

	ResultDTO updateBalance(BalanceDTO balanceDTO, RequestDTO requestDTO);

    Page<Balance> getAllBalances(Pageable pageable);

    Page<Balance> getAllBalances(Specification<Balance> spec, Pageable pageable);

	ResponseEntity<BalancePageDTO> getBalances(BalanceSearchDTO balanceSearchDTO);
	
	List<BalanceDTO> convertBalancesToBalanceDTOs(List<Balance> balances, BalanceConvertCriteriaDTO convertCriteria);

	BalanceDTO getBalanceDTOById(Integer balanceId);







}





