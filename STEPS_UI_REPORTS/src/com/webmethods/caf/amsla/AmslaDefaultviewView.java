/**
 * 
 */
package com.webmethods.caf.amsla;

import java.util.LinkedHashMap;
import java.util.Map;

import javax.faces.el.ValueBinding;

import com.webmethods.caf.faces.data.ITableContentProvider;
import com.webmethods.caf.faces.data.export.CSVExportProvider;

/**
 * @author Francis Lam
 *
 */

public class AmslaDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.amsla.Amsla amsla = null;
	private com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview mis_reportingdefaultviewview = null;
	private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd.GetMIRepor3a getMIReport3a = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider applicationsProvider_amsla = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider schemeTypesProvider_amsla = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider allProvider_amsla = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] { { "#{mis_reportingdefaultviewview.expireWithPageFlow}", "true" }, };
	private static final String[][] APPLICATIONSPROVIDER_AMSLA_PROPERTY_BINDINGS = new String[][] {
			{ "#{ApplicationsProvider_amsla.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd.Report3" },
			{ "#{ApplicationsProvider_amsla.rowVariable}", "application" },
			{ "#{ApplicationsProvider_amsla.array}", "#{AmslaDefaultviewView.getMIReport3a.result.applications}" }, };
	private static final String[][] SCHEMETYPESPROVIDER_AMSLA_PROPERTY_BINDINGS = new String[][] {
			{ "#{SchemeTypesProvider_amsla.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd.Report3" },
			{ "#{SchemeTypesProvider_amsla.rowVariable}", "schemeType" }, { "#{SchemeTypesProvider_amsla.array}", "#{AmslaDefaultviewView.getMIReport3a.result.schemeTypes}" }, };
	private static final String[][] ALLPROVIDER_AMSLA_PROPERTY_BINDINGS = new String[][] {
			{ "#{AllProvider_amsla.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd.Report3" }, { "#{AllProvider_amsla.rowVariable}", "all" },
			{ "#{AllProvider_amsla.array}", "#{AmslaDefaultviewView.getMIReport3a.result.all}" }, };
	private static final String[][] GETMIREPORT3A_PROPERTY_BINDINGS = new String[][] { { "#{getMIReport3a.authCredentials.requiresAuth}", "true" },
			{ "#{getMIReport3a.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getMIReport3a.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getMIReport3a.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_UI_Report.WSD:getMIReport3a_WSD" }, };

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.amsla.Amsla getAmsla() {
		if (amsla == null) {
			amsla = (com.webmethods.caf.amsla.Amsla) resolveExpression("#{Amsla}");
		}
		return amsla;
	}

	public com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview getMis_reportingdefaultviewview() {
		if (mis_reportingdefaultviewview == null) {
			mis_reportingdefaultviewview = (com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview) resolveExpression("#{Mis_reportingdefaultviewview}");
		}

		resolveDataBinding(MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS, mis_reportingdefaultviewview, "mis_reportingdefaultviewview", false, false);
		return mis_reportingdefaultviewview;
	}
	
	public com.webmethods.caf.faces.data.object.ListTableContentProvider getApplicationsProvider_amsla() {
		if (applicationsProvider_amsla == null) {
			applicationsProvider_amsla = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ApplicationsProvider_amsla}");
		}

		resolveDataBinding(APPLICATIONSPROVIDER_AMSLA_PROPERTY_BINDINGS, applicationsProvider_amsla, "applicationsProvider_amsla", false, false);
		return applicationsProvider_amsla;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getSchemeTypesProvider_amsla() {
		if (schemeTypesProvider_amsla == null) {
			schemeTypesProvider_amsla = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{SchemeTypesProvider_amsla}");
		}

		resolveDataBinding(SCHEMETYPESPROVIDER_AMSLA_PROPERTY_BINDINGS, schemeTypesProvider_amsla, "schemeTypesProvider_amsla", false, false);
		return schemeTypesProvider_amsla;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getAllProvider_amsla() {
		if (allProvider_amsla == null) {
			allProvider_amsla = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{AllProvider_amsla}");
		}

		resolveDataBinding(ALLPROVIDER_AMSLA_PROPERTY_BINDINGS, allProvider_amsla, "allProvider_amsla", false, false);
		return allProvider_amsla;
	}
	
	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd.GetMIRepor3a getGetMIReport3a() {
		if (getMIReport3a == null) {
			getMIReport3a = (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3a_wsd.GetMIRepor3a) resolveExpression("#{GetMIReport3a}");
		}

		resolveDataBinding(GETMIREPORT3A_PROPERTY_BINDINGS, getMIReport3a, "getMIReport3a", false, false);
		return getMIReport3a;
	}



	public String generateReportAction() {
		getGetMIReport3a().getParameters().getGetMIReport3a().setSessionCode(getMis_reportingdefaultviewview().getReportSession());
		getGetMIReport3a().getParameters().getGetMIReport3a().setSchemeType("ALL");
		getGetMIReport3a().refresh();

		getMis_reportingdefaultviewview().setShowReportPanel(true);

		// get display name for selected session
		if (getMis_reportingdefaultviewview().getReportSession().equals("ALL Sessions")) {
			getMis_reportingdefaultviewview().setTitleSessionDisplayName("All Sessions");
		} else {
			getMis_reportingdefaultviewview().setTitleSessionDisplayName(getMis_reportingdefaultviewview().getReportSession());
		}

		getMis_reportingdefaultviewview().setReportHeader("Applications Missing Service Level Agreement in [" + getMis_reportingdefaultviewview().getTitleSessionDisplayName()
				+ "] processing session for [all scheme types]");
		getMis_reportingdefaultviewview().setShowReportFooter(true);
		getMis_reportingdefaultviewview().setShowReportHeader(true);

		return null;
	}


	@SuppressWarnings("deprecation")
	public ITableContentProvider getExportProvider() {
		ITableContentProvider existingProvider = getAllProvider_amsla();

		Map<String, ValueBinding> keys = new LinkedHashMap<String, ValueBinding>();
		keys.put(getGetMIReport3a().getResult().getHeader().getStatus(), createValueBinding("#{all.status}"));
		keys.put(getGetMIReport3a().getResult().getHeader().getDays1set(), createValueBinding("#{all.days1set}"));
		keys.put(getGetMIReport3a().getResult().getHeader().getDays2set(), createValueBinding("#{all.days2set}"));
		keys.put(getGetMIReport3a().getResult().getHeader().getDays3set(), createValueBinding("#{all.days3set}"));
		keys.put(getGetMIReport3a().getResult().getHeader().getDays4set(), createValueBinding("#{all.days4set}"));
		keys.put(getGetMIReport3a().getResult().getHeader().getDays5set(), createValueBinding("#{all.days5set}"));
		keys.put(getGetMIReport3a().getResult().getHeader().getDays6set(), createValueBinding("#{all.days6set}"));
		keys.put(getGetMIReport3a().getResult().getHeader().getDays7set(), createValueBinding("#{all.days7set}"));
		keys.put(getGetMIReport3a().getResult().getHeader().getDays8set(), createValueBinding("#{all.days8set}"));
		keys.put(getGetMIReport3a().getResult().getHeader().getDays9set(), createValueBinding("#{all.days9set}"));
		keys.put(getGetMIReport3a().getResult().getHeader().getDays10set(), createValueBinding("#{all.days10set}"));
		keys.put(getGetMIReport3a().getResult().getHeader().getDays11set(), createValueBinding("#{all.days11set}"));
		keys.put(getGetMIReport3a().getResult().getHeader().getDays12set(), createValueBinding("#{all.days12set}"));
		keys.put(getGetMIReport3a().getResult().getHeader().getDays13set(), createValueBinding("#{all.days13set}"));
		keys.put(getGetMIReport3a().getResult().getHeader().getAvgTime(), createValueBinding("#{all.avgTime}"));
		keys.put(getGetMIReport3a().getResult().getHeader().getTotal(), createValueBinding("#{all.total}"));

		return new CSVExportProvider(existingProvider, keys, "all");
	}

}