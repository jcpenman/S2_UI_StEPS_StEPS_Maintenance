package caf.war.STEPS_UI_Maintain_Institution;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "newCourse")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class NewCourse extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String crse_Code;
	private java.lang.String hei_crse_code;
	private java.lang.String crse_Name;
	private java.lang.String scheme_Type;
	private java.lang.String qual_Type;
	private java.lang.String fees_Campus;
	private java.lang.String maint_Campus;
	private java.lang.String pams;
	private java.lang.String ga_student;
	private java.lang.String dsaOnly;
	private java.lang.String feesOnly;
	private java.lang.String ptPnmsb;
	

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }
    
    
	public java.lang.String getCrse_Code()  {
		
		return crse_Code;
	}

	public void setCrse_Code(java.lang.String crse_Code)  {
		this.crse_Code = crse_Code;
	}

	public java.lang.String getHei_crse_code()  {
		
		return hei_crse_code;
	}

	public void setHei_crse_code(java.lang.String hei_crse_code)  {
		this.hei_crse_code = hei_crse_code;
	}

	public java.lang.String getCrse_Name()  {
		
		return crse_Name;
	}

	public void setCrse_Name(java.lang.String crse_Name)  {
		this.crse_Name = crse_Name;
	}

	public java.lang.String getScheme_Type()  {
		
		return scheme_Type;
	}

	public void setScheme_Type(java.lang.String scheme_Type)  {
		this.scheme_Type = scheme_Type;
	}
    
	public java.lang.String getQual_Type()  {
		
		return qual_Type;
	}

	public void setQual_Type(java.lang.String qual_Type)  {
		this.qual_Type = qual_Type;
	}

	public java.lang.String getFees_Campus()  {
		
		return fees_Campus;
	}

	public void setFees_Campus(java.lang.String fees_Campus)  {
		this.fees_Campus = fees_Campus;
	}

    
    
    
    
	public java.lang.String getMaint_Campus()  {
		
		return maint_Campus;
	}

	public void setMaint_Campus(java.lang.String maint_Campus)  {
		this.maint_Campus = maint_Campus;
	}
    
    
    
	public java.lang.String getPams()  {
		
		return pams;
	}

	public void setPams(java.lang.String pams)  {
		this.pams = pams;
	}
	
	public java.lang.String getGaStudent()  {
		
		return ga_student;
	}

	public void setGaStudent(java.lang.String ga_student)  {
		this.ga_student = ga_student;
	}
	
	public java.lang.String getDsaOnly()  {		
		return dsaOnly;
	}

	public void setDsaOnly(java.lang.String dsaOnly)  {
		this.dsaOnly = dsaOnly;
	}
	
	public java.lang.String getFeesOnly() {
		return feesOnly;
	}


	public void setFeesOnly(java.lang.String feesOnly) {
		this.feesOnly = feesOnly;
	}

	public java.lang.String getPtPnmsb() {
		return ptPnmsb;
	}


	public void setPtPnmsb(java.lang.String ptPnmsb) {
		this.ptPnmsb = ptPnmsb;
	}
	
}