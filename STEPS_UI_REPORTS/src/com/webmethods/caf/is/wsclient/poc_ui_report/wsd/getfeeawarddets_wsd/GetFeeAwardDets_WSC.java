package com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getfeeawarddets_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getfeeawarddets_wsd.IgetFeeAwardDets_WSD_PortType.getFeeAwardDets.
 */
public class GetFeeAwardDets_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 816420244387134464L;

	/**
	 * Default constructor
	 */
	public GetFeeAwardDets_WSC() {
		super(com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getfeeawarddets_wsd.IgetFeeAwardDets_WSD_PortType.class, // port type proxy class
			"getFeeAwardDets", // method to invoke
			new String[] { "getFeeAwardDets", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getfeeawarddets_wsd.getFeeAwardDets.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getFeeAwardDets_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getFeeAwardDets_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getfeeawarddets_wsd.getFeeAwardDetsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 360857988414801920L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getfeeawarddets_wsd.getFeeAwardDets getFeeAwardDets  = new  com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getfeeawarddets_wsd.getFeeAwardDets() ;

		public com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getfeeawarddets_wsd.getFeeAwardDets getGetFeeAwardDets() {
			return getFeeAwardDets;
		}

		public void setGetFeeAwardDets(com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getfeeawarddets_wsd.getFeeAwardDets getFeeAwardDets) {
			this.getFeeAwardDets = getFeeAwardDets;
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
	public com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getfeeawarddets_wsd.getFeeAwardDetsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getfeeawarddets_wsd.getFeeAwardDetsResponse)result;
	}
	

		
}