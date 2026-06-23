package com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getteamlist_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getteamlist_wsd.IgetTeamList_WSD_PortType.getTeamList.
 */
public class GetTeamLis extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5254035981594505216L;

	/**
	 * Default constructor
	 */
	public GetTeamLis() {
		super(com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getteamlist_wsd.IgetTeamList_WSD_PortType.class, // port type proxy class
			"getTeamList", // method to invoke
			new String[] { "getTeamList", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getteamlist_wsd.getTeamList.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getTeamList_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getTeamList_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getteamlist_wsd.getTeamListResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5724857649974483968L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getteamlist_wsd.getTeamList getTeamList  = new  com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getteamlist_wsd.getTeamList() ;

		public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getteamlist_wsd.getTeamList getGetTeamList() {
			return getTeamList;
		}

		public void setGetTeamList(com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getteamlist_wsd.getTeamList getTeamList) {
			this.getTeamList = getTeamList;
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
	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getteamlist_wsd.getTeamListResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getteamlist_wsd.getTeamListResponse)result;
	}
	

		
}