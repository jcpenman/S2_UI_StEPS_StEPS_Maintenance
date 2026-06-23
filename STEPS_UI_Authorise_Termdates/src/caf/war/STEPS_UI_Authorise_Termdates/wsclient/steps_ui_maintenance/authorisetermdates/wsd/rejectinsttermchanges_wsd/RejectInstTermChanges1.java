package caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectinsttermchanges_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectinsttermchanges_wsd.IrejectInstTermChanges_WSD_PortType.rejectInstTermChanges.
 */
@ManagedBean(name = "RejectInstTermChanges")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class RejectInstTermChanges1 extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1744947666446447616L;

	/**
	 * Default constructor
	 */
	public RejectInstTermChanges1() {
		super(caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectinsttermchanges_wsd.IrejectInstTermChanges_WSD_PortType.class, // port type proxy class
			"rejectInstTermChanges", // method to invoke
			new String[] { "rejectInstTermChanges", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectinsttermchanges_wsd.rejectInstTermChanges.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:rejectInstTermChanges_WSD.wsdl");
		setMapUrls(new String[] { "classpath:rejectInstTermChanges_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectinsttermchanges_wsd.rejectInstTermChangesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7294595263134903296L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectinsttermchanges_wsd.rejectInstTermChanges rejectInstTermChanges  = new  caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectinsttermchanges_wsd.rejectInstTermChanges() ;

		public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectinsttermchanges_wsd.rejectInstTermChanges getRejectInstTermChanges() {
			return rejectInstTermChanges;
		}

		public void setRejectInstTermChanges(caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectinsttermchanges_wsd.rejectInstTermChanges rejectInstTermChanges) {
			this.rejectInstTermChanges = rejectInstTermChanges;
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
	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectinsttermchanges_wsd.rejectInstTermChangesResponse getResult() {
		return (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectinsttermchanges_wsd.rejectInstTermChangesResponse)result;
	}
	

		
}