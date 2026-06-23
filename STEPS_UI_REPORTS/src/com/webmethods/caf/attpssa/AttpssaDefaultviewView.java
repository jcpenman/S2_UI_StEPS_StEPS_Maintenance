package com.webmethods.caf.attpssa;

import java.util.LinkedHashMap;
import java.util.Map;

import javax.faces.el.ValueBinding;

import com.webmethods.caf.faces.data.ITableContentProvider;
import com.webmethods.caf.faces.data.export.CSVExportProvider;
/**
 * @author Francis Lam
 *
 */

public class AttpssaDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview mis_reportingdefaultviewview = null;
	//private com.webmethods.caf.attpssa.AttpssaDefaultviewView attpssaDefaultviewView = null;
	private com.webmethods.caf.attpssa.Attpssa attpssa = null;
	private String titleCategoryDisplayName;
	private String reportSession;
	private String reportSchemeType;
	private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport1_wsd.GetMIRep1 getMIReport1 = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider applicationsProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider allProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider schemeTypesProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	
	private static final String[][] MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{mis_reportingdefaultviewview.expireWithPageFlow}", "true"},
	};
	private static final String[][] APPLICATIONSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ApplicationsProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport1_wsd.Report1"},
		{"#{ApplicationsProvider.rowVariable}", "application"},
		{"#{ApplicationsProvider.array}", "#{AttpssaDefaultviewView.getMIReport1.result.applications}"},
	};
	private static final String[][] ALLPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{AllProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport1_wsd.Report1"},
		{"#{AllProvider.rowVariable}", "all"},
		{"#{AllProvider.array}", "#{AttpssaDefaultviewView.getMIReport1.result.all}"},
	};
	private static final String[][] SCHEMETYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{SchemeTypesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport1_wsd.Report1"},
		{"#{SchemeTypesProvider.rowVariable}", "schemeType"},
		{"#{SchemeTypesProvider.array}", "#{AttpssaDefaultviewView.getMIReport1.result.schemeTypes}"},
	};
	private static final String[][] GETMIREPORT1_PROPERTY_BINDINGS = new String[][] {
		{"#{getMIReport1.authCredentials.requiresAuth}", "true"},
		{"#{getMIReport1.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_UI_Report.WSD:getMIReport1_WSD"},
		{"#{getMIReport1.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getMIReport1.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	
	/*********************************************************************************************************************************
	private static final String[][] GETSCHEMELIST_PROPERTY_BINDINGS = new String[][] {
		{"#{GetSchemeList.authCredentials.requiresAuth}", "true"},
	};
	private static final String[][] SCHEMEDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{schemeDDProvider.rowVariable}", "schemeDD"},
		{"#{schemeDDProvider.valueBinding}", "#{schemeDD.value}"},
		{"#{schemeDDProvider.labelBinding}", "#{schemeDD.label}"},
		{"#{schemeDDProvider.array}", "#{AttpssaDefaultviewView.getSchemeList.result.schemeDD}"},
	};
	private static final String[][] GENERATEREPORTACTION_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] ATTPSSADEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{attpssaDefaultviewView.expireWithPageFlow}", "true"},
	};
	private static final String[][] SCHEME_X0020_TYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{Scheme_x0020_TypesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport1_wsd.Report1"},
		{"#{Scheme_x0020_TypesProvider.rowVariable}", "scheme_x0020_Type"},
		{"#{Scheme_x0020_TypesProvider.array}", "#{AttpssaDefaultviewView.getMIReport1.result.scheme_x0020_Types}"},
	};

	 ******************************************************************************************************************************/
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

	public String getReportSession() {
		return reportSession;
	}

	public void setReportSession(String reportSession) {
		this.reportSession = reportSession;
	}

	public String getReportSchemeType() {
		return reportSchemeType;
	}

	public void setReportSchemeType(String reportSchemeType) {
		this.reportSchemeType = reportSchemeType;
	}

	public com.webmethods.caf.attpssa.Attpssa getAttpssa() {
		if (attpssa == null) {
			attpssa = (com.webmethods.caf.attpssa.Attpssa) resolveExpression("#{Attpssa}");
		}
		return attpssa;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport1_wsd.GetMIRep1 getGetMIReport1() {
		if (getMIReport1 == null) {
			getMIReport1 = (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport1_wsd.GetMIRep1) resolveExpression("#{GetMIReport1}");
		}

		resolveDataBinding(GETMIREPORT1_PROPERTY_BINDINGS, getMIReport1, "getMIReport1", false, false);
		return getMIReport1;
	}

	public String getTitleCategoryDisplayName() {
		return titleCategoryDisplayName;
	}

	public void setTitleCategoryDisplayName(String titleCategoryDisplayName) {
		this.titleCategoryDisplayName = titleCategoryDisplayName;
	}

	public String generateReportAction() {
		getGetMIReport1().getParameters().getGetMIReport1().setSchemeType(getReportSchemeType());
		getGetMIReport1().getParameters().getGetMIReport1().setSessionCode(getReportSession());
		getGetMIReport1().refresh();
		getMis_reportingdefaultviewview().setShowReportPanel(true);

		// get display name for selected Category
		if (getReportSchemeType().equals("ALL")) {
			setTitleCategoryDisplayName("All Scheme Types");
		} else {
			for (int i = 0; i < getMis_reportingdefaultviewview().getGetSchemeList().getResult().getSchemeDD().length; i++) {
				if (getMis_reportingdefaultviewview().getGetSchemeList().getResult().getSchemeDD()[i].getValue().equals(getReportSchemeType())) {
					setTitleCategoryDisplayName(getMis_reportingdefaultviewview().getGetSchemeList().getResult().getSchemeDD()[i].getLabel());
				}
			}
		}

		getMis_reportingdefaultviewview().setReportHeader(
				"Average Time Taken to Process Student Support Applications in [" + getReportSession() + "] processing session for [" + getTitleCategoryDisplayName() + "]");
		getMis_reportingdefaultviewview().setShowReportFooter(true);
		getMis_reportingdefaultviewview().setShowReportHeader(true);

		return null;
	}

	public com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview getMis_reportingdefaultviewview() {
		if (mis_reportingdefaultviewview == null) {
			mis_reportingdefaultviewview = (com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview) resolveExpression("#{Mis_reportingdefaultviewview}");
		}

		resolveDataBinding(MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS, mis_reportingdefaultviewview, "mis_reportingdefaultviewview", false, false);
		return mis_reportingdefaultviewview;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getApplicationsProvider() {
		if (applicationsProvider == null) {
			applicationsProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ApplicationsProvider}");
		}

		resolveDataBinding(APPLICATIONSPROVIDER_PROPERTY_BINDINGS, applicationsProvider, "applicationsProvider", false, false);
		return applicationsProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getAllProvider() {
		if (allProvider == null) {
			allProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{AllProvider}");
		}

		resolveDataBinding(ALLPROVIDER_PROPERTY_BINDINGS, allProvider, "allProvider", false, false);
		return allProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getSchemeTypesProvider() {
		if (schemeTypesProvider == null) {
			schemeTypesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{SchemeTypesProvider}");
		}

		resolveDataBinding(SCHEMETYPESPROVIDER_PROPERTY_BINDINGS, schemeTypesProvider, "schemeTypesProvider", false, false);
		return schemeTypesProvider;
	}

	@SuppressWarnings("deprecation")
	public ITableContentProvider getExportProvider() {
		ITableContentProvider existingProvider = getAllProvider();

		Map<String, ValueBinding> keys = new LinkedHashMap<String, ValueBinding>();
		keys.put(getGetMIReport1().getResult().getHeader().getStatus(), createValueBinding("#{all.status}"));
		keys.put(getGetMIReport1().getResult().getHeader().getApr(), createValueBinding("#{all.apr}"));
		keys.put(getGetMIReport1().getResult().getHeader().getMay(), createValueBinding("#{all.may}"));
		keys.put(getGetMIReport1().getResult().getHeader().getJun(), createValueBinding("#{all.jun}"));
		keys.put(getGetMIReport1().getResult().getHeader().getQtr1(), createValueBinding("#{all.qtr1}"));
		keys.put(getGetMIReport1().getResult().getHeader().getJul(), createValueBinding("#{all.jul}"));
		keys.put(getGetMIReport1().getResult().getHeader().getAug(), createValueBinding("#{all.aug}"));
		keys.put(getGetMIReport1().getResult().getHeader().getSep(), createValueBinding("#{all.sep}"));
		keys.put(getGetMIReport1().getResult().getHeader().getQtr2(), createValueBinding("#{all.qtr2}"));
		keys.put(getGetMIReport1().getResult().getHeader().getOct(), createValueBinding("#{all.oct}"));
		keys.put(getGetMIReport1().getResult().getHeader().getNov(), createValueBinding("#{all.nov}"));
		keys.put(getGetMIReport1().getResult().getHeader().getDec(), createValueBinding("#{all.dec}"));
		keys.put(getGetMIReport1().getResult().getHeader().getQtr3(), createValueBinding("#{all.qtr3}"));
		keys.put(getGetMIReport1().getResult().getHeader().getJan2(), createValueBinding("#{all.jan2}"));
		keys.put(getGetMIReport1().getResult().getHeader().getFeb2(), createValueBinding("#{all.feb2}"));
		keys.put(getGetMIReport1().getResult().getHeader().getMar2(), createValueBinding("#{all.mar2}"));
		keys.put(getGetMIReport1().getResult().getHeader().getQtr4(), createValueBinding("#{all.qtr4}"));
		keys.put(getGetMIReport1().getResult().getHeader().getApr2(), createValueBinding("#{all.apr2}"));
		keys.put(getGetMIReport1().getResult().getHeader().getMay2(), createValueBinding("#{all.may2}"));
		keys.put(getGetMIReport1().getResult().getHeader().getJun2(), createValueBinding("#{all.jun2}"));
		keys.put(getGetMIReport1().getResult().getHeader().getQtr5(), createValueBinding("#{all.qtr5}"));
		keys.put(getGetMIReport1().getResult().getHeader().getTotal(), createValueBinding("#{all.total}"));
		return new CSVExportProvider(existingProvider, keys, "all");
	}

}