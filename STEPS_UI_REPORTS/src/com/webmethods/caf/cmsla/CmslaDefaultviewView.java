/**
 * 
 */
package com.webmethods.caf.cmsla;

import java.util.LinkedHashMap;
import java.util.Map;

import javax.faces.el.ValueBinding;

import com.webmethods.caf.faces.data.ITableContentProvider;
import com.webmethods.caf.faces.data.export.CSVExportProvider;

/**
 * @author Francis Lam
 *
 */

public class CmslaDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.cmsla.Cmsla cmsla = null;
	private com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview mis_reportingdefaultviewview = null;
	private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3c_wsd.GetMIRepor3c getMIReport3c = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider applicationsProvider_cmsla = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider schemeTypesProvider_cmsla = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider allProvider_cmsla = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] { { "#{mis_reportingdefaultviewview.expireWithPageFlow}", "true" }, };
	private static final String[][] APPLICATIONSPROVIDER_CMSLA_PROPERTY_BINDINGS = new String[][] {
			{ "#{ApplicationsProvider_cmsla.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3c_wsd.Report3" },
			{ "#{ApplicationsProvider_cmsla.rowVariable}", "application" },
			{ "#{ApplicationsProvider_cmsla.array}", "#{CmslaDefaultviewView.getMIReport3c.result.applications}" }, };
	private static final String[][] SCHEMETYPESPROVIDER_CMSLA_PROPERTY_BINDINGS = new String[][] {
			{ "#{SchemeTypesProvider_cmsla.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3c_wsd.Report3" },
			{ "#{SchemeTypesProvider_cmsla.rowVariable}", "schemeType" }, { "#{SchemeTypesProvider_cmsla.array}", "#{CmslaDefaultviewView.getMIReport3c.result.schemeTypes}" }, };
	private static final String[][] ALLPROVIDER_CMSLA_PROPERTY_BINDINGS = new String[][] {
			{ "#{AllProvider_cmsla.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3c_wsd.Report3" }, { "#{AllProvider_cmsla.rowVariable}", "all" },
			{ "#{AllProvider_cmsla.array}", "#{CmslaDefaultviewView.getMIReport3c.result.all}" }, };
	private static final String[][] GETMIREPORT3C_PROPERTY_BINDINGS = new String[][] { { "#{getMIReport3c.authCredentials.requiresAuth}", "true" },
			{ "#{getMIReport3c.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_UI_Report.WSD:getMIReport3c_WSD" },
			{ "#{getMIReport3c.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getMIReport3c.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };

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

	public com.webmethods.caf.cmsla.Cmsla getCmsla() {
		if (cmsla == null) {
			cmsla = (com.webmethods.caf.cmsla.Cmsla) resolveExpression("#{Cmsla}");
		}
		return cmsla;
	}

	public com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview getMis_reportingdefaultviewview() {
		if (mis_reportingdefaultviewview == null) {
			mis_reportingdefaultviewview = (com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview) resolveExpression("#{Mis_reportingdefaultviewview}");
		}

		resolveDataBinding(MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS, mis_reportingdefaultviewview, "mis_reportingdefaultviewview", false, false);
		return mis_reportingdefaultviewview;
	}

	public String generateReportAction() {
		getGetMIReport3c().getParameters().getGetMIReport3c().setSessionCode(getMis_reportingdefaultviewview().getReportSession());
		getGetMIReport3c().getParameters().getGetMIReport3c().setSchemeType("ALL");
		getGetMIReport3c().refresh();

		getMis_reportingdefaultviewview().setShowReportPanel(true);

		// get display name for selected session
		if (getMis_reportingdefaultviewview().getReportSession().equals("ALL Sessions")) {
			getMis_reportingdefaultviewview().setTitleSessionDisplayName("All Sessions");
		} else {
			getMis_reportingdefaultviewview().setTitleSessionDisplayName(getMis_reportingdefaultviewview().getReportSession());
		}

		getMis_reportingdefaultviewview().setReportHeader("Correspondence Missing Service Level Agreement in [" + getMis_reportingdefaultviewview().getTitleSessionDisplayName()
				+ "] processing session for [all schem types]");
		getMis_reportingdefaultviewview().setShowReportFooter(true);
		getMis_reportingdefaultviewview().setShowReportHeader(true);

		return null;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3c_wsd.GetMIRepor3c getGetMIReport3c() {
		if (getMIReport3c == null) {
			getMIReport3c = (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport3c_wsd.GetMIRepor3c) resolveExpression("#{GetMIReport3c}");
		}

		resolveDataBinding(GETMIREPORT3C_PROPERTY_BINDINGS, getMIReport3c, "getMIReport3c", false, false);
		return getMIReport3c;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getApplicationsProvider_cmsla() {
		if (applicationsProvider_cmsla == null) {
			applicationsProvider_cmsla = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ApplicationsProvider_cmsla}");
		}

		resolveDataBinding(APPLICATIONSPROVIDER_CMSLA_PROPERTY_BINDINGS, applicationsProvider_cmsla, "applicationsProvider_cmsla", false, false);
		return applicationsProvider_cmsla;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getSchemeTypesProvider_cmsla() {
		if (schemeTypesProvider_cmsla == null) {
			schemeTypesProvider_cmsla = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{SchemeTypesProvider_cmsla}");
		}

		resolveDataBinding(SCHEMETYPESPROVIDER_CMSLA_PROPERTY_BINDINGS, schemeTypesProvider_cmsla, "schemeTypesProvider_cmsla", false, false);
		return schemeTypesProvider_cmsla;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getAllProvider_cmsla() {
		if (allProvider_cmsla == null) {
			allProvider_cmsla = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{AllProvider_cmsla}");
		}

		resolveDataBinding(ALLPROVIDER_CMSLA_PROPERTY_BINDINGS, allProvider_cmsla, "allProvider_cmsla", false, false);
		return allProvider_cmsla;
	}

	@SuppressWarnings("deprecation")
	public ITableContentProvider getExportProvider() {
		ITableContentProvider existingProvider = getAllProvider_cmsla();

		Map<String, ValueBinding> keys = new LinkedHashMap<String, ValueBinding>();
		keys.put(getGetMIReport3c().getResult().getHeader().getStatus(), createValueBinding("#{all.status}"));
		keys.put(getGetMIReport3c().getResult().getHeader().getDays1set(), createValueBinding("#{all.days1set}"));
		keys.put(getGetMIReport3c().getResult().getHeader().getDays2set(), createValueBinding("#{all.days2set}"));
		keys.put(getGetMIReport3c().getResult().getHeader().getDays3set(), createValueBinding("#{all.days3set}"));
		keys.put(getGetMIReport3c().getResult().getHeader().getDays4set(), createValueBinding("#{all.days4set}"));
		keys.put(getGetMIReport3c().getResult().getHeader().getDays5set(), createValueBinding("#{all.days5set}"));
		keys.put(getGetMIReport3c().getResult().getHeader().getDays6set(), createValueBinding("#{all.days6set}"));
		keys.put(getGetMIReport3c().getResult().getHeader().getDays7set(), createValueBinding("#{all.days7set}"));
		keys.put(getGetMIReport3c().getResult().getHeader().getDays8set(), createValueBinding("#{all.days8set}"));
		keys.put(getGetMIReport3c().getResult().getHeader().getDays9set(), createValueBinding("#{all.days9set}"));
		keys.put(getGetMIReport3c().getResult().getHeader().getDays10set(), createValueBinding("#{all.days10set}"));
		keys.put(getGetMIReport3c().getResult().getHeader().getDays11set(), createValueBinding("#{all.days11set}"));
		keys.put(getGetMIReport3c().getResult().getHeader().getDays12set(), createValueBinding("#{all.days12set}"));
		keys.put(getGetMIReport3c().getResult().getHeader().getDays13set(), createValueBinding("#{all.days13set}"));
		keys.put(getGetMIReport3c().getResult().getHeader().getAvgTime(), createValueBinding("#{all.avgTime}"));
		keys.put(getGetMIReport3c().getResult().getHeader().getTotal(), createValueBinding("#{all.total}"));

		return new CSVExportProvider(existingProvider, keys, "all");
	}
}