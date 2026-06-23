package com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd.IgetMIReport3a_WSD_PortType.getMIReport3a.
 */
public class GetMIRepor3a extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 735715675454198784L;

	/**
	 * Default constructor
	 */
	public GetMIRepor3a() {
		super(com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd.IgetMIReport3a_WSD_PortType.class, // port type proxy class
			"getMIReport3a", // method to invoke
			new String[] { "getMIReport3a", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd.getMIReport3a.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getMIReport3a_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getMIReport3a_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd.getMIReport3aResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4155774921306211328L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd.getMIReport3a getMIReport3a  = new  com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd.getMIReport3a() ;

		public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd.getMIReport3a getGetMIReport3a() {
			return getMIReport3a;
		}

		public void setGetMIReport3a(com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd.getMIReport3a getMIReport3a) {
			this.getMIReport3a = getMIReport3a;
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
	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd.getMIReport3aResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd.getMIReport3aResponse)result;
	}
	

		
}