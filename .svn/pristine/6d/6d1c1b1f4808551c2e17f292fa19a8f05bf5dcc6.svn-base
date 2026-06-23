/**
 * 
 */
package com.webmethods.caf.oapsla_report;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.faces.el.ValueBinding;

import com.webmethods.caf.faces.data.ITableContentProvider;
import com.webmethods.caf.faces.data.export.CSVExportProvider;
import com.saas.steps.util.*;
import com.webmethods.caf.portalclient.PortalClient;
import com.webmethods.caf.portalclient.task.PCTaskHelper;
import com.webmethods.caf.portalclient.task.task.Task;
import com.webmethods.caf.portalclient.task.task.TaskSearchQuery;
import com.webmethods.caf.portalclient.task.task.TaskSearchQueryTerm;
import com.webmethods.caf.wsclient.AuthCredentials;

//import com.webmethods.caf.

/**
 * @author Francis Lam
 *
 */

public class Oapsla_reportdefaultviewview extends com.webmethods.caf.faces.bean.BasePageBean implements Serializable {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview mis_reportingdefaultviewview = null;
	private com.webmethods.caf.oapsla_report.Oapsla_report oapsla_report = null;
	private oapsla_output UGReport;
	private oapsla_output PGReport;
	private oapsla_output NMSBReport;
	private oapsla_output TotalReport;
	private oapsla_output[] reportExportArray;
	// report days parameter list
	private com.saas.steps.util.report_params daysParams = new com.saas.steps.util.report_params();
	private String reportSession;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider reportArrayProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] { { "#{mis_reportingdefaultviewview.expireWithPageFlow}", "true" }, };

	private static final String[][] REPORTARRAYPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{reportArrayProvider.rowVariable}", "reportExportArray" },
			{ "#{reportArrayProvider.array}", "#{Oapsla_reportdefaultviewview.reportExportArray}" }, };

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

	public com.saas.steps.util.report_params getDaysParams() {
		return daysParams;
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

	public String getReportSession() {
		return reportSession;
	}

	public void setReportSession(String reportSession) {
		this.reportSession = reportSession;
	}

	public com.webmethods.caf.oapsla_report.Oapsla_report getOapsla_report() {
		if (oapsla_report == null) {
			oapsla_report = (com.webmethods.caf.oapsla_report.Oapsla_report) resolveExpression("#{Oapsla_report}");
		}
		return oapsla_report;
	}

	// code to get all tasks, with task data, and then search via workqueue
	public String getOAPSLAReportTasks() {

		Boolean includeTaskData = true;
		TaskSearchQuery tsq = new TaskSearchQuery();
		TaskSearchQueryTerm[] tsqt = new TaskSearchQueryTerm[4];
		// get search start date
		Calendar startDate = Calendar.getInstance();
		startDate.add(Calendar.DATE, -11);
		java.util.Date completedDate = startDate.getTime();
		// set term query
		tsqt[0] = new TaskSearchQueryTerm();
		tsqt[0]._operator = "=";
		tsqt[0].value = "active";
		tsqt[0].fields = (new String[] { "status" });
		tsqt[1] = new TaskSearchQueryTerm();
		tsqt[1]._operator = "=";
		tsqt[1].value = "2FAD9E78-AD6F-50D2-FA3B-628375B5C488";
		tsqt[1].fields = (new String[] { "taskTypeID" });
		tsqt[2] = new TaskSearchQueryTerm();
		tsqt[2]._operator = "=";
		tsqt[2].value = getReportSession();
		tsqt[2].fields = (new String[] { "#{currentTask.taskData.Student_Data.sessionCode}" });
		tsqt[3] = new TaskSearchQueryTerm();
		tsqt[3]._operator = "<";
		tsqt[3].value = completedDate.getTime();
		tsqt[3].fields = (new String[] { "createdDate" });

		tsq.terms = tsqt;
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
					@SuppressWarnings("unchecked")
					java.util.Hashtable<String, Object> taskValues = (java.util.Hashtable<String, Object>) tsks[j].taskData.get("Task_Data");

					if (taskValues.get("workQueue").equals("PG")) {
						populateStats(getPGReport(), (String) taskValues.get("dateReceived"));
					}
					if (taskValues.get("workQueue").equals("NMSB")) {
						populateStats(getNMSBReport(), (String) taskValues.get("dateReceived"));
					} else {
						populateStats(getUGReport(), (String) taskValues.get("dateReceived"));
					}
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
		TaskSearchQueryTerm[] tsqt = new TaskSearchQueryTerm[6];
		Calendar startDate = Calendar.getInstance();
		startDate.add(Calendar.DATE, -11);
		java.util.Date completedDate = startDate.getTime();

		// set term query
		tsqt[0] = new TaskSearchQueryTerm();
		tsqt[0]._operator = "=";
		tsqt[0].value = "PG";
		tsqt[0].fields = (new String[] { "#{currentTask.taskData.Task_Data.workQueue}" });
		tsqt[1] = new TaskSearchQueryTerm();
		tsqt[1]._operator = "=";
		tsqt[1].value = "2FAD9E78-AD6F-50D2-FA3B-628375B5C488";
		tsqt[1].fields = (new String[] { "taskTypeID" });
		tsqt[2] = new TaskSearchQueryTerm();
		tsqt[2]._operator = "=";
		tsqt[2].value = getReportSession();
		tsqt[2].fields = (new String[] { "#{currentTask.taskData.Student_Data.sessionCode}" });
		tsqt[3] = new TaskSearchQueryTerm();
		tsqt[3]._operator = "=";
		tsqt[3].value = "active";
		tsqt[3].fields = (new String[] { "status" });
		tsqt[4] = new TaskSearchQueryTerm();
		tsqt[4]._operator = "<";
		tsqt[4].value = completedDate.getTime();
		tsqt[4].fields = (new String[] { "createdDate" });
		tsqt[5] = new TaskSearchQueryTerm();
		tsqt[5]._operator = "=";
		tsqt[5].value = "STUDENTAPPLICATION";
		tsqt[5].fields = (new String[] { "#{currentTask.taskData.task_Data.taskType}" });

		tsq.terms = tsqt;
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
		TaskSearchQueryTerm[] tsqt = new TaskSearchQueryTerm[6];
		Calendar startDate = Calendar.getInstance();
		startDate.add(Calendar.DATE, -11);
		java.util.Date completedDate = startDate.getTime();
		// set term query
		tsqt[0] = new TaskSearchQueryTerm();
		tsqt[0]._operator = "=";
		tsqt[0].value = "NMSB";
		tsqt[0].fields = (new String[] { "#{currentTask.taskData.Task_Data.workQueue}" });
		tsqt[1] = new TaskSearchQueryTerm();
		tsqt[1]._operator = "=";
		tsqt[1].value = "2FAD9E78-AD6F-50D2-FA3B-628375B5C488";
		tsqt[1].fields = (new String[] { "taskTypeID" });
		tsqt[2] = new TaskSearchQueryTerm();
		tsqt[2]._operator = "=";
		tsqt[2].value = getReportSession();
		tsqt[2].fields = (new String[] { "#{currentTask.taskData.Student_Data.sessionCode}" });
		tsqt[3] = new TaskSearchQueryTerm();
		tsqt[3]._operator = "=";
		tsqt[3].value = "active";
		tsqt[3].fields = (new String[] { "status" });
		tsqt[4] = new TaskSearchQueryTerm();
		tsqt[4]._operator = "<";
		tsqt[4].value = completedDate.getTime();
		tsqt[4].fields = (new String[] { "createdDate" });
		tsqt[5] = new TaskSearchQueryTerm();
		tsqt[5]._operator = "=";
		tsqt[5].value = "STUDENTAPPLICATION";
		tsqt[5].fields = (new String[] { "#{currentTask.taskData.task_Data.taskType}" });
		tsq.terms = tsqt;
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

	public String getOAPSLAReportTasksUG() {

		Boolean includeTaskData = false;
		TaskSearchQuery tsq = new TaskSearchQuery();
		TaskSearchQueryTerm[] tsqt = new TaskSearchQueryTerm[7];
		Calendar startDate = Calendar.getInstance();
		startDate.add(Calendar.DATE, -11);
		java.util.Date completedDate = startDate.getTime();
		// set term query
		tsqt[0] = new TaskSearchQueryTerm();
		tsqt[0]._operator = "<>";
		tsqt[0].value = "PG";
		tsqt[0].fields = (new String[] { "#{currentTask.taskData.Task_Data.workQueue}" });
		tsqt[1] = new TaskSearchQueryTerm();
		tsqt[1]._operator = "<>";
		tsqt[1].value = "NMSB";
		tsqt[1].fields = (new String[] { "#{currentTask.taskData.Task_Data.workQueue}" });
		tsqt[2] = new TaskSearchQueryTerm();
		tsqt[2]._operator = "=";
		tsqt[2].value = "2FAD9E78-AD6F-50D2-FA3B-628375B5C488";
		tsqt[2].fields = (new String[] { "taskTypeID" });
		tsqt[3] = new TaskSearchQueryTerm();
		tsqt[3]._operator = "=";
		tsqt[3].value = getReportSession();
		tsqt[3].fields = (new String[] { "#{currentTask.taskData.Student_Data.sessionCode}" });
		tsqt[4] = new TaskSearchQueryTerm();
		tsqt[4]._operator = "=";
		tsqt[4].value = "active";
		tsqt[4].fields = (new String[] { "status" });
		tsqt[5] = new TaskSearchQueryTerm();
		tsqt[5]._operator = "<";
		tsqt[5].value = completedDate.getTime();
		tsqt[5].fields = (new String[] { "createdDate" });
		tsqt[6] = new TaskSearchQueryTerm();
		tsqt[6]._operator = "=";
		tsqt[6].value = "STUDENTAPPLICATION";
		tsqt[6].fields = (new String[] { "#{currentTask.taskData.task_Data.taskType}" });
		tsq.terms = tsqt;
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

	public void populateStats(oapsla_output report, Date dateReceived) {

		try {
			// SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar inputCalDate = Calendar.getInstance();
			inputCalDate.setTime(dateReceived);
			// determine number of days old between todays date and the task created date
			int days = (int) calulateDaysDiff(dateReceived);

			if (days >= 12 && days <= 15) {
				report.setDays_12_15();
				report.setTotal();
				getTotalReport().setDays_12_15();
				getTotalReport().setTotal();
			}
			if (days >= 16 && days <= 20) {
				report.setDays_16_20();
				report.setTotal();
				getTotalReport().setDays_16_20();
				getTotalReport().setTotal();
			}
			if (days >= 21 && days <= 25) {
				report.setDays_21_25();
				report.setTotal();
				getTotalReport().setDays_21_25();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days(days - 20);
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days(days - 20);
				getTotalReport().setTotal();
			}
			if (days >= 26 && days <= 30) {
				report.setDays_26_30();
				report.setTotal();
				getTotalReport().setDays_26_30();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days(days - 20);
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days(days - 20);
				getTotalReport().setTotal();
			}
			if (days >= 31 && days <= 35) {
				report.setDays_31_35();
				report.setTotal();
				getTotalReport().setDays_31_35();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days(days - 20);
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days(days - 20);
				getTotalReport().setTotal();
			}
			if (days >= 36 && days <= 40) {
				report.setDays_36_40();
				report.setTotal();
				getTotalReport().setDays_36_40();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days(days - 20);
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days(days - 20);
				getTotalReport().setTotal();
			}
			if (days >= 41 && days <= 45) {
				report.setDays_41_45();
				report.setTotal();
				getTotalReport().setDays_41_45();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days(days - 20);
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days(days - 20);
				getTotalReport().setTotal();
			}
			if (days >= 46 && days <= 50) {
				report.setDays_46_50();
				report.setTotal();
				getTotalReport().setDays_46_50();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days(days - 20);
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days(days - 20);
				getTotalReport().setTotal();
			}
			if (days >= 51 && days <= 55) {
				report.setDays_51_55();
				report.setTotal();
				getTotalReport().setDays_51_55();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days(days - 20);
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days(days - 20);
				getTotalReport().setTotal();
			}
			if (days >= 56 && days <= 60) {
				report.setDays_56_60();
				report.setTotal();
				getTotalReport().setDays_56_60();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days(days - 20);
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days(days - 20);
				getTotalReport().setTotal();
			}
			if (days >= 61 && days <= 65) {
				report.setDays_61_65();
				report.setTotal();
				getTotalReport().setDays_61_65();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days(days - 20);
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days(days - 20);
				getTotalReport().setTotal();
			}
			if (days >= 66 && days <= 100) {
				report.setDays_66_100();
				report.setTotal();
				getTotalReport().setDays_66_100();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days(days - 20);
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days(days - 20);
				getTotalReport().setTotal();
			}
			if (days >= 101) {
				report.setDays_100_over();
				report.setTotal();
				getTotalReport().setDays_100_over();
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days(days - 20);
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days(days - 20);
				getTotalReport().setTotal();
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}

	}

	public void populateStats(oapsla_output report, String dateReceived) {

		try {
			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			// format dateReceived
			Date inputDate = df.parse(dateReceived);
			Calendar inputCalDate = Calendar.getInstance();
			inputCalDate.setTime(inputDate);
			if ((inputCalDate.before(getDaysParams().getDate12()) || inputCalDate.equals(getDaysParams().getDate12()))
					&& (inputCalDate.after(getDaysParams().getDate15()) || inputCalDate.equals(getDaysParams().getDate15()))) {
				report.setDays_12_15();
				report.setTotal();
				getTotalReport().setDays_12_15();

			}
			if ((inputCalDate.before(getDaysParams().getDate16()) || inputCalDate.equals(getDaysParams().getDate16()))
					&& (inputCalDate.after(getDaysParams().getDate20()) || inputCalDate.equals(getDaysParams().getDate20()))) {
				report.setDays_16_20();
				report.setTotal();
				getTotalReport().setDays_16_20();
			}
			if ((inputCalDate.before(getDaysParams().getDate21()) || inputCalDate.equals(getDaysParams().getDate21()))
					&& (inputCalDate.after(getDaysParams().getDate25()) || inputCalDate.equals(getDaysParams().getDate25()))) {
				report.setDays_21_25();
				report.setTotal();
				getTotalReport().setDays_21_25();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
			}
			if ((inputCalDate.before(getDaysParams().getDate26()) || inputCalDate.equals(getDaysParams().getDate26()))
					&& (inputCalDate.after(getDaysParams().getDate30()) || inputCalDate.equals(getDaysParams().getDate30()))) {
				report.setDays_26_30();
				report.setTotal();
				getTotalReport().setDays_26_30();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
			}
			if ((inputCalDate.before(getDaysParams().getDate31()) || inputCalDate.equals(getDaysParams().getDate31()))
					&& (inputCalDate.after(getDaysParams().getDate35()) || inputCalDate.equals(getDaysParams().getDate35()))) {
				report.setDays_31_35();
				report.setTotal();
				getTotalReport().setDays_31_35();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
			}
			if ((inputCalDate.before(getDaysParams().getDate36()) || inputCalDate.equals(getDaysParams().getDate36()))
					&& (inputCalDate.after(getDaysParams().getDate40()) || inputCalDate.equals(getDaysParams().getDate40()))) {
				report.setDays_36_40();
				report.setTotal();
				getTotalReport().setDays_36_40();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
			}
			if ((inputCalDate.before(getDaysParams().getDate41()) || inputCalDate.equals(getDaysParams().getDate41()))
					&& (inputCalDate.after(getDaysParams().getDate45()) || inputCalDate.equals(getDaysParams().getDate45()))) {
				report.setDays_41_45();
				report.setTotal();
				getTotalReport().setDays_41_45();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
			}
			if ((inputCalDate.before(getDaysParams().getDate46()) || inputCalDate.equals(getDaysParams().getDate46()))
					&& (inputCalDate.after(getDaysParams().getDate50()) || inputCalDate.equals(getDaysParams().getDate50()))) {
				report.setDays_46_50();
				report.setTotal();
				getTotalReport().setDays_46_50();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
			}
			if ((inputCalDate.before(getDaysParams().getDate51()) || inputCalDate.equals(getDaysParams().getDate51()))
					&& (inputCalDate.after(getDaysParams().getDate55()) || inputCalDate.equals(getDaysParams().getDate55()))) {
				report.setDays_51_55();
				report.setTotal();
				getTotalReport().setDays_51_55();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
			}
			if ((inputCalDate.before(getDaysParams().getDate56()) || inputCalDate.equals(getDaysParams().getDate56()))
					&& (inputCalDate.after(getDaysParams().getDate60()) || inputCalDate.equals(getDaysParams().getDate60()))) {
				report.setDays_56_60();
				report.setTotal();
				getTotalReport().setDays_56_60();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
			}
			if ((inputCalDate.before(getDaysParams().getDate61()) || inputCalDate.equals(getDaysParams().getDate61()))
					&& (inputCalDate.after(getDaysParams().getDate65()) || inputCalDate.equals(getDaysParams().getDate65()))) {
				report.setDays_61_65();
				report.setTotal();
				getTotalReport().setDays_61_65();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
			}
			if ((inputCalDate.before(getDaysParams().getDate66()) || inputCalDate.equals(getDaysParams().getDate66()))
					&& (inputCalDate.after(getDaysParams().getDate100()) || inputCalDate.equals(getDaysParams().getDate100()))) {
				report.setDays_66_100();
				report.setTotal();
				getTotalReport().setDays_66_100();
				// set values to calculate average time over 20 days
				report.setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setAvgOver20DaysCounter();
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
			}
			if ((inputCalDate.before(getDaysParams().getDate101()) || inputCalDate.equals(getDaysParams().getDate101()))) {
				report.setDays_100_over();
				report.setTotal();
				getTotalReport().setDays_100_over();
				report.setAvgOver20DaysCounter();
				getTotalReport().setAvgOver20DaysCounter();
				report.setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
				getTotalReport().setTotalOver20Days((getDaysParams().getDate20().get(Calendar.DAY_OF_YEAR) - inputCalDate.get(Calendar.DAY_OF_YEAR)));
			}

			getTotalReport().setTotal();

		} catch (Exception e) {
			throw new RuntimeException(e);
		}

	}

	public com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview getMis_reportingdefaultviewview() {
		if (mis_reportingdefaultviewview == null) {
			mis_reportingdefaultviewview = (com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview) resolveExpression("#{Mis_reportingdefaultviewview}");
		}

		resolveDataBinding(MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS, mis_reportingdefaultviewview, "mis_reportingdefaultviewview", false, false);
		return mis_reportingdefaultviewview;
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
		getMis_reportingdefaultviewview().setReportHeader("Outstanding Application Passed Service Level Agreement - [All scheme types]");
		getMis_reportingdefaultviewview().setShowReportFooterBack(true);
		getMis_reportingdefaultviewview().setShowReportFooter(true);
		getMis_reportingdefaultviewview().setShowReportHeader(true);

		setReportExportArray(null);
		return null;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getReportArrayProvider() {
		if (reportArrayProvider == null) {
			reportArrayProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ReportArrayProvider}");
		}

		resolveDataBinding(REPORTARRAYPROVIDER_PROPERTY_BINDINGS, reportArrayProvider, "reportArrayProvider", false, false);
		return reportArrayProvider;
	}

	public oapsla_output[] getReportExportArray() {
		if (reportExportArray == null) {
			reportExportArray = new oapsla_output[4];
			reportExportArray[0] = new oapsla_output();
			reportExportArray[0] = getUGReport();
			reportExportArray[1] = new oapsla_output();
			reportExportArray[1] = getPGReport();
			reportExportArray[2] = new oapsla_output();
			reportExportArray[2] = getNMSBReport();
			reportExportArray[3] = new oapsla_output();
			reportExportArray[3] = getTotalReport();
		}
		return reportExportArray;
	}

	public void setReportExportArray(oapsla_output[] reportExportArray) {
		this.reportExportArray = reportExportArray;
	}

	@SuppressWarnings("deprecation")
	public ITableContentProvider getExportProvider() {
		ITableContentProvider existingProvider = getReportArrayProvider();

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

	public long calulateDaysDiff(Date inputDate) {
		Calendar currentDate = Calendar.getInstance();
		Calendar toDate = Calendar.getInstance();
		toDate.setTime(inputDate);
		long milliseconds2 = currentDate.getTimeInMillis();
		long milliseconds1 = toDate.getTimeInMillis();
		long diff = milliseconds2 - milliseconds1;
		long daysDiff = diff / (24 * 60 * 60 * 1000);
		return daysDiff + 1;

	}
}