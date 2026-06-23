package caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.unlockrecord_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.IFS_unlockRecord_WSD_PortType.FS_unlockRecord.
 */
@ManagedBean(name = "UnlockRecord")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class UnlockRecord_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3737853764729402368L;

	/**
	 * Default constructor
	 */
	public UnlockRecord_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.IFS_unlockRecord_WSD_PortType.class, // port type proxy class
			"FS_unlockRecord", // method to invoke
			new String[] { "fs_unlockrecord", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.FS_unlockRecord.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:unlockRecord_WSD.wsdl");
		setMapUrls(new String[] { "classpath:unlockRecord_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.FS_unlockRecordResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2134588901573466112L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.FS_unlockRecord fs_unlockrecord  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.FS_unlockRecord() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.FS_unlockRecord getFs_unlockrecord() {
			return fs_unlockrecord;
		}

		public void setFs_unlockrecord(caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.FS_unlockRecord fs_unlockrecord) {
			this.fs_unlockrecord = fs_unlockrecord;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.FS_unlockRecordResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.FS_unlockRecordResponse)result;
	}
	

		
}