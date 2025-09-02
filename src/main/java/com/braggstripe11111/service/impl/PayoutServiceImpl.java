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
import com.braggstripe11111.dao.PayoutDAO;
import com.braggstripe11111.domain.Payout;
import com.braggstripe11111.dto.PayoutDTO;
import com.braggstripe11111.dto.PayoutSearchDTO;
import com.braggstripe11111.dto.PayoutPageDTO;
import com.braggstripe11111.dto.PayoutConvertCriteriaDTO;
import com.braggstripe11111.dto.common.RequestDTO;
import com.braggstripe11111.dto.common.ResultDTO;
import com.braggstripe11111.service.PayoutService;
import com.braggstripe11111.util.ControllerUtils;





@Service
public class PayoutServiceImpl extends GenericServiceImpl<Payout, Integer> implements PayoutService {

    private final static Logger logger = LoggerFactory.getLogger(PayoutServiceImpl.class);

	@Autowired
	PayoutDAO payoutDao;

	


	@Override
	public GenericDAO<Payout, Integer> getDAO() {
		return (GenericDAO<Payout, Integer>) payoutDao;
	}
	
	public List<Payout> findAll () {
		List<Payout> payouts = payoutDao.findAll();
		
		return payouts;	
		
	}

	public ResultDTO addPayout(PayoutDTO payoutDTO, RequestDTO requestDTO) {

		Payout payout = new Payout();

		payout.setPayoutId(payoutDTO.getPayoutId());


		payout.setAmount(payoutDTO.getAmount());


		payout.setPayoutDate(payoutDTO.getPayoutDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		payout = payoutDao.save(payout);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Payout> getAllPayouts(Pageable pageable) {
		return payoutDao.findAll(pageable);
	}

	public Page<Payout> getAllPayouts(Specification<Payout> spec, Pageable pageable) {
		return payoutDao.findAll(spec, pageable);
	}

	public ResponseEntity<PayoutPageDTO> getPayouts(PayoutSearchDTO payoutSearchDTO) {
	
			Integer payoutId = payoutSearchDTO.getPayoutId(); 
    			String sortBy = payoutSearchDTO.getSortBy();
			String sortOrder = payoutSearchDTO.getSortOrder();
			String searchQuery = payoutSearchDTO.getSearchQuery();
			Integer page = payoutSearchDTO.getPage();
			Integer size = payoutSearchDTO.getSize();

	        Specification<Payout> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, payoutId, "payoutId"); 
			
			
 			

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

		Page<Payout> payouts = this.getAllPayouts(spec, pageable);
		
		//System.out.println(String.valueOf(payouts.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(payouts.getTotalPages()));
		
		List<Payout> payoutsList = payouts.getContent();
		
		PayoutConvertCriteriaDTO convertCriteria = new PayoutConvertCriteriaDTO();
		List<PayoutDTO> payoutDTOs = this.convertPayoutsToPayoutDTOs(payoutsList,convertCriteria);
		
		PayoutPageDTO payoutPageDTO = new PayoutPageDTO();
		payoutPageDTO.setPayouts(payoutDTOs);
		payoutPageDTO.setTotalElements(payouts.getTotalElements());
		return ResponseEntity.ok(payoutPageDTO);
	}

	public List<PayoutDTO> convertPayoutsToPayoutDTOs(List<Payout> payouts, PayoutConvertCriteriaDTO convertCriteria) {
		
		List<PayoutDTO> payoutDTOs = new ArrayList<PayoutDTO>();
		
		for (Payout payout : payouts) {
			payoutDTOs.add(convertPayoutToPayoutDTO(payout,convertCriteria));
		}
		
		return payoutDTOs;

	}
	
	public PayoutDTO convertPayoutToPayoutDTO(Payout payout, PayoutConvertCriteriaDTO convertCriteria) {
		
		PayoutDTO payoutDTO = new PayoutDTO();
		
		payoutDTO.setPayoutId(payout.getPayoutId());

	
		payoutDTO.setAmount(payout.getAmount());

	
		payoutDTO.setPayoutDate(payout.getPayoutDate());

	

		
		return payoutDTO;
	}

	public ResultDTO updatePayout(PayoutDTO payoutDTO, RequestDTO requestDTO) {
		
		Payout payout = payoutDao.getById(payoutDTO.getPayoutId());

		payout.setPayoutId(ControllerUtils.setValue(payout.getPayoutId(), payoutDTO.getPayoutId()));

		payout.setAmount(ControllerUtils.setValue(payout.getAmount(), payoutDTO.getAmount()));

		payout.setPayoutDate(ControllerUtils.setValue(payout.getPayoutDate(), payoutDTO.getPayoutDate()));



        payout = payoutDao.save(payout);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PayoutDTO getPayoutDTOById(Integer payoutId) {
	
		Payout payout = payoutDao.getById(payoutId);
			
		
		PayoutConvertCriteriaDTO convertCriteria = new PayoutConvertCriteriaDTO();
		return(this.convertPayoutToPayoutDTO(payout,convertCriteria));
	}







}
