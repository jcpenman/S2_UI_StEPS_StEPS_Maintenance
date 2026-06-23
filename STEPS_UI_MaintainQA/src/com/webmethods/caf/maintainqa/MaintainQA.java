/**
 * 
 */
package com.webmethods.caf.maintainqa;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class MaintainQA  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_maintainqa steps_ui_maintainqa = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public MaintainQA() {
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

	public com.webmethods.caf.Steps_ui_maintainqa getSteps_ui_maintainqa()  {
		if (steps_ui_maintainqa == null) {
		    steps_ui_maintainqa = (com.webmethods.caf.Steps_ui_maintainqa)resolveExpression("#{Steps_ui_maintainqa}");
		}
		return steps_ui_maintainqa;
	}
}