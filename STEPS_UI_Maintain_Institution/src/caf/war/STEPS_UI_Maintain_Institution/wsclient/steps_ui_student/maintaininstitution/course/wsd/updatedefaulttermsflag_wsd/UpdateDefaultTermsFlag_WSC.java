package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatedefaulttermsflag_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatedefaulttermsflag_wsd.IupdateDefaultTermsFlag_WSD_PortType.updateDefaultTermsFlag.
 */
@ManagedBean(name = "UpdateDefaultTermsFlag")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class UpdateDefaultTermsFlag_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 5406240143921402880L;

	/**
	 * Default constructor
	 */
	public UpdateDefaultTermsFlag_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatedefaulttermsflag_wsd.IupdateDefaultTermsFlag_WSD_PortType.class, // port type proxy class
			"updateDefaultTermsFlag", // method to invoke
			new String[] { "updateDefaultTermsFlag", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatedefaulttermsflag_wsd.updateDefaultTermsFlag.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateDefaultTermsFlag_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateDefaultTermsFlag_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatedefaulttermsflag_wsd.updateDefaultTermsFlagResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 342306646204060672L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatedefaulttermsflag_wsd.updateDefaultTermsFlag updateDefaultTermsFlag  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatedefaulttermsflag_wsd.updateDefaultTermsFlag() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatedefaulttermsflag_wsd.updateDefaultTermsFlag getUpdateDefaultTermsFlag() {
			return updateDefaultTermsFlag;
		}

		public void setUpdateDefaultTermsFlag(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatedefaulttermsflag_wsd.updateDefaultTermsFlag updateDefaultTermsFlag) {
			this.updateDefaultTermsFlag = updateDefaultTermsFlag;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatedefaulttermsflag_wsd.updateDefaultTermsFlagResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatedefaulttermsflag_wsd.updateDefaultTermsFlagResponse)result;
	}
	

		
}