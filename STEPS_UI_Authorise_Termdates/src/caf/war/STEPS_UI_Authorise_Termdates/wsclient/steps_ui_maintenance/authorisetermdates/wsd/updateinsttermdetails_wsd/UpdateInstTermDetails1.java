package caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.IupdateInstTermDetails_WSD_PortType.updateInstTermDetails.
 */
@ManagedBean(name = "UpdateInstTermDetails")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class UpdateInstTermDetails1 extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2392572559539803136L;

	/**
	 * Default constructor
	 */
	public UpdateInstTermDetails1() {
		super(caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.IupdateInstTermDetails_WSD_PortType.class, // port type proxy class
			"updateInstTermDetails", // method to invoke
			new String[] { "updateInstTermDetails", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.updateInstTermDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateInstTermDetails_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateInstTermDetails_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.updateInstTermDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 1854042248187796480L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.updateInstTermDetails updateInstTermDetails  = new  caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.updateInstTermDetails() ;

		public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.updateInstTermDetails getUpdateInstTermDetails() {
			return updateInstTermDetails;
		}

		public void setUpdateInstTermDetails(caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.updateInstTermDetails updateInstTermDetails) {
			this.updateInstTermDetails = updateInstTermDetails;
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
	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.updateInstTermDetailsResponse getResult() {
		return (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.updateInstTermDetailsResponse)result;
	}
	

		
}