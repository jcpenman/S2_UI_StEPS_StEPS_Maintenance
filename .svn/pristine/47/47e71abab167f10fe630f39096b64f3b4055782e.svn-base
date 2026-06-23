package com.webmethods.caf;

import java.util.ArrayList;
import java.util.Iterator;

import com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.createsnapshotpdf_wsd.PDFInput;
import com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getallawards_wsd.studAwards;
import com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getcoursesforsession_wsd.course;
import com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getcoursesforsession_wsd.termDates;
import com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getfeeawarddets_wsd.awardFee;
import com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getloans_wsd.loans;
import com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getsessioncode_wsd.session;
import com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getsessioncode_wsd.sessions;

public class Mis_reportingpocStudActView extends com.webmethods.caf.faces.bean.BaseWebPageBean {

	private java.lang.Boolean createdReport;
	private java.lang.Boolean createdPdfReport;
	private com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.createsnapshotpdf_wsd.CreatePDFReport_WSC createPDFReport = null;
	private com.webmethods.caf.Steps_ui_reports steps_ui_reports = null;
	private com.webmethods.caf.StudentDetails studentDetails = null;
	private java.lang.String studRefNo;
	private com.webmethods.caf.StudentsSessionDetails studentsSessionDetails = null;
	private com.webmethods.caf.StudentInformation studentInformation = null;
	private java.lang.String sessionHeader;
	private java.lang.String reportHeader;

	private com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getheaderinfo_wsd.GetHeaderInfo_WSC getHeaderInfo = null;
	private com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getsessioncode_wsd.GetSessionCode_WSC getSessionCode = null;
	private com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getfeeawarddets_wsd.GetFeeAwardDets_WSC getFeeAwardDets = null;
	private com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getloans_wsd.GetLoans_WSC getLoans = null;
	private com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getcoursesforsession_wsd.GetCoursesForSession_WSC getCoursesForSession = null;
	private com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getallawards_wsd.GetAllAwardDetails_WSC getAllAwardDetails = null;

