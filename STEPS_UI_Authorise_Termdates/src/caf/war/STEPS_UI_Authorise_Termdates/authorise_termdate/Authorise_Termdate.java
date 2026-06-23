/**
 * 
 */
package caf.war.STEPS_UI_Authorise_Termdates.authorise_termdate;

/**
 * @author BSU-dev
 *
 */

import javax.portlet.PortletPreferences;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "Authorise_Termdate")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Authorise_Termdate", beanType = BeanType.PORTLET)
public class Authorise_Termdate  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private transient caf.war.STEPS_UI_Authorise_Termdates.Steps_ui_authorise_termdates steps_ui_authorise_termdates = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Authorise_Termdate() {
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

	public caf.war.STEPS_UI_Authorise_Termdates.Steps_ui_authorise_termdates getSteps_ui_authorise_termdates()  {
		if (steps_ui_authorise_termdates == null) {
		    steps_ui_authorise_termdates = (caf.war.STEPS_UI_Authorise_Termdates.Steps_ui_authorise_termdates)resolveExpression("#{Steps_ui_authorise_termdates}");
		}
		return steps_ui_authorise_termdates;
	}
}