package caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourseterms_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourseterms_wsd.IgetCourseTerms_WSD_PortType.getCourseTerms.
 */
@ManagedBean(name = "GetCourseTerms")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetCourseTerms extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3520292836164446208L;

	/**
	 * Default constructor
	 */
	public GetCourseTerms() {
		super(caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourseterms_wsd.IgetCourseTerms_WSD_PortType.class, // port type proxy class
			"getCourseTerms", // method to invoke
			new String[] { "getCoursesInput", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourseterms_wsd.getCoursesInput.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCourseTerms_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCourseTerms_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourseterms_wsd.getCoursesOutput();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 632770753625085952L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourseterms_wsd.getCoursesInput getCoursesInput  = new  caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourseterms_wsd.getCoursesInput() ;

		public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourseterms_wsd.getCoursesInput getGetCoursesInput() {
			return getCoursesInput;
		}

		public void setGetCoursesInput(caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourseterms_wsd.getCoursesInput getCoursesInput) {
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
	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourseterms_wsd.getCoursesOutput getResult() {
		return (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourseterms_wsd.getCoursesOutput)result;
	}
	

		
}