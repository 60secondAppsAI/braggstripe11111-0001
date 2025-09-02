package com.braggstripe11111.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggstripe11111.domain.InvoiceItem;
import com.braggstripe11111.dto.InvoiceItemDTO;
import com.braggstripe11111.dto.InvoiceItemSearchDTO;
import com.braggstripe11111.dto.InvoiceItemPageDTO;
import com.braggstripe11111.dto.InvoiceItemConvertCriteriaDTO;
import com.braggstripe11111.service.GenericService;
import com.braggstripe11111.dto.common.RequestDTO;
import com.braggstripe11111.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface InvoiceItemService extends GenericService<InvoiceItem, Integer> {

	List<InvoiceItem> findAll();

	ResultDTO addInvoiceItem(InvoiceItemDTO invoiceItemDTO, RequestDTO requestDTO);

	ResultDTO updateInvoiceItem(InvoiceItemDTO invoiceItemDTO, RequestDTO requestDTO);

    Page<InvoiceItem> getAllInvoiceItems(Pageable pageable);

    Page<InvoiceItem> getAllInvoiceItems(Specification<InvoiceItem> spec, Pageable pageable);

	ResponseEntity<InvoiceItemPageDTO> getInvoiceItems(InvoiceItemSearchDTO invoiceItemSearchDTO);
	
	List<InvoiceItemDTO> convertInvoiceItemsToInvoiceItemDTOs(List<InvoiceItem> invoiceItems, InvoiceItemConvertCriteriaDTO convertCriteria);

	InvoiceItemDTO getInvoiceItemDTOById(Integer invoiceItemId);







}





