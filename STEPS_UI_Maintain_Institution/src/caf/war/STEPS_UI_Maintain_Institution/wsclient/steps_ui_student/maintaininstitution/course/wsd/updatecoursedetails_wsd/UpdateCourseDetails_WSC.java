package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatecoursedetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatecoursedetails_wsd.IupdateCourseDetails_WSD_PortType.updateCourseDetails.
 */
@ManagedBean(name = "UpdateCourseDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class UpdateCourseDetails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4785425664179427328L;

	/**
	 * Default constructor
	 */
	public UpdateCourseDetails_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatecoursedetails_wsd.IupdateCourseDetails_WSD_PortType.class, // port type proxy class
			"updateCourseDetails", // method to invoke
			new String[] { "updateCourseDetails", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatecoursedetails_wsd.updateCourseDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateCourseDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateCourseDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatecoursedetails_wsd.updateCourseDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3837677980884790272L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatecoursedetails_wsd.updateCourseDetails updateCourseDetails  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatecoursedetails_wsd.updateCourseDetails() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatecoursedetails_wsd.updateCourseDetails getUpdateCourseDetails() {
			return updateCourseDetails;
		}

		public void setUpdateCourseDetails(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatecoursedetails_wsd.updateCourseDetails updateCourseDetails) {
			this.updateCourseDetails = updateCourseDetails;
		} 	
		
	}
	
	
	
	/**
	 * Return method invocation parameters bean
	 */
	public Parameters getParameters() {
		return (Parameters)parameters;
	}	
	


	
	/**
	 * Return method invocation result
	 */
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatecoursedetails_wsd.updateCourseDetailsResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatecoursedetails_wsd.updateCourseDetailsResponse)result;
	}
	

		
}