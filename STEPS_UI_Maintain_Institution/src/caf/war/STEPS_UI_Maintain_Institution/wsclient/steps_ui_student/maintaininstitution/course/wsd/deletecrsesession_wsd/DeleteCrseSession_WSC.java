package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsesession_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsesession_wsd.IdeleteCrseSession_WSD_PortType.deleteCrseSession.
 */
@ManagedBean(name = "DeleteCrseSession")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class DeleteCrseSession_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 633566123199076352L;

	/**
	 * Default constructor
	 */
	public DeleteCrseSession_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsesession_wsd.IdeleteCrseSession_WSD_PortType.class, // port type proxy class
			"deleteCrseSession", // method to invoke
			new String[] { "deleteCrseSession", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsesession_wsd.deleteCrseSession.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:deleteCrseSession_WSD.wsdl");
		setMapUrls(new String[] { "classpath:deleteCrseSession_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsesession_wsd.deleteCrseSessionResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 609432554338257920L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsesession_wsd.deleteCrseSession deleteCrseSession  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsesession_wsd.deleteCrseSession() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsesession_wsd.deleteCrseSession getDeleteCrseSession() {
			return deleteCrseSession;
		}

		public void setDeleteCrseSession(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsesession_wsd.deleteCrseSession deleteCrseSession) {
			this.deleteCrseSession = deleteCrseSession;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsesession_wsd.deleteCrseSessionResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsesession_wsd.deleteCrseSessionResponse)result;
	}
	

		
}