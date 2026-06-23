package caf.war.STEPS_UI_Authorise_Termdates;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "SearchSelection")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class SearchSelection extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String currentSession;
	private java.lang.String statusNew;
	private java.lang.String statusAuthorised;
	private java.lang.String statusRejected;
	private java.lang.String changeTypeInserted;
	private java.lang.String changeTypeDeleted;
	private java.lang.String changeTypeUpdated;
	private java.lang.String latestChangesOnly;
	private java.lang.String allChanges;
	private java.lang.String allBatchChanges;
	private java.lang.String stepsChangesOnly;
	private java.lang.String heiInstCode;
	private java.lang.String instCode;
	private java.lang.String maxSearchResults;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }


    public void initialiseSelection(){
    	this.setCurrentSession("");
    	this.setStatusNew("FALSE");
    	this.setStatusAuthorised("FALSE");
    	this.setStatusRejected("FALSE");
    	this.setChangeTypeInserted("FALSE");
    	this.setChangeTypeDeleted("FALSE");
    	this.setChangeTypeUpdated("FALSE");
    	this.setLatestChangesOnly("FALSE");
    	this.setAllChanges("FALSE");
    	this.setAllBatchChanges("FALSE");
    	this.setAllBatchChanges("FALSE");
    	this.setStepsChangesOnly("FALSE");
    	this.setHeiInstCode("");
    	this.setInstCode("");
    	
    }
	public java.lang.String getCurrentSession()  {
		
		return currentSession;
	}

	public void setCurrentSession(java.lang.String currentSession)  {
		this.currentSession = currentSession;
	}

	public java.lang.String getStatusNew()  {
		
		return statusNew;
	}

	public void setStatusNew(java.lang.String statusNew)  {
		this.statusNew = statusNew;
	}

	public java.lang.String getStatusAuthorised()  {
		
		return statusAuthorised;
	}

	public void setStatusAuthorised(java.lang.String statusAuthorised)  {
		this.statusAuthorised = statusAuthorised;
	}

	public java.lang.String getStatusRejected()  {
		
		return statusRejected;
	}

	public void setStatusRejected(java.lang.String statusRejected)  {
		this.statusRejected = statusRejected;
	}

	public java.lang.String getChangeTypeInserted()  {
		
		return changeTypeInserted;
	}

	public void setChangeTypeInserted(java.lang.String changeTypeInserted)  {
		this.changeTypeInserted = changeTypeInserted;
	}

	public java.lang.String getChangeTypeDeleted()  {
		
		return changeTypeDeleted;
	}

	public void setChangeTypeDeleted(java.lang.String changeTypeDeleted)  {
		this.changeTypeDeleted = changeTypeDeleted;
	}

	public java.lang.String getChangeTypeUpdated()  {
		
		return changeTypeUpdated;
	}

	public void setChangeTypeUpdated(java.lang.String changeTypeUpdated)  {
		this.changeTypeUpdated = changeTypeUpdated;
	}

	public java.lang.String getLatestChangesOnly()  {
		
		return latestChangesOnly;
	}

	public void setLatestChangesOnly(java.lang.String latestChangesOnly)  {
		this.latestChangesOnly = latestChangesOnly;
	}

	public java.lang.String getAllChanges()  {
		
		return allChanges;
	}

	public void setAllChanges(java.lang.String allChanges)  {
		this.allChanges = allChanges;
	}

	public java.lang.String getStepsChangesOnly()  {
		
		return stepsChangesOnly;
	}

	public void setStepsChangesOnly(java.lang.String stepsChangesOnly)  {
		this.stepsChangesOnly = stepsChangesOnly;
	}


	public java.lang.String getHeiInstCode()  {
		
		return heiInstCode;
	}


	public void setHeiInstCode(java.lang.String heiInstCode)  {
		this.heiInstCode = heiInstCode;
	}


	public java.lang.String getMaxSearchResults()  {
		
		return maxSearchResults;
	}


	public void setMaxSearchResults(java.lang.String maxSearchResults)  {
		this.maxSearchResults = maxSearchResults;
	}


	public java.lang.String getAllBatchChanges() {
		return allBatchChanges;
	}


	public void setAllBatchChanges(java.lang.String allBatchChanges) {
		this.allBatchChanges = allBatchChanges;
	}


	public java.lang.String getInstCode() {
		return instCode;
	}


	public void setInstCode(java.lang.String instCode) {
		this.instCode = instCode;
	};
}