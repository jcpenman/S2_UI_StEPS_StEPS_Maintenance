/**
 * 
 */
package caf.war.STEPS_UI_Maintain_Institution.maintain_institution;

/**
 * @author BSU_User
 *
 */

import javax.portlet.PortletPreferences;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "Maintain_Institution")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Maintain_Institution", beanType = BeanType.PORTLET)
public class Maintain_Institution  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private transient caf.war.STEPS_UI_Maintain_Institution.Steps_ui_maintain_institution steps_ui_maintain_institution = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.CurrentInst currentInst = null;
	private static final String[][] CURRENTINST_PROPERTY_BINDINGS = new String[][] {
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Maintain_Institution() {
		super(PREFERENCES_NAMES);
	}
	
	/**
	 * Call this method in order to persist
	 * Portlet preferences
	 */
	public void storePreferences() throws Exception {
		updatePreferences();
		PortletPreferences preferences = getPreferences();
		preferences.store();
	}

	public caf.war.STEPS_UI_Maintain_Institution.Steps_ui_maintain_institution getSteps_ui_maintain_institution()  {
		if (steps_ui_maintain_institution == null) {
		    steps_ui_maintain_institution = (caf.war.STEPS_UI_Maintain_Institution.Steps_ui_maintain_institution)resolveExpression("#{Steps_ui_maintain_institution}");
		}
		return steps_ui_maintain_institution;
	}

	public caf.war.STEPS_UI_Maintain_Institution.CurrentInst getCurrentInst()  {
		if (currentInst == null) {
		    currentInst = (caf.war.STEPS_UI_Maintain_Institution.CurrentInst)resolveExpression("#{currentInst}");
		}
	
	    resolveDataBinding(CURRENTINST_PROPERTY_BINDINGS, currentInst, "currentInst", false, false);
		return currentInst;
	}
}