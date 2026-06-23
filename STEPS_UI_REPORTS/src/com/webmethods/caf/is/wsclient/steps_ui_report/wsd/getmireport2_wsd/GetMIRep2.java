package com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd.IgetMIReport2_WSD_PortType.getMIReport2.
 */
public class GetMIRep2 extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6886500162519688192L;

	/**
	 * Default constructor
	 */
	public GetMIRep2() {
		super(com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd.IgetMIReport2_WSD_PortType.class, // port type proxy class
			"getMIReport2", // method to invoke
			new String[] { "getMIReport2", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd.getMIReport2.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getMIReport2_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getMIReport2_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd.getMIReport2Response();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 603350262623272960L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd.getMIReport2 getMIReport2  = new  com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd.getMIReport2() ;

		public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd.getMIReport2 getGetMIReport2() {
			return getMIReport2;
		}

		public void setGetMIReport2(com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd.getMIReport2 getMIReport2) {
			this.getMIReport2 = getMIReport2;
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
	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd.getMIReport2Response getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd.getMIReport2Response)result;
	}
	

		
}