package com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd.IcheckDuplicateNominee_WSD_PortType.checkDuplicateNominee.
 */
public class CheckDupNominee_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 158414232799441920L;

	/**
	 * Default constructor
	 */
	public CheckDupNominee_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd.IcheckDuplicateNominee_WSD_PortType.class, // port type proxy class
			"checkDuplicateNominee", // method to invoke
			new String[] { "checkDuplicateNominee", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd.checkDuplicateNominee.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:checkDuplicateNominee_WSD.wsdl");
		setMapUrls(new String[] { "classpath:checkDuplicateNominee_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd.checkDuplicateNomineeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5383614466646305792L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd.checkDuplicateNominee checkDuplicateNominee  = new  com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd.checkDuplicateNominee() ;

		public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd.checkDuplicateNominee getCheckDuplicateNominee() {
			return checkDuplicateNominee;
		}

		public void setCheckDuplicateNominee(com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd.checkDuplicateNominee checkDuplicateNominee) {
			this.checkDuplicateNominee = checkDuplicateNominee;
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
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd.checkDuplicateNomineeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd.checkDuplicateNomineeResponse)result;
	}
	

		
}