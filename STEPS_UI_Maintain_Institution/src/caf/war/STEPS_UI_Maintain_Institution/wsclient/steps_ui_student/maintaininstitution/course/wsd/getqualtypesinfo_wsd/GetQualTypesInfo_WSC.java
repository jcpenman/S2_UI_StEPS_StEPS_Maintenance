package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd.IgetQualTypesInfo_WSD_PortType.getQualTypesInfo.
 */
@ManagedBean(name = "GetQualTypesInfo")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetQualTypesInfo_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 586849116724281344L;

	/**
	 * Default constructor
	 */
	public GetQualTypesInfo_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd.IgetQualTypesInfo_WSD_PortType.class, // port type proxy class
			"getQualTypesInfo", // method to invoke
			new String[] { "getQualTypesInfo", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd.getQualTypesInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getQualTypesInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getQualTypesInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd.getQualTypesInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5092007939404690432L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd.getQualTypesInfo getQualTypesInfo  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd.getQualTypesInfo() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd.getQualTypesInfo getGetQualTypesInfo() {
			return getQualTypesInfo;
		}

		public void setGetQualTypesInfo(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd.getQualTypesInfo getQualTypesInfo) {
			this.getQualTypesInfo = getQualTypesInfo;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd.getQualTypesInfoResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd.getQualTypesInfoResponse)result;
	}
	

		
}