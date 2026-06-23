package caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.lockrecord_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.lockrecord_wsd.IFS_lockRecord_WSD_PortType.FS_lockRecord.
 */
@ManagedBean(name = "LockRecord")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class LockRecord_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3355487538741913600L;

	/**
	 * Default constructor
	 */
	public LockRecord_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.lockrecord_wsd.IFS_lockRecord_WSD_PortType.class, // port type proxy class
			"FS_lockRecord", // method to invoke
			new String[] { "fs_lockrecord", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.lockrecord_wsd.FS_lockRecord.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:lockRecord_WSD.wsdl");
		setMapUrls(new String[] { "classpath:lockRecord_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.lockrecord_wsd.FS_lockRecordResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2076559292588639232L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.lockrecord_wsd.FS_lockRecord fs_lockrecord  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.lockrecord_wsd.FS_lockRecord() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.lockrecord_wsd.FS_lockRecord getFs_lockrecord() {
			return fs_lockrecord;
		}

		public void setFs_lockrecord(caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.lockrecord_wsd.FS_lockRecord fs_lockrecord) {
			this.fs_lockrecord = fs_lockrecord;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.lockrecord_wsd.FS_lockRecordResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.lockrecord_wsd.FS_lockRecordResponse)result;
	}
	

		
}