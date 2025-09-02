package com.braggstripe11111.dao;

import java.util.List;

import com.braggstripe11111.dao.GenericDAO;
import com.braggstripe11111.domain.Dispute;





public interface DisputeDAO extends GenericDAO<Dispute, Integer> {
  
	List<Dispute> findAll();
	






}


