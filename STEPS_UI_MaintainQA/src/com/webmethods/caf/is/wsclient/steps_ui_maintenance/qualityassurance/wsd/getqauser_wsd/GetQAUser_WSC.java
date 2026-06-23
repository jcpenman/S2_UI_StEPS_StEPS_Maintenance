package com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqauser_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqauser_wsd.IgetQAUser_WSD_PortType.getQAUser.
 */
public class GetQAUser_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4501455331210345472L;

	/**
	 * Default constructor
	 */
	public GetQAUser_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqauser_wsd.IgetQAUser_WSD_PortType.class, // port type proxy class
			"getQAUser", // method to invoke
			new String[] { "getQAUser", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqauser_wsd.getQAUser.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getQAUser_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getQAUser_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqauser_wsd.getQAUserResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8803944424566797312L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqauser_wsd.getQAUser getQAUser  = new  com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqauser_wsd.getQAUser() ;

		public com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqauser_wsd.getQAUser getGetQAUser() {
			return getQAUser;
		}

		public void setGetQAUser(com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqauser_wsd.getQAUser getQAUser) {
			this.getQAUser = getQAUser;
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
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqauser_wsd.getQAUserResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqauser_wsd.getQAUserResponse)result;
	}
	

		
}