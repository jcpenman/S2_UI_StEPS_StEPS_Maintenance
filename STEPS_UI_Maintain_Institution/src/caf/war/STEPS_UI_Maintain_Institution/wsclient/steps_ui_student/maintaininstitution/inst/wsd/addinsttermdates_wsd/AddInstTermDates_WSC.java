package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.IaddInstTermDates_WSD_PortType.addInstTermDates.
 */
@ManagedBean(name = "AddInstTermDates")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class AddInstTermDates_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 6408930215914314752L;

	/**
	 * Default constructor
	 */
	public AddInstTermDates_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.IaddInstTermDates_WSD_PortType.class, // port type proxy class
			"addInstTermDates", // method to invoke
			new String[] { "addInstTermDates", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.addInstTermDates.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:addInstTermDates_WSD.wsdl");
		setMapUrls(new String[] { "classpath:addInstTermDates_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.addInstTermDatesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 8598278613536353280L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.addInstTermDates addInstTermDates  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.addInstTermDates() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.addInstTermDates getAddInstTermDates() {
			return addInstTermDates;
		}

		public void setAddInstTermDates(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.addInstTermDates addInstTermDates) {
			this.addInstTermDates = addInstTermDates;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.addInstTermDatesResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.addInstTermDatesResponse)result;
	}
	

		
}