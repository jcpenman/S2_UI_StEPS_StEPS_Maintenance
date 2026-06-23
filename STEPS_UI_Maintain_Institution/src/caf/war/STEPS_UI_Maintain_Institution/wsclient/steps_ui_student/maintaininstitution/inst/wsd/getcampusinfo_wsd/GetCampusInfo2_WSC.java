package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.IgetCampusInfo_WSD_PortType.getCampusInfo.
 */
@ManagedBean(name = "GetCampusInfo2")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetCampusInfo2_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8434883146790692864L;

	/**
	 * Default constructor
	 */
	public GetCampusInfo2_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.IgetCampusInfo_WSD_PortType.class, // port type proxy class
			"getCampusInfo", // method to invoke
			new String[] { "getCampusInfo", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.getCampusInfo.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCampusInfo_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCampusInfo_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.getCampusInfoResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 2306210404812090368L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.getCampusInfo getCampusInfo  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.getCampusInfo() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.getCampusInfo getGetCampusInfo() {
			return getCampusInfo;
		}

		public void setGetCampusInfo(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.getCampusInfo getCampusInfo) {
			this.getCampusInfo = getCampusInfo;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.getCampusInfoResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.getCampusInfoResponse)result;
	}
	

		
}