package com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.deleteinstcontactemail;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.deleteinstcontactemail.IdeleteInstContactEmail_PortType.deleteInstContactEmail.
 */
public class DelInContEm_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8946169300033311744L;

	/**
	 * Default constructor
	 */
	public DelInContEm_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.deleteinstcontactemail.IdeleteInstContactEmail_PortType.class, // port type proxy class
			"deleteInstContactEmail", // method to invoke
			new String[] { "deleteInstContactEmail", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.deleteinstcontactemail.deleteInstContactEmail.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:deleteInstContactEmail.wsdl");
		setMapUrls(new String[] { "classpath:deleteInstContactEmail.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.deleteinstcontactemail.deleteInstContactEmailResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1304674023728435200L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.deleteinstcontactemail.deleteInstContactEmail deleteInstContactEmail  = new  com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.deleteinstcontactemail.deleteInstContactEmail() ;

		public com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.deleteinstcontactemail.deleteInstContactEmail getDeleteInstContactEmail() {
			return deleteInstContactEmail;
		}

		public void setDeleteInstContactEmail(com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.deleteinstcontactemail.deleteInstContactEmail deleteInstContactEmail) {
			this.deleteInstContactEmail = deleteInstContactEmail;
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
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.deleteinstcontactemail.deleteInstContactEmailResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.deleteinstcontactemail.deleteInstContactEmailResponse)result;
	}
	

		
}