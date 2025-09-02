package com.braggstripe11111.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggstripe11111.domain.TaxRate;
import com.braggstripe11111.dto.TaxRateDTO;
import com.braggstripe11111.dto.TaxRateSearchDTO;
import com.braggstripe11111.dto.TaxRatePageDTO;
import com.braggstripe11111.dto.TaxRateConvertCriteriaDTO;
import com.braggstripe11111.service.GenericService;
import com.braggstripe11111.dto.common.RequestDTO;
import com.braggstripe11111.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface TaxRateService extends GenericService<TaxRate, Integer> {

	List<TaxRate> findAll();

	ResultDTO addTaxRate(TaxRateDTO taxRateDTO, RequestDTO requestDTO);

	ResultDTO updateTaxRate(TaxRateDTO taxRateDTO, RequestDTO requestDTO);

    Page<TaxRate> getAllTaxRates(Pageable pageable);

    Page<TaxRate> getAllTaxRates(Specification<TaxRate> spec, Pageable pageable);

	ResponseEntity<TaxRatePageDTO> getTaxRates(TaxRateSearchDTO taxRateSearchDTO);
	
	List<TaxRateDTO> convertTaxRatesToTaxRateDTOs(List<TaxRate> taxRates, TaxRateConvertCriteriaDTO convertCriteria);

	TaxRateDTO getTaxRateDTOById(Integer taxRateId);







}





