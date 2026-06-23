package caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessionlist_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessionlist_wsd.IgetSessionList_WSD_PortType.getSessionList.
 */
@ManagedBean(name = "GetSessionList")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetSessionList_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7119313939568182272L;

	/**
	 * Default constructor
	 */
	public GetSessionList_WSC() {
		super(caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessionlist_wsd.IgetSessionList_WSD_PortType.class, // port type proxy class
			"getSessionList", // method to invoke
			new String[] { "getSessionList", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessionlist_wsd.getSessionList.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getSessionList_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getSessionList_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessionlist_wsd.getSessionListResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5886014094092265472L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessionlist_wsd.getSessionList getSessionList  = new  caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessionlist_wsd.getSessionList() ;

		public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessionlist_wsd.getSessionList getGetSessionList() {
			return getSessionList;
		}

		public void setGetSessionList(caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessionlist_wsd.getSessionList getSessionList) {
			this.getSessionList = getSessionList;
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
	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessionlist_wsd.getSessionListResponse getResult() {
		return (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessionlist_wsd.getSessionListResponse)result;
	}
	

		
}