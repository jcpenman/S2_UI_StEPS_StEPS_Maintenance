package caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermchanges_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermchanges_wsd.IgetInstTermChanges_WSD_PortType.getInstTermChanges.
 */
@ManagedBean(name = "GetInstTermChanges")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetInstTermChanges extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4910980178973739008L;

	/**
	 * Default constructor
	 */
	public GetInstTermChanges() {
		super(caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermchanges_wsd.IgetInstTermChanges_WSD_PortType.class, // port type proxy class
			"getInstTermChanges", // method to invoke
			new String[] { "getInstTermChangesInput", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermchanges_wsd.getInstTermChangesInput.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getInstTermChanges_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getInstTermChanges_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermchanges_wsd.getInstTermChangesOutput();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 7554650158336840704L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermchanges_wsd.getInstTermChangesInput getInstTermChangesInput  = new  caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermchanges_wsd.getInstTermChangesInput() ;

		public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermchanges_wsd.getInstTermChangesInput getGetInstTermChangesInput() {
			return getInstTermChangesInput;
		}

		public void setGetInstTermChangesInput(caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermchanges_wsd.getInstTermChangesInput getInstTermChangesInput) {
			this.getInstTermChangesInput = getInstTermChangesInput;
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
	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermchanges_wsd.getInstTermChangesOutput getResult() {
		return (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermchanges_wsd.getInstTermChangesOutput)result;
	}
	

		
}