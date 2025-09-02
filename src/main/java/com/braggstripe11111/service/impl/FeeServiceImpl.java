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
import com.braggstripe11111.dao.FeeDAO;
import com.braggstripe11111.domain.Fee;
import com.braggstripe11111.dto.FeeDTO;
import com.braggstripe11111.dto.FeeSearchDTO;
import com.braggstripe11111.dto.FeePageDTO;
import com.braggstripe11111.dto.FeeConvertCriteriaDTO;
import com.braggstripe11111.dto.common.RequestDTO;
import com.braggstripe11111.dto.common.ResultDTO;
import com.braggstripe11111.service.FeeService;
import com.braggstripe11111.util.ControllerUtils;





@Service
public class FeeServiceImpl extends GenericServiceImpl<Fee, Integer> implements FeeService {

    private final static Logger logger = LoggerFactory.getLogger(FeeServiceImpl.class);

	@Autowired
	FeeDAO feeDao;

	


	@Override
	public GenericDAO<Fee, Integer> getDAO() {
		return (GenericDAO<Fee, Integer>) feeDao;
	}
	
	public List<Fee> findAll () {
		List<Fee> fees = feeDao.findAll();
		
		return fees;	
		
	}

	public ResultDTO addFee(FeeDTO feeDTO, RequestDTO requestDTO) {

		Fee fee = new Fee();

		fee.setFeeId(feeDTO.getFeeId());


		fee.setAmount(feeDTO.getAmount());


		fee.setFeeDate(feeDTO.getFeeDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		fee = feeDao.save(fee);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Fee> getAllFees(Pageable pageable) {
		return feeDao.findAll(pageable);
	}

	public Page<Fee> getAllFees(Specification<Fee> spec, Pageable pageable) {
		return feeDao.findAll(spec, pageable);
	}

	public ResponseEntity<FeePageDTO> getFees(FeeSearchDTO feeSearchDTO) {
	
			Integer feeId = feeSearchDTO.getFeeId(); 
    			String sortBy = feeSearchDTO.getSortBy();
			String sortOrder = feeSearchDTO.getSortOrder();
			String searchQuery = feeSearchDTO.getSearchQuery();
			Integer page = feeSearchDTO.getPage();
			Integer size = feeSearchDTO.getSize();

	        Specification<Fee> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, feeId, "feeId"); 
			
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<Fee> fees = this.getAllFees(spec, pageable);
		
		//System.out.println(String.valueOf(fees.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(fees.getTotalPages()));
		
		List<Fee> feesList = fees.getContent();
		
		FeeConvertCriteriaDTO convertCriteria = new FeeConvertCriteriaDTO();
		List<FeeDTO> feeDTOs = this.convertFeesToFeeDTOs(feesList,convertCriteria);
		
		FeePageDTO feePageDTO = new FeePageDTO();
		feePageDTO.setFees(feeDTOs);
		feePageDTO.setTotalElements(fees.getTotalElements());
		return ResponseEntity.ok(feePageDTO);
	}

	public List<FeeDTO> convertFeesToFeeDTOs(List<Fee> fees, FeeConvertCriteriaDTO convertCriteria) {
		
		List<FeeDTO> feeDTOs = new ArrayList<FeeDTO>();
		
		for (Fee fee : fees) {
			feeDTOs.add(convertFeeToFeeDTO(fee,convertCriteria));
		}
		
		return feeDTOs;

	}
	
	public FeeDTO convertFeeToFeeDTO(Fee fee, FeeConvertCriteriaDTO convertCriteria) {
		
		FeeDTO feeDTO = new FeeDTO();
		
		feeDTO.setFeeId(fee.getFeeId());

	
		feeDTO.setAmount(fee.getAmount());

	
		feeDTO.setFeeDate(fee.getFeeDate());

	

		
		return feeDTO;
	}

	public ResultDTO updateFee(FeeDTO feeDTO, RequestDTO requestDTO) {
		
		Fee fee = feeDao.getById(feeDTO.getFeeId());

		fee.setFeeId(ControllerUtils.setValue(fee.getFeeId(), feeDTO.getFeeId()));

		fee.setAmount(ControllerUtils.setValue(fee.getAmount(), feeDTO.getAmount()));

		fee.setFeeDate(ControllerUtils.setValue(fee.getFeeDate(), feeDTO.getFeeDate()));



        fee = feeDao.save(fee);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public FeeDTO getFeeDTOById(Integer feeId) {
	
		Fee fee = feeDao.getById(feeId);
			
		
		FeeConvertCriteriaDTO convertCriteria = new FeeConvertCriteriaDTO();
		return(this.convertFeeToFeeDTO(fee,convertCriteria));
	}







}
