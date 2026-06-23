package caf.war.STEPS_UI_Maintain_Institution;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "courseTransaction")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class CourseTransaction extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.util.ArrayList<java.lang.String> validationMessages = null;
	private java.util.ArrayList<java.lang.String> warningMessages = null;
	
	private static final String[][] VALIDATIONMESSAGES_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] WARNINGMESSAGES_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String isValid;
	private java.lang.String isWarnings;
	private java.lang.String isTransactionSuccessful;
	private java.lang.String successMessage;
	private java.lang.String transactionType;
	private java.lang.String confirmDeleteMessage;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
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

	public java.lang.String getIsValid()  {
		
		return isValid;
	}

	public void setIsValid(java.lang.String isValid)  {
		this.isValid = isValid;
	};

	public java.lang.String getIsWarnings()  {
		
		return isWarnings;
	}

	public void setIsWarnings(java.lang.String isWarnings)  {
		this.isWarnings = isWarnings;
	}

	public java.lang.String getIsTransactionSuccessful()  {
		
		return isTransactionSuccessful;
	}

	public void setIsTransactionSuccessful(java.lang.String isTransactionSuccessful)  {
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

	public java.lang.String getConfirmDeleteMessage()  {
		
		return confirmDeleteMessage;
	}

	public void setConfirmDeleteMessage(java.lang.String confirmDeleteMessage)  {
		this.confirmDeleteMessage = confirmDeleteMessage;
	};	
}