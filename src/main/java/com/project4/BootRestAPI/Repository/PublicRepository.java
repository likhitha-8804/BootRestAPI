package com.project4.BootRestAPI.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import com.project4.BootRestAPI.Model.Public;
@Component
public interface PublicRepository extends JpaRepository<Public, Long> {

}
