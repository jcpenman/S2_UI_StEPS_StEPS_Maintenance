package com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.IgetNominee_WSD_PortType.getNominee.
 */
public class GetNominee_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4690540547650241536L;

	/**
	 * Default constructor
	 */
	public GetNominee_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.IgetNominee_WSD_PortType.class, // port type proxy class
			"getNominee", // method to invoke
			new String[] { "getNominee", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.getNominee.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getNominee_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getNominee_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.getNomineeResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3179146816190916608L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.getNominee getNominee  = new  com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.getNominee() ;

		public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.getNominee getGetNominee() {
			return getNominee;
		}

		public void setGetNominee(com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.getNominee getNominee) {
			this.getNominee = getNominee;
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
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.getNomineeResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.getNomineeResponse)result;
	}
	

		
}