package com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.deletenmsbpaymentdate_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.deletenmsbpaymentdate_wsd.IdeleteNMSBPaymentDate_WSD_PortType.deleteNMSBPaymentDate.
 */
public class DeleteDate_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4332913826114049024L;

	/**
	 * Default constructor
	 */
	public DeleteDate_WSC() {
		super(com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.deletenmsbpaymentdate_wsd.IdeleteNMSBPaymentDate_WSD_PortType.class, // port type proxy class
			"deleteNMSBPaymentDate", // method to invoke
			new String[] { "addNMSBPaymentDateFlow", }, // method parameter names
			new Class[] { com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.deletenmsbpaymentdate_wsd.addNMSBPaymentDateFlow.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:deleteNMSBPaymentDate_WSD.wsdl");
		setMapUrls(new String[] { "classpath:deleteNMSBPaymentDate_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.deletenmsbpaymentdate_wsd.addNMSBPaymentDateFlowResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8745850134167445504L;

		public Parameters() {
		}
	
		private com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.deletenmsbpaymentdate_wsd.addNMSBPaymentDateFlow addNMSBPaymentDateFlow  = new  com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.deletenmsbpaymentdate_wsd.addNMSBPaymentDateFlow() ;

		public com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.deletenmsbpaymentdate_wsd.addNMSBPaymentDateFlow getAddNMSBPaymentDateFlow() {
			return addNMSBPaymentDateFlow;
		}

		public void setAddNMSBPaymentDateFlow(com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.deletenmsbpaymentdate_wsd.addNMSBPaymentDateFlow addNMSBPaymentDateFlow) {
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
	public com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.deletenmsbpaymentdate_wsd.addNMSBPaymentDateFlowResponse getResult() {
		return (com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.deletenmsbpaymentdate_wsd.addNMSBPaymentDateFlowResponse)result;
	}
	

		
}