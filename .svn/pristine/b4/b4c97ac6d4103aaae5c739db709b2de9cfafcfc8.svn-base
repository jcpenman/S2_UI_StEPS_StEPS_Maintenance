package caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessiondetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessiondetails_wsd.IgetSessionDetails_WSD_PortType.getSessionDetails.
 */
@ManagedBean(name = "GetSessionDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetSessionDetails extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2626555490240391168L;

	/**
	 * Default constructor
	 */
	public GetSessionDetails() {
		super(caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessiondetails_wsd.IgetSessionDetails_WSD_PortType.class, // port type proxy class
			"getSessionDetails", // method to invoke
			new String[] { "getCoursesInput", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessiondetails_wsd.getCoursesInput.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getSessionDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getSessionDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessiondetails_wsd.getCoursesOutput();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4676432035886761984L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessiondetails_wsd.getCoursesInput getCoursesInput  = new  caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessiondetails_wsd.getCoursesInput() ;

		public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessiondetails_wsd.getCoursesInput getGetCoursesInput() {
			return getCoursesInput;
		}

		public void setGetCoursesInput(caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessiondetails_wsd.getCoursesInput getCoursesInput) {
			this.getCoursesInput = getCoursesInput;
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
	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessiondetails_wsd.getCoursesOutput getResult() {
		return (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessiondetails_wsd.getCoursesOutput)result;
	}
	

		
}