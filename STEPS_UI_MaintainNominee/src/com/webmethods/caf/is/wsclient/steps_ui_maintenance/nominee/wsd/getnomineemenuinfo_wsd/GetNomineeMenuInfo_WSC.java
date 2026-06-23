package com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnomineemenuinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnomineemenuinfo_wsd.IgetNomineeMenuInfo_WSD_PortType.getNomineeMenuInfo.
 */
public class GetNomineeMenuInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1104114917127936000L;

	/**
	 * Default constructor
	 */
	public GetNomineeMenuInfo_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnomineemenuinfo_wsd.IgetNomineeMenuInfo_WSD_PortType.class, // port type proxy class
			"getNomineeMenuInfo", // method to invoke
			new String[] { "getNomineeMenuInfo", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnomineemenuinfo_wsd.getNomineeMenuInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getNomineeMenuInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getNomineeMenuInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnomineemenuinfo_wsd.getNomineeMenuInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4867616487048218624L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnomineemenuinfo_wsd.getNomineeMenuInfo getNomineeMenuInfo  = new  com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnomineemenuinfo_wsd.getNomineeMenuInfo() ;

		public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnomineemenuinfo_wsd.getNomineeMenuInfo getGetNomineeMenuInfo() {
			return getNomineeMenuInfo;
		}

		public void setGetNomineeMenuInfo(com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnomineemenuinfo_wsd.getNomineeMenuInfo getNomineeMenuInfo) {
			this.getNomineeMenuInfo = getNomineeMenuInfo;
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
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnomineemenuinfo_wsd.getNomineeMenuInfoResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnomineemenuinfo_wsd.getNomineeMenuInfoResponse)result;
	}
	

		
}