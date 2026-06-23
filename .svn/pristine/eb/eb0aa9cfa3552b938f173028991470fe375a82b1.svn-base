/**
 * 
 */
package com.webmethods.caf.ttpact;

import java.util.LinkedHashMap;
import java.util.Map;

import javax.faces.el.ValueBinding;

import com.webmethods.caf.faces.data.ITableContentProvider;
import com.webmethods.caf.faces.data.export.CSVExportProvider;

/**
 * @author Francis Lam
 *
 */

public class TtpactDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.ttpact.Ttpact ttpact = null;
	private com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview mis_reportingdefaultviewview = null;
	private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport5_wsd.GetMIRep5 getMIReport5 = null;
	private String reportSession;
	private String reportSchemeType;
	private String reportCategory;
	private String reportTeam;
	private String titleTeamDisplayName;
	private String titleSessionDisplayName;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider allProvider_ttpact = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] { { "#{mis_reportingdefaultviewview.expireWithPageFlow}", "true" }, };

	private static final String[][] ALLPROVIDER_TTPACT_PROPERTY_BINDINGS = new String[][] {
			{ "#{AllProvider_ttpact.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport5_wsd.Report5" }, { "#{AllProvider_ttpact.rowVariable}", "all" },
			{ "#{AllProvider_ttpact.array}", "#{TtpactDefaultviewView.getMIReport5.result.all}" }, };
	private static final String[][] GETMIREPORT5_PROPERTY_BINDINGS = new String[][] { { "#{getMIReport5.authCredentials.requiresAuth}", "true" },
			{ "#{getMIReport5.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_UI_Report.WSD:getMIReport5_WSD" },
			{ "#{getMIReport5.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getMIReport5.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };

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

	public String getReportCategory() {
		return reportCategory;
	}

	public void setReportCategory(String reportCategory) {
		this.reportCategory = reportCategory;
	}

	public String getReportTeam() {
		return reportTeam;
	}

	public void setReportTeam(String reportTeam) {
		this.reportTeam = reportTeam;
	}

	public String getTitleTeamDisplayName() {
		return titleTeamDisplayName;
	}

	public void setTitleTeamDisplayName(String titleTeamDisplayName) {
		this.titleTeamDisplayName = titleTeamDisplayName;
	}

	public String getTitleSessionDisplayName() {
		return titleSessionDisplayName;
	}

	public void setTitleSessionDisplayName(String titleSessionDisplayName) {
		this.titleSessionDisplayName = titleSessionDisplayName;
	}

	public com.webmethods.caf.ttpact.Ttpact getTtpact() {
		if (ttpact == null) {
			ttpact = (com.webmethods.caf.ttpact.Ttpact) resolveExpression("#{Ttpact}");
		}
		return ttpact;
	}

	public com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview getMis_reportingdefaultviewview() {
		if (mis_reportingdefaultviewview == null) {
			mis_reportingdefaultviewview = (com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview) resolveExpression("#{Mis_reportingdefaultviewview}");
		}

		resolveDataBinding(MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS, mis_reportingdefaultviewview, "mis_reportingdefaultviewview", false, false);
		return mis_reportingdefaultviewview;
	}

	public String generateReportAction() {
		getGetMIReport5().getParameters().getGetMIReport5().setCategory(getReportCategory());
		getGetMIReport5().getParameters().getGetMIReport5().setSchemeType(getReportSchemeType());
		getGetMIReport5().getParameters().getGetMIReport5().setSessionCode(getReportSession());
		getGetMIReport5().getParameters().getGetMIReport5().setTeam(getReportTeam());
		getGetMIReport5().refresh();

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
		// get display name for selected Category
		if (getReportCategory().equals("ALL")) {
			getMis_reportingdefaultviewview().setTitleCategoryDisplayName("All categories");
		} else {
			for (int i = 0; i < getMis_reportingdefaultviewview().getGetCategoriesAllAppendedList().getResult().getAllAppendedCategories().length; i++) {
				if (getMis_reportingdefaultviewview().getGetCategoriesAllAppendedList().getResult().getAllAppendedCategories()[i].getCategoryName().equals(getReportCategory())) {
					getMis_reportingdefaultviewview().setTitleCategoryDisplayName(
							getMis_reportingdefaultviewview().getGetCategoriesAllAppendedList().getResult().getAllAppendedCategories()[i].getCategoryNameDisplayLabel());
				}
			}
		}
		// get display name for selected Team
		if (getReportCategory().equals("ALL")) {
			setTitleTeamDisplayName("All Teams");

		} else {
			setTitleTeamDisplayName(getReportTeam());
		}
		// get display name for selected Session
		if (getReportCategory().equals("ALL")) {
			setTitleSessionDisplayName("All Sessions");
		} else {
			setTitleSessionDisplayName(getReportSession());
		}
		getMis_reportingdefaultviewview().setReportHeader(
				"Days Taken to Process Applications and Correspondence Tasks in [" + getTitleSessionDisplayName() + "] processing session for [Team " + getTitleTeamDisplayName()
						+ "], [" + getMis_reportingdefaultviewview().getTitleCategoryDisplayName() + "], [" + getMis_reportingdefaultviewview().getTitleSchemeDisplayName() + "]");
		getMis_reportingdefaultviewview().setShowReportFooter(true);
		getMis_reportingdefaultviewview().setShowReportHeader(true);

		return null;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport5_wsd.GetMIRep5 getGetMIReport5() {
		if (getMIReport5 == null) {
			getMIReport5 = (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport5_wsd.GetMIRep5) resolveExpression("#{GetMIReport5}");
		}

		resolveDataBinding(GETMIREPORT5_PROPERTY_BINDINGS, getMIReport5, "getMIReport5", false, false);
		return getMIReport5;
	}

	@SuppressWarnings("deprecation")
	public ITableContentProvider getExportProvider() {
		ITableContentProvider existingProvider = getAllProvider_ttpact();

		Map<String, ValueBinding> keys = new LinkedHashMap<String, ValueBinding>();
		keys.put(getGetMIReport5().getResult().getHeader().getStatus(), createValueBinding("#{all.status}"));
		keys.put(getGetMIReport5().getResult().getHeader().getNOAP(), createValueBinding("#{all.NOAP}"));
		keys.put(getGetMIReport5().getResult().getHeader().getPTCS(), createValueBinding("#{all.PTCS}"));
		keys.put(getGetMIReport5().getResult().getHeader().getNOCP(), createValueBinding("#{all.NOCP}"));
		keys.put(getGetMIReport5().getResult().getHeader().getPTCSC(), createValueBinding("#{all.PTCSC}"));

		return new CSVExportProvider(existingProvider, keys, "all");
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getAllProvider_ttpact() {
		if (allProvider_ttpact == null) {
			allProvider_ttpact = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{AllProvider_ttpact}");
		}

		resolveDataBinding(ALLPROVIDER_TTPACT_PROPERTY_BINDINGS, allProvider_ttpact, "allProvider_ttpact", false, false);
		return allProvider_ttpact;
	}

}