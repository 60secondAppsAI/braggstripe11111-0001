package com.braggstripe11111.dao;

import java.util.List;

import com.braggstripe11111.dao.GenericDAO;
import com.braggstripe11111.domain.Promotion;





public interface PromotionDAO extends GenericDAO<Promotion, Integer> {
  
	List<Promotion> findAll();
	






}


