package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstbankdetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstbankdetails_wsd.IgetInstBankDetails_WSD_PortType.getInstBankDetails.
 */
@ManagedBean(name = "GetInstBankDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetInstBankDetails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2391928316263450624L;

	/**
	 * Default constructor
	 */
	public GetInstBankDetails_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstbankdetails_wsd.IgetInstBankDetails_WSD_PortType.class, // port type proxy class
			"getInstBankDetails", // method to invoke
			new String[] { "getInstBankDetails", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstbankdetails_wsd.getInstBankDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getInstBankDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getInstBankDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstbankdetails_wsd.getInstBankDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7288096614392795136L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstbankdetails_wsd.getInstBankDetails getInstBankDetails  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstbankdetails_wsd.getInstBankDetails() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstbankdetails_wsd.getInstBankDetails getGetInstBankDetails() {
			return getInstBankDetails;
		}

		public void setGetInstBankDetails(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstbankdetails_wsd.getInstBankDetails getInstBankDetails) {
			this.getInstBankDetails = getInstBankDetails;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstbankdetails_wsd.getInstBankDetailsResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstbankdetails_wsd.getInstBankDetailsResponse)result;
	}
	

		
}