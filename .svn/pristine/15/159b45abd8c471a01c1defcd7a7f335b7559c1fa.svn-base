package caf.war.STEPS_UI_Maintain_Institution;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "BankTransaction")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class BankTransaction extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String isValid;
	private java.lang.String isTransactionSuccessful;
	private java.util.ArrayList<String> validationMessages = null;
	private static final String[][] VALIDATIONMESSAGES_PROPERTY_BINDINGS = new String[][] {
	};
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

	public java.lang.String getIsTransactionSuccessful()  {
		
		return isTransactionSuccessful;
	}

	public void setIsTransactionSuccessful(java.lang.String isTransactionSuccessful)  {
		this.isTransactionSuccessful = isTransactionSuccessful;
	}

	public java.util.ArrayList<String> getValidationMessages()  {
		if (validationMessages == null) {
			validationMessages = new java.util.ArrayList<String>();
		}
	
	    resolveDataBinding(VALIDATIONMESSAGES_PROPERTY_BINDINGS, validationMessages, "validationMessages", false, false);
		return validationMessages;
	}

	public void setValidationMessages(java.util.ArrayList<String> validationMessages)  {
		this.validationMessages = validationMessages;
	};
}