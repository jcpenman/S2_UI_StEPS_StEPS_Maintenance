package com.webmethods.caf;

import java.util.ArrayList;
import java.util.Iterator;

public class StudentDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private ArrayList<ReportValues> reportValues = new ArrayList<ReportValues>(); 
	
	public String getReportStrings(String label){
		
		Iterator<ReportValues> repValIt = reportValues.iterator();
		String retVal= "";
		
		while(repValIt.hasNext()){
			ReportValues repVal = repValIt.next();
			if (repVal.getLabel().equals(label)){
				retVal = repVal.getValue();
				break;
			}
		}
		return retVal;	
	}
	
	public ArrayList<ReportValues> getReportValues() {
		return reportValues;
	}
	
	public void setReportValues(String lbl, String val) {
		
		ReportValues rpVal = new ReportValues();
		
		rpVal.setLabel(lbl);
		rpVal.setValue(val);
		
		this.reportValues.add(rpVal);
	}	
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.reportValues.clear();
    };
}