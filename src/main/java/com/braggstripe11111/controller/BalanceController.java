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

import com.braggstripe11111.domain.Balance;
import com.braggstripe11111.dto.BalanceDTO;
import com.braggstripe11111.dto.BalanceSearchDTO;
import com.braggstripe11111.dto.BalancePageDTO;
import com.braggstripe11111.service.BalanceService;
import com.braggstripe11111.dto.common.RequestDTO;
import com.braggstripe11111.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/balance")
@RestController
public class BalanceController {

	private final static Logger logger = LoggerFactory.getLogger(BalanceController.class);

	@Autowired
	BalanceService balanceService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Balance> getAll() {

		List<Balance> balances = balanceService.findAll();
		
		return balances;	
	}

	@GetMapping(value = "/{balanceId}")
	@ResponseBody
	public BalanceDTO getBalance(@PathVariable Integer balanceId) {
		
		return (balanceService.getBalanceDTOById(balanceId));
	}

 	@RequestMapping(value = "/addBalance", method = RequestMethod.POST)
	public ResponseEntity<?> addBalance(@RequestBody BalanceDTO balanceDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = balanceService.addBalance(balanceDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/balances")
	public ResponseEntity<BalancePageDTO> getBalances(BalanceSearchDTO balanceSearchDTO) {
 
		return balanceService.getBalances(balanceSearchDTO);
	}	

	@RequestMapping(value = "/updateBalance", method = RequestMethod.POST)
	public ResponseEntity<?> updateBalance(@RequestBody BalanceDTO balanceDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = balanceService.updateBalance(balanceDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
