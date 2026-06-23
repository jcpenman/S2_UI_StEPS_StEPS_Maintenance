package com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.createsnapshotpdf_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.createsnapshotpdf_wsd.IcreateSnapShotPdf_WSD_PortType.createPDFReport.
 */
public class CreatePDFReport_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3439930668748953600L;

	/**
	 * Default constructor
	 */
	public CreatePDFReport_WSC() {
		super(com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.createsnapshotpdf_wsd.IcreateSnapShotPdf_WSD_PortType.class, // port type proxy class
			"createPDFReport", // method to invoke
			new String[] { "createPDFReport", }, // method parameter names
			new Class[] { com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.createsnapshotpdf_wsd.createPDFReport.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:createSnapShotPdf_WSD.wsdl");
		setMapUrls(new String[] { "classpath:createSnapShotPdf_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.createsnapshotpdf_wsd.createPDFReportResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 486842600059097088L;

		public Parameters() {
		}
	
		private com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.createsnapshotpdf_wsd.createPDFReport createPDFReport  = new  com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.createsnapshotpdf_wsd.createPDFReport() ;

		public com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.createsnapshotpdf_wsd.createPDFReport getCreatePDFReport() {
			return createPDFReport;
		}

		public void setCreatePDFReport(com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.createsnapshotpdf_wsd.createPDFReport createPDFReport) {
			this.createPDFReport = createPDFReport;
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
	public com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.createsnapshotpdf_wsd.createPDFReportResponse getResult() {
		return (com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.createsnapshotpdf_wsd.createPDFReportResponse)result;
	}
	

		
}