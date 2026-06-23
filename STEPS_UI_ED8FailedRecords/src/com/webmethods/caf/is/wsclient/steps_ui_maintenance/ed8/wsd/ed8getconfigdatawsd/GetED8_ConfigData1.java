package com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8getconfigdatawsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8getconfigdatawsd.IED8GetConfigDataWSD_PortType.getED8_ConfigData.
 */
public class GetED8_ConfigData1 extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7202282763631339520L;

	/**
	 * Default constructor
	 */
	public GetED8_ConfigData1() {
		super(com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8getconfigdatawsd.IED8GetConfigDataWSD_PortType.class, // port type proxy class
			"getED8_ConfigData", // method to invoke
			new String[] { "getED8_ConfigData", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8getconfigdatawsd.getED8_ConfigData.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:ED8GetConfigDataWSD.wsdl");
		setMapUrls(new String[] { "classpath:ED8GetConfigDataWSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8getconfigdatawsd.getED8_ConfigDataResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4813712809609725952L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8getconfigdatawsd.getED8_ConfigData getED8_ConfigData  = new  com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8getconfigdatawsd.getED8_ConfigData() ;

		public com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8getconfigdatawsd.getED8_ConfigData getGetED8_ConfigData() {
			return getED8_ConfigData;
		}

		public void setGetED8_ConfigData(com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8getconfigdatawsd.getED8_ConfigData getED8_ConfigData) {
			this.getED8_ConfigData = getED8_ConfigData;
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
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8getconfigdatawsd.getED8_ConfigDataResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8getconfigdatawsd.getED8_ConfigDataResponse)result;
	}
	

		
}