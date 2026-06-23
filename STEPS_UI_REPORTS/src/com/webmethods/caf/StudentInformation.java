package com.webmethods.caf;

import java.util.ArrayList;

public class StudentInformation extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String studRef = "";
	private String studName = "";
	private String nino = "";
	private String dob = "";
	private String MaritalStatus = "";
	private String homeAddr = "";
	private ArrayList<Session> sessions = new ArrayList<Session>();	
		
	public void setStudRef(String studRef) {
		this.studRef = studRef;
	}

	public void setStudName(String studName) {
		this.studName = studName;
	}

	public void setNino(String nino) {
		this.nino = nino;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public void setMaritalStatus(String maritalStatus) {
		MaritalStatus = maritalStatus;
	}

	public void addHomeAddr(String houseNo, String addr1, String addr2, String addr3, String addr4, String postCode ){
		
		this.setHomeAddr("");				
		String address = houseNo + " " + addr1;
		
		if (!addr2.equals("")){
			address = address + "\n" + addr2;
		}
	
		if (!addr3.equals("")){
			address = address + "\n" + addr3;
		}		
	
		if (!addr4.equals("")){
			address = address + "\n" + addr4;
		}				
	
		if (!postCode.equals("")){
			address = address + "\n" + postCode;
		}						
		this.setHomeAddr(address);		
	}	
	
	public void addSessions(Session sess) {
		this.sessions.add(sess);
	}

	public String getStudRef() {
		return studRef;
	}

	public String getStudName() {
		return studName;
	}

	public String getNino() {
		return nino;
	}

	public String getDob() {
		return dob;
	}

	public String getMaritalStatus() {
		return MaritalStatus;
	}

	public String getHomeAddr() {
		return homeAddr;
	}

	public ArrayList<Session> getSessions() {
		return sessions;
	}

	private void setHomeAddr(String homeAddr) {
		this.homeAddr = homeAddr;
	}

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	
    	this.setStudRef("");
    	this.setStudName("");
    	this.setNino("");
    	this.setDob("");
    	this.setMaritalStatus("");
    	this.setHomeAddr("");
    	this.getSessions().clear();	
    }	;
}