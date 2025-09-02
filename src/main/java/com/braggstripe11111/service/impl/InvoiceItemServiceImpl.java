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
import com.braggstripe11111.dao.InvoiceItemDAO;
import com.braggstripe11111.domain.InvoiceItem;
import com.braggstripe11111.dto.InvoiceItemDTO;
import com.braggstripe11111.dto.InvoiceItemSearchDTO;
import com.braggstripe11111.dto.InvoiceItemPageDTO;
import com.braggstripe11111.dto.InvoiceItemConvertCriteriaDTO;
import com.braggstripe11111.dto.common.RequestDTO;
import com.braggstripe11111.dto.common.ResultDTO;
import com.braggstripe11111.service.InvoiceItemService;
import com.braggstripe11111.util.ControllerUtils;





@Service
public class InvoiceItemServiceImpl extends GenericServiceImpl<InvoiceItem, Integer> implements InvoiceItemService {

    private final static Logger logger = LoggerFactory.getLogger(InvoiceItemServiceImpl.class);

	@Autowired
	InvoiceItemDAO invoiceItemDao;

	


	@Override
	public GenericDAO<InvoiceItem, Integer> getDAO() {
		return (GenericDAO<InvoiceItem, Integer>) invoiceItemDao;
	}
	
	public List<InvoiceItem> findAll () {
		List<InvoiceItem> invoiceItems = invoiceItemDao.findAll();
		
		return invoiceItems;	
		
	}

	public ResultDTO addInvoiceItem(InvoiceItemDTO invoiceItemDTO, RequestDTO requestDTO) {

		InvoiceItem invoiceItem = new InvoiceItem();

		invoiceItem.setInvoiceItemId(invoiceItemDTO.getInvoiceItemId());


		invoiceItem.setDescription(invoiceItemDTO.getDescription());


		invoiceItem.setAmount(invoiceItemDTO.getAmount());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		invoiceItem = invoiceItemDao.save(invoiceItem);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<InvoiceItem> getAllInvoiceItems(Pageable pageable) {
		return invoiceItemDao.findAll(pageable);
	}

	public Page<InvoiceItem> getAllInvoiceItems(Specification<InvoiceItem> spec, Pageable pageable) {
		return invoiceItemDao.findAll(spec, pageable);
	}

	public ResponseEntity<InvoiceItemPageDTO> getInvoiceItems(InvoiceItemSearchDTO invoiceItemSearchDTO) {
	
			Integer invoiceItemId = invoiceItemSearchDTO.getInvoiceItemId(); 
 			String description = invoiceItemSearchDTO.getDescription(); 
  			String sortBy = invoiceItemSearchDTO.getSortBy();
			String sortOrder = invoiceItemSearchDTO.getSortOrder();
			String searchQuery = invoiceItemSearchDTO.getSearchQuery();
			Integer page = invoiceItemSearchDTO.getPage();
			Integer size = invoiceItemSearchDTO.getSize();

	        Specification<InvoiceItem> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, invoiceItemId, "invoiceItemId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<InvoiceItem> invoiceItems = this.getAllInvoiceItems(spec, pageable);
		
		//System.out.println(String.valueOf(invoiceItems.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(invoiceItems.getTotalPages()));
		
		List<InvoiceItem> invoiceItemsList = invoiceItems.getContent();
		
		InvoiceItemConvertCriteriaDTO convertCriteria = new InvoiceItemConvertCriteriaDTO();
		List<InvoiceItemDTO> invoiceItemDTOs = this.convertInvoiceItemsToInvoiceItemDTOs(invoiceItemsList,convertCriteria);
		
		InvoiceItemPageDTO invoiceItemPageDTO = new InvoiceItemPageDTO();
		invoiceItemPageDTO.setInvoiceItems(invoiceItemDTOs);
		invoiceItemPageDTO.setTotalElements(invoiceItems.getTotalElements());
		return ResponseEntity.ok(invoiceItemPageDTO);
	}

	public List<InvoiceItemDTO> convertInvoiceItemsToInvoiceItemDTOs(List<InvoiceItem> invoiceItems, InvoiceItemConvertCriteriaDTO convertCriteria) {
		
		List<InvoiceItemDTO> invoiceItemDTOs = new ArrayList<InvoiceItemDTO>();
		
		for (InvoiceItem invoiceItem : invoiceItems) {
			invoiceItemDTOs.add(convertInvoiceItemToInvoiceItemDTO(invoiceItem,convertCriteria));
		}
		
		return invoiceItemDTOs;

	}
	
	public InvoiceItemDTO convertInvoiceItemToInvoiceItemDTO(InvoiceItem invoiceItem, InvoiceItemConvertCriteriaDTO convertCriteria) {
		
		InvoiceItemDTO invoiceItemDTO = new InvoiceItemDTO();
		
		invoiceItemDTO.setInvoiceItemId(invoiceItem.getInvoiceItemId());

	
		invoiceItemDTO.setDescription(invoiceItem.getDescription());

	
		invoiceItemDTO.setAmount(invoiceItem.getAmount());

	

		
		return invoiceItemDTO;
	}

	public ResultDTO updateInvoiceItem(InvoiceItemDTO invoiceItemDTO, RequestDTO requestDTO) {
		
		InvoiceItem invoiceItem = invoiceItemDao.getById(invoiceItemDTO.getInvoiceItemId());

		invoiceItem.setInvoiceItemId(ControllerUtils.setValue(invoiceItem.getInvoiceItemId(), invoiceItemDTO.getInvoiceItemId()));

		invoiceItem.setDescription(ControllerUtils.setValue(invoiceItem.getDescription(), invoiceItemDTO.getDescription()));

		invoiceItem.setAmount(ControllerUtils.setValue(invoiceItem.getAmount(), invoiceItemDTO.getAmount()));



        invoiceItem = invoiceItemDao.save(invoiceItem);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public InvoiceItemDTO getInvoiceItemDTOById(Integer invoiceItemId) {
	
		InvoiceItem invoiceItem = invoiceItemDao.getById(invoiceItemId);
			
		
		InvoiceItemConvertCriteriaDTO convertCriteria = new InvoiceItemConvertCriteriaDTO();
		return(this.convertInvoiceItemToInvoiceItemDTO(invoiceItem,convertCriteria));
	}







}
