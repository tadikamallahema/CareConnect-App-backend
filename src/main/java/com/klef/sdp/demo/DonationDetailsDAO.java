package com.klef.sdp.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DonationDetailsDAO {
@Autowired
	
	DonationDetailRepository ddrepo;
	public List<DonationDetails> findAdmin(){
		return ddrepo.findAll();
		}
	

}
