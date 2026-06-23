package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstlocationinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstlocationinfo_wsd.IgetInstLocationInfo_WSD_PortType.getInstLocationInfo.
 */
@ManagedBean(name = "GetInstLocationInfo")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetInstLocationInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 9181175374701829120L;

	/**
	 * Default constructor
	 */
	public GetInstLocationInfo_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstlocationinfo_wsd.IgetInstLocationInfo_WSD_PortType.class, // port type proxy class
			"getInstLocationInfo", // method to invoke
			new String[] { "getInstLocationInfo", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstlocationinfo_wsd.getInstLocationInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getInstLocationInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getInstLocationInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstlocationinfo_wsd.getInstLocationInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6014836009340722176L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstlocationinfo_wsd.getInstLocationInfo getInstLocationInfo  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstlocationinfo_wsd.getInstLocationInfo() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstlocationinfo_wsd.getInstLocationInfo getGetInstLocationInfo() {
			return getInstLocationInfo;
		}

		public void setGetInstLocationInfo(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstlocationinfo_wsd.getInstLocationInfo getInstLocationInfo) {
			this.getInstLocationInfo = getInstLocationInfo;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstlocationinfo_wsd.getInstLocationInfoResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstlocationinfo_wsd.getInstLocationInfoResponse)result;
	}
	

		
}