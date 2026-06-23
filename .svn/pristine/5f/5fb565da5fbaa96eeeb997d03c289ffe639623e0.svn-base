package caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.islocked_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.islocked_wsd.IFS_isLocked_WSD_PortType.FS_isLocked.
 */
@ManagedBean(name = "isLocked")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class IsLocked_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5149091278648161280L;

	/**
	 * Default constructor
	 */
	public IsLocked_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.islocked_wsd.IFS_isLocked_WSD_PortType.class, // port type proxy class
			"FS_isLocked", // method to invoke
			new String[] { "fs_islocked", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.islocked_wsd.FS_isLocked.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:isLocked_WSD.wsdl");
		setMapUrls(new String[] { "classpath:isLocked_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.islocked_wsd.FS_isLockedResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6126684883278886912L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.islocked_wsd.FS_isLocked fs_islocked  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.islocked_wsd.FS_isLocked() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.islocked_wsd.FS_isLocked getFs_islocked() {
			return fs_islocked;
		}

		public void setFs_islocked(caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.islocked_wsd.FS_isLocked fs_islocked) {
			this.fs_islocked = fs_islocked;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.islocked_wsd.FS_isLockedResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.islocked_wsd.FS_isLockedResponse)result;
	}
	

		
}