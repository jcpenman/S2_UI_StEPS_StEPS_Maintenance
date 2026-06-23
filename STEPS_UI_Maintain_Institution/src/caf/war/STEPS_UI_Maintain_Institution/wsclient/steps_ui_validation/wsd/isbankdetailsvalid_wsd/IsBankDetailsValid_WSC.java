package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.isbankdetailsvalid_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.isbankdetailsvalid_wsd.IisBankDetailsValid_WSD_PortType.isBankDetailsValid.
 */
@ManagedBean(name = "IsBankDetailsValid")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class IsBankDetailsValid_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 564402069492988928L;

	/**
	 * Default constructor
	 */
	public IsBankDetailsValid_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.isbankdetailsvalid_wsd.IisBankDetailsValid_WSD_PortType.class, // port type proxy class
			"isBankDetailsValid", // method to invoke
			new String[] { "isBankDetailsValid", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.isbankdetailsvalid_wsd.isBankDetailsValid.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:isBankDetailsValid_WSD.wsdl");
		setMapUrls(new String[] { "classpath:isBankDetailsValid_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.isbankdetailsvalid_wsd.isBankDetailsValidResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1613391195830755328L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.isbankdetailsvalid_wsd.isBankDetailsValid isBankDetailsValid  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.isbankdetailsvalid_wsd.isBankDetailsValid() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.isbankdetailsvalid_wsd.isBankDetailsValid getIsBankDetailsValid() {
			return isBankDetailsValid;
		}

		public void setIsBankDetailsValid(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.isbankdetailsvalid_wsd.isBankDetailsValid isBankDetailsValid) {
			this.isBankDetailsValid = isBankDetailsValid;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.isbankdetailsvalid_wsd.isBankDetailsValidResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.isbankdetailsvalid_wsd.isBankDetailsValidResponse)result;
	}
	

		
}