package com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.IinsertNominee_WSD_PortType.insertNominee.
 */
public class InsertNominee_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6579119885641463808L;

	/**
	 * Default constructor
	 */
	public InsertNominee_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.IinsertNominee_WSD_PortType.class, // port type proxy class
			"insertNominee", // method to invoke
			new String[] { "insertNominee", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.insertNominee.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:insertNominee_WSD.wsdl");
		setMapUrls(new String[] { "classpath:insertNominee_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.insertNomineeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3253483061428853760L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.insertNominee insertNominee  = new  com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.insertNominee() ;

		public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.insertNominee getInsertNominee() {
			return insertNominee;
		}

		public void setInsertNominee(com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.insertNominee insertNominee) {
			this.insertNominee = insertNominee;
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
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.insertNomineeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.insertNomineeResponse)result;
	}
	

		
}