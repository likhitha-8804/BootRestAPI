package com.project4.BootRestAPI.Service;

import java.util.List;

import com.project4.BootRestAPI.Model.Public;

public interface PublicService {
	Public savePublic(Public pub);
	List<Public> getAllPublic();
	Public getPublicById(Long id);
	Public updatePublic(Public pub,Long id);
	
	void deletePublic(Long Id);

}
