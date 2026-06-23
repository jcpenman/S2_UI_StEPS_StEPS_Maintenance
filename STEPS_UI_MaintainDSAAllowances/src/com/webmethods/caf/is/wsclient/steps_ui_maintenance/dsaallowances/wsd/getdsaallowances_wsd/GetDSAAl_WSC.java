package com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getdsaallowances_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getdsaallowances_wsd.IgetDSAAllowances_WSD_PortType.getDSAAllowances.
 */
public class GetDSAAl_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7004399788541066240L;

	/**
	 * Default constructor
	 */
	public GetDSAAl_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getdsaallowances_wsd.IgetDSAAllowances_WSD_PortType.class, // port type proxy class
			"getDSAAllowances", // method to invoke
			new String[] { "getDSAAllowances", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getdsaallowances_wsd.getDSAAllowances.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getDSAAllowances_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getDSAAllowances_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getdsaallowances_wsd.getDSAAllowancesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1355309490130979840L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getdsaallowances_wsd.getDSAAllowances getDSAAllowances  = new  com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getdsaallowances_wsd.getDSAAllowances() ;

		public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getdsaallowances_wsd.getDSAAllowances getGetDSAAllowances() {
			return getDSAAllowances;
		}

		public void setGetDSAAllowances(com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getdsaallowances_wsd.getDSAAllowances getDSAAllowances) {
			this.getDSAAllowances = getDSAAllowances;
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
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getdsaallowances_wsd.getDSAAllowancesResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getdsaallowances_wsd.getDSAAllowancesResponse)result;
	}
	

		
}