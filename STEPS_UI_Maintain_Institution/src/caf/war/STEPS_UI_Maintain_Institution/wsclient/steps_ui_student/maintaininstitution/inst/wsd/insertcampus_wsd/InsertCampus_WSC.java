package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertcampus_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertcampus_wsd.IinsertCampus_WSD_PortType.insertCampus.
 */
@ManagedBean(name = "InsertCampus")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class InsertCampus_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 7700951578296207360L;

	/**
	 * Default constructor
	 */
	public InsertCampus_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertcampus_wsd.IinsertCampus_WSD_PortType.class, // port type proxy class
			"insertCampus", // method to invoke
			new String[] { "insertCampus", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertcampus_wsd.insertCampus.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:insertCampus_WSD.wsdl");
		setMapUrls(new String[] { "classpath:insertCampus_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertcampus_wsd.insertCampusResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 4302943748388553728L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertcampus_wsd.insertCampus insertCampus  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertcampus_wsd.insertCampus() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertcampus_wsd.insertCampus getInsertCampus() {
			return insertCampus;
		}

		public void setInsertCampus(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertcampus_wsd.insertCampus insertCampus) {
			this.insertCampus = insertCampus;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertcampus_wsd.insertCampusResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertcampus_wsd.insertCampusResponse)result;
	}
	

		
}