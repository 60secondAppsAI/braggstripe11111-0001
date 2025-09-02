package com.braggstripe11111.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggstripe11111.dao.GenericDAO;
import com.braggstripe11111.service.GenericService;
import com.braggstripe11111.service.impl.GenericServiceImpl;
import com.braggstripe11111.dao.TaxRateDAO;
import com.braggstripe11111.domain.TaxRate;
import com.braggstripe11111.dto.TaxRateDTO;
import com.braggstripe11111.dto.TaxRateSearchDTO;
import com.braggstripe11111.dto.TaxRatePageDTO;
import com.braggstripe11111.dto.TaxRateConvertCriteriaDTO;
import com.braggstripe11111.dto.common.RequestDTO;
import com.braggstripe11111.dto.common.ResultDTO;
import com.braggstripe11111.service.TaxRateService;
import com.braggstripe11111.util.ControllerUtils;





@Service
public class TaxRateServiceImpl extends GenericServiceImpl<TaxRate, Integer> implements TaxRateService {

    private final static Logger logger = LoggerFactory.getLogger(TaxRateServiceImpl.class);

	@Autowired
	TaxRateDAO taxRateDao;

	


	@Override
	public GenericDAO<TaxRate, Integer> getDAO() {
		return (GenericDAO<TaxRate, Integer>) taxRateDao;
	}
	
	public List<TaxRate> findAll () {
		List<TaxRate> taxRates = taxRateDao.findAll();
		
		return taxRates;	
		
	}

	public ResultDTO addTaxRate(TaxRateDTO taxRateDTO, RequestDTO requestDTO) {

		TaxRate taxRate = new TaxRate();

		taxRate.setTaxRateId(taxRateDTO.getTaxRateId());


		taxRate.setPercentage(taxRateDTO.getPercentage());


		taxRate.setJurisdiction(taxRateDTO.getJurisdiction());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		taxRate = taxRateDao.save(taxRate);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<TaxRate> getAllTaxRates(Pageable pageable) {
		return taxRateDao.findAll(pageable);
	}

	public Page<TaxRate> getAllTaxRates(Specification<TaxRate> spec, Pageable pageable) {
		return taxRateDao.findAll(spec, pageable);
	}

	public ResponseEntity<TaxRatePageDTO> getTaxRates(TaxRateSearchDTO taxRateSearchDTO) {
	
			Integer taxRateId = taxRateSearchDTO.getTaxRateId(); 
  			String jurisdiction = taxRateSearchDTO.getJurisdiction(); 
 			String sortBy = taxRateSearchDTO.getSortBy();
			String sortOrder = taxRateSearchDTO.getSortOrder();
			String searchQuery = taxRateSearchDTO.getSearchQuery();
			Integer page = taxRateSearchDTO.getPage();
			Integer size = taxRateSearchDTO.getSize();

	        Specification<TaxRate> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, taxRateId, "taxRateId"); 
			
			
			spec = ControllerUtils.andIfNecessary(spec, jurisdiction, "jurisdiction"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("jurisdiction")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<TaxRate> taxRates = this.getAllTaxRates(spec, pageable);
		
		//System.out.println(String.valueOf(taxRates.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(taxRates.getTotalPages()));
		
		List<TaxRate> taxRatesList = taxRates.getContent();
		
		TaxRateConvertCriteriaDTO convertCriteria = new TaxRateConvertCriteriaDTO();
		List<TaxRateDTO> taxRateDTOs = this.convertTaxRatesToTaxRateDTOs(taxRatesList,convertCriteria);
		
		TaxRatePageDTO taxRatePageDTO = new TaxRatePageDTO();
		taxRatePageDTO.setTaxRates(taxRateDTOs);
		taxRatePageDTO.setTotalElements(taxRates.getTotalElements());
		return ResponseEntity.ok(taxRatePageDTO);
	}

	public List<TaxRateDTO> convertTaxRatesToTaxRateDTOs(List<TaxRate> taxRates, TaxRateConvertCriteriaDTO convertCriteria) {
		
		List<TaxRateDTO> taxRateDTOs = new ArrayList<TaxRateDTO>();
		
		for (TaxRate taxRate : taxRates) {
			taxRateDTOs.add(convertTaxRateToTaxRateDTO(taxRate,convertCriteria));
		}
		
		return taxRateDTOs;

	}
	
	public TaxRateDTO convertTaxRateToTaxRateDTO(TaxRate taxRate, TaxRateConvertCriteriaDTO convertCriteria) {
		
		TaxRateDTO taxRateDTO = new TaxRateDTO();
		
		taxRateDTO.setTaxRateId(taxRate.getTaxRateId());

	
		taxRateDTO.setPercentage(taxRate.getPercentage());

	
		taxRateDTO.setJurisdiction(taxRate.getJurisdiction());

	

		
		return taxRateDTO;
	}

	public ResultDTO updateTaxRate(TaxRateDTO taxRateDTO, RequestDTO requestDTO) {
		
		TaxRate taxRate = taxRateDao.getById(taxRateDTO.getTaxRateId());

		taxRate.setTaxRateId(ControllerUtils.setValue(taxRate.getTaxRateId(), taxRateDTO.getTaxRateId()));

		taxRate.setPercentage(ControllerUtils.setValue(taxRate.getPercentage(), taxRateDTO.getPercentage()));

		taxRate.setJurisdiction(ControllerUtils.setValue(taxRate.getJurisdiction(), taxRateDTO.getJurisdiction()));



        taxRate = taxRateDao.save(taxRate);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public TaxRateDTO getTaxRateDTOById(Integer taxRateId) {
	
		TaxRate taxRate = taxRateDao.getById(taxRateId);
			
		
		TaxRateConvertCriteriaDTO convertCriteria = new TaxRateConvertCriteriaDTO();
		return(this.convertTaxRateToTaxRateDTO(taxRate,convertCriteria));
	}







}
