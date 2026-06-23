package com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instudratesess_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instudratesess_wsd.IinStudRateSess_WSD_PortType.insertNewStudRateSession.
 */
public class InStRateSess_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7174694991992124416L;

	/**
	 * Default constructor
	 */
	public InStRateSess_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instudratesess_wsd.IinStudRateSess_WSD_PortType.class, // port type proxy class
			"insertNewStudRateSession", // method to invoke
			new String[] { "insertNewStudRateSession", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instudratesess_wsd.insertNewStudRateSession.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:inStudRateSess_WSD.wsdl");
		setMapUrls(new String[] { "classpath:inStudRateSess_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instudratesess_wsd.insertNewStudRateSessionResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6435323774636989440L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instudratesess_wsd.insertNewStudRateSession insertNewStudRateSession  = new  com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instudratesess_wsd.insertNewStudRateSession() ;

		public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instudratesess_wsd.insertNewStudRateSession getInsertNewStudRateSession() {
			return insertNewStudRateSession;
		}

		public void setInsertNewStudRateSession(com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instudratesess_wsd.insertNewStudRateSession insertNewStudRateSession) {
			this.insertNewStudRateSession = insertNewStudRateSession;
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
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instudratesess_wsd.insertNewStudRateSessionResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instudratesess_wsd.insertNewStudRateSessionResponse)result;
	}
	

		
}