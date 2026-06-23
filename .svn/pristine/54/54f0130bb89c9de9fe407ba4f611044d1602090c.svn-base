/**
 * 
 */
package com.webmethods.caf.maintainnominee;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class MaintainNominee  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_maintainnominee steps_ui_maintainnominee = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public MaintainNominee() {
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

	public com.webmethods.caf.Steps_ui_maintainnominee getSteps_ui_maintainnominee()  {
		if (steps_ui_maintainnominee == null) {
		    steps_ui_maintainnominee = (com.webmethods.caf.Steps_ui_maintainnominee)resolveExpression("#{Steps_ui_maintainnominee}");
		}
		return steps_ui_maintainnominee;
	}
}