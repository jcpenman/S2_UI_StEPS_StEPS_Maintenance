/**
 * 
 */
package com.webmethods.caf.oapsla_report;

/**
 * @author Francis Lam
 *
 */

import java.io.Serializable;

import javax.portlet.PortletPreferences;

public class Oapsla_report  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean implements Serializable{

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_reports steps_ui_reports = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider sessionCodesProvider = null;
	private static final String[][] SESSIONCODESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{sessionCodesProvider.rowVariable}", "sessionCode"},
		{"#{sessionCodesProvider.valueBinding}", "#{sessionCode}"},
		{"#{sessionCodesProvider.labelBinding}", "#{sessionCode}"},
		{"#{sessionCodesProvider.array}", "#{Mis_reportingdefaultviewview.getSessionCodeList.result.sessionCodes}"},
	};
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Oapsla_report() {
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

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getSessionCodesProvider()  {
		if (sessionCodesProvider == null) {
		    sessionCodesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{SessionCodesProvider}");
		}
	
	    resolveDataBinding(SESSIONCODESPROVIDER_PROPERTY_BINDINGS, sessionCodesProvider, "sessionCodesProvider", false, false);
		return sessionCodesProvider;
	}
}