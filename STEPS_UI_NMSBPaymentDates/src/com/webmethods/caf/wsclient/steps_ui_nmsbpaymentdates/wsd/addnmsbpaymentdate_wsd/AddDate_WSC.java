package com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.addnmsbpaymentdate_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.addnmsbpaymentdate_wsd.IaddNMSBPaymentDate_WSD_PortType.addNMSBPaymentDate.
 */
public class AddDate_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6033195141373895680L;

	/**
	 * Default constructor
	 */
	public AddDate_WSC() {
		super(com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.addnmsbpaymentdate_wsd.IaddNMSBPaymentDate_WSD_PortType.class, // port type proxy class
			"addNMSBPaymentDate", // method to invoke
			new String[] { "addNMSBPaymentDateFlow", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.addnmsbpaymentdate_wsd.addNMSBPaymentDateFlow.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:addNMSBPaymentDate_WSD.wsdl");
		setMapUrls(new String[] { "classpath:addNMSBPaymentDate_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.addnmsbpaymentdate_wsd.addNMSBPaymentDateFlowResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4204911941852359680L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.addnmsbpaymentdate_wsd.addNMSBPaymentDateFlow addNMSBPaymentDateFlow  = new  com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.addnmsbpaymentdate_wsd.addNMSBPaymentDateFlow() ;

		public com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.addnmsbpaymentdate_wsd.addNMSBPaymentDateFlow getAddNMSBPaymentDateFlow() {
			return addNMSBPaymentDateFlow;
		}

		public void setAddNMSBPaymentDateFlow(com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.addnmsbpaymentdate_wsd.addNMSBPaymentDateFlow addNMSBPaymentDateFlow) {
			this.addNMSBPaymentDateFlow = addNMSBPaymentDateFlow;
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
	public com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.addnmsbpaymentdate_wsd.addNMSBPaymentDateFlowResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.addnmsbpaymentdate_wsd.addNMSBPaymentDateFlowResponse)result;
	}
	

		
}