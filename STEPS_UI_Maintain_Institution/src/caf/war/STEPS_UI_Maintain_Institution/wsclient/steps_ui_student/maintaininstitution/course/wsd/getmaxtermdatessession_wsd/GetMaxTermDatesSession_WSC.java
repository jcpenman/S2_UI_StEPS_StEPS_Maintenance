package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getmaxtermdatessession_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getmaxtermdatessession_wsd.IgetMaxTermDatesSession_WSD_PortType.getMaxTermDatesSession.
 */
@ManagedBean(name = "GetMaxTermDatesSession")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetMaxTermDatesSession_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4512279827577578496L;

	/**
	 * Default constructor
	 */
	public GetMaxTermDatesSession_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getmaxtermdatessession_wsd.IgetMaxTermDatesSession_WSD_PortType.class, // port type proxy class
			"getMaxTermDatesSession", // method to invoke
			new String[] { "getMaxTermDatesSession", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getmaxtermdatessession_wsd.getMaxTermDatesSession.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getMaxTermDatesSession_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getMaxTermDatesSession_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getmaxtermdatessession_wsd.getMaxTermDatesSessionResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5238947949263483904L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getmaxtermdatessession_wsd.getMaxTermDatesSession getMaxTermDatesSession  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getmaxtermdatessession_wsd.getMaxTermDatesSession() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getmaxtermdatessession_wsd.getMaxTermDatesSession getGetMaxTermDatesSession() {
			return getMaxTermDatesSession;
		}

		public void setGetMaxTermDatesSession(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getmaxtermdatessession_wsd.getMaxTermDatesSession getMaxTermDatesSession) {
			this.getMaxTermDatesSession = getMaxTermDatesSession;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getmaxtermdatessession_wsd.getMaxTermDatesSessionResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getmaxtermdatessession_wsd.getMaxTermDatesSessionResponse)result;
	}
	

		
}