	private java.lang.String stdDetsFileName;
	private java.lang.String stdDetsPathName;
	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] STUDENTINFORMATION_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] STUDENTDETAILS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] STUDENTSSESSIONDETAILS_PROPERTY_BINDINGS = new String[][] {};

	private com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.getreportdestination_wsd.GetRepDest_WSC getReportDestination = null;
	private static final String[][] GETHEADERINFO_PROPERTY_BINDINGS = new String[][] { { "#{getHeaderInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getHeaderInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getHeaderInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getHeaderInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/POC_UI_REPORT.WSD:getHeaderInfo_WSD" }, };
	private static final String[][] GETSESSIONCODE_PROPERTY_BINDINGS = new String[][] { { "#{getSessionCode.authCredentials.requiresAuth}", "true" },
			{ "#{getSessionCode.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getSessionCode.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getSessionCode.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/POC_UI_REPORT.WSD:getSessionCode_WSD" }, };
	private static final String[][] GETFEEAWARDDETS_PROPERTY_BINDINGS = new String[][] { { "#{getFeeAwardDets.authCredentials.requiresAuth}", "true" },
			{ "#{getFeeAwardDets.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getFeeAwardDets.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getFeeAwardDets.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/POC_UI_REPORT.WSD:getFeeAwardDets_WSD" }, };
	private static final String[][] GETLOANS_PROPERTY_BINDINGS = new String[][] { { "#{getLoans.authCredentials.requiresAuth}", "true" },
			{ "#{getLoans.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getLoans.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getLoans.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/POC_UI_REPORT.WSD:getLoans_WSD" }, };
	private static final String[][] GETCOURSESFORSESSION_PROPERTY_BINDINGS = new String[][] { { "#{getCoursesForSession.authCredentials.requiresAuth}", "true" },
			{ "#{getCoursesForSession.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getCoursesForSession.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getCoursesForSession.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/POC_UI_REPORT.WSD:getCoursesForSession_WSD" }, };
	private static final String[][] GETALLAWARDDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{getAllAwardDetails.authCredentials.requiresAuth}", "true" },
			{ "#{getAllAwardDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getAllAwardDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getAllAwardDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/POC_UI_REPORT.WSD:getAllAwards_WSD" }, };
	private static final String[][] CREATEPDFREPORT_PROPERTY_BINDINGS = new String[][] { { "#{createPDFReport.authCredentials.requiresAuth}", "true" },
			{ "#{createPDFReport.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createPDFReport.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{createPDFReport.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}5/ws/POC_UI_REPORT.PDF_SNAPSHOT_REPORT.WSD:createSnapShotPdf_WSD" }, };
	private static final String[][] GETREPORTDESTINATION_PROPERTY_BINDINGS = new String[][] { { "#{getReportDestination.authCredentials.requiresAuth}", "true" },
			{ "#{getReportDestination.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getReportDestination.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getReportDestination.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/POC_UI_REPORT.PDF_SNAPSHOT_REPORT.WSD:getReportDestination_WSD" }, };

	@Override
	protected void beforeRenderResponse() {

		super.beforeRenderResponse();
		this.getGetReportDestination().refresh();
		this.setStdDetsPathName(this.getGetReportDestination().getResult().getReport_final_destination());

	}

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

	public com.webmethods.caf.Steps_ui_reports getSteps_ui_reports() {
		if (steps_ui_reports == null) {
			steps_ui_reports = (com.webmethods.caf.Steps_ui_reports) resolveExpression("#{Steps_ui_reports}");
		}
		return steps_ui_reports;
	}

	public com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getheaderinfo_wsd.GetHeaderInfo_WSC getGetHeaderInfo() {
		if (getHeaderInfo == null) {
			getHeaderInfo = (com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getheaderinfo_wsd.GetHeaderInfo_WSC) resolveExpression("#{GetHeaderInfo}");
		}

		resolveDataBinding(GETHEADERINFO_PROPERTY_BINDINGS, getHeaderInfo, "getHeaderInfo", false, false);
		return getHeaderInfo;
	}

	public com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getsessioncode_wsd.GetSessionCode_WSC getGetSessionCode() {
		if (getSessionCode == null) {
			getSessionCode = (com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getsessioncode_wsd.GetSessionCode_WSC) resolveExpression("#{GetSessionCode}");
		}

		resolveDataBinding(GETSESSIONCODE_PROPERTY_BINDINGS, getSessionCode, "getSessionCode", false, false);
		return getSessionCode;
	}

	public com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getfeeawarddets_wsd.GetFeeAwardDets_WSC getGetFeeAwardDets() {
		if (getFeeAwardDets == null) {
			getFeeAwardDets = (com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getfeeawarddets_wsd.GetFeeAwardDets_WSC) resolveExpression("#{GetFeeAwardDets}");
		}

		resolveDataBinding(GETFEEAWARDDETS_PROPERTY_BINDINGS, getFeeAwardDets, "getFeeAwardDets", false, false);
		return getFeeAwardDets;
	}

	public java.lang.String getStudRefNo() {
		return studRefNo;
	}

	public com.webmethods.caf.StudentInformation getStudentInformation() {
		if (studentInformation == null) {
			studentInformation = (com.webmethods.caf.StudentInformation) resolveExpression("#{StudentInformation}");
		}

		resolveDataBinding(STUDENTINFORMATION_PROPERTY_BINDINGS, studentInformation, "studentInformation", false, false);
		return studentInformation;
	}

	public com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getloans_wsd.GetLoans_WSC getGetLoans() {
		if (getLoans == null) {
			getLoans = (com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getloans_wsd.GetLoans_WSC) resolveExpression("#{GetLoans}");
		}

		resolveDataBinding(GETLOANS_PROPERTY_BINDINGS, getLoans, "getLoans", false, false);
		return getLoans;
	}

	public com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getcoursesforsession_wsd.GetCoursesForSession_WSC getGetCoursesForSession() {
		if (getCoursesForSession == null) {
			getCoursesForSession = (com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getcoursesforsession_wsd.GetCoursesForSession_WSC) resolveExpression(
					"#{GetCoursesForSession}");
		}

		resolveDataBinding(GETCOURSESFORSESSION_PROPERTY_BINDINGS, getCoursesForSession, "getCoursesForSession", false, false);
		return getCoursesForSession;
	}

	public com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getallawards_wsd.GetAllAwardDetails_WSC getGetAllAwardDetails() {
		if (getAllAwardDetails == null) {
			getAllAwardDetails = (com.webmethods.caf.is.wsclient.poc_ui_report.wsd.getallawards_wsd.GetAllAwardDetails_WSC) resolveExpression("#{GetAllAwardDetails}");
		}

		resolveDataBinding(GETALLAWARDDETAILS_PROPERTY_BINDINGS, getAllAwardDetails, "getAllAwardDetails", false, false);
		return getAllAwardDetails;
	}

	public com.webmethods.caf.StudentDetails getStudentDetails() {
		if (studentDetails == null) {
			studentDetails = (com.webmethods.caf.StudentDetails) resolveExpression("#{studentDetails}");
		}

		resolveDataBinding(STUDENTDETAILS_PROPERTY_BINDINGS, studentDetails, "studentDetails", false, false);
		return studentDetails;
	}

	public com.webmethods.caf.StudentsSessionDetails getStudentsSessionDetails() {
		if (studentsSessionDetails == null) {
			studentsSessionDetails = (com.webmethods.caf.StudentsSessionDetails) resolveExpression("#{studentsSessionDetails}");
		}

		resolveDataBinding(STUDENTSSESSIONDETAILS_PROPERTY_BINDINGS, studentsSessionDetails, "studentsSessionDetails", false, false);
		return studentsSessionDetails;
	}

	public com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.getreportdestination_wsd.GetRepDest_WSC getGetReportDestination() {
		if (getReportDestination == null) {
			getReportDestination = (com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.getreportdestination_wsd.GetRepDest_WSC) resolveExpression(
					"#{GetReportDestination}");
		}

		resolveDataBinding(GETREPORTDESTINATION_PROPERTY_BINDINGS, getReportDestination, "getReportDestination", false, false);
		return getReportDestination;
	}

	public java.lang.String getSessionHeader() {

		return sessionHeader;
	}

	public java.lang.String getReportHeader() {

		return reportHeader;
	}

	public com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.createsnapshotpdf_wsd.CreatePDFReport_WSC getCreatePDFReport() {
		if (createPDFReport == null) {
			createPDFReport = (com.webmethods.caf.is.wsclient.poc_ui_report.pdf_snapshot_report.wsd.createsnapshotpdf_wsd.CreatePDFReport_WSC) resolveExpression(
					"#{CreatePDFReport}");
		}

		resolveDataBinding(CREATEPDFREPORT_PROPERTY_BINDINGS, createPDFReport, "createPDFReport", false, false);
		return createPDFReport;
	}

	public java.lang.Boolean getCreatedPdfReport() {

		return createdPdfReport;
	}

	public java.lang.Boolean getCreatedReport() {

		return createdReport;
	}

	public java.lang.String getStdDetsFileName() {

		return stdDetsFileName;
	}

	public java.lang.String getStdDetsPathName() {

		return stdDetsPathName;
	}

	public void setSessionHeader(java.lang.String sessionHeader) {
		this.sessionHeader = sessionHeader;
	}

	public void setStudRefNo(java.lang.String studRefNo) {
		this.studRefNo = studRefNo;
	}

	public void setReportHeader(java.lang.String reportHeader) {
		this.reportHeader = reportHeader;
	}

	public void setCreatedReport(java.lang.Boolean createdReport) {
		this.createdReport = createdReport;
	}

	public void setCreatedPdfReport(java.lang.Boolean createdPdfReport) {
		this.createdPdfReport = createdPdfReport;
	}

	public void setStdDetsFileName(java.lang.String stdDetsFileName) {
		this.stdDetsFileName = stdDetsFileName;
	}

	public void setStdDetsPathName(java.lang.String stdDetsPathName) {
		this.stdDetsPathName = stdDetsPathName;
	}

	public String generateReportAction() {

		populateStudentInformation();
		createStudentDetails();
		createSessionDetails();
		this.setCreatedReport(true);
		this.setStdDetsFileName("StudActivityFor" + this.getStudRefNo());
		// this.setStdDetsPathName("Q:\\MiReports\\");
		this.setCreatedPdfReport(false);
		return null;
	}

	public String createPdfReportAction() {

		this.getCreatePDFReport().getParameters().getCreatePDFReport().setReportHeader("Student Details for ");
		this.getCreatePDFReport().getParameters().getCreatePDFReport().setStud_ref_no_in(this.getStudRefNo());
		this.getCreatePDFReport().getParameters().getCreatePDFReport().setSessionHeader("Award Details by Session");

		PDFInput[] studDets = createDetails(this.getStudentDetails().getReportValues());
		this.getCreatePDFReport().getParameters().getCreatePDFReport().setStudDetails(studDets);

		PDFInput[] sessionDets = createDetails(this.getStudentsSessionDetails().getReportValues());
		this.getCreatePDFReport().getParameters().getCreatePDFReport().setSessionDetails(sessionDets);

		this.getCreatePDFReport().refresh();

		if (!this.getCreatePDFReport().getResult().getError_boolean().equalsIgnoreCase("true")) {
			this.setCreatedPdfReport(true);
		} else {
			this.setCreatedPdfReport(false);
		}

		return null;
	}

	private PDFInput[] createDetails(ArrayList<ReportValues> stdDets) {

		PDFInput[] detailsOut = new PDFInput[stdDets.size()];
		Iterator<ReportValues> detailsIt = stdDets.iterator();

		int arrayCount = 0;

		while (detailsIt.hasNext()) {
			ReportValues detailsValue = detailsIt.next();
			detailsOut[arrayCount] = new PDFInput();
			detailsOut[arrayCount].setLabel(detailsValue.getLabel());
			detailsOut[arrayCount].setValue(detailsValue.getValue());
			arrayCount++;
		}
		return detailsOut;
	}

	/**
	 * Populates the bean StudentInformation Called by generateReportAction()
	 */
	private void populateStudentInformation() {

		if (!this.getStudRefNo().equals("")) {

			this.getStudentInformation().release();

			// Get the report header info
			this.getGetHeaderInfo().getParameters().getGetHeaderInfo().setStud_ref_no_in(this.getStudRefNo());
			this.getGetHeaderInfo().refresh();

			// Populate report header
			popStudReportHeader();

			// Get student session
			this.getGetSessionCode().getParameters().getGetSessionCode().setStud_ref_no_in(this.getStudRefNo());
			this.getGetSessionCode().refresh();
			sessions reportSessions = this.getGetSessionCode().getResult().getSession();
			session[] sessions = reportSessions.getSession();

			for (int i = 0; i < sessions.length; i++) {

				Session newSession = new Session();
				newSession.setSession(sessions[i].getSession_code());

				// Get stud course year details
				this.getGetCoursesForSession().getParameters().getGetCoursesForSession().setStud_session_id_in(sessions[i].getStud_session_id());
				this.getGetCoursesForSession().refresh();

				// Get course details for this session
				course stdCourse = this.getGetCoursesForSession().getResult().getCourse();

				// Set period covered
				newSession.setPeriodCovered(stdCourse.getPeriod_start() + " - " + stdCourse.getPeriod_end());

				// Set term dates
				termDates[] termDates = stdCourse.getTermDates();

				if (termDates != null) {
					String trmDates = "";

					for (int k = 0; k < termDates.length; k++) {
						trmDates = trmDates + termDates[k].getTerm_start() + "\n";
					}

					newSession.setTermDates(trmDates);
				} else {
					newSession.setTermDates("");
				}

				// Set Institution name
				newSession.setInstName(stdCourse.getInst_name());

				// Set Course name
				newSession.setInstName(stdCourse.getInst_name());

				// Set Course name
				newSession.setCrseName(stdCourse.getCrse_name());

				// Set Course year
				newSession.setCrseYear(stdCourse.getCrse_year_no());

				// Set application status
				newSession.setApplicationStatus(stdCourse.getApplication_status());

				// Set change course
				newSession.setChangeCourse(""); // Need to get value from somewhere

				// Set withdrawal date
				newSession.setWithdrawalDate(stdCourse.getWithdraw_date());

				// Set signature date
				newSession.setSigDate(stdCourse.getDeclaration_date());

				// Set Application date
				newSession.setAppReceived(stdCourse.getDate_applic_received());

				// Get loan details
				this.getGetLoans().getParameters().getGetLoans().setStud_crse_year_id(stdCourse.getStud_crse_year_id());
				this.getGetLoans().refresh();

				loans[] loans = this.getGetLoans().getResult().getLoanInfo();

				if (loans.length > 1) {
					// Set award type description
					newSession.setLoanAwardType("STUDENT LOAN ASSESSMENT");

					for (int m = 0; m < loans.length; m++) {
						if (loans[m].getLoanDescription().equalsIgnoreCase("Income Loan")) {
							newSession.setIncomeLoan(loans[m].getLoanValue());
						} else if (loans[m].getLoanDescription().equalsIgnoreCase("Non Income Loan")) {
							newSession.setNonIncomeLoan(loans[m].getLoanValue());
						} else if (loans[m].getLoanDescription().equalsIgnoreCase("Extra Loan")) {
							newSession.setExtraLoan(loans[m].getLoanValue());
						} else if (loans[m].getLoanDescription().equalsIgnoreCase("Total loan assessed")) {
							newSession.setTotalLoan(loans[m].getLoanValue());
						}
					}
				}

				// Get awards
				this.getGetAllAwardDetails().getParameters().getGetAllAwardDetails().setStud_crse_year_id(stdCourse.getStud_crse_year_id());
				this.getGetAllAwardDetails().refresh();

				// Create new award
				studAwards[] awards = this.getGetAllAwardDetails().getResult().getStudAwards();

				if (awards != null) {

					ArrayList<Award> studAwards = new ArrayList<Award>();
					Award newAward = new Award();

					for (int n = 0; n < awards.length; n++) {
						newAward.setNetAmount(awards[n].getNet_amount_awarded());
						newAward.setAmountPaid(awards[n].getNet_amount_paid());
						newAward.setAwardType(awards[n].getAward_type_descript());
						studAwards.add(newAward);
						newAward = new Award();
					}
					newSession.setAwards(studAwards); // Add awards to course
				}

				// Get fees
				this.getGetFeeAwardDets().getParameters().getGetFeeAwardDets().setStud_crse_year_id(stdCourse.getStud_crse_year_id());
				this.getGetFeeAwardDets().refresh();

				// Create fees
				awardFee[] fees = this.getGetFeeAwardDets().getResult().getAwardFees().getAwardFee();

				if (fees != null) {

					ArrayList<Fee> feeList = new ArrayList<Fee>();
					Fee fee = new Fee();

					for (int p = 0; p < fees.length; p++) {
						fee.setFeeDescription(fees[p].getAward_type_descript());
						fee.setNetAmountPaid(fees[p].getNet_amount());
						feeList.add(fee);
						fee = null;
					}
					newSession.setFees(feeList); // Add feeList
				}
				this.getStudentInformation().addSessions(newSession); // Add session to student information
			}
		}
	}

	private void createStudentDetails() {
		this.getStudentDetails().release();
		this.setReportHeader("Student Details for " + this.getStudRefNo());
		this.getStudentDetails().setReportValues("", "");
		this.getStudentDetails().setReportValues("Ref: ", this.getStudentInformation().getStudRef());
		this.getStudentDetails().setReportValues("Name: ", this.getStudentInformation().getStudName());
		this.getStudentDetails().setReportValues("NI: Number: ", this.getStudentInformation().getNino());
		this.getStudentDetails().setReportValues("DOB: ", this.getStudentInformation().getDob());
		this.getStudentDetails().setReportValues("Marital status: ", this.getStudentInformation().getMaritalStatus());
		this.getStudentDetails().setReportValues("Home Address: ", this.getStudentInformation().getHomeAddr());
		this.getStudentDetails().setReportValues("", "");
	}

	private void createSessionDetails() {

		this.getStudentsSessionDetails().release();

		this.setSessionHeader("Award Details By Session");

		ArrayList<Session> sessions = this.getStudentInformation().getSessions();

		Iterator<Session> sesIt = sessions.iterator();

		while (sesIt.hasNext()) {
			Session stdSession = sesIt.next();

			this.getStudentsSessionDetails().setReportValues("", "");
			this.getStudentsSessionDetails().setReportValues("Session: ", stdSession.getSession());
			this.getStudentsSessionDetails().setReportValues("", "");
			this.getStudentsSessionDetails().setReportValues("Period covered by Allowance: ", stdSession.getPeriodCovered());
			this.getStudentsSessionDetails().setReportValues("Term Dates: ", stdSession.getTermDates());
			this.getStudentsSessionDetails().setReportValues("Inst Name: ", stdSession.getInstName());
			this.getStudentsSessionDetails().setReportValues("Crse Name: ", stdSession.getCrseName());
			this.getStudentsSessionDetails().setReportValues("Crse Year: ", stdSession.getCrseYear());
			this.getStudentsSessionDetails().setReportValues("Application Status: ", stdSession.getApplicationStatus());

			if (stdSession.getChangeCourse() != null && !stdSession.getChangeCourse().equals("")) {
				this.getStudentsSessionDetails().setReportValues("Change Course: ", stdSession.getChangeCourse());
			} else {
				this.getStudentsSessionDetails().setReportValues("", "");
			}

			if (stdSession.getSigDate() != null && !stdSession.getSigDate().equals("")) {
				this.getStudentsSessionDetails().setReportValues("Signature Date: ", stdSession.getSigDate());
			}

			if (!stdSession.getLoanAwardType().equals("")) {
				this.getStudentsSessionDetails().setReportValues("Award Type: ", stdSession.getLoanAwardType());

				if (stdSession.getIncomeLoan().equals("")) {
					this.getStudentsSessionDetails().setReportValues("Income Loan: ", "0");
				} else {
					this.getStudentsSessionDetails().setReportValues("Income Loan: ", stdSession.getIncomeLoan());
				}

				if (stdSession.getNonIncomeLoan().equals("")) {
					this.getStudentsSessionDetails().setReportValues("Non-income Loan: ", "0");
				} else {
					this.getStudentsSessionDetails().setReportValues("Non-income Loan: ", stdSession.getNonIncomeLoan());
				}

				if (stdSession.getExtraLoan().equals("")) {
					this.getStudentsSessionDetails().setReportValues("Extra Loan: ", "0");
				} else {
					this.getStudentsSessionDetails().setReportValues("Extra Loan: ", stdSession.getExtraLoan());
				}

				this.getStudentsSessionDetails().setReportValues("", "");
				this.getStudentsSessionDetails().setReportValues("Total Loan Assessed: ", stdSession.getTotalLoan());
				this.getStudentsSessionDetails().setReportValues("", "");
			}

			ArrayList<Award> awards = stdSession.getAwards();
			Iterator<Award> awIt = awards.iterator();

			while (awIt.hasNext()) {
				Award awd = awIt.next();
				this.getStudentsSessionDetails().setReportValues("", "");
				this.getStudentsSessionDetails().setReportValues("Award Type: ", awd.getAwardType());
				this.getStudentsSessionDetails().setReportValues("", "");
				this.getStudentsSessionDetails().setReportValues("Net Amount Awarded: ", awd.getNetAmount());
				this.getStudentsSessionDetails().setReportValues("Net Amount Paid: ", awd.getAmountPaid());
				this.getStudentsSessionDetails().setReportValues("", "");
			}

			ArrayList<Fee> fees = stdSession.getFees();
			Iterator<Fee> itFee = fees.iterator();

			while (itFee.hasNext()) {
				Fee fee = itFee.next();
				this.getStudentsSessionDetails().setReportValues("Fee Award Type: ", fee.getFeeDescription());
				this.getStudentsSessionDetails().setReportValues("Net amount paid: ", fee.getNetAmountPaid());
				this.getStudentsSessionDetails().setReportValues("", "");
			}

		}
	}

	private void popStudReportHeader() {

		this.getStudentInformation().setStudRef(this.getStudRefNo());
		this.getStudentInformation().setStudName(this.getGetHeaderInfo().getResult().getHeader().getName_out());
		this.getStudentInformation().setNino(this.getGetHeaderInfo().getResult().getHeader().getNino_out());
		this.getStudentInformation().setDob(this.getGetHeaderInfo().getResult().getHeader().getDob_out());
		this.getStudentInformation().setMaritalStatus(this.getGetHeaderInfo().getResult().getHeader().getMarital_status_out());

		String houseNo = this.getGetHeaderInfo().getResult().getHeader().getHouse_no_name_out();
		String addr1 = this.getGetHeaderInfo().getResult().getHeader().getAddr1_out();
		String addr2 = this.getGetHeaderInfo().getResult().getHeader().getAddr2_out();
		String addr3 = this.getGetHeaderInfo().getResult().getHeader().getAddr3_out();
		String addr4 = this.getGetHeaderInfo().getResult().getHeader().getAddr4_out();
		String postCode = this.getGetHeaderInfo().getResult().getHeader().getPost_code_out();
		this.getStudentInformation().addHomeAddr(houseNo, addr1, addr2, addr3, addr4, postCode);
	}

}
