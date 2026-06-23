/**
 * 
 */
package caf.war.STEPS_UI_Authorise_Termdates.authorise_termdates;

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

@ManagedBean(name = "Authorise_Termdates")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Authorise_Termdates", beanType = BeanType.PORTLET)
public class Authorise_Termdates  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Authorise_Termdates() {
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
}