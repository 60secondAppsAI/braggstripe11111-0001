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
import com.braggstripe11111.dao.BalanceDAO;
import com.braggstripe11111.domain.Balance;
import com.braggstripe11111.dto.BalanceDTO;
import com.braggstripe11111.dto.BalanceSearchDTO;
import com.braggstripe11111.dto.BalancePageDTO;
import com.braggstripe11111.dto.BalanceConvertCriteriaDTO;
import com.braggstripe11111.dto.common.RequestDTO;
import com.braggstripe11111.dto.common.ResultDTO;
import com.braggstripe11111.service.BalanceService;
import com.braggstripe11111.util.ControllerUtils;





@Service
public class BalanceServiceImpl extends GenericServiceImpl<Balance, Integer> implements BalanceService {

    private final static Logger logger = LoggerFactory.getLogger(BalanceServiceImpl.class);

	@Autowired
	BalanceDAO balanceDao;

	


	@Override
	public GenericDAO<Balance, Integer> getDAO() {
		return (GenericDAO<Balance, Integer>) balanceDao;
	}
	
	public List<Balance> findAll () {
		List<Balance> balances = balanceDao.findAll();
		
		return balances;	
		
	}

	public ResultDTO addBalance(BalanceDTO balanceDTO, RequestDTO requestDTO) {

		Balance balance = new Balance();

		balance.setBalanceId(balanceDTO.getBalanceId());


		balance.setCurrentAmount(balanceDTO.getCurrentAmount());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		balance = balanceDao.save(balance);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Balance> getAllBalances(Pageable pageable) {
		return balanceDao.findAll(pageable);
	}

	public Page<Balance> getAllBalances(Specification<Balance> spec, Pageable pageable) {
		return balanceDao.findAll(spec, pageable);
	}

	public ResponseEntity<BalancePageDTO> getBalances(BalanceSearchDTO balanceSearchDTO) {
	
			Integer balanceId = balanceSearchDTO.getBalanceId(); 
  			String sortBy = balanceSearchDTO.getSortBy();
			String sortOrder = balanceSearchDTO.getSortOrder();
			String searchQuery = balanceSearchDTO.getSearchQuery();
			Integer page = balanceSearchDTO.getPage();
			Integer size = balanceSearchDTO.getSize();

	        Specification<Balance> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, balanceId, "balanceId"); 
			
			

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

		Page<Balance> balances = this.getAllBalances(spec, pageable);
		
		//System.out.println(String.valueOf(balances.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(balances.getTotalPages()));
		
		List<Balance> balancesList = balances.getContent();
		
		BalanceConvertCriteriaDTO convertCriteria = new BalanceConvertCriteriaDTO();
		List<BalanceDTO> balanceDTOs = this.convertBalancesToBalanceDTOs(balancesList,convertCriteria);
		
		BalancePageDTO balancePageDTO = new BalancePageDTO();
		balancePageDTO.setBalances(balanceDTOs);
		balancePageDTO.setTotalElements(balances.getTotalElements());
		return ResponseEntity.ok(balancePageDTO);
	}

	public List<BalanceDTO> convertBalancesToBalanceDTOs(List<Balance> balances, BalanceConvertCriteriaDTO convertCriteria) {
		
		List<BalanceDTO> balanceDTOs = new ArrayList<BalanceDTO>();
		
		for (Balance balance : balances) {
			balanceDTOs.add(convertBalanceToBalanceDTO(balance,convertCriteria));
		}
		
		return balanceDTOs;

	}
	
	public BalanceDTO convertBalanceToBalanceDTO(Balance balance, BalanceConvertCriteriaDTO convertCriteria) {
		
		BalanceDTO balanceDTO = new BalanceDTO();
		
		balanceDTO.setBalanceId(balance.getBalanceId());

	
		balanceDTO.setCurrentAmount(balance.getCurrentAmount());

	

		
		return balanceDTO;
	}

	public ResultDTO updateBalance(BalanceDTO balanceDTO, RequestDTO requestDTO) {
		
		Balance balance = balanceDao.getById(balanceDTO.getBalanceId());

		balance.setBalanceId(ControllerUtils.setValue(balance.getBalanceId(), balanceDTO.getBalanceId()));

		balance.setCurrentAmount(ControllerUtils.setValue(balance.getCurrentAmount(), balanceDTO.getCurrentAmount()));



        balance = balanceDao.save(balance);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public BalanceDTO getBalanceDTOById(Integer balanceId) {
	
		Balance balance = balanceDao.getById(balanceId);
			
		
		BalanceConvertCriteriaDTO convertCriteria = new BalanceConvertCriteriaDTO();
		return(this.convertBalanceToBalanceDTO(balance,convertCriteria));
	}







}
