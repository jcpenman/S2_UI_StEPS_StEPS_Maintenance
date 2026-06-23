package com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.IupdateInstContactEmailWSD_PortType.updateInstContactEmail.
 */
public class UpInC_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8337430842726734848L;

	/**
	 * Default constructor
	 */
	public UpInC_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.IupdateInstContactEmailWSD_PortType.class, // port type proxy class
			"updateInstContactEmail", // method to invoke
			new String[] { "updateInstContactEmail", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.updateInstContactEmail.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateInstContactEmailWSD.wsdl");
		setMapUrls(new String[] { "classpath:updateInstContactEmailWSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.updateInstContactEmailResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1580812335010865152L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.updateInstContactEmail updateInstContactEmail  = new  com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.updateInstContactEmail() ;

		public com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.updateInstContactEmail getUpdateInstContactEmail() {
			return updateInstContactEmail;
		}

		public void setUpdateInstContactEmail(com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.updateInstContactEmail updateInstContactEmail) {
			this.updateInstContactEmail = updateInstContactEmail;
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
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.updateInstContactEmailResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.updateInstContactEmailResponse)result;
	}
	

		
}