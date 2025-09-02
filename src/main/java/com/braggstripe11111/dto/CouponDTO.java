package com.braggstripe11111.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class CouponDTO {

	private Integer couponId;

	private double discountRate;

	private Date expirationDate;






}
