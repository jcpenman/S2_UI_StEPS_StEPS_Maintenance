/**
 * 
 */
package caf.war.STEPS_UI_TermDatesAudit.termdatesaudit;

/**
 * @author BSU-Dev
 *
 */

import javax.portlet.PortletPreferences;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "TermDatesAudit")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "TermDatesAudit", beanType = BeanType.PORTLET)
public class TermDatesAudit  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private transient caf.war.STEPS_UI_TermDatesAudit.Steps_ui_termdatesaudit steps_ui_termdatesaudit = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public TermDatesAudit() {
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

	public caf.war.STEPS_UI_TermDatesAudit.Steps_ui_termdatesaudit getSteps_ui_termdatesaudit()  {
		if (steps_ui_termdatesaudit == null) {
		    steps_ui_termdatesaudit = (caf.war.STEPS_UI_TermDatesAudit.Steps_ui_termdatesaudit)resolveExpression("#{Steps_ui_termdatesaudit}");
		}
		return steps_ui_termdatesaudit;
	}
}