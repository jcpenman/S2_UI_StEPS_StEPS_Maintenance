package com.webmethods.caf.mis_reporting;


import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import javax.naming.Context;
import javax.naming.InitialContext;

/**
 * @author Francis Lam
 *
 */

public class Mis_reportingdefaultviewview  extends   com.webmethods.caf.faces.bean.BasePageBean implements Serializable{

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	// THESE ARE USED ELSEWHERE DO NOT DELETE
	private com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview mis_reportingdefaultviewview = null;
	//private com.webmethods.caf.misreports.MisReportsDefaultviewView misReportsDefaultviewView = null;
	private com.webmethods.caf.mis_reporting.Mis_reporting mis_reporting = null;

	private String currentView = null;
	private boolean showReportPanel;
	private String taskEngineEndpointAddress;
	private String taskEnginePassword;
	private String taskEngineUserName;
	private String titleCategoryDisplayName;
	private String titleSchemeDisplayName;
	private String titleTeamDisplayName;
	private String titleWorkQDisplayName;
	private String titleSessionDisplayName;
	private String reportSession;
	private String reportSchemeType;
	private String reportCategory;
	private String reportTeam;
	private String reportWorkqueue;
	public String reportHeader;
	public String reportFooter;
	public boolean showReportHeader;
	public boolean showReportFooter;
	public boolean showReportFooterBack;
	private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getsessioncodelistwsd.GetSessionCodeList1 getSessionCodeList = null;
	private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getschemelist_wsd.GetSchemeLis getSchemeList = null;
	private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getteamlist_wsd.GetTeamLis getTeamList = null;
	private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getreportworkqlist_wsd.GetReportWorkQLis getReportWorkQList = null;
	private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesallappendedlist_wsd.GetCategoriesAllAppendedLis getCategoriesAllAppendedList = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider sessionCodesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider allAppendedCategoriesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider schemeDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider teamsProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider workQueuesProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] SESSIONCODESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{SessionCodesProvider.rowVariable}", "sessionCode"},
		{"#{SessionCodesProvider.valueBinding}", "#{sessionCode}"},
		{"#{SessionCodesProvider.labelBinding}", "#{sessionCode}"},
		{"#{SessionCodesProvider.array}", "#{Mis_reportingdefaultviewview.getSessionCodeList.result.sessionCodes}"},
	};
	private static final String[][] ALLAPPENDEDCATEGORIESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{allAppendedCategoriesProvider.rowVariable}", "allAppendedCategorie"},
		{"#{allAppendedCategoriesProvider.valueBinding}", "#{allAppendedCategorie.categoryName}"},
		{"#{allAppendedCategoriesProvider.labelBinding}", "#{allAppendedCategorie.categoryNameDisplayLabel}"},
		{"#{allAppendedCategoriesProvider.array}", "#{Mis_reportingdefaultviewview.getCategoriesAllAppendedList.result.allAppendedCategories}"},
	};
	private static final String[][] SCHEMEDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{schemeDDProvider.rowVariable}", "schemeDD"},
		{"#{schemeDDProvider.valueBinding}", "#{schemeDD.value}"},
		{"#{schemeDDProvider.labelBinding}", "#{schemeDD.label}"},
		{"#{schemeDDProvider.array}", "#{Mis_reportingdefaultviewview.getSchemeList.result.schemeDD}"},
	};
	private static final String[][] TEAMSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{teamsProvider.rowVariable}", "team"},
		{"#{teamsProvider.valueBinding}", "#{team.value}"},
		{"#{teamsProvider.labelBinding}", "#{team.label}"},
		{"#{teamsProvider.array}", "#{Mis_reportingdefaultviewview.getTeamList.result.teams}"},
	};
	private static final String[][] WORKQUEUESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{workQueuesProvider.rowVariable}", "workQueue"},
		{"#{workQueuesProvider.valueBinding}", "#{workQueue.value}"},
		{"#{workQueuesProvider.labelBinding}", "#{workQueue.label}"},
		{"#{workQueuesProvider.array}", "#{Mis_reportingdefaultviewview.getReportWorkQList.result.workQueues}"},
	};
	private static final String[][] GETSESSIONCODELIST_PROPERTY_BINDINGS = new String[][] {
		{"#{getSessionCodeList.authCredentials.requiresAuth}", "true"},
		{"#{getSessionCodeList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getSessionCodeList.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getSessionCodeList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_UI_Report.WSD:getSessionCodeListWSD"},
	};
	private static final String[][] GETCATEGORIESALLAPPENDEDLIST_PROPERTY_BINDINGS = new String[][] {
		{"#{getCategoriesAllAppendedList.authCredentials.requiresAuth}", "true"},
		{"#{getCategoriesAllAppendedList.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getCategoriesAllAppendedList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCategoriesAllAppendedList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_UI_Report.WSD:getCategoriesAllAppendedList_WSD"},
	};
	private static final String[][] GETSCHEMELIST_PROPERTY_BINDINGS = new String[][] {
		{"#{getSchemeList.authCredentials.requiresAuth}", "true"},
		{"#{getSchemeList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getSchemeList.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getSchemeList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_UI_Report.WSD:getSchemeList_WSD"},
	};
	private static final String[][] GETTEAMLIST_PROPERTY_BINDINGS = new String[][] {
		{"#{getTeamList.authCredentials.requiresAuth}", "true"},
		{"#{getTeamList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getTeamList.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getTeamList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_UI_Report.WSD:getTeamList_WSD"},
	};
	private static final String[][] GETREPORTWORKQLIST_PROPERTY_BINDINGS = new String[][] {
		{"#{getReportWorkQList.authCredentials.requiresAuth}", "true"},
		{"#{getReportWorkQList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getReportWorkQList.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getReportWorkQList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_UI_Report.WSD:getReportWorkQList_WSD"},
	};
	
	/****************************************************************************************************************************************
	private static final String[][] MISREPORTSDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{misReportsDefaultviewView.expireWithPageFlow}", "true"},
	};
	private static final String[][] BACKRESETACTION_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{mis_reportingdefaultviewview.expireWithPageFlow}", "true"},
	};
	private static final String[][] ATTPSSADEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{attpssaDefaultviewView.expireWithPageFlow}", "true"},
	};


	 ******************************************************************************************************************************************/
	
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			getGetSessionCodeList().refresh();
			getGetCategoriesAllAppendedList().refresh();
			getGetSchemeList().refresh();
			getGetTeamList().refresh();
			getGetReportWorkQList().refresh();
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public String getCurrentView() {
		if (currentView == null) {
			setCurrentView("/Mis_reporting/misReports.view");
		} else {

		}
		return currentView;
	}

	public void setCurrentView(String currentView) {
		this.currentView = currentView;
	}

	public String getReportHeader() {
		return reportHeader;
	}

	public void setReportHeader(String reportHeader) {
		this.reportHeader = reportHeader;
	}

	public String getReportFooter() {
		SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Calendar startDate = Calendar.getInstance();
		setReportFooter(df.format(startDate.getTime()));
		return reportFooter;
	}

	public void setReportFooter(String reportFooter) {
		this.reportFooter = reportFooter;
	}

	public boolean isShowReportHeader() {
		return showReportHeader;
	}

	public void setShowReportHeader(boolean showReportHeader) {
		this.showReportHeader = showReportHeader;
	}

	public boolean isShowReportFooter() {
		return showReportFooter;
	}

	public void setShowReportFooter(boolean showReportFooter) {
		this.showReportFooter = showReportFooter;
	}

	public boolean isShowReportFooterBack() {
		return showReportFooterBack;
	}

	public void setShowReportFooterBack(boolean showReportFooterBack) {
		this.showReportFooterBack = showReportFooterBack;
	}

	public boolean isShowReportPanel() {
		return showReportPanel;
	}

	public void setShowReportPanel(boolean showReportPanel) {
		this.showReportPanel = showReportPanel;
	}

	public String getTaskEngineUserName() {
		if (null == taskEngineUserName) {
			try {
				Context ic = (Context) (new InitialContext().lookup("java:comp/env"));
				taskEngineUserName = (String) ic.lookup("taskEngine-username");

			} catch (Exception e) {
				System.out.println("Error Retrieving Task Engine UserName from web.xml/CAF Runtime Config");
			}
		}
		return taskEngineUserName;
	}

	public String getTaskEnginePassword() {
		if (null == taskEnginePassword) {
			try {
				Context ic = (Context) (new InitialContext().lookup("java:comp/env"));
				taskEnginePassword = (String) ic.lookup("taskEngine-password");

			} catch (Exception e) {
				System.out.println("Error Retrieving Task Engine Password from web.xml/CAF Runtime Config");
			}
		}
		return taskEnginePassword;
	}

	public String getTaskEngineEndPointAddress() {
		if (null == taskEngineEndpointAddress) {
			try {
				Context ic = (Context) (new InitialContext().lookup("java:comp/env"));
				taskEngineEndpointAddress = (String) ic.lookup("taskEngine-endpointAddress");

			} catch (Exception e) {
				System.out.println("Error Retrieving Task Engine Endpoint Address from web.xml/CAF Runtime Config");
			}
		}
		return taskEngineEndpointAddress;
	}

	public String getTitleCategoryDisplayName() {
		return titleCategoryDisplayName;
	}

	public void setTitleCategoryDisplayName(String titleCategoryDisplayName) {
		this.titleCategoryDisplayName = titleCategoryDisplayName;
	}

	public String getTitleSchemeDisplayName() {
		return titleSchemeDisplayName;
	}

	public void setTitleSchemeDisplayName(String titleSchemeDisplayName) {
		this.titleSchemeDisplayName = titleSchemeDisplayName;
	}

	public String getTitleTeamDisplayName() {
		return titleTeamDisplayName;
	}

	public void setTitleTeamDisplayName(String titleTeamDisplayName) {
		this.titleTeamDisplayName = titleTeamDisplayName;
	}

	public String getTitleWorkQDisplayName() {
		return titleWorkQDisplayName;
	}

	public void setTitleWorkQDisplayName(String titleWorkQDisplayName) {
		this.titleWorkQDisplayName = titleWorkQDisplayName;
	}

	public String getTitleSessionDisplayName() {
		return titleSessionDisplayName;
	}

	public void setTitleSessionDisplayName(String titleSessionDisplayName) {
		this.titleSessionDisplayName = titleSessionDisplayName;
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

	public String getReportWorkqueue() {
		return reportWorkqueue;
	}

	public void setReportWorkqueue(String reportWorkqueue) {
		this.reportWorkqueue = reportWorkqueue;
	}

	public com.webmethods.caf.mis_reporting.Mis_reporting getMis_reporting() {
		if (mis_reporting == null) {
			mis_reporting = (com.webmethods.caf.mis_reporting.Mis_reporting) resolveExpression("#{Mis_reporting}");
		}
		return mis_reporting;
	}

	public String backResetAction() {
		setCurrentView(null);
		setShowReportFooter(false);
		setShowReportHeader(false);
		setShowReportPanel(false);
		setShowReportFooterBack(false);
		setShowReportFooter(false);
		return null;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getsessioncodelistwsd.GetSessionCodeList1 getGetSessionCodeList() {
		if (getSessionCodeList == null) {
			getSessionCodeList = (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getsessioncodelistwsd.GetSessionCodeList1) resolveExpression("#{GetSessionCodeList}");
		}

		resolveDataBinding(GETSESSIONCODELIST_PROPERTY_BINDINGS, getSessionCodeList, "getSessionCodeList", false, false);
		return getSessionCodeList;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getSessionCodesProvider() {
		if (sessionCodesProvider == null) {
			sessionCodesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{SessionCodesProvider}");
		}

		resolveDataBinding(SESSIONCODESPROVIDER_PROPERTY_BINDINGS, sessionCodesProvider, "sessionCodesProvider", false, false);
		return sessionCodesProvider;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesallappendedlist_wsd.GetCategoriesAllAppendedLis getGetCategoriesAllAppendedList() {
		if (getCategoriesAllAppendedList == null) {
			getCategoriesAllAppendedList = (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesallappendedlist_wsd.GetCategoriesAllAppendedLis) resolveExpression(
					"#{GetCategoriesAllAppendedList}");
		}

		resolveDataBinding(GETCATEGORIESALLAPPENDEDLIST_PROPERTY_BINDINGS, getCategoriesAllAppendedList, "getCategoriesAllAppendedList", false, false);
		return getCategoriesAllAppendedList;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAllAppendedCategoriesProvider() {
		if (allAppendedCategoriesProvider == null) {
			allAppendedCategoriesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{AllAppendedCategoriesProvider}");
		}

		resolveDataBinding(ALLAPPENDEDCATEGORIESPROVIDER_PROPERTY_BINDINGS, allAppendedCategoriesProvider, "allAppendedCategoriesProvider", false, false);
		return allAppendedCategoriesProvider;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getschemelist_wsd.GetSchemeLis getGetSchemeList() {
		if (getSchemeList == null) {
			getSchemeList = (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getschemelist_wsd.GetSchemeLis) resolveExpression("#{GetSchemeList}");
		}

		resolveDataBinding(GETSCHEMELIST_PROPERTY_BINDINGS, getSchemeList, "getSchemeList", false, false);
		return getSchemeList;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getSchemeDDProvider() {
		if (schemeDDProvider == null) {
			schemeDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{SchemeDDProvider}");
		}

		resolveDataBinding(SCHEMEDDPROVIDER_PROPERTY_BINDINGS, schemeDDProvider, "schemeDDProvider", false, false);
		return schemeDDProvider;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getteamlist_wsd.GetTeamLis getGetTeamList() {
		if (getTeamList == null) {
			getTeamList = (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getteamlist_wsd.GetTeamLis) resolveExpression("#{GetTeamList}");
		}

		resolveDataBinding(GETTEAMLIST_PROPERTY_BINDINGS, getTeamList, "getTeamList", false, false);
		return getTeamList;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getTeamsProvider() {
		if (teamsProvider == null) {
			teamsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{TeamsProvider}");
		}

		resolveDataBinding(TEAMSPROVIDER_PROPERTY_BINDINGS, teamsProvider, "teamsProvider", false, false);
		return teamsProvider;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getreportworkqlist_wsd.GetReportWorkQLis getGetReportWorkQList() {
		if (getReportWorkQList == null) {
			getReportWorkQList = (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getreportworkqlist_wsd.GetReportWorkQLis) resolveExpression("#{GetReportWorkQList}");
		}

		resolveDataBinding(GETREPORTWORKQLIST_PROPERTY_BINDINGS, getReportWorkQList, "getReportWorkQList", false, false);
		return getReportWorkQList;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getWorkQueuesProvider() {
		if (workQueuesProvider == null) {
			workQueuesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{WorkQueuesProvider}");
		}

		resolveDataBinding(WORKQUEUESPROVIDER_PROPERTY_BINDINGS, workQueuesProvider, "workQueuesProvider", false, false);
		return workQueuesProvider;
	}

}