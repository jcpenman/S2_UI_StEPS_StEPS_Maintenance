package caf.war.STEPS_UI_Maintain_Institution;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "CurrentCrseYear")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class CurrentCrseYear extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String sessionYear;
	private java.lang.String crseCode;
	private java.lang.String crseYearNo;
	private java.lang.String crseYearId;
	private java.lang.String isDefaultTermsUI;
	private java.lang.Integer studentCount;
	private java.lang.String slcCourseCode;


	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    };
    
    
	public java.lang.String getSessionYear() {
		return sessionYear;
	}


	public void setSessionYear(java.lang.String sessionYear) {
		this.sessionYear = sessionYear;
	}


	public java.lang.String getCrseCode() {
		return crseCode;
	}


	public void setCrseCode(java.lang.String crseCode) {
		this.crseCode = crseCode;
	}


	public java.lang.String getCrseYearNo() {
		return crseYearNo;
	}


	public void setCrseYearNo(java.lang.String crseYearNo) {
		this.crseYearNo = crseYearNo;
	}


	public java.lang.String getCrseYearId() {
		return crseYearId;
	}


	public void setCrseYearId(java.lang.String crseYearId) {
		this.crseYearId = crseYearId;
	}


	public java.lang.String getIsDefaultTermsUI() {
		return isDefaultTermsUI;
	}


	public void setIsDefaultTermsUI(java.lang.String isDefaultTermsUI) {
		this.isDefaultTermsUI = isDefaultTermsUI;
	}


	public java.lang.Integer getStudentCount()  {
		
		return studentCount;
	}


	public void setStudentCount(java.lang.Integer studentCount)  {
		this.studentCount = studentCount;
	}

	
	public java.lang.String getSlcCourseCode() {
		return slcCourseCode;
	}


	public void setSlcCourseCode(java.lang.String slcCourseCode) {
		this.slcCourseCode = slcCourseCode;
	}
	
}