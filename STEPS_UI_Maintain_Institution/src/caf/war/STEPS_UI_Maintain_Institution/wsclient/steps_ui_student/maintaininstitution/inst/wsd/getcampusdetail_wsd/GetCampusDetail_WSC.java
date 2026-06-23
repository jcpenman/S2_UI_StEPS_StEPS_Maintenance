package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusdetail_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusdetail_wsd.IgetCampusDetails_WSD_PortType.getCampusDetails.
 */
@ManagedBean(name = "GetCampusDetail")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetCampusDetail_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 2304419785932851200L;

	/**
	 * Default constructor
	 */
	public GetCampusDetail_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusdetail_wsd.IgetCampusDetails_WSD_PortType.class, // port type proxy class
			"getCampusDetails", // method to invoke
			new String[] { "getCampusDetails", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusdetail_wsd.getCampusDetails.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCampusDetail_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCampusDetail_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusdetail_wsd.getCampusDetailsResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8163924630438726656L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusdetail_wsd.getCampusDetails getCampusDetails  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusdetail_wsd.getCampusDetails() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusdetail_wsd.getCampusDetails getGetCampusDetails() {
			return getCampusDetails;
		}

		public void setGetCampusDetails(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusdetail_wsd.getCampusDetails getCampusDetails) {
			this.getCampusDetails = getCampusDetails;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusdetail_wsd.getCampusDetailsResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusdetail_wsd.getCampusDetailsResponse)result;
	}
	

		
}