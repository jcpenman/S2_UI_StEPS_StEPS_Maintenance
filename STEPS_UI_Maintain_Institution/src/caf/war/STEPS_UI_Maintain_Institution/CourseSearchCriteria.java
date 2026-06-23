package caf.war.STEPS_UI_Maintain_Institution;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "courseSearchCriteria")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class CourseSearchCriteria extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String courseCode;
	private java.lang.String courseName;
	private java.lang.String courseSLCCode;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }

	public java.lang.String getCourseCode()  {
		
		return courseCode;
	}

	public void setCourseCode(java.lang.String courseCode)  {
		this.courseCode = courseCode;
	}

	public java.lang.String getCourseName()  {
		
		return courseName;
	}

	public void setCourseName(java.lang.String courseName)  {
		this.courseName = courseName;
	}

	public java.lang.String getCourseSLCCode()  {
		
		return courseSLCCode;
	};
	
	public void setCourseSLCCode(java.lang.String courseSLCCode)  {
		this.courseSLCCode = courseSLCCode;
	}
}