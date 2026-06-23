/**
 * 
 */
package com.webmethods.caf.steps_ui_ed8failedrecord;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class Steps_ui_ed8failedrecord  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_ed8failedrecords steps_ui_ed8failedrecords = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Steps_ui_ed8failedrecord() {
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

	public com.webmethods.caf.Steps_ui_ed8failedrecords getSteps_ui_ed8failedrecords()  {
		if (steps_ui_ed8failedrecords == null) {
		    steps_ui_ed8failedrecords = (com.webmethods.caf.Steps_ui_ed8failedrecords)resolveExpression("#{Steps_ui_ed8failedrecords}");
		}
		return steps_ui_ed8failedrecords;
	}
}