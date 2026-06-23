/**
 * 
 */
package com.webmethods.caf.ocpsla;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.faces.el.ValueBinding;

import com.webmethods.caf.faces.data.ITableContentProvider;
import com.webmethods.caf.faces.data.export.CSVExportProvider;
import com.webmethods.caf.portalclient.PortalClient;
import com.webmethods.caf.portalclient.task.PCTaskHelper;
import com.webmethods.caf.portalclient.task.task.Task;
import com.webmethods.caf.portalclient.task.task.TaskSearchQuery;
import com.webmethods.caf.portalclient.task.task.TaskSearchQueryTerm;
import com.webmethods.caf.wsclient.AuthCredentials;
import com.saas.steps.util.*;

/**
 * @author Francis Lam
 *
 */

public class OcpslaDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.ocpsla.Ocpsla ocpsla = null;
	private com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview mis_reportingdefaultviewview = null;
	private oapsla_output UGReport;
	private oapsla_output PGReport;
	private oapsla_output NMSBReport;
	private oapsla_output TotalReport;
	private oapsla_output[] reportArray;
	// report days parameter list
	private com.saas.steps.util.report_params daysParams = new com.saas.steps.util.report_params();
	private String titleCategoryDisplayName;
	private String reportSession;
	private String reportCategory;
	private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesstudentcorrespondence_wsd.GetCategoriesStudCorres_WSC getCategoriesStudCorres = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider studentCorresCategoriesProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider reportArrayProvider_ocsla = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	/*
	 * private static final String[][] GETCATEGORIESSTUDENTCORRESPONDENCE_PROPERTY_BINDINGS = new String[][] {
	 * {"#{GetCategoriesStudentCorrespondence.authCredentials.requiresAuth}", "true"}, };
	 */ private static final String[][] MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] { { "#{mis_reportingdefaultviewview.expireWithPageFlow}", "true" }, };

	private static final String[][] REPORTARRAYPROVIDER_OCSLA_PROPERTY_BINDINGS = new String[][] { { "#{reportArrayProvider_ocsla.array}", "#{OcpslaDefaultviewView.reportArray}" },
			{ "#{reportArrayProvider_ocsla.rowVariable}", "reportArray" }, { "#{reportArrayProvider_ocsla.rowType}", "com.saas.steps.util.oapsla_output" }, };
	private static final String[][] STUDENTCORRESCATEGORIESPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{studentCorresCategoriesProvider.rowVariable}", "studentCorresCategorie" },
			{ "#{studentCorresCategoriesProvider.valueBinding}", "#{studentCorresCategorie.batchTypeCode}" },
			{ "#{studentCorresCategoriesProvider.labelBinding}", "#{studentCorresCategorie.categoryNameDisplayLabel}" },
			{ "#{studentCorresCategoriesProvider.array}", "#{OcpslaDefaultviewView.getCategoriesStudCorres.result.studentCorresCategories}" }, };
	private static final String[][] GETCATEGORIESSTUDCORRES_PROPERTY_BINDINGS = new String[][] { { "#{getCategoriesStudCorres.authCredentials.requiresAuth}", "true" },
			{ "#{getCategoriesStudCorres.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_UI_Report.WSD:getCategoriesStudentCorrespondence_WSD" },
			{ "#{getCategoriesStudCorres.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getCategoriesStudCorres.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };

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

	public com.webmethods.caf.ocpsla.Ocpsla getOcpsla() {
		if (ocpsla == null) {
			ocpsla = (com.webmethods.caf.ocpsla.Ocpsla) resolveExpression("#{Ocpsla}");
		}
		return ocpsla;
	}

	public com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview getMis_reportingdefaultviewview() {
		if (mis_reportingdefaultviewview == null) {
			mis_reportingdefaultviewview = (com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview) resolveExpression("#{Mis_reportingdefaultviewview}");
		}

		resolveDataBinding(MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS, mis_reportingdefaultviewview, "mis_reportingdefaultviewview", false, false);
		return mis_reportingdefaultviewview;
	}

	public String getOAPSLAReportTasksUG() {
		Boolean includeTaskData = false;
		TaskSearchQuery tsq = new TaskSearchQuery();
		ArrayList<TaskSearchQueryTerm> tsqt = new ArrayList<TaskSearchQueryTerm>();
		Calendar startDate = Calendar.getInstance();
		startDate.add(Calendar.DATE, -11);
		java.util.Date completedDate = startDate.getTime();
		TaskSearchQueryTerm tsqtArray[];
		// set term query
		TaskSearchQueryTerm tmpQuery1 = new TaskSearchQueryTerm();
		tmpQuery1._operator = "<>";
		tmpQuery1.value = "NMSB";
		tmpQuery1.fields = (new String[] { "#{currentTask.taskData.Task_Data.workQueue}" });
		tsqt.add(tmpQuery1);
		TaskSearchQueryTerm tmpQuery8 = new TaskSearchQueryTerm();
		tmpQuery8._operator = "<>";
		tmpQuery8.value = "PG";
		tmpQuery8.fields = (new String[] { "#{currentTask.taskData.Task_Data.workQueue}" });
		tsqt.add(tmpQuery1);
		TaskSearchQueryTerm tmpQuery2 = new TaskSearchQueryTerm();
		tmpQuery2._operator = "=";
		tmpQuery2.value = "2FAD9E78-AD6F-50D2-FA3B-628375B5C488";
		tmpQuery2.fields = (new String[] { "taskTypeID" });
		tsqt.add(tmpQuery2);
		TaskSearchQueryTerm tmpQuery3 = new TaskSearchQueryTerm();
		tmpQuery3._operator = "=";
		tmpQuery3.value = getReportSession();
		tmpQuery3.fields = (new String[] { "#{currentTask.taskData.Student_Data.sessionCode}" });
		tsqt.add(tmpQuery3);
		TaskSearchQueryTerm tmpQuery4 = new TaskSearchQueryTerm();
		tmpQuery4._operator = "=";
		tmpQuery4.value = "active";
		tmpQuery4.fields = (new String[] { "status" });
		tsqt.add(tmpQuery4);
		TaskSearchQueryTerm tmpQuery5 = new TaskSearchQueryTerm();
		tmpQuery5._operator = "<";
		tmpQuery5.value = completedDate.getTime();
		tmpQuery5.fields = (new String[] { "createdDate" });
		tsqt.add(tmpQuery5);
		TaskSearchQueryTerm tmpQuery6 = new TaskSearchQueryTerm();
		tmpQuery6._operator = "=";
		tmpQuery6.value = "STUDENTCORRESPONDENCE";
		tmpQuery6.fields = (new String[] { "#{currentTask.taskData.Task_Data.taskType}" });
		tsqt.add(tmpQuery6);

		if (!getReportCategory().equals("ALL")) {
			TaskSearchQueryTerm tmpQuery7 = new TaskSearchQueryTerm();
			tmpQuery7._operator = "=";
			tmpQuery7.value = getReportCategory();
			tmpQuery7.fields = (new String[] { "#{currentTask.taskData.Task_Data.batchTypeCode}" });
			tsqt.add(tmpQuery7);
		}
		tsqtArray = new TaskSearchQueryTerm[tsqt.size()];
		tsq.terms = tsqt.toArray(tsqtArray);
		tsq.doNotShowAcceptedByOthers = false;
		String reportCount = new String();
		try {
			PortalClient.initialize(getMis_reportingdefaultviewview().getTaskEngineEndPointAddress(),
					new AuthCredentials(getMis_reportingdefaultviewview().getTaskEngineUserName(), getMis_reportingdefaultviewview().getTaskEnginePassword()), false);
			Task[] tsks = PCTaskHelper.searchAllTasks(null, tsq, includeTaskData);

			int taskCount = tsks.length;
			reportCount = Integer.toString(taskCount);
			if (taskCount != 0) {
				for (int j = 0; j < taskCount; j++) {
					populateStats(getUGReport(), tsks[j].taskInfo.createdDate);
				}
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
		return reportCount;

	}

	public String getOAPSLAReportTasksPG() {
		Boolean includeTaskData = false;
		TaskSearchQuery tsq = new TaskSearchQuery();
		ArrayList<TaskSearchQueryTerm> tsqt = new ArrayList<TaskSearchQueryTerm>();
		Calendar startDate = Calendar.getInstance();
		startDate.add(Calendar.DATE, -11);
		java.util.Date completedDate = startDate.getTime();
		TaskSearchQueryTerm tsqtArray[];
		// set term query
		TaskSearchQueryTerm tmpQuery1 = new TaskSearchQueryTerm();
		tmpQuery1._operator = "=";
		tmpQuery1.value = "PG";
		tmpQuery1.fields = (new String[] { "#{currentTask.taskData.Task_Data.workQueue}" });
		tsqt.add(tmpQuery1);
		TaskSearchQueryTerm tmpQuery2 = new TaskSearchQueryTerm();
		tmpQuery2._operator = "=";
		tmpQuery2.value = "2FAD9E78-AD6F-50D2-FA3B-628375B5C488";
		tmpQuery2.fields = (new String[] { "taskTypeID" });
		tsqt.add(tmpQuery2);
		TaskSearchQueryTerm tmpQuery3 = new TaskSearchQueryTerm();
		tmpQuery3._operator = "=";
		tmpQuery3.value = getReportSession();
		tmpQuery3.fields = (new String[] { "#{currentTask.taskData.Student_Data.sessionCode}" });
		tsqt.add(tmpQuery3);
		TaskSearchQueryTerm tmpQuery4 = new TaskSearchQueryTerm();
		tmpQuery4._operator = "=";
		tmpQuery4.value = "active";
		tmpQuery4.fields = (new String[] { "status" });
		tsqt.add(tmpQuery4);
		TaskSearchQueryTerm tmpQuery5 = new TaskSearchQueryTerm();
		tmpQuery5._operator = "<";
		tmpQuery5.value = completedDate.getTime();
		tmpQuery5.fields = (new String[] { "createdDate" });
		tsqt.add(tmpQuery5);
		TaskSearchQueryTerm tmpQuery6 = new TaskSearchQueryTerm();
		tmpQuery6._operator = "=";
		tmpQuery6.value = "STUDENTCORRESPONDENCE";
		tmpQuery6.fields = (new String[] { "#{currentTask.taskData.Task_Data.taskType}" });
		tsqt.add(tmpQuery6);

		if (!getReportCategory().equals("ALL")) {
			TaskSearchQueryTerm tmpQuery7 = new TaskSearchQueryTerm();
			tmpQuery7._operator = "=";
			tmpQuery7.value = getReportCategory();
			tmpQuery7.fields = (new String[] { "#{currentTask.taskData.Task_Data.batchTypeCode}" });
			tsqt.add(tmpQuery7);
		}
		tsqtArray = new TaskSearchQueryTerm[tsqt.size()];
		tsq.terms = tsqt.toArray(tsqtArray);
		tsq.doNotShowAcceptedByOthers = false;
		String reportCount = new String();
		try {
			PortalClient.initialize(getMis_reportingdefaultviewview().getTaskEngineEndPointAddress(),
					new AuthCredentials(getMis_reportingdefaultviewview().getTaskEngineUserName(), getMis_reportingdefaultviewview().getTaskEnginePassword()), false);
			Task[] tsks = PCTaskHelper.searchAllTasks(null, tsq, includeTaskData);

			int taskCount = tsks.length;
			reportCount = Integer.toString(taskCount);
			if (taskCount != 0) {
				for (int j = 0; j < taskCount; j++) {
					populateStats(getPGReport(), tsks[j].taskInfo.createdDate);
				}
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
		return reportCount;
	}

	public String getOAPSLAReportTasksNMSB() {

		Boolean includeTaskData = false;
		TaskSearchQuery tsq = new TaskSearchQuery();
		ArrayList<TaskSearchQueryTerm> tsqt = new ArrayList<TaskSearchQueryTerm>();
		Calendar startDate = Calendar.getInstance();
		startDate.add(Calendar.DATE, -11);
		java.util.Date completedDate = startDate.getTime();
		TaskSearchQueryTerm tsqtArray[];
		// set term query
		TaskSearchQueryTerm tmpQuery1 = new TaskSearchQueryTerm();
		tmpQuery1._operator = "=";
		tmpQuery1.value = "NMSB";
		tmpQuery1.fields = (new String[] { "#{currentTask.taskData.Task_Data.workQueue}" });
		tsqt.add(tmpQuery1);
		TaskSearchQueryTerm tmpQuery2 = new TaskSearchQueryTerm();
		tmpQuery2._operator = "=";
		tmpQuery2.value = "2FAD9E78-AD6F-50D2-FA3B-628375B5C488";
		tmpQuery2.fields = (new String[] { "taskTypeID" });
		tsqt.add(tmpQuery2);
		TaskSearchQueryTerm tmpQuery3 = new TaskSearchQueryTerm();
		tmpQuery3._operator = "=";
		tmpQuery3.value = getReportSession();
		tmpQuery3.fields = (new String[] { "#{currentTask.taskData.Student_Data.sessionCode}" });
		tsqt.add(tmpQuery3);
		TaskSearchQueryTerm tmpQuery4 = new TaskSearchQueryTerm();
		tmpQuery4._operator = "=";
		tmpQuery4.value = "active";
		tmpQuery4.fields = (new String[] { "status" });
		tsqt.add(tmpQuery4);
		TaskSearchQueryTerm tmpQuery5 = new TaskSearchQueryTerm();
		tmpQuery5._operator = "<";
		tmpQuery5.value = completedDate.getTime();
		tmpQuery5.fields = (new String[] { "createdDate" });
		tsqt.add(tmpQuery5);
		TaskSearchQueryTerm tmpQuery6 = new TaskSearchQueryTerm();
		tmpQuery6._operator = "=";
		tmpQuery6.value = "STUDENTCORRESPONDENCE";
		tmpQuery6.fields = (new String[] { "#{currentTask.taskData.Task_Data.taskType}" });
		tsqt.add(tmpQuery6);

		if (!getReportCategory().equals("ALL")) {
			TaskSearchQueryTerm tmpQuery7 = new TaskSearchQueryTerm();
			tmpQuery7._operator = "=";
			tmpQuery7.value = getReportCategory();
			tmpQuery7.fields = (new String[] { "#{currentTask.taskData.Task_Data.batchTypeCode}" });
			tsqt.add(tmpQuery7);
		}
		tsqtArray = new TaskSearchQueryTerm[tsqt.size()];
		tsq.terms = tsqt.toArray(tsqtArray);
		tsq.doNotShowAcceptedByOthers = false;
		String reportCount = new String();
		try {
			PortalClient.initialize(getMis_reportingdefaultviewview().getTaskEngineEndPointAddress(),
					new AuthCredentials(getMis_reportingdefaultviewview().getTaskEngineUserName(), getMis_reportingdefaultviewview().getTaskEnginePassword()), false);

			Task[] tsks = PCTaskHelper.searchAllTasks(null, tsq, includeTaskData);

			int taskCount = tsks.length;
			reportCount = Integer.toString(taskCount);
			if (taskCount != 0) {
				for (int j = 0; j < taskCount; j++) {
					populateStats(getNMSBReport(), tsks[j].taskInfo.createdDate);
				}
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
		return reportCount;
	}

	public oapsla_output getUGReport() {
		if (UGReport == null) {
			UGReport = new oapsla_output();
			UGReport.setScheme_type("UG");
		}
		return UGReport;
	}

	public void setUGReport(oapsla_output report) {
		UGReport = report;
	}

	public oapsla_output getPGReport() {
		if (PGReport == null) {
			PGReport = new oapsla_output();
			PGReport.setScheme_type("PG");
		}
		return PGReport;
	}

	public void setPGReport(oapsla_output report) {
		PGReport = report;
	}

	public oapsla_output getNMSBReport() {
		if (NMSBReport == null) {
			NMSBReport = new oapsla_output();
			NMSBReport.setScheme_type("NMSB");
		}
		return NMSBReport;
	}

	public void setNMSBReport(oapsla_output report) {
		NMSBReport = report;
	}

	public oapsla_output getTotalReport() {
		if (TotalReport == null) {
			TotalReport = new oapsla_output();
			TotalReport.setScheme_type("Total");
		}
		return TotalReport;
	}

	public void setTotalReport(oapsla_output totalReport) {
		TotalReport = totalReport;
	}

	public oapsla_output[] getReportArray() {
		if (reportArray == null) {
			reportArray = new oapsla_output[4];
			reportArray[0] = new oapsla_output();
			reportArray[0] = getUGReport();
			reportArray[1] = new oapsla_output();
			reportArray[1] = getPGReport();
			reportArray[2] = new oapsla_output();
			reportArray[2] = getNMSBReport();
			reportArray[3] = new oapsla_output();
			reportArray[3] = getTotalReport();
		}
		return reportArray;
	}

	public void setReportArray(oapsla_output[] reportArray) {
		this.reportArray = reportArray;
	}

	public com.saas.steps.util.report_params getDaysParams() {
		return daysParams;
	}

	public String getTitleCategoryDisplayName() {
		return titleCategoryDisplayName;
	}

	public void setTitleCategoryDisplayName(String titleCategoryDisplayName) {
		this.titleCategoryDisplayName = titleCategoryDisplayName;
	}

	public String getReportSession() {
		return reportSession;
	}

	public void setReportSession(String reportSession) {
		this.reportSession = reportSession;
	}

	public String getReportCategory() {
		return reportCategory;
	}

	public void setReportCategory(String reportCategory) {
		this.reportCategory = reportCategory;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesstudentcorrespondence_wsd.GetCategoriesStudCorres_WSC getGetCategoriesStudCorres() {
		if (getCategoriesStudCorres == null) {
			getCategoriesStudCorres = (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getcategoriesstudentcorrespondence_wsd.GetCategoriesStudCorres_WSC) resolveExpression(
					"#{GetCategoriesStudCorres}");
		}

		resolveDataBinding(GETCATEGORIESSTUDCORRES_PROPERTY_BINDINGS, getCategoriesStudCorres, "getCategoriesStudCorres", false, false);
		return getCategoriesStudCorres;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getStudentCorresCategoriesProvider() {
		if (studentCorresCategoriesProvider == null) {
			studentCorresCategoriesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{StudentCorresCategoriesProvider}");
		}

		resolveDataBinding(STUDENTCORRESCATEGORIESPROVIDER_PROPERTY_BINDINGS, studentCorresCategoriesProvider, "studentCorresCategoriesProvider", false, false);
		return studentCorresCategoriesProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getReportArrayProvider_ocsla() {
		if (reportArrayProvider_ocsla == null) {
			reportArrayProvider_ocsla = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ReportArrayProvider_ocsla}");
		}

		resolveDataBinding(REPORTARRAYPROVIDER_OCSLA_PROPERTY_BINDINGS, reportArrayProvider_ocsla, "reportArrayProvider_ocsla", false, false);
		return reportArrayProvider_ocsla;
	}

	public void populateStats(oapsla_output report, Date dateReceived) {

		try {
			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Calendar inputCalDate = Calendar.getInstance();
			inputCalDate.setTime(dateReceived);

			if ((inputCalDate.before(getDaysParams().getDate12()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate12().getTime())))
					&& (inputCalDate.after(getDaysParams().getDate15()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate15().getTime())))) {
				report.setDays_12_15();
				report.setTotal();
				getTotalReport().setDays_12_15();
				getTotalReport().setTotal();
			}
			if ((inputCalDate.before(getDaysParams().getDate16()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate16().getTime())))
					&& (inputCalDate.after(getDaysParams().getDate20()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate20().getTime())))) {
				report.setDays_16_20();
				report.setTotal();
				getTotalReport().setDays_16_20();
				getTotalReport().setTotal();
			}
			if ((inputCalDate.before(getDaysParams().getDate21()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate21().getTime())))
					&& (inputCalDate.after(getDaysParams().getDate25()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate25().getTime())))) {
				report.setDays_21_25();
				report.setTotal();
				getTotalReport().setDays_21_25();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setTotal();
			}
			if ((inputCalDate.before(getDaysParams().getDate26()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate26().getTime())))
					&& (inputCalDate.after(getDaysParams().getDate30()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate30().getTime())))) {
				report.setDays_26_30();
				report.setTotal();
				getTotalReport().setDays_26_30();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setTotal();
			}
			if ((inputCalDate.before(getDaysParams().getDate31()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate31().getTime())))
					&& (inputCalDate.after(getDaysParams().getDate35()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate35().getTime())))) {
				report.setDays_31_35();
				report.setTotal();
				getTotalReport().setDays_31_35();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setTotal();
			}
			if ((inputCalDate.before(getDaysParams().getDate36()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate36().getTime())))
					&& (inputCalDate.after(getDaysParams().getDate40()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate40().getTime())))) {
				report.setDays_36_40();
				report.setTotal();
				getTotalReport().setDays_36_40();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setTotal();
			}
			if ((inputCalDate.before(getDaysParams().getDate41()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate41().getTime())))
					&& (inputCalDate.after(getDaysParams().getDate45()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate45().getTime())))) {
				report.setDays_41_45();
				report.setTotal();
				getTotalReport().setDays_41_45();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setTotal();
			}
			if ((inputCalDate.before(getDaysParams().getDate46()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate46().getTime())))
					&& (inputCalDate.after(getDaysParams().getDate50()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate50().getTime())))) {
				report.setDays_46_50();
				report.setTotal();
				getTotalReport().setDays_46_50();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setTotal();
			}
			if ((inputCalDate.before(getDaysParams().getDate51()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate51().getTime())))
					&& (inputCalDate.after(getDaysParams().getDate55()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate55().getTime())))) {
				report.setDays_51_55();
				report.setTotal();
				getTotalReport().setDays_51_55();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setTotal();
			}
			if ((inputCalDate.before(getDaysParams().getDate56()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate56().getTime())))
					&& (inputCalDate.after(getDaysParams().getDate60()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate60().getTime())))) {
				report.setDays_56_60();
				report.setTotal();
				getTotalReport().setDays_56_60();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setTotal();
			}
			if ((inputCalDate.before(getDaysParams().getDate61()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate61().getTime())))
					&& (inputCalDate.after(getDaysParams().getDate65()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate65().getTime())))) {
				report.setDays_61_65();
				report.setTotal();
				getTotalReport().setDays_61_65();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setTotal();
			}
			if ((inputCalDate.before(getDaysParams().getDate66()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate66().getTime())))
					&& (inputCalDate.after(getDaysParams().getDate100()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate100().getTime())))) {
				report.setDays_66_100();
				report.setTotal();
				getTotalReport().setDays_66_100();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setTotal();
			}
			if ((inputCalDate.before(getDaysParams().getDate101()) || df.format(inputCalDate.getTime()).equals(df.format(getDaysParams().getDate101().getTime())))) {
				report.setDays_100_over();
				report.setTotal();
				getTotalReport().setDays_100_over();
				report.setAvgOver20DaysCounter();
				getTotalReport().setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setTotal();
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}

	}

	public String generateReportAction() {
		setNMSBReport(null);
		setPGReport(null);
		setUGReport(null);
		setTotalReport(null);
		getOAPSLAReportTasksNMSB();
		getOAPSLAReportTasksPG();
		getOAPSLAReportTasksUG();

		getMis_reportingdefaultviewview().setShowReportPanel(true);
		// get display name for selected Category
		if (getReportCategory().equals("ALL")) {
			setTitleCategoryDisplayName("All Categories");
		} else {
			for (int i = 0; i < getGetCategoriesStudCorres().getResult().getStudentCorresCategories().length; i++) {
				if (getGetCategoriesStudCorres().getResult().getStudentCorresCategories()[i].getBatchTypeCode().equals(getReportCategory())) {
					setTitleCategoryDisplayName(getGetCategoriesStudCorres().getResult().getStudentCorresCategories()[i].getCategoryNameDisplayLabel());
				}
			}
		}

		getMis_reportingdefaultviewview()
				.setReportHeader("Outstanding Correspondence Passed Service Level Agreement - [All scheme types], [" + getTitleCategoryDisplayName() + "]");
		getMis_reportingdefaultviewview().setShowReportFooter(true);
		getMis_reportingdefaultviewview().setShowReportHeader(true);
		getReportArray();
		setReportArray(null);
		return null;
	}

	@SuppressWarnings("deprecation")
	public ITableContentProvider getExportProvider() {
		ITableContentProvider existingProvider = getReportArrayProvider_ocsla();

		Map<String, ValueBinding> keys = new LinkedHashMap<String, ValueBinding>();
		keys.put("Scheme Types", createValueBinding("#{reportArray.scheme_type}"));
		keys.put("12-15 days", createValueBinding("#{reportArray.days_12_15}"));
		keys.put("16-20 days}", createValueBinding("#{reportArray.days_16_20}"));
		keys.put("21-25 days", createValueBinding("#{reportArray.days_21_25}"));
		keys.put("26-30 days", createValueBinding("#{reportArray.days_26_30}"));
		keys.put("31-35 days", createValueBinding("#{reportArray.days_31_35}"));
		keys.put("36-40 days", createValueBinding("#{reportArray.days_36_40}"));
		keys.put("41-45 days", createValueBinding("#{reportArray.days_41_45}"));
		keys.put("46-50 days", createValueBinding("#{reportArray.days_46_50}"));
		keys.put("51-55 days", createValueBinding("#{reportArray.days_51_55}"));
		keys.put("56-60 days", createValueBinding("#{reportArray.days_56_60}"));
		keys.put("61-65 days", createValueBinding("#{reportArray.days_61_65}"));
		keys.put("66-100 days", createValueBinding("#{reportArray.days_66_100}"));
		keys.put("over 100 days", createValueBinding("#{reportArray.days_100_over}"));
		keys.put("Avg time over 20 days", createValueBinding("#{reportArray.avg_over_20_days}"));
		keys.put("Total", createValueBinding("#{reportArray.total}"));

		return new CSVExportProvider(existingProvider, keys, "reportArray");
	}

	@Override
	protected void beforeRenderResponse() {
		getGetCategoriesStudCorres().refresh();
		super.beforeRenderResponse();
	}

}