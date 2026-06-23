package caf.war.STEPS_UI_Authorise_Termdates;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "ChangeType")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class ChangeType extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String changeTypeInserted;
	private java.lang.String changeTypeDeleted;
	private java.lang.String changeTypeUpdated;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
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
	};
}