package com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getloans_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getloans_wsd.IgetLoans_WSD_PortType.getLoans.
 */
public class GetLoans_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8334655856305430528L;

	/**
	 * Default constructor
	 */
	public GetLoans_WSC() {
		super(com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getloans_wsd.IgetLoans_WSD_PortType.class, // port type proxy class
			"getLoans", // method to invoke
			new String[] { "getLoans", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getloans_wsd.getLoans.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getLoans_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getLoans_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getloans_wsd.getLoansResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2557478724282835968L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getloans_wsd.getLoans getLoans  = new  com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getloans_wsd.getLoans() ;

		public com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getloans_wsd.getLoans getGetLoans() {
			return getLoans;
		}

		public void setGetLoans(com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getloans_wsd.getLoans getLoans) {
			this.getLoans = getLoans;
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
	public com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getloans_wsd.getLoansResponse getResult() {
		return (com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getloans_wsd.getLoansResponse)result;
	}
	

		
}