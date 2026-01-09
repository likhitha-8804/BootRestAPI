package com.project4.BootRestAPI.Model;

import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Component
@Entity
@Table(name = "Public_table")
public class Public {
	@Id
	@Column(name="pub_id")
	private Long PId;
	@Column(name="pub_name")
	private String PName;
	@Column(name="pub_email")
	private String PEmail;
	@Column(name="pub_phoneno")
	private Long PPhoneNo;
	@Column(name="pub_salary")
	private Double PSalary;
	public Public() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Public(Long pId, String pName, String pEmail, Long pPhoneNo, Double pSalary) {
		super();
		PId = pId;
		PName = pName;
		PEmail = pEmail;
		PPhoneNo = pPhoneNo;
		PSalary = pSalary;
	}
	public Long getPId() {
		return PId;
	}
	public void setPId(Long pId) {
		PId = pId;
	}
	public String getPName() {
		return PName;
	}
	public void setPName(String pName) {
		PName = pName;
	}
	public String getPEmail() {
		return PEmail;
	}
	public void setPEmail(String pEmail) {
		PEmail = pEmail;
	}
	public Long getPPhoneNo() {
		return PPhoneNo;
	}
	public void setPPhoneNo(Long pPhoneNo) {
		PPhoneNo = pPhoneNo;
	}
	public Double getPSalary() {
		return PSalary;
	}
	public void setPSalary(Double pSalary) {
		PSalary = pSalary;
	}
	@Override
	public String toString() {
		return "Public [PId=" + PId + ", PName=" + PName + ", PEmail=" + PEmail + ", PPhoneNo=" + PPhoneNo
				+ ", PSalary=" + PSalary + "]";
	}
	
	
	
	

}
