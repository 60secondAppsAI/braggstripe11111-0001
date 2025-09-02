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

import com.braggstripe11111.domain.TaxRate;
import com.braggstripe11111.dto.TaxRateDTO;
import com.braggstripe11111.dto.TaxRateSearchDTO;
import com.braggstripe11111.dto.TaxRatePageDTO;
import com.braggstripe11111.service.TaxRateService;
import com.braggstripe11111.dto.common.RequestDTO;
import com.braggstripe11111.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/taxRate")
@RestController
public class TaxRateController {

	private final static Logger logger = LoggerFactory.getLogger(TaxRateController.class);

	@Autowired
	TaxRateService taxRateService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<TaxRate> getAll() {

		List<TaxRate> taxRates = taxRateService.findAll();
		
		return taxRates;	
	}

	@GetMapping(value = "/{taxRateId}")
	@ResponseBody
	public TaxRateDTO getTaxRate(@PathVariable Integer taxRateId) {
		
		return (taxRateService.getTaxRateDTOById(taxRateId));
	}

 	@RequestMapping(value = "/addTaxRate", method = RequestMethod.POST)
	public ResponseEntity<?> addTaxRate(@RequestBody TaxRateDTO taxRateDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = taxRateService.addTaxRate(taxRateDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/taxRates")
	public ResponseEntity<TaxRatePageDTO> getTaxRates(TaxRateSearchDTO taxRateSearchDTO) {
 
		return taxRateService.getTaxRates(taxRateSearchDTO);
	}	

	@RequestMapping(value = "/updateTaxRate", method = RequestMethod.POST)
	public ResponseEntity<?> updateTaxRate(@RequestBody TaxRateDTO taxRateDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = taxRateService.updateTaxRate(taxRateDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
