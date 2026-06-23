/**
 * 
 */
package com.webmethods.caf.maintaindsaallowances;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class MaintainDSAAllowances  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_maintaindsaallowances steps_ui_maintaindsaallowances = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public MaintainDSAAllowances() {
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

	public com.webmethods.caf.Steps_ui_maintaindsaallowances getSteps_ui_maintaindsaallowances()  {
		if (steps_ui_maintaindsaallowances == null) {
		    steps_ui_maintaindsaallowances = (com.webmethods.caf.Steps_ui_maintaindsaallowances)resolveExpression("#{Steps_ui_maintaindsaallowances}");
		}
		return steps_ui_maintaindsaallowances;
	}
}