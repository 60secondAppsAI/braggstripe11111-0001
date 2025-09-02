package com.braggstripe11111.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.braggstripe11111.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggstripe11111.domain.InvoiceItem;
import com.braggstripe11111.dto.InvoiceItemDTO;
import com.braggstripe11111.dto.InvoiceItemSearchDTO;
import com.braggstripe11111.dto.InvoiceItemPageDTO;
import com.braggstripe11111.service.InvoiceItemService;
import com.braggstripe11111.dto.common.RequestDTO;
import com.braggstripe11111.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/invoiceItem")
@RestController
public class InvoiceItemController {

	private final static Logger logger = LoggerFactory.getLogger(InvoiceItemController.class);

	@Autowired
	InvoiceItemService invoiceItemService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<InvoiceItem> getAll() {

		List<InvoiceItem> invoiceItems = invoiceItemService.findAll();
		
		return invoiceItems;	
	}

	@GetMapping(value = "/{invoiceItemId}")
	@ResponseBody
	public InvoiceItemDTO getInvoiceItem(@PathVariable Integer invoiceItemId) {
		
		return (invoiceItemService.getInvoiceItemDTOById(invoiceItemId));
	}

 	@RequestMapping(value = "/addInvoiceItem", method = RequestMethod.POST)
	public ResponseEntity<?> addInvoiceItem(@RequestBody InvoiceItemDTO invoiceItemDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = invoiceItemService.addInvoiceItem(invoiceItemDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/invoiceItems")
	public ResponseEntity<InvoiceItemPageDTO> getInvoiceItems(InvoiceItemSearchDTO invoiceItemSearchDTO) {
 
		return invoiceItemService.getInvoiceItems(invoiceItemSearchDTO);
	}	

	@RequestMapping(value = "/updateInvoiceItem", method = RequestMethod.POST)
	public ResponseEntity<?> updateInvoiceItem(@RequestBody InvoiceItemDTO invoiceItemDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = invoiceItemService.updateInvoiceItem(invoiceItemDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
