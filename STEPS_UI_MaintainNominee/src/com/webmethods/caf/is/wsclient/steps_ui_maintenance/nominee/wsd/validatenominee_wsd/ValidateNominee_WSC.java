package com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.validatenominee_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.validatenominee_wsd.IvalidateNominee_WSD_PortType.validateNominee.
 */
public class ValidateNominee_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 541245104257795072L;

	/**
	 * Default constructor
	 */
	public ValidateNominee_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.validatenominee_wsd.IvalidateNominee_WSD_PortType.class, // port type proxy class
			"validateNominee", // method to invoke
			new String[] { "validateNominee", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.validatenominee_wsd.validateNominee.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:validateNominee_WSD.wsdl");
		setMapUrls(new String[] { "classpath:validateNominee_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.validatenominee_wsd.validateNomineeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1381372024895493120L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.validatenominee_wsd.validateNominee validateNominee  = new  com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.validatenominee_wsd.validateNominee() ;

		public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.validatenominee_wsd.validateNominee getValidateNominee() {
			return validateNominee;
		}

		public void setValidateNominee(com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.validatenominee_wsd.validateNominee validateNominee) {
			this.validateNominee = validateNominee;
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
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.validatenominee_wsd.validateNomineeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.validatenominee_wsd.validateNomineeResponse)result;
	}
	

		
}