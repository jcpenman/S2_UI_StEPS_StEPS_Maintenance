package caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd;


import com.webmethods.caf.faces.data.ws.glue.GlueWSClientContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * Glue Web Service Client bean generated for 
 * caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd.IupdateInstTermDates_WSD_PortType.updateInstTermDates.
 */
@ManagedBean(name = "UpdateInstTermDates")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class UpdateInstTermDates_WSC extends GlueWSClientContentProvider {

	private static final long serialVersionUID = 8697035465988132864L;

	/**
	 * Default constructor
	 */
	public UpdateInstTermDates_WSC() {
		super(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd.IupdateInstTermDates_WSD_PortType.class, // port type proxy class
			"updateInstTermDates", // method to invoke
			new String[] { "updateInstTermDates", }, // method parameter names
			new Class[] { caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd.updateInstTermDates.class, } // method parameter types
		);
		// wsdl and maps by are saved in the same package
		setWsdlUrl("classpath:updateInstTermDates_WSD.wsdl");
		setMapUrls(new String[] { "classpath:updateInstTermDates_WSD.map", });

		// init wsclient
		initParams();
		
		// parameters bean
		parameters = new Parameters();
		
		// complex output, just a place holder
		result = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd.updateInstTermDatesResponse();
		
	}
	
	
	/**
	 * Method parameters bean
	 */
	public class Parameters  implements java.io.Serializable {

		private static final long serialVersionUID = 508927268851395584L;

		public Parameters() {
		}
	
		private caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd.updateInstTermDates updateInstTermDates  = new  caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd.updateInstTermDates() ;

		public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd.updateInstTermDates getUpdateInstTermDates() {
			return updateInstTermDates;
		}

		public void setUpdateInstTermDates(caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd.updateInstTermDates updateInstTermDates) {
			this.updateInstTermDates = updateInstTermDates;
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
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd.updateInstTermDatesResponse getResult() {
		return (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd.updateInstTermDatesResponse)result;
	}
	

		
}