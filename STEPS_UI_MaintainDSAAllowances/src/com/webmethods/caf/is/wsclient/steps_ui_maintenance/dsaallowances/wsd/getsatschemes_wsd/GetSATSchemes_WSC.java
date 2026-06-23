package com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getsatschemes_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getsatschemes_wsd.IgetSATSchemes_WSD_PortType.getSATSchemes.
 */
public class GetSATSchemes_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6248400650655686656L;

	/**
	 * Default constructor
	 */
	public GetSATSchemes_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getsatschemes_wsd.IgetSATSchemes_WSD_PortType.class, // port type proxy class
			"getSATSchemes", // method to invoke
			new String[] { "getSATSchemes", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getsatschemes_wsd.getSATSchemes.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getSATSchemes_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getSATSchemes_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getsatschemes_wsd.getSATSchemesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7254068684539062272L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getsatschemes_wsd.getSATSchemes getSATSchemes  = new  com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getsatschemes_wsd.getSATSchemes() ;

		public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getsatschemes_wsd.getSATSchemes getGetSATSchemes() {
			return getSATSchemes;
		}

		public void setGetSATSchemes(com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getsatschemes_wsd.getSATSchemes getSATSchemes) {
			this.getSATSchemes = getSATSchemes;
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
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getsatschemes_wsd.getSATSchemesResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getsatschemes_wsd.getSATSchemesResponse)result;
	}
	

		
}