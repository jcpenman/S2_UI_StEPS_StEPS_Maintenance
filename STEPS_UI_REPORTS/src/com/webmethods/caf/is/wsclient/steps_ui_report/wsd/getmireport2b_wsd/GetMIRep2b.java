package com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd.IgetMIReport2b_WSD_PortType.getMIReport2b.
 */
public class GetMIRep2b extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8293840148457477120L;

	/**
	 * Default constructor
	 */
	public GetMIRep2b() {
		super(com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd.IgetMIReport2b_WSD_PortType.class, // port type proxy class
			"getMIReport2b", // method to invoke
			new String[] { "getMIReport2b", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd.getMIReport2b.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getMIReport2b_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getMIReport2b_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd.getMIReport2bResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4975023904530500608L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd.getMIReport2b getMIReport2b  = new  com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd.getMIReport2b() ;

		public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd.getMIReport2b getGetMIReport2b() {
			return getMIReport2b;
		}

		public void setGetMIReport2b(com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd.getMIReport2b getMIReport2b) {
			this.getMIReport2b = getMIReport2b;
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
	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd.getMIReport2bResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd.getMIReport2bResponse)result;
	}
	

		
}