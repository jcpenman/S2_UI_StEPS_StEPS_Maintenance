package com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport5_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport5_wsd.IgetMIReport5_WSD_PortType.getMIReport5.
 */
public class GetMIRep5 extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 816212411555165184L;

	/**
	 * Default constructor
	 */
	public GetMIRep5() {
		super(com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport5_wsd.IgetMIReport5_WSD_PortType.class, // port type proxy class
			"getMIReport5", // method to invoke
			new String[] { "getMIReport5", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport5_wsd.getMIReport5.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getMIReport5_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getMIReport5_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport5_wsd.getMIReport5Response();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4674583173807252480L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport5_wsd.getMIReport5 getMIReport5  = new  com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport5_wsd.getMIReport5() ;

		public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport5_wsd.getMIReport5 getGetMIReport5() {
			return getMIReport5;
		}

		public void setGetMIReport5(com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport5_wsd.getMIReport5 getMIReport5) {
			this.getMIReport5 = getMIReport5;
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
	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport5_wsd.getMIReport5Response getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport5_wsd.getMIReport5Response)result;
	}
	

		
}