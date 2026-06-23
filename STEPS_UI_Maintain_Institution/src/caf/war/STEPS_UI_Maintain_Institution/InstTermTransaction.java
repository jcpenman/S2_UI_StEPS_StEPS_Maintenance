package caf.war.STEPS_UI_Maintain_Institution;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "instTermTransaction")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class InstTermTransaction extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.util.ArrayList<java.lang.String> validationMessages = null;
	private java.util.ArrayList<java.lang.String> warningMessages = null;
	
	private static final String[][] VALIDATIONMESSAGES_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] WARNINGMESSAGES_PROPERTY_BINDINGS = new String[][] {
	};	

	private java.lang.String isValid;
	private java.lang.String isWarnings;
	private String isTransactionSuccessful;
	private java.lang.String successMessage;
	private java.lang.String transactionType;	


	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }

	public java.lang.String getIsValid()  {
		
		return isValid;
	}

	public void setIsValid(java.lang.String isValid)  {
		this.isValid = isValid;
	}

	public java.util.ArrayList<java.lang.String> getValidationMessages()  {
		if (validationMessages == null) {
			validationMessages = new java.util.ArrayList<java.lang.String>();
		}
	
	    resolveDataBinding(VALIDATIONMESSAGES_PROPERTY_BINDINGS, validationMessages, "validationMessages", false, false);
		return validationMessages;
	}

	public java.util.ArrayList<java.lang.String> getWarningMessages()  {
		if (warningMessages == null) {
			warningMessages = new java.util.ArrayList<java.lang.String>();
		}
	
	    resolveDataBinding(WARNINGMESSAGES_PROPERTY_BINDINGS, warningMessages, "warningMessages", false, false);
		return warningMessages;
	}	
	
	public void setValidationMessages(java.util.ArrayList<java.lang.String> validationMessages)  {
		this.validationMessages = validationMessages;
	}

	public String getIsTransactionSuccessful()  {
		
		return isTransactionSuccessful;
	}

	public void setIsTransactionSuccessful(String isTransactionSuccessful)  {
		this.isTransactionSuccessful = isTransactionSuccessful;
	}

	public java.lang.String getSuccessMessage()  {
		
		return successMessage;
	}

	public void setSuccessMessage(java.lang.String successMessage)  {
		this.successMessage = successMessage;
	}

	public java.lang.String getTransactionType()  {
		
		return transactionType;
	}

	public void setTransactionType(java.lang.String transactionType)  {
		this.transactionType = transactionType;
	}
	
	public java.lang.String getIsWarnings()  {
		
		return isWarnings;
	}

	public void setIsWarnings(java.lang.String isWarnings)  {
		this.isWarnings = isWarnings;
	};
}