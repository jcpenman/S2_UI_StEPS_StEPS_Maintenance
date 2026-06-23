package caf.war.STEPS_UI_Maintain_Institution;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "currentInst")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class CurrentInst extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String currentInstCode;
	private java.lang.String currentHEIInstCode;
	private java.lang.String currentInstName;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }

	public java.lang.String getCurrentInstCode()  {
		
		return currentInstCode;
	}

	public void setCurrentInstCode(java.lang.String currentInstCode)  {
		this.currentInstCode = currentInstCode;
	}

	public java.lang.String getCurrentHEIInstCode()  {
		
		return currentHEIInstCode;
	}

	public void setCurrentHEIInstCode(java.lang.String currentHEIInstCode)  {
		this.currentHEIInstCode = currentHEIInstCode;
	}

	public java.lang.String getCurrentInstName()  {
		
		return currentInstName;
	}

	public void setCurrentInstName(java.lang.String currentInstName)  {
		this.currentInstName = currentInstName;
	};
}