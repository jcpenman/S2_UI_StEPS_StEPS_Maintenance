/**
 * 
 */
package com.webmethods.caf.mis_reporting;

/**
 * @author Francis Lam
 *
 */

import javax.portlet.PortletPreferences;

public class Mis_reporting  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	public static final String[] PREFERENCES_NAMES = new String[] {};
	private com.webmethods.caf.Steps_ui_reports steps_ui_reports = null;
	private com.webmethods.caf.misreports.MisReportsDefaultviewView misReportsDefaultviewView = null;
	private static final String[][] MISREPORTSDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{misReportsDefaultviewView.expireWithPageFlow}", "true"},
	};
	
	/**
	 * Create new preferences bean with list of preference names
	 */
	public Mis_reporting() {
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

	public com.webmethods.caf.misreports.MisReportsDefaultviewView getMisReportsDefaultviewView()  {
		if (misReportsDefaultviewView == null) {
		    misReportsDefaultviewView = (com.webmethods.caf.misreports.MisReportsDefaultviewView)resolveExpression("#{MisReportsDefaultviewView}");
		}
	
	    resolveDataBinding(MISREPORTSDEFAULTVIEWVIEW_PROPERTY_BINDINGS, misReportsDefaultviewView, "misReportsDefaultviewView", false, false);
		return misReportsDefaultviewView;
	}
}