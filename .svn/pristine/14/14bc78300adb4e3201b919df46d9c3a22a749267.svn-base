/**
 * 
 */
package com.webmethods.caf.contact_details;

/**
 * @author John
 *
 */

import javax.portlet.PortletPreferences;

public class Contact_details  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_heinst steps_ui_heinst = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Contact_details() {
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

	public com.webmethods.caf.Steps_ui_heinst getSteps_ui_heinst()  {
		if (steps_ui_heinst == null) {
		    steps_ui_heinst = (com.webmethods.caf.Steps_ui_heinst)resolveExpression("#{Steps_ui_heinst}");
		}
		return steps_ui_heinst;
	}
}