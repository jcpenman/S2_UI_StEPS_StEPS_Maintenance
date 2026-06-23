package com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.IfirstLineAddressWrapper_WSD_PortType.firstLineAddressWrapper.
 */
public class FirstLineAddress_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7096377132749865984L;

	/**
	 * Default constructor
	 */
	public FirstLineAddress_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.IfirstLineAddressWrapper_WSD_PortType.class, // port type proxy class
			"firstLineAddressWrapper", // method to invoke
			new String[] { "firstLineAddressWrapperInput", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.firstLineAddressWrapperInput.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:firstLineAddressWrapper_WSD.wsdl");
		setMapUrls(new String[] { "classpath:firstLineAddressWrapper_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.firstLineAddressWrapperOutput();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1367403080627068928L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.firstLineAddressWrapperInput firstLineAddressWrapperInput  = new  com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.firstLineAddressWrapperInput() ;

		public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.firstLineAddressWrapperInput getFirstLineAddressWrapperInput() {
			return firstLineAddressWrapperInput;
		}

		public void setFirstLineAddressWrapperInput(com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.firstLineAddressWrapperInput firstLineAddressWrapperInput) {
			this.firstLineAddressWrapperInput = firstLineAddressWrapperInput;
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
	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.firstLineAddressWrapperOutput getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.firstLineAddressWrapperOutput)result;
	}
	

		
}