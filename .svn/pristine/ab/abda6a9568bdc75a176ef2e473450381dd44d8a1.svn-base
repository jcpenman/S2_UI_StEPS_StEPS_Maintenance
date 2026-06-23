package caf.war.STEPS_UI_TermDatesAudit.termdatesaudit;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "TabInitialiser")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class TabInitialiser extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private boolean resetTabInstitutionResults = false;	
	private boolean resetTabInstitutionTermResults = false;
	private boolean resetTabCampusResults = false;
	private boolean resetTabFinanceResults = false;	
	private boolean resetTabCourseResults = false;	
	private boolean resetTabCourseSessionResults = false;
	private boolean resetTabCourseYearResults = false;
	private boolean resetTabCourseTermResults = false;
	
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }
    
    protected void resetTabs() {    	
    	this.setResetTabInstitutionResults(true);
    	this.setResetTabInstitutionTermResults(true);
    	this.setResetTabCampusResults(true);
    	this.setResetTabFinanceResults(true);
    	this.setResetTabCourseResults(true);
    	this.setResetTabCourseSessionResults(true);
    	this.setResetTabCourseYearResults(true);
    	this.setResetTabCourseTermResults(true);    	
    }

	public boolean isResetTabInstitutionResults() {
		return resetTabInstitutionResults;
	}

	public void setResetTabInstitutionResults(boolean resetTabInstitutionResults) {
		this.resetTabInstitutionResults = resetTabInstitutionResults;
	}

	public boolean isResetTabInstitutionTermResults() {
		return resetTabInstitutionTermResults;
	}

	public void setResetTabInstitutionTermResults(boolean resetTabInstitutionTermResults) {
		this.resetTabInstitutionTermResults = resetTabInstitutionTermResults;
	}

	public boolean isResetTabCampusResults() {
		return resetTabCampusResults;
	}

	public void setResetTabCampusResults(boolean resetTabCampusResults) {
		this.resetTabCampusResults = resetTabCampusResults;
	}

	public boolean isResetTabFinanceResults() {
		return resetTabFinanceResults;
	}

	public void setResetTabFinanceResults(boolean resetTabFinanceResults) {
		this.resetTabFinanceResults = resetTabFinanceResults;
	}

	public boolean isResetTabCourseResults() {
		return resetTabCourseResults;
	}

	public void setResetTabCourseResults(boolean resetTabCourseResults) {
		this.resetTabCourseResults = resetTabCourseResults;
	}

	public boolean isResetTabCourseSessionResults() {
		return resetTabCourseSessionResults;
	}

	public void setResetTabCourseSessionResults(boolean resetTabCourseSessionResults) {
		this.resetTabCourseSessionResults = resetTabCourseSessionResults;
	}

	public boolean isResetTabCourseYearResults() {
		return resetTabCourseYearResults;
	}

	public void setResetTabCourseYearResults(boolean resetTabCourseYearResults) {
		this.resetTabCourseYearResults = resetTabCourseYearResults;
	}

	public boolean isResetTabCourseTermResults() {
		return resetTabCourseTermResults;
	}

	public void setResetTabCourseTermResults(boolean resetTabCourseTermResults) {
		this.resetTabCourseTermResults = resetTabCourseTermResults;
	}

}