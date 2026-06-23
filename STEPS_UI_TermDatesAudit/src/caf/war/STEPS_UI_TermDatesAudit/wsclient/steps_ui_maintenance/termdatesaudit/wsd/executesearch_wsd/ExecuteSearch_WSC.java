package caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd.IexecuteSearch_WSD_PortType.executeSearch.
 */
public class ExecuteSearch_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 161233184071430144L;

	/**
	 * Default constructor
	 */
	public ExecuteSearch_WSC() {
		super(caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd.IexecuteSearch_WSD_PortType.class, // port type proxy class
			"executeSearch", // method to invoke
			new String[] { "executeSearch", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd.executeSearch.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:executeSearch_WSD.wsdl");
		setMapUrls(new String[] { "classpath:executeSearch_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd.executeSearchResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4567234563750842368L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd.executeSearch executeSearch  = new  caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd.executeSearch() ;

		public caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd.executeSearch getExecuteSearch() {
			return executeSearch;
		}

		public void setExecuteSearch(caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd.executeSearch executeSearch) {
			this.executeSearch = executeSearch;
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
	public caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd.executeSearchResponse getResult() {
		return (caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd.executeSearchResponse)result;
	}
	

		
}