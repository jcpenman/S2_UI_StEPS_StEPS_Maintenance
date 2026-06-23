package com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.IgetTaskStatuses_WSD_PortType.getTaskStatuses.
 */
public class GetTaskStatuses_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4675141129569506304L;

	/**
	 * Default constructor
	 */
	public GetTaskStatuses_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.IgetTaskStatuses_WSD_PortType.class, // port type proxy class
			"getTaskStatuses", // method to invoke
			new String[] { "getAppStatus", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.getAppStatus.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getTaskStatuses_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getTaskStatuses_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.getAppStatusResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4283016253533623296L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.getAppStatus getAppStatus  = new  com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.getAppStatus() ;

		public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.getAppStatus getGetAppStatus() {
			return getAppStatus;
		}

		public void setGetAppStatus(com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.getAppStatus getAppStatus) {
			this.getAppStatus = getAppStatus;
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
	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.getAppStatusResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.getAppStatusResponse)result;
	}
	

		
}