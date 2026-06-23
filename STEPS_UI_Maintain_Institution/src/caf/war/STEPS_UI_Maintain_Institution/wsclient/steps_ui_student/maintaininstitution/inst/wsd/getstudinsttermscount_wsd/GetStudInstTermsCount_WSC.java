package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd.IgetStudInstTermsCount_WSD_PortType.getStudInstTermsCount.
 */
@ManagedBean(name = "GetStudInstTermsCount")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetStudInstTermsCount_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1922451413123144704L;

	/**
	 * Default constructor
	 */
	public GetStudInstTermsCount_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd.IgetStudInstTermsCount_WSD_PortType.class, // port type proxy class
			"getStudInstTermsCount", // method to invoke
			new String[] { "getStudInstTermsCount", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd.getStudInstTermsCount.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getStudInstTermsCount_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getStudInstTermsCount_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd.getStudInstTermsCountResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3572621294943587328L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd.getStudInstTermsCount getStudInstTermsCount  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd.getStudInstTermsCount() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd.getStudInstTermsCount getGetStudInstTermsCount() {
			return getStudInstTermsCount;
		}

		public void setGetStudInstTermsCount(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd.getStudInstTermsCount getStudInstTermsCount) {
			this.getStudInstTermsCount = getStudInstTermsCount;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd.getStudInstTermsCountResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd.getStudInstTermsCountResponse)result;
	}
	

		
}