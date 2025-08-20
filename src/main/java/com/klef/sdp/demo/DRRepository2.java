package com.klef.sdp.demo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DRRepository2 extends JpaRepository<DonationRequest2, Long>
{
	// save(DonationRequest2 donation);

	Optional<DonationRequest2> findById(Long id);

}
