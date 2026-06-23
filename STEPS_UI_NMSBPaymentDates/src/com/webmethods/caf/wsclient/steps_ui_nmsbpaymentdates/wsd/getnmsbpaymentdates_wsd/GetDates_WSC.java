package com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.getnmsbpaymentdates_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.getnmsbpaymentdates_wsd.IgetNMSBPaymentDates_WSD_PortType.getNMSBPaymentDates.
 */
public class GetDates_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5492416822043446272L;

	/**
	 * Default constructor
	 */
	public GetDates_WSC() {
		super(com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.getnmsbpaymentdates_wsd.IgetNMSBPaymentDates_WSD_PortType.class, // port type proxy class
			"getNMSBPaymentDates", // method to invoke
			new String[] { "getNMSBPaymentDates", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.getnmsbpaymentdates_wsd.getNMSBPaymentDates.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getNMSBPaymentDates_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getNMSBPaymentDates_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.getnmsbpaymentdates_wsd.getNMSBPaymentDatesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8769761820337443840L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.getnmsbpaymentdates_wsd.getNMSBPaymentDates getNMSBPaymentDates  = new  com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.getnmsbpaymentdates_wsd.getNMSBPaymentDates() ;

		public com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.getnmsbpaymentdates_wsd.getNMSBPaymentDates getGetNMSBPaymentDates() {
			return getNMSBPaymentDates;
		}

		public void setGetNMSBPaymentDates(com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.getnmsbpaymentdates_wsd.getNMSBPaymentDates getNMSBPaymentDates) {
			this.getNMSBPaymentDates = getNMSBPaymentDates;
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
	public com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.getnmsbpaymentdates_wsd.getNMSBPaymentDatesResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.getnmsbpaymentdates_wsd.getNMSBPaymentDatesResponse)result;
	}
	

		
}