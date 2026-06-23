package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursesessionlist_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursesessionlist_wsd.IgetCourseSessionList_WSD_PortType.getCourseSessionList.
 */
@ManagedBean(name = "GetCourseSessionList")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class GetCourseSessionList_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 1564225224511734784L;

	/**
	 * Default constructor
	 */
	public GetCourseSessionList_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursesessionlist_wsd.IgetCourseSessionList_WSD_PortType.class, // port type proxy class
			"getCourseSessionList", // method to invoke
			new String[] { "getCourseSessionList", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursesessionlist_wsd.getCourseSessionList.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:getCourseSessionList_WSD.wsdl");
		setMapUrls(new String[] { "classpath:getCourseSessionList_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursesessionlist_wsd.getCourseSessionListResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 6598944871124423680L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursesessionlist_wsd.getCourseSessionList getCourseSessionList  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursesessionlist_wsd.getCourseSessionList() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursesessionlist_wsd.getCourseSessionList getGetCourseSessionList() {
			return getCourseSessionList;
		}

		public void setGetCourseSessionList(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursesessionlist_wsd.getCourseSessionList getCourseSessionList) {
			this.getCourseSessionList = getCourseSessionList;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursesessionlist_wsd.getCourseSessionListResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursesessionlist_wsd.getCourseSessionListResponse)result;
	}
	

		
}