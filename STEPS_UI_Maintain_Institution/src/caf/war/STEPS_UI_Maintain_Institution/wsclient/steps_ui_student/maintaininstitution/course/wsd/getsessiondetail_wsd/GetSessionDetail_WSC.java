package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd.IgetSessionDetail_WSD_PortType.getSessionDetail.
 */
@ManagedBean(name = "GetSessionDetail")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetSessionDetail_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 3628485905297351680L;

	/**
	 * Default constructor
	 */
	public GetSessionDetail_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd.IgetSessionDetail_WSD_PortType.class, // port type proxy class
			"getSessionDetail", // method to invoke
			new String[] { "getSessionDetail", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd.getSessionDetail.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getSessionDetail_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getSessionDetail_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd.getSessionDetailResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 5422000674370323456L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd.getSessionDetail getSessionDetail  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd.getSessionDetail() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd.getSessionDetail getGetSessionDetail() {
			return getSessionDetail;
		}

		public void setGetSessionDetail(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd.getSessionDetail getSessionDetail) {
			this.getSessionDetail = getSessionDetail;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd.getSessionDetailResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd.getSessionDetailResponse)result;
	}
	

		
}