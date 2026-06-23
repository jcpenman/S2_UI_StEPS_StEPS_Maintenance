package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdates_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdates_wsd.IgetCrseTermDates_WSD_PortType.getCrseTermDates.
 */
@ManagedBean(name = "GetCrseTermDates")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetCrseTermDates_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8750126319055207424L;

	/**
	 * Default constructor
	 */
	public GetCrseTermDates_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdates_wsd.IgetCrseTermDates_WSD_PortType.class, // port type proxy class
			"getCrseTermDates", // method to invoke
			new String[] { "getCrseTermDates", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdates_wsd.getCrseTermDates.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCrseTermDates_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCrseTermDates_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdates_wsd.getCrseTermDatesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 3267312521856299008L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdates_wsd.getCrseTermDates getCrseTermDates  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdates_wsd.getCrseTermDates() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdates_wsd.getCrseTermDates getGetCrseTermDates() {
			return getCrseTermDates;
		}

		public void setGetCrseTermDates(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdates_wsd.getCrseTermDates getCrseTermDates) {
			this.getCrseTermDates = getCrseTermDates;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdates_wsd.getCrseTermDatesResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdates_wsd.getCrseTermDatesResponse)result;
	}
	

		
}