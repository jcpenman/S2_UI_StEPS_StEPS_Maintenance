package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstbankdetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstbankdetails_wsd.IupdateInstBankDetails_WSD_PortType.updateInstBankDetails.
 */
@ManagedBean(name = "UpdateInstBankDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class UpdateInstBankDetails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7848507308906989568L;

	/**
	 * Default constructor
	 */
	public UpdateInstBankDetails_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstbankdetails_wsd.IupdateInstBankDetails_WSD_PortType.class, // port type proxy class
			"updateInstBankDetails", // method to invoke
			new String[] { "updateInstBankDetails", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstbankdetails_wsd.updateInstBankDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateInstBankDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateInstBankDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstbankdetails_wsd.updateInstBankDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4523321969119030272L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstbankdetails_wsd.updateInstBankDetails updateInstBankDetails  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstbankdetails_wsd.updateInstBankDetails() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstbankdetails_wsd.updateInstBankDetails getUpdateInstBankDetails() {
			return updateInstBankDetails;
		}

		public void setUpdateInstBankDetails(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstbankdetails_wsd.updateInstBankDetails updateInstBankDetails) {
			this.updateInstBankDetails = updateInstBankDetails;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstbankdetails_wsd.updateInstBankDetailsResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstbankdetails_wsd.updateInstBankDetailsResponse)result;
	}
	

		
}