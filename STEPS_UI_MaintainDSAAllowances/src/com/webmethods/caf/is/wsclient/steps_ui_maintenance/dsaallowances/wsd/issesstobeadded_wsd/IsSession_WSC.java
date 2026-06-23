package com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.issesstobeadded_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.issesstobeadded_wsd.IisSessToBeAdded_WSD_PortType.isSessionToBeAdded.
 */
public class IsSession_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6484079902573851648L;

	/**
	 * Default constructor
	 */
	public IsSession_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.issesstobeadded_wsd.IisSessToBeAdded_WSD_PortType.class, // port type proxy class
			"isSessionToBeAdded", // method to invoke
			new String[] { "isSessionToBeAdded", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.issesstobeadded_wsd.isSessionToBeAdded.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:isSessToBeAdded_WSD.wsdl");
		setMapUrls(new String[] { "classpath:isSessToBeAdded_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.issesstobeadded_wsd.isSessionToBeAddedResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3465429604045060096L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.issesstobeadded_wsd.isSessionToBeAdded isSessionToBeAdded  = new  com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.issesstobeadded_wsd.isSessionToBeAdded() ;

		public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.issesstobeadded_wsd.isSessionToBeAdded getIsSessionToBeAdded() {
			return isSessionToBeAdded;
		}

		public void setIsSessionToBeAdded(com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.issesstobeadded_wsd.isSessionToBeAdded isSessionToBeAdded) {
			this.isSessionToBeAdded = isSessionToBeAdded;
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
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.issesstobeadded_wsd.isSessionToBeAddedResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.issesstobeadded_wsd.isSessionToBeAddedResponse)result;
	}
	

		
}