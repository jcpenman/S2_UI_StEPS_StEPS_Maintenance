package caf.war.STEPS_UI_Maintain_Institution;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "newInstDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class NewInstDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {
	
	private java.lang.String currentInstCode;
	private java.lang.String currentHEIInstCode;
	private java.lang.String currentInstName;
	private java.lang.String postCode;
	private java.lang.String propertyID;
	private java.lang.String addressOne;
	private java.lang.String addressTwo;
	private java.lang.String addressThree;
	private java.lang.String addressFour;
	private java.lang.String telephone;
	private java.lang.String instType;
	private java.lang.String paymentMethod;
	private java.lang.String instLocation;
	private java.lang.String pams;
	private java.lang.String nonPublicFunded;
	private java.lang.String dsaOnly;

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
	}
	
	public java.lang.String getPostCode()  {
		
		return postCode;
	}

	public void setPostCode(java.lang.String postCode)  {
		this.postCode = postCode;
	}

	public java.lang.String getPropertyID()  {
		
		return propertyID;
	}

	public void setPropertyID(java.lang.String propertyID)  {
		this.propertyID = propertyID;
	}

	public java.lang.String getAddressOne()  {
		
		return addressOne;
	}

	public void setAddressOne(java.lang.String addressOne)  {
		this.addressOne = addressOne;
	}

	public java.lang.String getAddressTwo()  {
		
		return addressTwo;
	}

	public void setAddressTwo(java.lang.String addressTwo)  {
		this.addressTwo = addressTwo;
	}

	public java.lang.String getAddressThree()  {
		
		return addressThree;
	}

	public void setAddressThree(java.lang.String addressThree)  {
		this.addressThree = addressThree;
	}

	public java.lang.String getAddressFour()  {
		
		return addressFour;
	}

	public void setAddressFour(java.lang.String addressFour)  {
		this.addressFour = addressFour;
	}

	public java.lang.String getTelephone()  {
		
		return telephone;
	}

	public void setTelephone(java.lang.String telephone)  {
		this.telephone = telephone;
	}

	public java.lang.String getInstType()  {
		
		return instType;
	}

	public void setInstType(java.lang.String instType)  {
		this.instType = instType;
	}

	public java.lang.String getPaymentMethod()  {
		
		return paymentMethod;
	}

	public void setPaymentMethod(java.lang.String paymentMethod)  {
		this.paymentMethod = paymentMethod;
	}

	public java.lang.String getInstLocation()  {
		
		return instLocation;
	}

	public void setInstLocation(java.lang.String instLocation)  {
		this.instLocation = instLocation;
	}

	public java.lang.String getPams()  {
		
		return pams;
	}

	public void setPams(java.lang.String pams)  {
		this.pams = pams;
	}

	public java.lang.String getNonPublicFunded()  {
		
		return nonPublicFunded;
	}

	public void setNonPublicFunded(java.lang.String nonPublicFunded)  {
		this.nonPublicFunded = nonPublicFunded;
	};
		
	public java.lang.String getDsaOnly()  {
		return dsaOnly;
	}

	public void setDsaOnly(java.lang.String dsaOnly)  {
		this.dsaOnly = dsaOnly;
	};

}