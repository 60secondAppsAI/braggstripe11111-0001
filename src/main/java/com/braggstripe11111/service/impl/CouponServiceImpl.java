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
import com.braggstripe11111.dao.CouponDAO;
import com.braggstripe11111.domain.Coupon;
import com.braggstripe11111.dto.CouponDTO;
import com.braggstripe11111.dto.CouponSearchDTO;
import com.braggstripe11111.dto.CouponPageDTO;
import com.braggstripe11111.dto.CouponConvertCriteriaDTO;
import com.braggstripe11111.dto.common.RequestDTO;
import com.braggstripe11111.dto.common.ResultDTO;
import com.braggstripe11111.service.CouponService;
import com.braggstripe11111.util.ControllerUtils;





@Service
public class CouponServiceImpl extends GenericServiceImpl<Coupon, Integer> implements CouponService {

    private final static Logger logger = LoggerFactory.getLogger(CouponServiceImpl.class);

	@Autowired
	CouponDAO couponDao;

	


	@Override
	public GenericDAO<Coupon, Integer> getDAO() {
		return (GenericDAO<Coupon, Integer>) couponDao;
	}
	
	public List<Coupon> findAll () {
		List<Coupon> coupons = couponDao.findAll();
		
		return coupons;	
		
	}

	public ResultDTO addCoupon(CouponDTO couponDTO, RequestDTO requestDTO) {

		Coupon coupon = new Coupon();

		coupon.setCouponId(couponDTO.getCouponId());


		coupon.setDiscountRate(couponDTO.getDiscountRate());


		coupon.setExpirationDate(couponDTO.getExpirationDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		coupon = couponDao.save(coupon);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Coupon> getAllCoupons(Pageable pageable) {
		return couponDao.findAll(pageable);
	}

	public Page<Coupon> getAllCoupons(Specification<Coupon> spec, Pageable pageable) {
		return couponDao.findAll(spec, pageable);
	}

	public ResponseEntity<CouponPageDTO> getCoupons(CouponSearchDTO couponSearchDTO) {
	
			Integer couponId = couponSearchDTO.getCouponId(); 
    			String sortBy = couponSearchDTO.getSortBy();
			String sortOrder = couponSearchDTO.getSortOrder();
			String searchQuery = couponSearchDTO.getSearchQuery();
			Integer page = couponSearchDTO.getPage();
			Integer size = couponSearchDTO.getSize();

	        Specification<Coupon> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, couponId, "couponId"); 
			
			
 			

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

		Page<Coupon> coupons = this.getAllCoupons(spec, pageable);
		
		//System.out.println(String.valueOf(coupons.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(coupons.getTotalPages()));
		
		List<Coupon> couponsList = coupons.getContent();
		
		CouponConvertCriteriaDTO convertCriteria = new CouponConvertCriteriaDTO();
		List<CouponDTO> couponDTOs = this.convertCouponsToCouponDTOs(couponsList,convertCriteria);
		
		CouponPageDTO couponPageDTO = new CouponPageDTO();
		couponPageDTO.setCoupons(couponDTOs);
		couponPageDTO.setTotalElements(coupons.getTotalElements());
		return ResponseEntity.ok(couponPageDTO);
	}

	public List<CouponDTO> convertCouponsToCouponDTOs(List<Coupon> coupons, CouponConvertCriteriaDTO convertCriteria) {
		
		List<CouponDTO> couponDTOs = new ArrayList<CouponDTO>();
		
		for (Coupon coupon : coupons) {
			couponDTOs.add(convertCouponToCouponDTO(coupon,convertCriteria));
		}
		
		return couponDTOs;

	}
	
	public CouponDTO convertCouponToCouponDTO(Coupon coupon, CouponConvertCriteriaDTO convertCriteria) {
		
		CouponDTO couponDTO = new CouponDTO();
		
		couponDTO.setCouponId(coupon.getCouponId());

	
		couponDTO.setDiscountRate(coupon.getDiscountRate());

	
		couponDTO.setExpirationDate(coupon.getExpirationDate());

	

		
		return couponDTO;
	}

	public ResultDTO updateCoupon(CouponDTO couponDTO, RequestDTO requestDTO) {
		
		Coupon coupon = couponDao.getById(couponDTO.getCouponId());

		coupon.setCouponId(ControllerUtils.setValue(coupon.getCouponId(), couponDTO.getCouponId()));

		coupon.setDiscountRate(ControllerUtils.setValue(coupon.getDiscountRate(), couponDTO.getDiscountRate()));

		coupon.setExpirationDate(ControllerUtils.setValue(coupon.getExpirationDate(), couponDTO.getExpirationDate()));



        coupon = couponDao.save(coupon);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CouponDTO getCouponDTOById(Integer couponId) {
	
		Coupon coupon = couponDao.getById(couponId);
			
		
		CouponConvertCriteriaDTO convertCriteria = new CouponConvertCriteriaDTO();
		return(this.convertCouponToCouponDTO(coupon,convertCriteria));
	}







}
