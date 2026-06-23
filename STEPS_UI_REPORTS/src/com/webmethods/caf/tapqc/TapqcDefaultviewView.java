/**
 * 
 */
package com.webmethods.caf.tapqc;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.faces.el.ValueBinding;

import com.saas.steps.util.*;
import com.webmethods.caf.faces.data.ITableContentProvider;
import com.webmethods.caf.faces.data.export.CSVExportProvider;
import com.webmethods.caf.portalclient.PortalClient;
import com.webmethods.caf.portalclient.task.PCTaskHelper;
import com.webmethods.caf.portalclient.task.task.Task;
import com.webmethods.caf.portalclient.task.task.TaskSearchQuery;
import com.webmethods.caf.portalclient.task.task.TaskSearchQueryTerm;
import com.webmethods.caf.wsclient.AuthCredentials;

/**
 * @author Francis Lam
 *
 */

public class TapqcDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.tapqc.Tapqc tapqc = null;
	private com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview mis_reportingdefaultviewview = null;
	public String titleReceivedDate;
	private String reportCategory;
	private java.util.Date fromDate;
	private java.util.Date toDate;
	private com.webmethods.caf.faces.data.object.DateRange dateRange;
	// construct a new empty Hashmap for PG task type
	HashMap<String, Integer> PGTypeMap;
	// construct a new empty Hashmap for UG task type
	HashMap<String, Integer> UGTypeMap = new HashMap<String, Integer>();
	// construct a new empty Hashmap for NMSB task type
	HashMap<String, Integer> NMSBTypeMap;
	// construct a new empty Hashmap for alcase task type
	HashMap<String, Integer> CWTypeMap;
	// construct a new empty Hashmap for total task type
	HashMap<String, Integer> totalTypeMap;
	// construct a new empty Hashmap for PG status type
	HashMap<String, Integer> PGStatusMap;
	// construct a new empty Hashmap for UG status type
	HashMap<String, Integer> UGStatusMap;
	// construct a new empty Hashmap for NMSB status type
	HashMap<String, Integer> NMSBStatusMap;
	// construct a new empty Hashmap for alcase status type
	HashMap<String, Integer> CWStatusMap;
	// construct a new empty Hashmap for total status type
	HashMap<String, Integer> totalStatusMap;
	private ArrayList<tapqc_output_display> taskTypeArray;
	private ArrayList<tapqc_output_display> taskStatusArray;
	private ArrayList<tapqc_output_display> taskAllArray;
	private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettasktypes_wsd.GetTaskTypes_WSC getTaskTypes = null;
	private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.GetTaskStatuses_WSC getTaskStatuses = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider taskStatusArrayProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider taskTypeArrayProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider taskAllArrayProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] TASKTYPEARRAYPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{TaskTypeArrayProvider.rowType}", "com.saas.steps.util.tapqc_output_display" },
			{ "#{TaskTypeArrayProvider.rowVariable}", "taskTypeArray" }, { "#{TaskTypeArrayProvider.list}", "#{TapqcDefaultviewView.taskTypeArray}" }, };
	private static final String[][] TASKSTATUSARRAYPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{TaskStatusArrayProvider.rowType}", "com.saas.steps.util.tapqc_output_display" }, { "#{TaskStatusArrayProvider.rowVariable}", "taskStatusArray" },
			{ "#{TaskStatusArrayProvider.list}", "#{TapqcDefaultviewView.taskStatusArray}" }, };
	private static final String[][] MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] { { "#{mis_reportingdefaultviewview.expireWithPageFlow}", "true" }, };
	private static final String[][] TASKALLARRAYPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{TaskAllArrayProvider.rowType}", "com.saas.steps.util.tapqc_output_display" },
			{ "#{TaskAllArrayProvider.rowVariable}", "taskAllArray" }, { "#{TaskAllArrayProvider.list}", "#{TapqcDefaultviewView.taskAllArray}" }, };
	private static final String[][] GETTASKTYPES_PROPERTY_BINDINGS = new String[][] { { "#{getTaskTypes.authCredentials.requiresAuth}", "true" },
			{ "#{getTaskTypes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getTaskTypes.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getTaskTypes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_UI_Report.WSD:getTaskTypes_WSD" }, };
	private static final String[][] GETTASKSTATUSES_PROPERTY_BINDINGS = new String[][] { { "#{getTaskStatuses.authCredentials.requiresAuth}", "true" },
			{ "#{getTaskStatuses.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_UI_Report.WSD:getTaskStatuses_WSD" }, };

	/**************************************************************************************************************************************************************
	 private static final String[][] GENERATEREPORTACTION_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] GETCATEGORIESALLAPPENDEDLIST_PROPERTY_BINDINGS = new String[][] { { "#{GetCategoriesAllAppendedList.authCredentials.requiresAuth}", "true" }, };
	private static final String[][] DATERANGE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] ALLAPPENDEDCATEGORIESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{allAppendedCategoriesProvider.rowVariable}", "allAppendedCategorie" },
			{ "#{allAppendedCategoriesProvider.valueBinding}", "#{allAppendedCategorie.categoryName}" },
			{ "#{allAppendedCategoriesProvider.labelBinding}", "#{allAppendedCategorie.categoryNameDisplayLabel}" },
			{ "#{allAppendedCategoriesProvider.array}", "#{TapqcDefaultviewView.getCategoriesAllAppendedList.result.allAppendedCategories}" }, };
	private static final String[][] GETAPPSTATUS_PROPERTY_BINDINGS = new String[][] { { "#{getAppStatus.authCredentials.requiresAuth}", "true" }, };
	private static final String[][] GETAPPTYPES_PROPERTY_BINDINGS = new String[][] { { "#{getAppTypes.authCredentials.requiresAuth}", "true" }, };

	 *****************************************************************************************************************************************************************************/
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			getGetTaskStatuses().refresh();
			getGetTaskTypes().refresh();
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.tapqc.Tapqc getTapqc() {
		if (tapqc == null) {
			tapqc = (com.webmethods.caf.tapqc.Tapqc) resolveExpression("#{Tapqc}");
		}
		return tapqc;
	}

	public com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview getMis_reportingdefaultviewview() {
		if (mis_reportingdefaultviewview == null) {
			mis_reportingdefaultviewview = (com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview) resolveExpression("#{Mis_reportingdefaultviewview}");
		}

		resolveDataBinding(MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS, mis_reportingdefaultviewview, "mis_reportingdefaultviewview", false, false);
		return mis_reportingdefaultviewview;
	}

	public String getTAPQCReportTasksPG() {
		Boolean includeTaskData = true;
		TaskSearchQuery tsq = new TaskSearchQuery();
		ArrayList<TaskSearchQueryTerm> tsqt = new ArrayList<TaskSearchQueryTerm>();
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
		TaskSearchQueryTerm tmpQuery4 = new TaskSearchQueryTerm();
		tmpQuery4._operator = "=";
		tmpQuery4.value = "active";
		tmpQuery4.fields = (new String[] { "status" });
		tsqt.add(tmpQuery4);
		if (!(getDateRange().getFixedRange() == 0 && getDateRange().getRelativeRange().length() == 0)) {
			TaskSearchQueryTerm tmpQuery5 = new TaskSearchQueryTerm();
			tmpQuery5._operator = ">";
			tmpQuery5.value = getFromDate().getTime();
			tmpQuery5.fields = (new String[] { "createdDate" });
			tsqt.add(tmpQuery5);
			TaskSearchQueryTerm tmpQuery3 = new TaskSearchQueryTerm();
			tmpQuery3._operator = "<";
			tmpQuery3.value = getToDate().getTime();
			tmpQuery3.fields = (new String[] { "createdDate" });
			tsqt.add(tmpQuery3);
		}

		if (!getReportCategory().equals("ALL")) {
			TaskSearchQueryTerm tmpQuery7 = new TaskSearchQueryTerm();
			tmpQuery7._operator = "=";
			tmpQuery7.value = getReportCategory();
			tmpQuery7.fields = (new String[] { "#{currentTask.taskData.Task_Data.category}" });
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
			log("PG task count================================" + taskCount);
			if (taskCount != 0) {
				for (int j = 0; j < taskCount; j++) {
					@SuppressWarnings("unchecked")
					java.util.Hashtable<String, Object> taskValues = (java.util.Hashtable<String, Object>) tsks[j].taskData.get("Task_Data");
					String key = taskValues.get("taskType").toString();
					String statusKey = taskValues.get("status").toString();
					// perform count on type
					if (getPGTypeMap().containsKey(key)) {
						if (key.contains("QA")) {
							// check if the task is allocated to caseworker
							if (taskValues.get("status").equals("In Use")) {
								Integer c = (Integer) getCWTypeMap().get(key);
								getCWTypeMap().put(key, new Integer(c + 1));
								// add to total
								Integer t = (Integer) getCWTypeMap().get("Total");
								getCWTypeMap().put("Total", new Integer(t + 1));
							} else {
								Integer i = (Integer) getPGTypeMap().get(key);
								getPGTypeMap().put(key, new Integer(i + 1));
								// add to total
								Integer t = (Integer) getPGTypeMap().get("Total");
								getPGTypeMap().put("Total", new Integer(t + 1));
							}

						} else {
							// check if the task is allocated to caseworker
							if (taskValues.get("status").equals("In Use") || taskValues.get("status").equals("In QA: Rework")) {
								Integer c = (Integer) getCWTypeMap().get(key);
								getCWTypeMap().put(key, new Integer(c + 1));
								// add to total
								Integer t = (Integer) getCWTypeMap().get("Total");
								getCWTypeMap().put("Total", new Integer(t + 1));
							} else {
								Integer i = (Integer) getPGTypeMap().get(key);
								getPGTypeMap().put(key, new Integer(i + 1));
								// add to total
								Integer t = (Integer) getPGTypeMap().get("Total");
								getPGTypeMap().put("Total", new Integer(t + 1));
							}
						}
					}
					// perform count on status
					if (getPGStatusMap().containsKey(statusKey)) {
						Integer i = (Integer) getPGStatusMap().get(statusKey);
						getPGStatusMap().put(statusKey, new Integer(i + 1));
						// add to total
						Integer t = (Integer) getPGStatusMap().get("Total");
						getPGStatusMap().put("Total", new Integer(t + 1));
					}
				}
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
		return reportCount;
	}

	public String getTAPQCReportTasksUG() {
		Boolean includeTaskData = true;
		TaskSearchQuery tsq = new TaskSearchQuery();
		ArrayList<TaskSearchQueryTerm> tsqt = new ArrayList<TaskSearchQueryTerm>();
		TaskSearchQueryTerm tsqtArray[];
		// set term query
		TaskSearchQueryTerm tmpQuery1 = new TaskSearchQueryTerm();
		tmpQuery1._operator = "<>";
		tmpQuery1.value = "PG";
		tmpQuery1.fields = (new String[] { "#{currentTask.taskData.Task_Data.workQueue}" });
		tsqt.add(tmpQuery1);
		TaskSearchQueryTerm tmpQuery6 = new TaskSearchQueryTerm();
		tmpQuery6._operator = "<>";
		tmpQuery6.value = "NMSB";
		tmpQuery6.fields = (new String[] { "#{currentTask.taskData.Task_Data.workQueue}" });
		tsqt.add(tmpQuery6);
		TaskSearchQueryTerm tmpQuery2 = new TaskSearchQueryTerm();
		tmpQuery2._operator = "=";
		tmpQuery2.value = "2FAD9E78-AD6F-50D2-FA3B-628375B5C488";
		tmpQuery2.fields = (new String[] { "taskTypeID" });
		tsqt.add(tmpQuery2);
		TaskSearchQueryTerm tmpQuery4 = new TaskSearchQueryTerm();
		tmpQuery4._operator = "=";
		tmpQuery4.value = "active";
		tmpQuery4.fields = (new String[] { "status" });
		tsqt.add(tmpQuery4);
		if (!(getDateRange().getFixedRange() == 0 && getDateRange().getRelativeRange().length() == 0)) {
			TaskSearchQueryTerm tmpQuery5 = new TaskSearchQueryTerm();
			tmpQuery5._operator = ">";
			tmpQuery5.value = getFromDate().getTime();
			tmpQuery5.fields = (new String[] { "createdDate" });
			tsqt.add(tmpQuery5);
			TaskSearchQueryTerm tmpQuery3 = new TaskSearchQueryTerm();
			tmpQuery3._operator = "<";
			tmpQuery3.value = getToDate().getTime();
			tmpQuery3.fields = (new String[] { "createdDate" });
			tsqt.add(tmpQuery3);
		}

		if (!getReportCategory().equals("ALL")) {
			TaskSearchQueryTerm tmpQuery7 = new TaskSearchQueryTerm();
			tmpQuery7._operator = "=";
			tmpQuery7.value = getReportCategory();
			tmpQuery7.fields = (new String[] { "#{currentTask.taskData.Task_Data.category}" });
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
			log("UG task count================================" + taskCount);
			if (taskCount != 0) {
				for (int j = 0; j < taskCount; j++) {
					@SuppressWarnings("unchecked")
					java.util.Hashtable<String, Object> taskValues = (java.util.Hashtable<String, Object>) tsks[j].taskData.get("Task_Data");
					String key = taskValues.get("taskType").toString();
					String statusKey = taskValues.get("status").toString();
					// perform count on type
					if (getUGTypeMap().containsKey(key)) {
						if (key.contains("QA")) {
							// check if the task is allocated to caseworker
							if (taskValues.get("status").equals("In Use")) {
								Integer c = (Integer) getCWTypeMap().get(key);
								getCWTypeMap().put(key, new Integer(c + 1));
								// add to total
								Integer t = (Integer) getCWTypeMap().get("Total");
								getCWTypeMap().put("Total", new Integer(t + 1));
							} else {
								Integer i = (Integer) getUGTypeMap().get(key);
								getUGTypeMap().put(key, new Integer(i + 1));
								// add to total
								Integer t = (Integer) getUGTypeMap().get("Total");
								getUGTypeMap().put("Total", new Integer(t + 1));
							}

						} else {
							// check if the task is allocated to caseworker
							if (taskValues.get("status").equals("In Use") || taskValues.get("status").equals("In QA: Rework")) {
								Integer c = (Integer) getCWTypeMap().get(key);
								getCWTypeMap().put(key, new Integer(c + 1));
								// add to total
								Integer t = (Integer) getCWTypeMap().get("Total");
								getCWTypeMap().put("Total", new Integer(t + 1));
							} else {
								Integer i = (Integer) getUGTypeMap().get(key);
								getUGTypeMap().put(key, new Integer(i + 1));
								// add to total
								Integer t = (Integer) getUGTypeMap().get("Total");
								getUGTypeMap().put("Total", new Integer(t + 1));
							}
						}
					}
					// perform count on status
					if (getUGStatusMap().containsKey(statusKey)) {
						Integer i = (Integer) getUGStatusMap().get(statusKey);
						getUGStatusMap().put(statusKey, new Integer(i + 1));
						// add to total
						Integer t = (Integer) getUGStatusMap().get("Total");
						getUGStatusMap().put("Total", new Integer(t + 1));
					}
				}
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
		return reportCount;
	}

	public String getTAPQCReportTasksNMSB() {
		Boolean includeTaskData = true;
		TaskSearchQuery tsq = new TaskSearchQuery();
		ArrayList<TaskSearchQueryTerm> tsqt = new ArrayList<TaskSearchQueryTerm>();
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
		TaskSearchQueryTerm tmpQuery4 = new TaskSearchQueryTerm();
		tmpQuery4._operator = "=";
		tmpQuery4.value = "active";
		tmpQuery4.fields = (new String[] { "status" });
		tsqt.add(tmpQuery4);
		if (!(getDateRange().getFixedRange() == 0 && getDateRange().getRelativeRange().length() == 0)) {
			TaskSearchQueryTerm tmpQuery5 = new TaskSearchQueryTerm();
			tmpQuery5._operator = ">";
			tmpQuery5.value = getFromDate().getTime();
			tmpQuery5.fields = (new String[] { "createdDate" });
			tsqt.add(tmpQuery5);
			TaskSearchQueryTerm tmpQuery3 = new TaskSearchQueryTerm();
			tmpQuery3._operator = "<";
			tmpQuery3.value = getToDate().getTime();
			tmpQuery3.fields = (new String[] { "createdDate" });
			tsqt.add(tmpQuery3);
		}

		if (!getReportCategory().equals("ALL")) {
			TaskSearchQueryTerm tmpQuery7 = new TaskSearchQueryTerm();
			tmpQuery7._operator = "=";
			tmpQuery7.value = getReportCategory();
			tmpQuery7.fields = (new String[] { "#{currentTask.taskData.Task_Data.category}" });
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
			log("NMSB task count================================" + taskCount);
			if (taskCount != 0) {
				for (int j = 0; j < taskCount; j++) {
					@SuppressWarnings("unchecked")
					java.util.Hashtable<String, Object> taskValues = (java.util.Hashtable<String, Object>) tsks[j].taskData.get("Task_Data");
					String key = taskValues.get("taskType").toString();
					String statusKey = taskValues.get("status").toString();
					// perform count on type
					if (getNMSBTypeMap().containsKey(key)) {
						if (key.contains("QA")) {
							// check if the task is allocated to caseworker
							if (taskValues.get("status").equals("In Use")) {
								Integer c = (Integer) getCWTypeMap().get(key);
								getCWTypeMap().put(key, new Integer(c + 1));
								// add to total
								Integer t = (Integer) getCWTypeMap().get("Total");
								getCWTypeMap().put("Total", new Integer(t + 1));
							} else {
								Integer i = (Integer) getNMSBTypeMap().get(key);
								getNMSBTypeMap().put(key, new Integer(i + 1));
								// add to total
								Integer t = (Integer) getNMSBTypeMap().get("Total");
								getNMSBTypeMap().put("Total", new Integer(t + 1));
							}

						} else {
							// check if the task is allocated to caseworker
							if (taskValues.get("status").equals("In Use") || taskValues.get("status").equals("In QA: Rework")) {
								Integer c = (Integer) getCWTypeMap().get(key);
								getCWTypeMap().put(key, new Integer(c + 1));
								// add to total
								Integer t = (Integer) getCWTypeMap().get("Total");
								getCWTypeMap().put("Total", new Integer(t + 1));
							} else {
								Integer i = (Integer) getNMSBTypeMap().get(key);
								getNMSBTypeMap().put(key, new Integer(i + 1));
								// add to total
								Integer t = (Integer) getNMSBTypeMap().get("Total");
								getNMSBTypeMap().put("Total", new Integer(t + 1));
							}
						}
					}
					// perform count on status
					if (getNMSBStatusMap().containsKey(statusKey)) {
						Integer i = (Integer) getNMSBStatusMap().get(statusKey);
						getNMSBStatusMap().put(statusKey, new Integer(i + 1));
						// add to total
						Integer t = (Integer) getNMSBStatusMap().get("Total");
						getNMSBStatusMap().put("Total", new Integer(t + 1));
					}
				}
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
		return reportCount;
	}

	public String getTitleReceivedDate() {
		if (!(getDateRange().getFixedRange() == 0 && getDateRange().getRelativeRange().length() == 0)) {
			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			String from = df.format(getDateRange().calculateStart());
			String to = df.format(getDateRange().calculateEnd());
			this.titleReceivedDate = from + "-" + to;

		} else {
			this.titleReceivedDate = "All";
		}
		return titleReceivedDate;
	}

	public void setTitleReceivedDate(String titleReceivedDate) {
		this.titleReceivedDate = titleReceivedDate;
	}

	public String getReportCategory() {
		return reportCategory;
	}

	public void setReportCategory(String reportCategory) {
		this.reportCategory = reportCategory;
	}

	public java.util.Date getFromDate() {
		this.fromDate = getDateRange().calculateStart();
		return fromDate;
	}

	public void setFromDate(java.util.Date fromDate) {
		this.fromDate = fromDate;
	}

	public java.util.Date getToDate() {
		this.toDate = getDateRange().calculateEnd();
		return toDate;
	}

	public void setToDate(java.util.Date toDate) {
		this.toDate = toDate;
	}

	public com.webmethods.caf.faces.data.object.DateRange getDateRange() {
		return dateRange;
	}

	public void setDateRange(com.webmethods.caf.faces.data.object.DateRange dateRange) {
		this.dateRange = dateRange;
	}

	public HashMap<String, Integer> getUGTypeMap() {
		if (UGTypeMap == null) {
			UGTypeMap = new HashMap<String, Integer>();
			for (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettasktypes_wsd.GenericDD type : getGetTaskTypes().getResult().getTaskTypes()) {
				UGTypeMap.put(type.getValue(), new Integer(0));
			}
			// add total
			UGTypeMap.put("Total", new Integer(0));
		}
		return UGTypeMap;
	}

	public void setUGTypeMap(HashMap<String, Integer> typeMap) {
		UGTypeMap = typeMap;
	}

	public HashMap<String, Integer> getPGTypeMap() {
		if (PGTypeMap == null) {
			PGTypeMap = new HashMap<String, Integer>();
			for (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettasktypes_wsd.GenericDD type : getGetTaskTypes().getResult().getTaskTypes()) {
				PGTypeMap.put(type.getValue(), new Integer(0));
			}
			// add total
			PGTypeMap.put("Total", new Integer(0));
		}
		return PGTypeMap;
	}

	public void setPGTypeMap(HashMap<String, Integer> typeMap) {
		PGTypeMap = typeMap;
	}

	public HashMap<String, Integer> getNMSBTypeMap() {
		if (NMSBTypeMap == null) {
			NMSBTypeMap = new HashMap<String, Integer>();
			for (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettasktypes_wsd.GenericDD type : getGetTaskTypes().getResult().getTaskTypes()) {
				NMSBTypeMap.put(type.getValue(), new Integer(0));
			}
			// add total
			NMSBTypeMap.put("Total", new Integer(0));
		}
		return NMSBTypeMap;
	}

	public void setNMSBTypeMap(HashMap<String, Integer> typeMap) {
		NMSBTypeMap = typeMap;
	}

	public HashMap<String, Integer> getCWTypeMap() {
		if (CWTypeMap == null) {
			CWTypeMap = new HashMap<String, Integer>();
			for (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettasktypes_wsd.GenericDD type : getGetTaskTypes().getResult().getTaskTypes()) {
				CWTypeMap.put(type.getValue(), new Integer(0));
			}
			// add total
			CWTypeMap.put("Total", new Integer(0));
		}
		return CWTypeMap;
	}

	public void setCWTypeMap(HashMap<String, Integer> typeMap) {
		CWTypeMap = typeMap;
	}

	public HashMap<String, Integer> getTotalTypeMap() {
		if (totalTypeMap == null) {
			totalTypeMap = new HashMap<String, Integer>();
			for (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettasktypes_wsd.GenericDD type : getGetTaskTypes().getResult().getTaskTypes()) {
				totalTypeMap.put(type.getValue(), new Integer(0));
			}
			// add total
			totalTypeMap.put("Total", new Integer(0));
		}
		return totalTypeMap;
	}

	public void setTotalTypeMap(HashMap<String, Integer> totalTypeMap) {
		this.totalTypeMap = totalTypeMap;
	}

	public HashMap<String, Integer> getUGStatusMap() {
		if (UGStatusMap == null) {
			UGStatusMap = new HashMap<String, Integer>();
			for (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.GenericDD type : getGetTaskStatuses().getResult().getTaskStatuses()) {
				UGStatusMap.put(type.getValue(), new Integer(0));
			}
			// add total
			UGStatusMap.put("Total", new Integer(0));
		}
		return UGStatusMap;
	}

	public void setUGStatusMap(HashMap<String, Integer> statusMap) {
		UGStatusMap = statusMap;
	}

	public HashMap<String, Integer> getPGStatusMap() {
		if (PGStatusMap == null) {
			PGStatusMap = new HashMap<String, Integer>();
			for (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.GenericDD type : getGetTaskStatuses().getResult().getTaskStatuses()) {
				PGStatusMap.put(type.getValue(), new Integer(0));
			}
			// add total
			PGStatusMap.put("Total", new Integer(0));
		}
		return PGStatusMap;
	}

	public void setPGStatusMap(HashMap<String, Integer> statusMap) {
		PGStatusMap = statusMap;
	}

	public HashMap<String, Integer> getNMSBStatusMap() {
		if (NMSBStatusMap == null) {
			NMSBStatusMap = new HashMap<String, Integer>();
			for (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.GenericDD type : getGetTaskStatuses().getResult().getTaskStatuses()) {
				NMSBStatusMap.put(type.getValue(), new Integer(0));
			}
			// add total
			NMSBStatusMap.put("Total", new Integer(0));
		}
		return NMSBStatusMap;
	}

	public void setNMSBStatusMap(HashMap<String, Integer> statusMap) {
		NMSBStatusMap = statusMap;
	}

	public HashMap<String, Integer> getCWStatusMap() {
		if (CWStatusMap == null) {
			CWStatusMap = new HashMap<String, Integer>();
			for (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.GenericDD type : getGetTaskStatuses().getResult().getTaskStatuses()) {
				CWStatusMap.put(type.getValue(), new Integer(0));
			}
			// add total
			CWStatusMap.put("Total", new Integer(0));
		}
		return CWStatusMap;
	}

	public void setCWStatusMap(HashMap<String, Integer> statusMap) {
		CWStatusMap = statusMap;
	}

	public HashMap<String, Integer> getTotalStatusMap() {
		if (totalStatusMap == null) {
			totalStatusMap = new HashMap<String, Integer>();
			for (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.GenericDD type : getGetTaskStatuses().getResult().getTaskStatuses()) {
				totalStatusMap.put(type.getValue(), new Integer(0));
			}
			// add total
			totalStatusMap.put("Total", new Integer(0));
		}
		return totalStatusMap;
	}

	public void setTotalStatusMap(HashMap<String, Integer> totalStatusMap) {
		this.totalStatusMap = totalStatusMap;
	}

	public ArrayList<tapqc_output_display> getTaskTypeArray() {
		if (taskTypeArray == null) {
			this.taskTypeArray = new ArrayList<tapqc_output_display>();
		}
		return taskTypeArray;
	}

	public void setTaskTypeArray(ArrayList<tapqc_output_display> taskTypeArray) {
		this.taskTypeArray = taskTypeArray;
	}

	public ArrayList<tapqc_output_display> getTaskStatusArray() {
		if (taskStatusArray == null) {
			this.taskStatusArray = new ArrayList<tapqc_output_display>();
		}
		return taskStatusArray;
	}

	public void setTaskStatusArray(ArrayList<tapqc_output_display> taskStatusArray) {
		this.taskStatusArray = taskStatusArray;
	}

	public ArrayList<tapqc_output_display> getTaskAllArray() {
		if (taskAllArray == null) {
			taskAllArray = new ArrayList<tapqc_output_display>();
			if (taskAllArray.addAll(getTaskTypeArray())) {
				if (taskAllArray.addAll(getTaskStatusArray())) {
				}
			}
		}
		return taskAllArray;
	}

	public void setTaskAllArray(ArrayList<tapqc_output_display> taskAllArray) {
		this.taskAllArray = taskAllArray;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettasktypes_wsd.GetTaskTypes_WSC getGetTaskTypes() {
		if (getTaskTypes == null) {
			getTaskTypes = (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettasktypes_wsd.GetTaskTypes_WSC) resolveExpression("#{GetTaskTypes}");
		}

		resolveDataBinding(GETTASKTYPES_PROPERTY_BINDINGS, getTaskTypes, "getTaskTypes", false, false);
		return getTaskTypes;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.GetTaskStatuses_WSC getGetTaskStatuses() {
		if (getTaskStatuses == null) {
			getTaskStatuses = (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.GetTaskStatuses_WSC) resolveExpression("#{GetTaskStatuses}");
		}

		resolveDataBinding(GETTASKSTATUSES_PROPERTY_BINDINGS, getTaskStatuses, "getTaskStatuses", false, false);
		return getTaskStatuses;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getTaskTypeArrayProvider() {
		if (taskTypeArrayProvider == null) {
			taskTypeArrayProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{TaskTypeArrayProvider}");
		}

		resolveDataBinding(TASKTYPEARRAYPROVIDER_PROPERTY_BINDINGS, taskTypeArrayProvider, "taskTypeArrayProvider", false, false);
		return taskTypeArrayProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getTaskStatusArrayProvider() {
		if (taskStatusArrayProvider == null) {
			taskStatusArrayProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{TaskStatusArrayProvider}");
		}

		resolveDataBinding(TASKSTATUSARRAYPROVIDER_PROPERTY_BINDINGS, taskStatusArrayProvider, "taskStatusArrayProvider", false, false);
		return taskStatusArrayProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getTaskAllArrayProvider() {
		if (taskAllArrayProvider == null) {
			taskAllArrayProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{TaskAllArrayProvider}");
		}

		resolveDataBinding(TASKALLARRAYPROVIDER_PROPERTY_BINDINGS, taskAllArrayProvider, "taskAllArrayProvider", false, false);
		return taskAllArrayProvider;
	}

	public String generateReportAction() {
		setTaskTypeArray(null);
		setTaskStatusArray(null);
		setPGStatusMap(null);
		setPGTypeMap(null);
		setUGStatusMap(null);
		setUGTypeMap(null);
		setNMSBStatusMap(null);
		setNMSBTypeMap(null);
		setCWStatusMap(null);
		setCWTypeMap(null);
		setTotalStatusMap(null);
		setTotalTypeMap(null);
		setTaskAllArray(null);
		// query task engine for UG, PG, NMSB.
		getTAPQCReportTasksNMSB();
		getTAPQCReportTasksPG();
		getTAPQCReportTasksUG();
		// populate output type array
		populateTypeStats();
		// populate output status array
		populateStatusStats();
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

		getMis_reportingdefaultviewview().setShowReportPanel(true);
		getMis_reportingdefaultviewview().setReportHeader(
				"Outstanding tasks. Received: [" + getTitleReceivedDate() + "]. Category: [" + getMis_reportingdefaultviewview().getTitleCategoryDisplayName() + "]");
		getMis_reportingdefaultviewview().setShowReportFooter(true);
		getMis_reportingdefaultviewview().setShowReportHeader(true);
		return null;
	}

	@SuppressWarnings("deprecation")
	public ITableContentProvider getExportProvider() {
		ITableContentProvider existingProvider = getTaskAllArrayProvider();

		Map<String, ValueBinding> keys = new LinkedHashMap<String, ValueBinding>();
		keys.put("Task Type", createValueBinding("#{taskAllArray.task}"));
		keys.put("Undergraduate", createValueBinding("#{taskAllArray.undergraduate}"));
		keys.put("Postgraduate", createValueBinding("#{taskAllArray.postgraduate}"));
		keys.put("Nursing and Midwifery", createValueBinding("#{taskAllArray.nmsb}"));
		keys.put("Allocated to Caseworker", createValueBinding("#{taskAllArray.caseworker}"));
		keys.put("Total", createValueBinding("#{taskAllArray.total}"));

		return new CSVExportProvider(existingProvider, keys, "taskAllArray");
	}

	private void populateTypeStats() {
		ArrayList<com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettasktypes_wsd.GenericDD> appTypeArrayWithTotal = new ArrayList<com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettasktypes_wsd.GenericDD>();
		com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettasktypes_wsd.GenericDD total = new com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettasktypes_wsd.GenericDD();

		for (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettasktypes_wsd.GenericDD tt : getGetTaskTypes().getResult().getTaskTypes()) {
			appTypeArrayWithTotal.add(tt);
		}
		total.setLabel("Total");
		total.setValue("Total");
		appTypeArrayWithTotal.add(total);
		for (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettasktypes_wsd.GenericDD tt : appTypeArrayWithTotal) {
			tapqc_output_display output = new tapqc_output_display();
			output.setTask(tt.getLabel());
			// set P value
			Integer pval = (Integer) getPGTypeMap().get(tt.getValue());
			output.setPostgraduate(Integer.toString(getPGTypeMap().get(tt.getValue())));
			// set U value
			Integer uval = (Integer) getUGTypeMap().get(tt.getValue());
			output.setUndergraduate(Integer.toString(getUGTypeMap().get(tt.getValue())));
			// set NMSB value
			Integer nval = (Integer) getNMSBTypeMap().get(tt.getValue());
			output.setNmsb(Integer.toString(getNMSBTypeMap().get(tt.getValue())));
			// set caseworker value
			Integer cval = (Integer) getCWTypeMap().get(tt.getValue());
			output.setCaseworker(Integer.toString(getCWTypeMap().get(tt.getValue())));
			// set total
			Integer tval = pval + uval + nval + cval;
			output.setTotal(Integer.toString(tval));
			getTaskTypeArray().add(output);
		}

	}

	private void populateStatusStats() {
		ArrayList<com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.GenericDD> appStatusArrayWithTotal = new ArrayList<com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.GenericDD>();
		com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.GenericDD total = new com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.GenericDD();

		for (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.GenericDD tt : getGetTaskStatuses().getResult().getTaskStatuses()) {
			appStatusArrayWithTotal.add(tt);
		}
		total.setLabel("Total");
		total.setValue("Total");
		appStatusArrayWithTotal.add(total);
		for (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.GenericDD tt : appStatusArrayWithTotal) {
			tapqc_output_display output = new tapqc_output_display();
			output.setTask(tt.getLabel());
			// set P value
			Integer pval = (Integer) getPGStatusMap().get(tt.getValue());
			output.setPostgraduate(Integer.toString(getPGStatusMap().get(tt.getValue())));
			// set U value
			Integer uval = (Integer) getUGStatusMap().get(tt.getValue());
			output.setUndergraduate(Integer.toString(getUGStatusMap().get(tt.getValue())));
			// set NMSB value
			Integer nval = (Integer) getNMSBStatusMap().get(tt.getValue());
			output.setNmsb(Integer.toString(getNMSBStatusMap().get(tt.getValue())));
			// set caseworker value
			Integer cval = (Integer) getCWStatusMap().get(tt.getValue());
			output.setCaseworker(Integer.toString(getCWStatusMap().get(tt.getValue())));
			// set total
			Integer tval = pval + uval + nval + cval;
			output.setTotal(Integer.toString(tval));
			getTaskStatusArray().add(output);
		}

	}

}