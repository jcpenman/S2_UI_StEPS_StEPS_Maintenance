package com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesallappendedlist_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesallappendedlist_wsd.IgetCategoriesAllAppendedList_WSD_PortType.getCategoriesAllAppendedList.
 */
public class GetCategoriesAllAppendedLis extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1443185006550338560L;

	/**
	 * Default constructor
	 */
	public GetCategoriesAllAppendedLis() {
		super(com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesallappendedlist_wsd.IgetCategoriesAllAppendedList_WSD_PortType.class, // port type proxy class
			"getCategoriesAllAppendedList", // method to invoke
			new String[] { "getCategoriesAllAppendedList", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesallappendedlist_wsd.getCategoriesAllAppendedList.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCategoriesAllAppendedList_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCategoriesAllAppendedList_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesallappendedlist_wsd.getCategoriesAllAppendedListResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3481590231099480064L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesallappendedlist_wsd.getCategoriesAllAppendedList getCategoriesAllAppendedList  = new  com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesallappendedlist_wsd.getCategoriesAllAppendedList() ;

		public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesallappendedlist_wsd.getCategoriesAllAppendedList getGetCategoriesAllAppendedList() {
			return getCategoriesAllAppendedList;
		}

		public void setGetCategoriesAllAppendedList(com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesallappendedlist_wsd.getCategoriesAllAppendedList getCategoriesAllAppendedList) {
			this.getCategoriesAllAppendedList = getCategoriesAllAppendedList;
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
	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesallappendedlist_wsd.getCategoriesAllAppendedListResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesallappendedlist_wsd.getCategoriesAllAppendedListResponse)result;
	}
	

		
}