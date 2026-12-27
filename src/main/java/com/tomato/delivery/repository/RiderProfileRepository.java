package com.tomato.delivery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tomato.delivery.entity.RiderProfile;

public interface RiderProfileRepository extends JpaRepository<RiderProfile, Long> {

}
