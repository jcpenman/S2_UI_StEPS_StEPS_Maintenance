package caf.war.STEPS_UI_Maintain_Institution;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "instBankDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class InstBankDetails extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	
	private java.lang.String bankName;
	private java.lang.String bankPostCode;
	private java.lang.String bankHouseId;
	private java.lang.String bankAddr1;
	private java.lang.String bankdAddr2;
	private java.lang.String bankAddr3;
	private java.lang.String bankAddr4;
	private java.lang.String bankdsortcode;
	private java.lang.String bankdaccount;
	
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }
public java.lang.String getBankName()  {
		
		return bankName;
	}

	public void setBankName(java.lang.String bankName)  {
		this.bankName = bankName;
	}

	public java.lang.String getBankPostCode()  {
		
		return bankPostCode;
	}

	public void setBankPostCode(java.lang.String bankPostCode)  {
		this.bankPostCode = bankPostCode;
	}

	public java.lang.String getBankHouseId()  {
		
		return bankHouseId;
	}

	public void setBankHouseId(java.lang.String bankHouseId)  {
		this.bankHouseId = bankHouseId;
	}

	public java.lang.String getBankAddr1()  {
		
		return bankAddr1;
	}

	public void setBankAddr1(java.lang.String bankAddr1)  {
		this.bankAddr1 = bankAddr1;
	}

	public java.lang.String getBankdAddr2()  {
		
		return bankdAddr2;
	}

	public void setBankdAddr2(java.lang.String bankdAddr2)  {
		this.bankdAddr2 = bankdAddr2;
	}

	public java.lang.String getBankAddr3()  {
		
		return bankAddr3;
	}

	public void setBankAddr3(java.lang.String bankAddr3)  {
		this.bankAddr3 = bankAddr3;
	}

	public java.lang.String getBankAddr4()  {
		
		return bankAddr4;
	}

	public void setBankAddr4(java.lang.String bankAddr4)  {
		this.bankAddr4 = bankAddr4;
	}

	public java.lang.String getBankdsortcode()  {
		
		return bankdsortcode;
	}

	public void setBankdsortcode(java.lang.String bankdsortcode)  {
		this.bankdsortcode = bankdsortcode;
	}

	public java.lang.String getBankdaccount()  {
		
		return bankdaccount;
	}

	public void setBankdaccount(java.lang.String bankdaccount)  {
		this.bankdaccount = bankdaccount;
	};
}