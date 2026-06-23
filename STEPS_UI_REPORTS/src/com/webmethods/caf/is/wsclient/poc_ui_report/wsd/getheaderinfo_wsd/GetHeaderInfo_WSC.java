package com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getheaderinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getheaderinfo_wsd.IgetHeaderInfo_WSD_PortType.getHeaderInfo.
 */
public class GetHeaderInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4891011255584665600L;

	/**
	 * Default constructor
	 */
	public GetHeaderInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getheaderinfo_wsd.IgetHeaderInfo_WSD_PortType.class, // port type proxy class
			"getHeaderInfo", // method to invoke
			new String[] { "getHeaderInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getheaderinfo_wsd.getHeaderInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getHeaderInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getHeaderInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getheaderinfo_wsd.getHeaderInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5076562248869061632L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getheaderinfo_wsd.getHeaderInfo getHeaderInfo  = new  com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getheaderinfo_wsd.getHeaderInfo() ;

		public com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getheaderinfo_wsd.getHeaderInfo getGetHeaderInfo() {
			return getHeaderInfo;
		}

		public void setGetHeaderInfo(com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getheaderinfo_wsd.getHeaderInfo getHeaderInfo) {
			this.getHeaderInfo = getHeaderInfo;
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
	public com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getheaderinfo_wsd.getHeaderInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getheaderinfo_wsd.getHeaderInfoResponse)result;
	}
	

		
}