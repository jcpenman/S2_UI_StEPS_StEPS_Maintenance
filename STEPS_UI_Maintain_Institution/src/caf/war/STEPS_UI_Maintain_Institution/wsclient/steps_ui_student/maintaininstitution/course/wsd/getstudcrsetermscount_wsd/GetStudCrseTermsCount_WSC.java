package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getstudcrsetermscount_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getstudcrsetermscount_wsd.IgetStudCrseTermsCount_WSD_PortType.getStudCrseTermsCount.
 */
@ManagedBean(name = "GetStudCrseTermsCount")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetStudCrseTermsCount_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 4815052794876469248L;

	/**
	 * Default constructor
	 */
	public GetStudCrseTermsCount_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getstudcrsetermscount_wsd.IgetStudCrseTermsCount_WSD_PortType.class, // port type proxy class
			"getStudCrseTermsCount", // method to invoke
			new String[] { "getStudCrseTermsCount", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getstudcrsetermscount_wsd.getStudCrseTermsCount.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getStudCrseTermsCount_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getStudCrseTermsCount_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getstudcrsetermscount_wsd.getStudCrseTermsCountResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6874647010948372480L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getstudcrsetermscount_wsd.getStudCrseTermsCount getStudCrseTermsCount  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getstudcrsetermscount_wsd.getStudCrseTermsCount() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getstudcrsetermscount_wsd.getStudCrseTermsCount getGetStudCrseTermsCount() {
			return getStudCrseTermsCount;
		}

		public void setGetStudCrseTermsCount(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getstudcrsetermscount_wsd.getStudCrseTermsCount getStudCrseTermsCount) {
			this.getStudCrseTermsCount = getStudCrseTermsCount;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getstudcrsetermscount_wsd.getStudCrseTermsCountResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getstudcrsetermscount_wsd.getStudCrseTermsCountResponse)result;
	}
	

		
}