package com.webmethods.caf.maintaindsaallowances;

public class AllowanceUpdateInfo extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean isOther;
	private java.util.ArrayList<java.lang.String> validationMessages = null;
	private static final String[][] VALIDATIONMESSAGES_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.Boolean isSuccessfulUpdate;
	private java.lang.Boolean updateRequestSubmitted;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setIsOther(false);
    	this.validationMessages = null;
    	this.setIsSuccessfulUpdate(true);
    	this.setUpdateRequestSubmitted(false);
    }

	public java.lang.Boolean getIsOther()  {
		
		return isOther;
	}

	public void setIsOther(java.lang.Boolean isOther)  {
		this.isOther = isOther;
	}

	public java.util.ArrayList<java.lang.String> getValidationMessages()  {
		if (validationMessages == null) {
			validationMessages = new java.util.ArrayList<java.lang.String>();
		}
	
	    resolveDataBinding(VALIDATIONMESSAGES_PROPERTY_BINDINGS, validationMessages, "validationMessages", false, false);
		return validationMessages;
	}

	public void setValidationMessages(java.util.ArrayList<java.lang.String> validationMessages)  {
		this.validationMessages = validationMessages;
	}

	public java.lang.Boolean getIsSuccessfulUpdate()  {
		
		return isSuccessfulUpdate;
	}

	public void setIsSuccessfulUpdate(java.lang.Boolean isSuccessfulUpdate)  {
		this.isSuccessfulUpdate = isSuccessfulUpdate;
	}

	public java.lang.Boolean getUpdateRequestSubmitted()  {
		
		return updateRequestSubmitted;
	}

	public void setUpdateRequestSubmitted(java.lang.Boolean updateRequestSubmitted)  {
		this.updateRequestSubmitted = updateRequestSubmitted;
	};
}