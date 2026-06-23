/**
 * 
 */
package com.webmethods.caf.misreports;

/**
 * @author Francis Lam
 *
 */

import javax.portlet.PortletPreferences;

public class MisReports  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_reports steps_ui_reports = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public MisReports() {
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

	public com.webmethods.caf.Steps_ui_reports getSteps_ui_reports()  {
		if (steps_ui_reports == null) {
		    steps_ui_reports = (com.webmethods.caf.Steps_ui_reports)resolveExpression("#{Steps_ui_reports}");
		}
		return steps_ui_reports;
	}
}