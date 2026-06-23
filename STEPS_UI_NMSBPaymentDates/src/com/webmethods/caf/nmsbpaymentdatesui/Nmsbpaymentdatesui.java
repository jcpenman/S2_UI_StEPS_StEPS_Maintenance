/**
 * 
 */
package com.webmethods.caf.nmsbpaymentdatesui;

/**
 * @author BSU-Dev
 *
 */

import javax.portlet.PortletPreferences;

public class Nmsbpaymentdatesui  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private transient com.webmethods.caf.Steps_ui_nmsbpaymentdates steps_ui_nmsbpaymentdates = null;
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Nmsbpaymentdatesui() {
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

	public com.webmethods.caf.Steps_ui_nmsbpaymentdates getSteps_ui_nmsbpaymentdates()  {
		if (steps_ui_nmsbpaymentdates == null) {
		    steps_ui_nmsbpaymentdates = (com.webmethods.caf.Steps_ui_nmsbpaymentdates)resolveExpression("#{Steps_ui_nmsbpaymentdates}");
		}
		return steps_ui_nmsbpaymentdates;
	}
}