/**
 * 
 */
package com.webmethods.caf.attpsc2b;

import java.util.LinkedHashMap;
import java.util.Map;

import javax.faces.el.ValueBinding;

import com.webmethods.caf.faces.data.ITableContentProvider;
import com.webmethods.caf.faces.data.export.CSVExportProvider;

/**
 * @author Francis Lam
 *
 */

public class Attpsc2bDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.attpsc2b.Attpsc2b attpsc2b = null;
	private com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview mis_reportingdefaultviewview = null;
	private String reportSchemeType;
	private String reportSession;
	private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd.GetMIRep2b getMIReport2b = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider allProvider_attpsc2b = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider schemeTypesProvider_attpsc2b = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider correspondenceProvider_attpsc2b = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] { { "#{mis_reportingdefaultviewview.expireWithPageFlow}", "true" }, };

	private static final String[][] ALLPROVIDER_ATTPSC2B_PROPERTY_BINDINGS = new String[][] {
			{ "#{AllProvider_attpsc2b.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd.Report1" }, { "#{AllProvider_attpsc2b.rowVariable}", "all" },
			{ "#{AllProvider_attpsc2b.array}", "#{Attpsc2bDefaultviewView.getMIReport2b.result.all}" }, };
	private static final String[][] SCHEMETYPESPROVIDER_ATTPSC2B_PROPERTY_BINDINGS = new String[][] {
			{ "#{SchemeTypesProvider_attpsc2b.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd.Report1" },
			{ "#{SchemeTypesProvider_attpsc2b.rowVariable}", "schemeType" },
			{ "#{SchemeTypesProvider_attpsc2b.array}", "#{Attpsc2bDefaultviewView.getMIReport2b.result.schemeTypes}" }, };
	private static final String[][] CORRESPONDENCEPROVIDER_ATTPSC2B_PROPERTY_BINDINGS = new String[][] {
			{ "#{CorrespondenceProvider_attpsc2b.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd.Report1" },
			{ "#{CorrespondenceProvider_attpsc2b.rowVariable}", "correspondence" },
			{ "#{CorrespondenceProvider_attpsc2b.array}", "#{Attpsc2bDefaultviewView.getMIReport2b.result.correspondence}" }, };
	private static final String[][] GETMIREPORT2B_PROPERTY_BINDINGS = new String[][] { { "#{getMIReport2b.authCredentials.requiresAuth}", "true" },
			{ "#{getMIReport2b.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_UI_Report.WSD:getMIReport2b_WSD" },
			{ "#{getMIReport2b.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getMIReport2b.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };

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

	public com.webmethods.caf.attpsc2b.Attpsc2b getAttpsc2b() {
		if (attpsc2b == null) {
			attpsc2b = (com.webmethods.caf.attpsc2b.Attpsc2b) resolveExpression("#{Attpsc2b}");
		}
		return attpsc2b;
	}

	public com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview getMis_reportingdefaultviewview() {
		if (mis_reportingdefaultviewview == null) {
			mis_reportingdefaultviewview = (com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview) resolveExpression("#{Mis_reportingdefaultviewview}");
		}

		resolveDataBinding(MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS, mis_reportingdefaultviewview, "mis_reportingdefaultviewview", false, false);
		return mis_reportingdefaultviewview;
	}

	public String generateReportAction() {
		getGetMIReport2b().getParameters().getGetMIReport2b().setSchemeType(getReportSchemeType());
		getGetMIReport2b().getParameters().getGetMIReport2b().setSessionCode(getReportSession());
		getGetMIReport2b().refresh();

		getMis_reportingdefaultviewview().setShowReportPanel(true);

		// get display name for selected scheme
		if (getReportSchemeType().equals("ALL")) {
			getMis_reportingdefaultviewview().setTitleSchemeDisplayName("All Scheme Types");
		} else {
			for (int i = 0; i < getMis_reportingdefaultviewview().getGetSchemeList().getResult().getSchemeDD().length; i++) {
				if (getMis_reportingdefaultviewview().getGetSchemeList().getResult().getSchemeDD()[i].getValue().equals(getReportSchemeType())) {
					getMis_reportingdefaultviewview().setTitleSchemeDisplayName(getMis_reportingdefaultviewview().getGetSchemeList().getResult().getSchemeDD()[i].getLabel());
				}
			}
		}

		getMis_reportingdefaultviewview().setReportHeader("Average Time Taken to Process Student Correspondence in [" + getReportSession() + "] processing session for ["
				+ getMis_reportingdefaultviewview().getTitleSchemeDisplayName() + "]");
		getMis_reportingdefaultviewview().setShowReportFooter(true);
		getMis_reportingdefaultviewview().setShowReportHeader(true);

		return null;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd.GetMIRep2b getGetMIReport2b() {
		if (getMIReport2b == null) {
			getMIReport2b = (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2b_wsd.GetMIRep2b) resolveExpression("#{GetMIReport2b}");
		}

		resolveDataBinding(GETMIREPORT2B_PROPERTY_BINDINGS, getMIReport2b, "getMIReport2b", false, false);
		return getMIReport2b;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getAllProvider_attpsc2b() {
		if (allProvider_attpsc2b == null) {
			allProvider_attpsc2b = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{AllProvider_attpsc2b}");
		}

		resolveDataBinding(ALLPROVIDER_ATTPSC2B_PROPERTY_BINDINGS, allProvider_attpsc2b, "allProvider_attpsc2b", false, false);
		return allProvider_attpsc2b;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getSchemeTypesProvider_attpsc2b() {
		if (schemeTypesProvider_attpsc2b == null) {
			schemeTypesProvider_attpsc2b = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{SchemeTypesProvider_attpsc2b}");
		}

		resolveDataBinding(SCHEMETYPESPROVIDER_ATTPSC2B_PROPERTY_BINDINGS, schemeTypesProvider_attpsc2b, "schemeTypesProvider_attpsc2b", false, false);
		return schemeTypesProvider_attpsc2b;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getCorrespondenceProvider_attpsc2b() {
		if (correspondenceProvider_attpsc2b == null) {
			correspondenceProvider_attpsc2b = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{CorrespondenceProvider_attpsc2b}");
		}

		resolveDataBinding(CORRESPONDENCEPROVIDER_ATTPSC2B_PROPERTY_BINDINGS, correspondenceProvider_attpsc2b, "correspondenceProvider_attpsc2b", false, false);
		return correspondenceProvider_attpsc2b;
	}

	@SuppressWarnings("deprecation")
	public ITableContentProvider getExportProvider() {
		ITableContentProvider existingProvider = getAllProvider_attpsc2b();

		Map<String, ValueBinding> keys = new LinkedHashMap<String, ValueBinding>();
		keys.put(getGetMIReport2b().getResult().getHeader().getStatus(), createValueBinding("#{all.status}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getApr(), createValueBinding("#{all.apr}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getMay(), createValueBinding("#{all.may}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getJun(), createValueBinding("#{all.jun}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getQtr1(), createValueBinding("#{all.qtr1}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getJul(), createValueBinding("#{all.jul}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getAug(), createValueBinding("#{all.aug}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getSep(), createValueBinding("#{all.sep}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getQtr2(), createValueBinding("#{all.qtr2}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getOct(), createValueBinding("#{all.oct}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getNov(), createValueBinding("#{all.nov}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getDec(), createValueBinding("#{all.dec}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getQtr3(), createValueBinding("#{all.qtr3}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getJan2(), createValueBinding("#{all.jan2}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getFeb2(), createValueBinding("#{all.feb2}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getMar2(), createValueBinding("#{all.mar2}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getQtr4(), createValueBinding("#{all.qtr4}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getApr2(), createValueBinding("#{all.apr2}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getMay2(), createValueBinding("#{all.may2}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getJun2(), createValueBinding("#{all.jun2}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getQtr5(), createValueBinding("#{all.qtr5}"));
		keys.put(getGetMIReport2b().getResult().getHeader().getTotal(), createValueBinding("#{all.total}"));
		return new CSVExportProvider(existingProvider, keys, "all");
	}
}