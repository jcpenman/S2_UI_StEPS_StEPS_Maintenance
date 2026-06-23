package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.IisPostcodeValid_WSD_PortType.isPostcodeValid.
 */
@ManagedBean(name = "IsPostcodeValid")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class IsPostcodeValid_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2984571328370489344L;

	/**
	 * Default constructor
	 */
	public IsPostcodeValid_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.IisPostcodeValid_WSD_PortType.class, // port type proxy class
			"isPostcodeValid", // method to invoke
			new String[] { "isPostcodeValid", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.isPostcodeValid.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:isPostcodeValid_WSD.wsdl");
		setMapUrls(new String[] { "classpath:isPostcodeValid_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.isPostcodeValidResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8472242434745392128L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.isPostcodeValid isPostcodeValid  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.isPostcodeValid() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.isPostcodeValid getIsPostcodeValid() {
			return isPostcodeValid;
		}

		public void setIsPostcodeValid(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.isPostcodeValid isPostcodeValid) {
			this.isPostcodeValid = isPostcodeValid;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.isPostcodeValidResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.isPostcodeValidResponse)result;
	}
	

		
}