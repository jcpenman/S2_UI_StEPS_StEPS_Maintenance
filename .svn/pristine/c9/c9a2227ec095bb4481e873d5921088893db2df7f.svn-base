/**
 * 
 */
package com.webmethods.caf.nottsa;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.faces.el.ValueBinding;

import com.saas.steps.util.nottsa_output;
import com.saas.steps.util.nottsa_output_display;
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

public class NottsaDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.nottsa.Nottsa nottsa = null;
	private com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview mis_reportingdefaultviewview = null;
	private ArrayList<nottsa_output> reportArrayList;
	private ArrayList<nottsa_output> reportTypeArrayList;
	private ArrayList<nottsa_output> reportStatusArrayList;
	private List<nottsa_output_display> reportTypeOutput;
	HashMap<String, nottsa_output> taskTotalMap;
	private List<nottsa_output_display> reportStatusOutput;
	private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettasktypes_wsd.GetTaskTypes_WSC getTaskTypes = null;
	private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.GetTaskStatuses_WSC getTaskStatuses = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider reportArrayListProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider reportTypeOutputProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider reportStatusOutputProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{mis_reportingdefaultviewview.expireWithPageFlow}", "true"},
	};
	private static final String[][] REPORTARRAYLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ReportArrayListProvider.rowType}", "com.saas.steps.util.nottsa_output"},
		{"#{ReportArrayListProvider.rowVariable}", "reportArrayList"},
		{"#{ReportArrayListProvider.list}", "#{NottsaDefaultviewView.reportArrayList}"},
	};
	private static final String[][] REPORTTYPEOUTPUTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ReportTypeOutputProvider.rowType}", "com.saas.steps.util.nottsa_output_display"},
		{"#{ReportTypeOutputProvider.rowVariable}", "reportTypeOutput"},
		{"#{ReportTypeOutputProvider.list}", "#{NottsaDefaultviewView.reportTypeOutput}"},
	};
	private static final String[][] REPORTSTATUSOUTPUTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ReportStatusOutputProvider.rowType}", "com.saas.steps.util.nottsa_output_display"},
		{"#{ReportStatusOutputProvider.rowVariable}", "reportStatusOutput"},
		{"#{ReportStatusOutputProvider.list}", "#{NottsaDefaultviewView.reportStatusOutput}"},
	};
	private static final String[][] GETTASKSTATUSES_PROPERTY_BINDINGS = new String[][] {
		{"#{getTaskStatuses.authCredentials.requiresAuth}", "true"},
		{"#{getTaskStatuses.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_UI_Report.WSD:getTaskStatuses_WSD"},
		{"#{getTaskStatuses.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getTaskStatuses.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETTASKTYPES_PROPERTY_BINDINGS = new String[][] {
		{"#{getTaskTypes.authCredentials.requiresAuth}", "true"},
		{"#{getTaskTypes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_UI_Report.WSD:getTaskTypes_WSD"},
		{"#{getTaskTypes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getTaskTypes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	
	/**********************************************************************************************************************************************
	 private static final String[][] REPORTTYPEARRAYLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ReportTypeArrayListProvider.rowType}", "com.saas.steps.util.nottsa_output"},
		{"#{ReportTypeArrayListProvider.rowVariable}", "reportTypeArrayList"},
		{"#{ReportTypeArrayListProvider.list}", "#{NottsaDefaultviewView.reportTypeArrayList}"},
	};
	private static final String[][] REPORTSTATUSARRAYLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ReportStatusArrayListProvider.rowType}", "com.saas.steps.util.nottsa_output"},
		{"#{ReportStatusArrayListProvider.rowVariable}", "reportStatusArrayList"},
		{"#{ReportStatusArrayListProvider.list}", "#{NottsaDefaultviewView.reportStatusArrayList}"},
	};
	private static final String[][] GENERATEREPORTACTION_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] GETAPPSTATUS_PROPERTY_BINDINGS = new String[][] {
		{"#{getAppStatus.authCredentials.requiresAuth}", "true"},
	};
	private static final String[][] GETAPPTYPES_PROPERTY_BINDINGS = new String[][] {
		{"#{getAppTypes.authCredentials.requiresAuth}", "true"},
	};


	 ***********************************************************************************************************************************************/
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

	public com.webmethods.caf.nottsa.Nottsa getNottsa() {
		if (nottsa == null) {
			nottsa = (com.webmethods.caf.nottsa.Nottsa) resolveExpression("#{Nottsa}");
		}
		return nottsa;
	}

	public com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview getMis_reportingdefaultviewview() {
		if (mis_reportingdefaultviewview == null) {
			mis_reportingdefaultviewview = (com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview) resolveExpression("#{Mis_reportingdefaultviewview}");
		}

		resolveDataBinding(MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS, mis_reportingdefaultviewview, "mis_reportingdefaultviewview", false, false);
		return mis_reportingdefaultviewview;
	}

	public void getNOTTSAReportTasks() {
		// determine work queue
		if (!getMis_reportingdefaultviewview().getReportWorkqueue().equals("ALL")) {
			getTasks(getMis_reportingdefaultviewview().getReportWorkqueue());

		} else if (!getMis_reportingdefaultviewview().getReportTeam().equals("ALL")) {
			if (getMis_reportingdefaultviewview().getReportTeam().equals("1")) {
				getTasks("UG");
			}
			if (getMis_reportingdefaultviewview().getReportTeam().equals("3")) {
				getTasks("NMSB");
				getTasks("RUK");

			}
			if (getMis_reportingdefaultviewview().getReportTeam().equals("4")) {
				getTasks("PG");
				getTasks("EU");
				getTasks("DSA");
			}
		} else {
			getTasks("ALL");
		}

	}

	public ArrayList<nottsa_output> getReportArrayList() {
		if (reportArrayList == null) {
			// build array list to have task type, task status and totals
			reportArrayList = new ArrayList<nottsa_output>();
		}
		return reportArrayList;
	}

	public void setReportArrayList(ArrayList<nottsa_output> reportArrayList) {
		this.reportArrayList = reportArrayList;
	}

	public ArrayList<nottsa_output> getReportTypeArrayList() {
		if (reportTypeArrayList == null) {
			// build array list to have task type, task status and totals
			reportTypeArrayList = new ArrayList<nottsa_output>();
			// add type
			for (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettasktypes_wsd.GenericDD tt : getGetTaskTypes().getResult().getTaskTypes()) {
				nottsa_output tmpType = new nottsa_output();
				tmpType.setTaskLabel(tt.getLabel());
				tmpType.setTaskValue(tt.getValue());
				tmpType.setTaskDescription("TYPE");
				reportTypeArrayList.add(tmpType);

			}
			// add type total
			nottsa_output tmpTypeTotal = new nottsa_output();
			tmpTypeTotal.setTaskLabel("Total");
			tmpTypeTotal.setTaskValue("TYPETOTAL");
			tmpTypeTotal.setTaskDescription("TYPE");
			reportTypeArrayList.add(tmpTypeTotal);

		}
		return reportTypeArrayList;
	}

	public void setReportTypeArrayList(ArrayList<nottsa_output> reportTypeArrayList) {
		this.reportTypeArrayList = reportTypeArrayList;
	}

	public ArrayList<nottsa_output> getReportStatusArrayList() {
		if (reportStatusArrayList == null) {
			// build array list to have task type, task status and totals
			reportStatusArrayList = new ArrayList<nottsa_output>();

			// add status
			for (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.gettaskstatuses_wsd.GenericDD ts : getGetTaskStatuses().getResult().getTaskStatuses()) {
				nottsa_output tmpStatus = new nottsa_output();
				tmpStatus.setTaskLabel(ts.getLabel());
				tmpStatus.setTaskValue(ts.getValue());
				tmpStatus.setTaskDescription("STATUS");
				reportStatusArrayList.add(tmpStatus);
			}
			// add status total
			nottsa_output tmpStatusTotal = new nottsa_output();
			tmpStatusTotal.setTaskLabel("Total");
			tmpStatusTotal.setTaskValue("STATUSTOTAL");
			tmpStatusTotal.setTaskDescription("STATUS");
			reportStatusArrayList.add(tmpStatusTotal);
		}
		return reportStatusArrayList;
	}

	public void setReportStatusArrayList(ArrayList<nottsa_output> reportStatusArrayList) {
		this.reportStatusArrayList = reportStatusArrayList;
	}

	public List<nottsa_output_display> getReportTypeOutput() {
		if (reportTypeOutput == null) {
			reportTypeOutput = new ArrayList<nottsa_output_display>();
		}
		return reportTypeOutput;
	}

	public void setReportTypeOutput(List<nottsa_output_display> reportTypeOutput) {
		this.reportTypeOutput = reportTypeOutput;
	}

	public HashMap<String, nottsa_output> getTaskTotalMap() {
		if (taskTotalMap == null) {
			taskTotalMap = new HashMap<String, nottsa_output>();
			taskTotalMap.put("TYPE", new nottsa_output());
			taskTotalMap.put("STATUS", new nottsa_output());
		}
		return taskTotalMap;
	}

	public void setTaskTotalMap(HashMap<String, nottsa_output> taskTotalMap) {
		this.taskTotalMap = taskTotalMap;
	}

	public List<nottsa_output_display> getReportStatusOutput() {
		if (reportStatusOutput == null) {
			reportStatusOutput = new ArrayList<nottsa_output_display>();
		}
		return reportStatusOutput;
	}

	public void setReportStatusOutput(List<nottsa_output_display> reportStatusOutput) {
		this.reportStatusOutput = reportStatusOutput;
	}

	public void getTasks(String workqueue) {

		Boolean includeTaskData = true;
		TaskSearchQuery tsq = new TaskSearchQuery();
		ArrayList<TaskSearchQueryTerm> tsqt = new ArrayList<TaskSearchQueryTerm>();
		TaskSearchQueryTerm tsqtArray[];
		Calendar startDate = Calendar.getInstance();
		startDate.add(Calendar.DATE, -4);
		java.util.Date completedDate = startDate.getTime();
		// set term query
		if (!workqueue.equals("ALL")) {
			TaskSearchQueryTerm tmpQuery1 = new TaskSearchQueryTerm();
			tmpQuery1._operator = "=";
			tmpQuery1.value = workqueue;
			tmpQuery1.fields = (new String[] { "#{currentTask.taskData.Task_Data.workQueue}" });
			tsqt.add(tmpQuery1);
		}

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
		TaskSearchQueryTerm tmpQuery5 = new TaskSearchQueryTerm();
		tmpQuery5._operator = "<";
		tmpQuery5.value = completedDate.getTime();
		tmpQuery5.fields = (new String[] { "createdDate" });
		tsqt.add(tmpQuery5);

		tsqtArray = new TaskSearchQueryTerm[tsqt.size()];
		tsq.terms = tsqt.toArray(tsqtArray);
		tsq.doNotShowAcceptedByOthers = false;
		@SuppressWarnings("unused")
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
					String key = taskValues.get("taskType").toString();
					String statusKey = taskValues.get("status").toString();

					for (nottsa_output o : getReportTypeArrayList()) {
						// perform count on type

						if (o.getTaskValue().equals(key)) {
							populateStats(o, tsks[j].taskInfo.createdDate);
						}
					}

					for (nottsa_output y : getReportStatusArrayList()) {
						// perform count on status
						if (y.getTaskValue().equals(statusKey)) {
							populateStats(y, tsks[j].taskInfo.createdDate);
						}
					}
				}
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}

	}

	public void setTotalDoc(nottsa_output fromDoc, nottsa_output toDoc) {
		toDoc.setGt_5_days(fromDoc.getGt_5_days());
		toDoc.setGt_10_days(fromDoc.getGt_10_days());
		toDoc.setGt_12_days(fromDoc.getGt_12_days());
		toDoc.setGt_14_days(fromDoc.getGt_14_days());
		toDoc.setGt_21_days(fromDoc.getGt_21_days());
		toDoc.setGt_25_days(fromDoc.getGt_25_days());
		toDoc.setGt_30_days(fromDoc.getGt_30_days());
		toDoc.setGt_35_days(fromDoc.getGt_35_days());
		toDoc.setGt_40_days(fromDoc.getGt_40_days());
		toDoc.setGt_45_days(fromDoc.getGt_45_days());
		toDoc.setGt_50_days(fromDoc.getGt_50_days());
		toDoc.setGt_55_days(fromDoc.getGt_55_days());
		toDoc.setGt_60_days(fromDoc.getGt_60_days());
		toDoc.setGt_65_days(fromDoc.getGt_65_days());
		toDoc.setTotal(fromDoc.getTotal());
	}

	public long calulateDaysDiff(Date inputDate) {
		Calendar currentDate = Calendar.getInstance();
		Calendar toDate = Calendar.getInstance();
		toDate.setTime(inputDate);
		long milliseconds2 = currentDate.getTimeInMillis();
		long milliseconds1 = toDate.getTimeInMillis();
		long diff = milliseconds2 - milliseconds1;
		long daysDiff = diff / (24 * 60 * 60 * 1000);
		return daysDiff;

	}

	public void populateStats(nottsa_output report, Date dateReceived) {

		try {
			int days = (int) calulateDaysDiff(dateReceived);
			if (days < 10) {
				report.setGt_5_days(report.getGt_5_days() + 1);
				if (report.getTaskDescription().equals("TYPE")) {
					nottsa_output tTotal = getTaskTotalMap().get("TYPE");
					tTotal.setGt_5_days(tTotal.getGt_5_days() + 1);
					getTaskTotalMap().put("TYPE", tTotal);
				}
				if (report.getTaskDescription().equals("STATUS")) {
					nottsa_output sTotal = getTaskTotalMap().get("STATUS");
					sTotal.setGt_5_days(sTotal.getGt_5_days() + 1);
					getTaskTotalMap().put("STATUS", sTotal);
				}
			}
			if (days >= 10 && days < 12) {
				report.setGt_10_days(report.getGt_10_days() + 1);
				if (report.getTaskDescription().equals("TYPE")) {
					nottsa_output tTotal = getTaskTotalMap().get("TYPE");
					tTotal.setGt_10_days(tTotal.getGt_10_days() + 1);
					getTaskTotalMap().put("TYPE", tTotal);
				}
				if (report.getTaskDescription().equals("STATUS")) {
					nottsa_output sTotal = getTaskTotalMap().get("STATUS");
					sTotal.setGt_10_days(sTotal.getGt_10_days() + 1);
					getTaskTotalMap().put("STATUS", sTotal);
				}
			}
			if (days >= 12 && days < 14) {
				report.setGt_12_days(report.getGt_12_days() + 1);
				if (report.getTaskDescription().equals("TYPE")) {
					nottsa_output tTotal = getTaskTotalMap().get("TYPE");
					tTotal.setGt_12_days(tTotal.getGt_12_days() + 1);
					getTaskTotalMap().put("TYPE", tTotal);
				}
				if (report.getTaskDescription().equals("STATUS")) {
					nottsa_output sTotal = getTaskTotalMap().get("STATUS");
					sTotal.setGt_12_days(sTotal.getGt_12_days() + 1);
					getTaskTotalMap().put("STATUS", sTotal);
				}
			}
			if (days >= 14 && days < 21) {
				report.setGt_14_days(report.getGt_14_days() + 1);
				if (report.getTaskDescription().equals("TYPE")) {
					nottsa_output tTotal = getTaskTotalMap().get("TYPE");
					tTotal.setGt_14_days(tTotal.getGt_14_days() + 1);
					getTaskTotalMap().put("TYPE", tTotal);
				}
				if (report.getTaskDescription().equals("STATUS")) {
					nottsa_output sTotal = getTaskTotalMap().get("STATUS");
					sTotal.setGt_14_days(sTotal.getGt_14_days() + 1);
					getTaskTotalMap().put("STATUS", sTotal);
				}
			}
			if (days >= 21 && days < 25) {
				report.setGt_21_days(report.getGt_21_days() + 1);
				if (report.getTaskDescription().equals("TYPE")) {
					nottsa_output tTotal = getTaskTotalMap().get("TYPE");
					tTotal.setGt_21_days(tTotal.getGt_21_days() + 1);
					getTaskTotalMap().put("TYPE", tTotal);
				}
				if (report.getTaskDescription().equals("STATUS")) {
					nottsa_output sTotal = getTaskTotalMap().get("STATUS");
					sTotal.setGt_21_days(sTotal.getGt_21_days() + 1);
					getTaskTotalMap().put("STATUS", sTotal);
				}
			}
			if (days >= 25 && days < 30) {
				report.setGt_25_days(report.getGt_25_days() + 1);
				if (report.getTaskDescription().equals("TYPE")) {
					nottsa_output tTotal = getTaskTotalMap().get("TYPE");
					tTotal.setGt_25_days(tTotal.getGt_25_days() + 1);
					getTaskTotalMap().put("TYPE", tTotal);
				}
				if (report.getTaskDescription().equals("STATUS")) {
					nottsa_output tTotal = getTaskTotalMap().get("STATUS");
					tTotal.setGt_25_days(tTotal.getGt_25_days() + 1);
					getTaskTotalMap().put("STATUS", tTotal);
				}
			}
			if (days >= 30 && days < 35) {
				report.setGt_30_days(report.getGt_30_days() + 1);
				if (report.getTaskDescription().equals("TYPE")) {
					nottsa_output sTotal = getTaskTotalMap().get("TYPE");
					sTotal.setGt_30_days(sTotal.getGt_30_days() + 1);
					getTaskTotalMap().put("TYPE", sTotal);
				}
				if (report.getTaskDescription().equals("STATUS")) {
					nottsa_output sTotal = getTaskTotalMap().get("STATUS");
					sTotal.setGt_30_days(sTotal.getGt_30_days() + 1);
					getTaskTotalMap().put("STATUS", sTotal);
				}
			}
			if (days >= 35 && days < 40) {
				report.setGt_35_days(report.getGt_35_days() + 1);
				if (report.getTaskDescription().equals("TYPE")) {
					nottsa_output tTotal = getTaskTotalMap().get("TYPE");
					tTotal.setGt_35_days(tTotal.getGt_35_days() + 1);
					getTaskTotalMap().put("TYPE", tTotal);
				}
				if (report.getTaskDescription().equals("STATUS")) {
					nottsa_output sTotal = getTaskTotalMap().get("STATUS");
					sTotal.setGt_35_days(sTotal.getGt_35_days() + 1);
					getTaskTotalMap().put("STATUS", sTotal);
				}
			}
			if (days >= 40 && days < 45) {
				report.setGt_40_days(report.getGt_40_days() + 1);
				if (report.getTaskDescription().equals("TYPE")) {
					nottsa_output tTotal = getTaskTotalMap().get("TYPE");
					tTotal.setGt_40_days(tTotal.getGt_40_days() + 1);
					getTaskTotalMap().put("TYPE", tTotal);
				}
				if (report.getTaskDescription().equals("STATUS")) {
					nottsa_output sTotal = getTaskTotalMap().get("STATUS");
					sTotal.setGt_40_days(sTotal.getGt_40_days() + 1);
					getTaskTotalMap().put("STATUS", sTotal);
				}
			}
			if (days >= 45 && days < 50) {
				report.setGt_45_days(report.getGt_45_days() + 1);
				if (report.getTaskDescription().equals("TYPE")) {
					nottsa_output tTotal = getTaskTotalMap().get("TYPE");
					tTotal.setGt_45_days(tTotal.getGt_45_days() + 1);
					getTaskTotalMap().put("TYPE", tTotal);
				}
				if (report.getTaskDescription().equals("STATUS")) {
					nottsa_output sTotal = getTaskTotalMap().get("STATUS");
					sTotal.setGt_45_days(sTotal.getGt_45_days() + 1);
					getTaskTotalMap().put("STATUS", sTotal);
				}
			}
			if (days >= 50 && days < 55) {
				report.setGt_50_days(report.getGt_50_days() + 1);
				if (report.getTaskDescription().equals("TYPE")) {
					nottsa_output tTotal = getTaskTotalMap().get("TYPE");
					tTotal.setGt_50_days(tTotal.getGt_50_days() + 1);
					getTaskTotalMap().put("TYPE", tTotal);
				}
				if (report.getTaskDescription().equals("STATUS")) {
					nottsa_output sTotal = getTaskTotalMap().get("STATUS");
					sTotal.setGt_50_days(sTotal.getGt_50_days() + 1);
					getTaskTotalMap().put("STATUS", sTotal);
				}
			}
			if (days >= 55 && days < 60) {
				report.setGt_55_days(report.getGt_55_days() + 1);
				if (report.getTaskDescription().equals("TYPE")) {
					nottsa_output tTotal = getTaskTotalMap().get("TYPE");
					tTotal.setGt_55_days(tTotal.getGt_55_days() + 1);
					getTaskTotalMap().put("TYPE", tTotal);
				}
				if (report.getTaskDescription().equals("STATUS")) {
					nottsa_output sTotal = getTaskTotalMap().get("STATUS");
					sTotal.setGt_55_days(sTotal.getGt_55_days() + 1);
					getTaskTotalMap().put("STATUS", sTotal);
				}
			}
			if (days >= 60 && days < 65) {
				report.setGt_60_days(report.getGt_60_days() + 1);
				if (report.getTaskDescription().equals("TYPE")) {
					nottsa_output tTotal = getTaskTotalMap().get("TYPE");
					tTotal.setGt_60_days(tTotal.getGt_60_days() + 1);
					getTaskTotalMap().put("TYPE", tTotal);
				}
				if (report.getTaskDescription().equals("STATUS")) {
					nottsa_output sTotal = getTaskTotalMap().get("STATUS");
					sTotal.setGt_60_days(sTotal.getGt_60_days() + 1);
					getTaskTotalMap().put("STATUS", sTotal);
				}
			}
			if (days >= 65) {
				report.setGt_65_days(report.getGt_65_days() + 1);
				if (report.getTaskDescription().equals("TYPE")) {
					nottsa_output tTotal = getTaskTotalMap().get("TYPE");
					tTotal.setGt_65_days(tTotal.getGt_65_days() + 1);
					getTaskTotalMap().put("TYPE", tTotal);
				}
				if (report.getTaskDescription().equals("STATUS")) {
					nottsa_output sTotal = getTaskTotalMap().get("STATUS");
					sTotal.setGt_65_days(sTotal.getGt_65_days() + 1);
					getTaskTotalMap().put("STATUS", sTotal);
				}
			}
			// set total
			report.setTotal(report.getTotal() + 1);
			if (report.getTaskDescription().equals("TYPE")) {
				nottsa_output tTotal = getTaskTotalMap().get("TYPE");
				tTotal.setTotal(tTotal.getTotal() + 1);
				getTaskTotalMap().put("TYPE", tTotal);
			}
			if (report.getTaskDescription().equals("STATUS")) {
				nottsa_output sTotal = getTaskTotalMap().get("STATUS");
				sTotal.setTotal(sTotal.getTotal() + 1);
				getTaskTotalMap().put("STATUS", sTotal);
			}

		} catch (Exception e) {
			throw new RuntimeException(e);
		}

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

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getReportArrayListProvider() {
		if (reportArrayListProvider == null) {
			reportArrayListProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ReportArrayListProvider}");
		}

		resolveDataBinding(REPORTARRAYLISTPROVIDER_PROPERTY_BINDINGS, reportArrayListProvider, "reportArrayListProvider", false, false);
		return reportArrayListProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getReportTypeOutputProvider() {
		if (reportTypeOutputProvider == null) {
			reportTypeOutputProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ReportTypeOutputProvider}");
		}

		resolveDataBinding(REPORTTYPEOUTPUTPROVIDER_PROPERTY_BINDINGS, reportTypeOutputProvider, "reportTypeOutputProvider", false, false);
		return reportTypeOutputProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getReportStatusOutputProvider() {
		if (reportStatusOutputProvider == null) {
			reportStatusOutputProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ReportStatusOutputProvider}");
		}

		resolveDataBinding(REPORTSTATUSOUTPUTPROVIDER_PROPERTY_BINDINGS, reportStatusOutputProvider, "reportStatusOutputProvider", false, false);
		return reportStatusOutputProvider;
	}

	public String generateReportAction() {
		setReportArrayList(null);
		setReportStatusArrayList(null);
		setReportTypeArrayList(null);
		setReportStatusOutput(null);
		setReportTypeOutput(null);
		setTaskTotalMap(null);
		getNOTTSAReportTasks();
		for (nottsa_output h : getReportTypeArrayList()) {
			if (h.getTaskValue().equals("TYPETOTAL")) {
				nottsa_output tot = getTaskTotalMap().get("TYPE");
				setTotalDoc(tot, h);

			}
			for (nottsa_output u : getReportStatusArrayList()) {
				if (u.getTaskValue().equals("STATUSTOTAL")) {
					nottsa_output tots = getTaskTotalMap().get("STATUS");
					setTotalDoc(tots, u);
				}
			}
		}
		// build full report array
		for (nottsa_output allReportt : getReportTypeArrayList()) {
			getReportArrayList().add(allReportt);
		}
		for (nottsa_output allReports : getReportStatusArrayList()) {
			getReportArrayList().add(allReports);
		}
		getMis_reportingdefaultviewview().setShowReportPanel(true);
		// get display name for selected Team
		if (getMis_reportingdefaultviewview().getReportTeam().equals("ALL")) {
			getMis_reportingdefaultviewview().setTitleTeamDisplayName("All Teams");
		} else {
			getMis_reportingdefaultviewview().setTitleTeamDisplayName(getMis_reportingdefaultviewview().getReportTeam());
		}

		getMis_reportingdefaultviewview().setReportHeader("Number of outstanding Tasks by Type, Status and Age. Team: ["
				+ getMis_reportingdefaultviewview().getTitleTeamDisplayName() + "]; Work Queue: [" + getMis_reportingdefaultviewview().getReportWorkqueue() + " Workqueue]");
		getMis_reportingdefaultviewview().setShowReportFooter(true);
		getMis_reportingdefaultviewview().setShowReportHeader(true);

		// build the display array with string values because the iterator adds additional rows with zeros
		// type
		for (nottsa_output w : getReportTypeArrayList()) {
			nottsa_output_display nod = new nottsa_output_display();
			nod.setTaskLabel(w.getTaskLabel());
			nod.setGt_5_days(Integer.toString(w.getGt_5_days()));
			nod.setGt_10_days(Integer.toString(w.getGt_10_days()));
			nod.setGt_12_days(Integer.toString(w.getGt_12_days()));
			nod.setGt_14_days(Integer.toString(w.getGt_14_days()));
			nod.setGt_21_days(Integer.toString(w.getGt_21_days()));
			nod.setGt_25_days(Integer.toString(w.getGt_25_days()));
			nod.setGt_30_days(Integer.toString(w.getGt_30_days()));
			nod.setGt_35_days(Integer.toString(w.getGt_35_days()));
			nod.setGt_40_days(Integer.toString(w.getGt_40_days()));
			nod.setGt_45_days(Integer.toString(w.getGt_45_days()));
			nod.setGt_50_days(Integer.toString(w.getGt_50_days()));
			nod.setGt_55_days(Integer.toString(w.getGt_55_days()));
			nod.setGt_60_days(Integer.toString(w.getGt_60_days()));
			nod.setGt_65_days(Integer.toString(w.getGt_65_days()));
			nod.setTotal(Integer.toString(w.getTotal()));
			getReportTypeOutput().add(nod);
		}
		// status
		for (nottsa_output w : getReportStatusArrayList()) {
			nottsa_output_display nod = new nottsa_output_display();
			nod.setTaskLabel(w.getTaskLabel());
			nod.setGt_5_days(Integer.toString(w.getGt_5_days()));
			nod.setGt_10_days(Integer.toString(w.getGt_10_days()));
			nod.setGt_12_days(Integer.toString(w.getGt_12_days()));
			nod.setGt_14_days(Integer.toString(w.getGt_14_days()));
			nod.setGt_21_days(Integer.toString(w.getGt_21_days()));
			nod.setGt_25_days(Integer.toString(w.getGt_25_days()));
			nod.setGt_30_days(Integer.toString(w.getGt_30_days()));
			nod.setGt_35_days(Integer.toString(w.getGt_35_days()));
			nod.setGt_40_days(Integer.toString(w.getGt_40_days()));
			nod.setGt_45_days(Integer.toString(w.getGt_45_days()));
			nod.setGt_50_days(Integer.toString(w.getGt_50_days()));
			nod.setGt_55_days(Integer.toString(w.getGt_55_days()));
			nod.setGt_60_days(Integer.toString(w.getGt_60_days()));
			nod.setGt_65_days(Integer.toString(w.getGt_65_days()));
			nod.setTotal(Integer.toString(w.getTotal()));
			getReportStatusOutput().add(nod);
		}

		return null;
	}

	@SuppressWarnings("deprecation")
	public ITableContentProvider getExportProvider() {
		ITableContentProvider existingProvider = getReportArrayListProvider();

		Map<String, ValueBinding> keys = new LinkedHashMap<String, ValueBinding>();
		keys.put("", createValueBinding("#{reportArrayList.taskLabel}"));
		keys.put("> 5 days old", createValueBinding("#{reportArrayList.gt_5_days}"));
		keys.put("> 10 days old", createValueBinding("#{reportArrayList.gt_10_days}"));
		keys.put("> 12 days old", createValueBinding("#{reportArrayList.gt_12_days}"));
		keys.put("> 14 days old", createValueBinding("#{reportArrayList.gt_14_days}"));
		keys.put("> 21 days old", createValueBinding("#{reportArrayList.gt_21_days}"));
		keys.put("> 25 days old", createValueBinding("#{reportArrayList.gt_25_days}"));
		keys.put("> 30 days old", createValueBinding("#{reportArrayList.gt_30_days}"));
		keys.put("> 35 days old", createValueBinding("#{reportArrayList.gt_35_days}"));
		keys.put("> 40 days old", createValueBinding("#{reportArrayList.gt_40_days}"));
		keys.put("> 45 days old", createValueBinding("#{reportArrayList.gt_45_days}"));
		keys.put("> 50 days old", createValueBinding("#{reportArrayList.gt_50_days}"));
		keys.put("> 55 days old", createValueBinding("#{reportArrayList.gt_55_days}"));
		keys.put("> 60 days old", createValueBinding("#{reportArrayList.gt_60_days}"));
		keys.put("> 65 days old", createValueBinding("#{reportArrayList.gt_65_days}"));
		keys.put("> Total", createValueBinding("#{reportArrayList.total}"));

		return new CSVExportProvider(existingProvider, keys, "reportArrayList");
	}

}