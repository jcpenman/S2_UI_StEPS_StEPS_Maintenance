package com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instrvlmt_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instrvlmt_wsd.IinsTrvLmt_WSD_PortType.insertTravelLimitRecord.
 */
public class InsertTravelLimitRcrd_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2805667450994046976L;

	/**
	 * Default constructor
	 */
	public InsertTravelLimitRcrd_WSC() {
		super(com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instrvlmt_wsd.IinsTrvLmt_WSD_PortType.class, // port type proxy class
			"insertTravelLimitRecord", // method to invoke
			new String[] { "insertTravelLimitRecord", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instrvlmt_wsd.insertTravelLimitRecord.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:insTrvLmt_WSD.wsdl");
		setMapUrls(new String[] { "classpath:insTrvLmt_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instrvlmt_wsd.insertTravelLimitRecordResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8495688940344919040L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instrvlmt_wsd.insertTravelLimitRecord insertTravelLimitRecord  = new  com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instrvlmt_wsd.insertTravelLimitRecord() ;

		public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instrvlmt_wsd.insertTravelLimitRecord getInsertTravelLimitRecord() {
			return insertTravelLimitRecord;
		}

		public void setInsertTravelLimitRecord(com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instrvlmt_wsd.insertTravelLimitRecord insertTravelLimitRecord) {
			this.insertTravelLimitRecord = insertTravelLimitRecord;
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
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instrvlmt_wsd.insertTravelLimitRecordResponse getResult() {
		return (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instrvlmt_wsd.insertTravelLimitRecordResponse)result;
	}
	

		
}