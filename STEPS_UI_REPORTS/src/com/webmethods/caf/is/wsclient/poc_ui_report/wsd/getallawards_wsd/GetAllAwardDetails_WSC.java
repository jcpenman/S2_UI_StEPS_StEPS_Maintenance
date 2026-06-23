package com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getallawards_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getallawards_wsd.IgetAllAwards_WSD_PortType.getAllAwardDetails.
 */
public class GetAllAwardDetails_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5402766366105481216L;

	/**
	 * Default constructor
	 */
	public GetAllAwardDetails_WSC() {
		super(com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getallawards_wsd.IgetAllAwards_WSD_PortType.class, // port type proxy class
			"getAllAwardDetails", // method to invoke
			new String[] { "getAllAwardDetails", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getallawards_wsd.getAllAwardDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getAllAwards_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getAllAwards_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getallawards_wsd.getAllAwardDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5932366463086149632L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getallawards_wsd.getAllAwardDetails getAllAwardDetails  = new  com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getallawards_wsd.getAllAwardDetails() ;

		public com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getallawards_wsd.getAllAwardDetails getGetAllAwardDetails() {
			return getAllAwardDetails;
		}

		public void setGetAllAwardDetails(com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getallawards_wsd.getAllAwardDetails getAllAwardDetails) {
			this.getAllAwardDetails = getAllAwardDetails;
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
	public com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getallawards_wsd.getAllAwardDetailsResponse getResult() {
		return (com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getallawards_wsd.getAllAwardDetailsResponse)result;
	}
	

		
}