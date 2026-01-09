package com.project4.BootRestAPI.Service.Impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project4.BootRestAPI.Exception.ResourceNotFoundException;
import com.project4.BootRestAPI.Model.Public;
import com.project4.BootRestAPI.Repository.PublicRepository;
import com.project4.BootRestAPI.Service.PublicService;
@Service
public class PublicServiceImpl implements PublicService {
	@Autowired
    private PublicRepository prepo;
	public PublicServiceImpl(PublicRepository prepo) {
		super();
		this.prepo = prepo;
		
	}




	@Override
	public Public savePublic(Public pub) {
		
		return prepo.save(pub);
	}

	@Override
	public List<Public> getAllPublic() {
		
		return prepo.findAll();
	}

	@Override
	public Public getPublicById(Long id) {
		Optional<Public> opub=prepo.findById(id);
		if(opub.isPresent()) {
			return opub.get();
		}else {
			throw new ResourceNotFoundException("Public","id",id);
		}
		
	}

	@Override
	public Public updatePublic(Public pub, Long id) {
		Public pubExist=prepo.findById(id).
				orElseThrow(() -> new ResourceNotFoundException("Public","id",id)); 
		pubExist.setPName(pub.getPName());
		pubExist.setPEmail(pub.getPEmail());
		pubExist.setPPhoneNo(pub.getPPhoneNo());
		pubExist.setPSalary(pub.getPSalary());
		
		return prepo.save(pubExist);
	}

	@Override
	public void deletePublic(Long id) {
		prepo.findById(id).
		orElseThrow(() -> new ResourceNotFoundException("Public","id",id));
		prepo.deleteById(id);
		

	}

}
