package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getlatestsessioncode_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getlatestsessioncode_wsd.IgetLatestSessionCode_WSD_PortType.getLatestSessionCode.
 */
@ManagedBean(name = "GetLatestSessionCode")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetLatestSessionCode_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6351631946359409664L;

	/**
	 * Default constructor
	 */
	public GetLatestSessionCode_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getlatestsessioncode_wsd.IgetLatestSessionCode_WSD_PortType.class, // port type proxy class
			"getLatestSessionCode", // method to invoke
			new String[] { "getLatestSessionCode", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getlatestsessioncode_wsd.getLatestSessionCode.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getLatestSessionCode_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getLatestSessionCode_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getlatestsessioncode_wsd.getLatestSessionCodeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1542073902749476864L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getlatestsessioncode_wsd.getLatestSessionCode getLatestSessionCode  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getlatestsessioncode_wsd.getLatestSessionCode() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getlatestsessioncode_wsd.getLatestSessionCode getGetLatestSessionCode() {
			return getLatestSessionCode;
		}

		public void setGetLatestSessionCode(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getlatestsessioncode_wsd.getLatestSessionCode getLatestSessionCode) {
			this.getLatestSessionCode = getLatestSessionCode;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getlatestsessioncode_wsd.getLatestSessionCodeResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getlatestsessioncode_wsd.getLatestSessionCodeResponse)result;
	}
	

		
}