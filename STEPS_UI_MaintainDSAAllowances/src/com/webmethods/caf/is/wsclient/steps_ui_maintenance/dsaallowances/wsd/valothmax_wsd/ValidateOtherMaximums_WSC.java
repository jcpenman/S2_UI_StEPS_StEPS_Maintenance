package com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valothmax_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valothmax_wsd.IvalOthMax_WSD_PortType.validateOtherMaximums.
 */
public class ValidateOtherMaximums_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8151951059556789248L;

	/**
	 * Default constructor
	 */
	public ValidateOtherMaximums_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valothmax_wsd.IvalOthMax_WSD_PortType.class, // port type proxy class
			"validateOtherMaximums", // method to invoke
			new String[] { "validateOtherMaximums", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valothmax_wsd.validateOtherMaximums.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:valOthMax_WSD.wsdl");
		setMapUrls(new String[] { "classpath:valOthMax_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valothmax_wsd.validateOtherMaximumsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3182431098001760256L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valothmax_wsd.validateOtherMaximums validateOtherMaximums  = new  com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valothmax_wsd.validateOtherMaximums() ;

		public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valothmax_wsd.validateOtherMaximums getValidateOtherMaximums() {
			return validateOtherMaximums;
		}

		public void setValidateOtherMaximums(com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valothmax_wsd.validateOtherMaximums validateOtherMaximums) {
			this.validateOtherMaximums = validateOtherMaximums;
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
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valothmax_wsd.validateOtherMaximumsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valothmax_wsd.validateOtherMaximumsResponse)result;
	}
	

		
}