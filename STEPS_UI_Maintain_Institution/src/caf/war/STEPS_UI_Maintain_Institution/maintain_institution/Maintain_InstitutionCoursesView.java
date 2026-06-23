package caf.war.STEPS_UI_Maintain_Institution.maintain_institution;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Objects;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.portal.framework.impl.PortalServlet;

import caf.war.STEPS_UI_Maintain_Institution.CurrentCrseYear;
import caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdetails_wsd.CrseTermDetails;
import caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd.crseYearDetails;
import caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.insertcrsetermchanges_wsd.CrseTermChange;
import caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.savecrsetermdates_wsd.CrseTermDates;

import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;
import java.util.concurrent.TimeUnit;

@ManagedBean(name = "Maintain_InstitutionCoursesView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Maintain_Institution/Courses", beanType = BeanType.PAGE)
public class Maintain_InstitutionCoursesView  extends   com.webmethods.caf.faces.bean.BasePortletPageBean {
	
	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcourselist_wsd.GetCourseList_WSC getCourseList = null;	
	private static final String[][] GETCOURSELIST_PROPERTY_BINDINGS = new String[][] {
		{"#{getCourseList.authCredentials.authenticationMethod}", "1"},
		{"#{getCourseList.authCredentials.requiresAuth}", "true"},
		{"#{getCourseList.autoRefresh}", "false"},
		{"#{getCourseList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:getCourseList_WSD"},
		{"#{getCourseList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCourseList.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getCourseList.parameters.getCourseList.instCode_in}", "#{Maintain_InstitutionCoursesView.currentInst.currentInstCode}"},
	};	
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider crseListProvider = null;
	private static final String[][] CRSELISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{CrseListProvider.rowType}", "caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcourselist_wsd.course"},
		{"#{CrseListProvider.rowVariable}", "crseList"},
		{"#{CrseListProvider.rowIdBinding}", "#{crseList.crse_code}"},
		{"#{CrseListProvider.array}", "#{Maintain_InstitutionCoursesView.getCourseList.result.crseList}"},
	};	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursedetails_wsd.GetCourseDetails_WSC getCourseDetails = null;
	private static final String[][] GETCOURSEDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getCourseDetails.authCredentials.authenticationMethod}", "1"},
		{"#{getCourseDetails.authCredentials.requiresAuth}", "true"},
		{"#{getCourseDetails.autoRefresh}", "false"},
		{"#{getCourseDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:getCourseDetails_WSD"},
		{"#{getCourseDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCourseDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd.GetSessionDetail_WSC getSessionDetail = null;
	private static final String[][] GETSESSIONDETAIL_PROPERTY_BINDINGS = new String[][] {
		{"#{getSessionDetail.authCredentials.authenticationMethod}", "1"},
		{"#{getSessionDetail.authCredentials.requiresAuth}", "true"},
		{"#{getSessionDetail.autoRefresh}", "false"},
		{"#{getSessionDetail.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:getSessionDetail_WSD"},
		{"#{getSessionDetail.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getSessionDetail.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};	
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider crse_yearProvider = null;
	private static final String[][] CRSE_YEARPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{Crse_yearProvider.rowType}", "caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd.crseYearDetails"},
		{"#{Crse_yearProvider.rowVariable}", "crse_year"},
		{"#{Crse_yearProvider.rowIdBinding}", "#{crse_year.crse_year_no}"},
		{"#{Crse_yearProvider.array}", "#{Maintain_InstitutionCoursesView.getSessionDetail.result.sessionDetails.crse_year}"},
	};	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsubcategoryinfo_wsd.GetSubCategoryInfo_WSC getSubCategoryInfo = null;
	private static final String[][] GETSUBCATEGORYINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getSubCategoryInfo.authCredentials.authenticationMethod}", "1"},
		{"#{getSubCategoryInfo.authCredentials.requiresAuth}", "true"},
		{"#{getSubCategoryInfo.autoRefresh}", "true"},
		{"#{getSubCategoryInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:getSubCategoryInfo_WSD"},
		{"#{getSubCategoryInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getSubCategoryInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider subCategoryProvider = null;
	private static final String[][] SUBCATEGORYPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{subCategoryProvider.rowVariable}", "subCategory"},
		{"#{subCategoryProvider.valueBinding}", "#{subCategory.value}"},
		{"#{subCategoryProvider.labelBinding}", "#{subCategory.label}"},
		{"#{subCategoryProvider.array}", "#{Maintain_InstitutionCoursesView.getSubCategoryInfo.result.subCategory}"},
	};	
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider campusInfoProvider = null;
	private static final String[][] CAMPUSINFOPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{campusInfoProvider.rowVariable}", "campusInfo"},
		{"#{campusInfoProvider.valueBinding}", "#{campusInfo.value}"},
		{"#{campusInfoProvider.labelBinding}", "#{campusInfo.label}"},
		{"#{campusInfoProvider.array}", "#{Maintain_InstitutionCoursesView.getCampusInfo.result.campusInfo}"},
	};	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.GetCampusInfo_WSC getCampusInfo = null;
	private static final String[][] GETCAMPUSINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getCampusInfo.authCredentials.authenticationMethod}", "1"},
		{"#{getCampusInfo.authCredentials.requiresAuth}", "true"},
		{"#{getCampusInfo.parameters.getCampusInfo.instCode_in}", "#{Maintain_InstitutionCoursesView.currentInst.currentInstCode}"},
		{"#{getCampusInfo.autoRefresh}", "false"},
		{"#{getCampusInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:getCampusInfo_WSD"},
		{"#{getCampusInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCampusInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursesessionlist_wsd.GetCourseSessionList_WSC getCourseSessionList = null;
	private static final String[][] GETCOURSESESSIONLIST_PROPERTY_BINDINGS = new String[][] {
		{"#{getCourseSessionList.authCredentials.authenticationMethod}", "1"},
		{"#{getCourseSessionList.authCredentials.requiresAuth}", "true"},
		{"#{getCourseSessionList.autoRefresh}", "false"},
		{"#{getCourseSessionList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:getCourseSessionList_WSD"},
		{"#{getCourseSessionList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCourseSessionList.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider sessionListProvider = null;
	private static final String[][] SESSIONLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{sessionListProvider.rowVariable}", "sessionList"},
		{"#{sessionListProvider.valueBinding}", "#{sessionList.value}"},
		{"#{sessionListProvider.labelBinding}", "#{sessionList.label}"},
		{"#{sessionListProvider.array}", "#{Maintain_InstitutionCoursesView.getCourseSessionList.result.sessionList}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getlatestsessioncode_wsd.GetLatestSessionCode_WSC getLatestSessionCode = null;
	private static final String[][] GETLATESTSESSIONCODE_PROPERTY_BINDINGS = new String[][] {
		{"#{getLatestSessionCode.authCredentials.authenticationMethod}", "1"},
		{"#{getLatestSessionCode.authCredentials.requiresAuth}", "true"},
		{"#{getLatestSessionCode.autoRefresh}", "false"},
		{"#{getLatestSessionCode.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:getLatestSessionCode_WSD"},
		{"#{getLatestSessionCode.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLatestSessionCode.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.searchcourselist_wsd.SearchCourseList_WSC searchCourseList = null;
	private static final String[][] SEARCHCOURSELIST_PROPERTY_BINDINGS = new String[][] {
		{"#{searchCourseList.authCredentials.authenticationMethod}", "1"},
		{"#{searchCourseList.authCredentials.requiresAuth}", "true"},
		{"#{searchCourseList.autoRefresh}", "false"},
		{"#{searchCourseList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:searchCourseList_WSD"},
		{"#{searchCourseList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{searchCourseList.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{searchCourseList.parameters.searchCourseList.instCode_in}", "#{Maintain_InstitutionCoursesView.currentInst.currentInstCode}"},
	};	
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider searchCourseListProvider2 = null;
	private static final String[][] SEARCHCOURSELISTPROVIDER2_PROPERTY_BINDINGS = new String[][] {
		{"#{SearchCourseListProvider2.rowType}", "caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.searchcourselist_wsd.course"},
		{"#{SearchCourseListProvider2.rowVariable}", "searchCourseList"},
		{"#{SearchCourseListProvider2.rowIdBinding}", "#{searchCourseList.crse_code}"},
		{"#{SearchCourseListProvider2.array}", "#{Maintain_InstitutionCoursesView.searchCourseList.result.searchCourseList}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdates_wsd.GetInstTermDates2_WSC getInstTermDates2 = null;
	private static final String[][] GETINSTTERMDATES2_PROPERTY_BINDINGS = new String[][] {
		{"#{getInstTermDates2.authCredentials.authenticationMethod}", "1"},
		{"#{getInstTermDates2.authCredentials.requiresAuth}", "true"},
		{"#{getInstTermDates2.autoRefresh}", "false"},
		{"#{getInstTermDates2.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:getInstTermDates_WSD"},
		{"#{getInstTermDates2.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getInstTermDates2.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider instTermDatesProvider2 = null;
	private static final String[][] INSTTERMDATESPROVIDER2_PROPERTY_BINDINGS = new String[][] {
		{"#{InstTermDatesProvider2.rowType}", "caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdates_wsd.InstTermDates"},
		{"#{InstTermDatesProvider2.rowVariable}", "instTermDate"},
		{"#{InstTermDatesProvider2.rowIdBinding}", "#{instTermDate.sessionCode}"},
		{"#{InstTermDatesProvider2.array}", "#{Maintain_InstitutionCoursesView.getInstTermDates2.result.instTermDates}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdates_wsd.GetCrseTermDates_WSC getCrseTermDates = null;
	private static final String[][] GETCRSETERMDATES_PROPERTY_BINDINGS = new String[][] {
		{"#{getCrseTermDates.authCredentials.authenticationMethod}", "1"},
		{"#{getCrseTermDates.authCredentials.requiresAuth}", "true"},
		{"#{getCrseTermDates.autoRefresh}", "false"},
		{"#{getCrseTermDates.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:getCrseTermDates_WSD"},
		{"#{getCrseTermDates.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCrseTermDates.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd.GetQualTypesInfo_WSC getQualTypesInfo = null;
	private static final String[][] GETQUALTYPESINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getQualTypesInfo.authCredentials.authenticationMethod}", "1"},
		{"#{getQualTypesInfo.authCredentials.requiresAuth}", "true"},
		{"#{getQualTypesInfo.autoRefresh}", "true"},
		{"#{getQualTypesInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:getQualTypesInfo_WSD"},
		{"#{getQualTypesInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getQualTypesInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider qualTypesProvider = null;
	private static final String[][] QUALTYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{qualTypesProvider.rowVariable}", "qualType"},
		{"#{qualTypesProvider.valueBinding}", "#{qualType.value}"},
		{"#{qualTypesProvider.labelBinding}", "#{qualType.label}"},
		{"#{qualTypesProvider.array}", "#{Maintain_InstitutionCoursesView.getQualTypesInfo.result.qualTypes}"},
	};
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider validationMessagesProvider2 = null;
	private static final String[][] VALIDATIONMESSAGESPROVIDER2_PROPERTY_BINDINGS = new String[][] {
		{"#{ValidationMessagesProvider2.rowType}", "java.lang.String"},
		{"#{ValidationMessagesProvider2.rowVariable}", "validationMessage"},
		{"#{ValidationMessagesProvider2.rowIdBinding}", "#{validationMessage}"},
		{"#{ValidationMessagesProvider2.list}", "#{Maintain_InstitutionCoursesView.courseTransaction.validationMessages}"},
	};
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider crseTermDatesProvider = null;
	private static final String[][] CRSETERMDATESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{CrseTermDatesProvider.rowType}", "caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdates_wsd.CrseTermDates"},
		{"#{CrseTermDatesProvider.rowVariable}", "crseTermDate"},
		{"#{CrseTermDatesProvider.array}", "#{Maintain_InstitutionCoursesView.getCrseTermDates.result.crseTermDates}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd.GetStudInstTermsCount_WSC getStudInstTermsCount = null;
	private static final String[][] GETSTUDINSTTERMSCOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudInstTermsCount.authCredentials.authenticationMethod}", "1"},
		{"#{getStudInstTermsCount.authCredentials.requiresAuth}", "true"},
		{"#{getStudInstTermsCount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudInstTermsCount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getStudInstTermsCount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:getStudInstTermsCount_WSD"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdetails_wsd.GetInstTermDetails_WSC getInstTermDetails = null;
	private static final String[][] GETINSTTERMDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getInstTermDetails.authCredentials.authenticationMethod}", "1"},
		{"#{getInstTermDetails.authCredentials.requiresAuth}", "true"},
		{"#{getInstTermDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:getInstTermDetails_WSD"},
		{"#{getInstTermDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getInstTermDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};		
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider instTermDetailsListProvider = null;
	private static final String[][] INSTTERMDETAILSLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{InstTermDetailsListProvider.rowType}", "caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdetails_wsd.InstTermDetails"},
		{"#{InstTermDetailsListProvider.rowVariable}", "instTermDetailsList"},
		{"#{InstTermDetailsListProvider.array}", "#{Maintain_InstitutionTermsView.getInstTermDetails.result.instTermDetailsList}"},
	};
	private static final String[][] INSERTCRSETERMCHANGES_PROPERTY_BINDINGS = new String[][] {
		{"#{insertCrseTermChanges.authCredentials.authenticationMethod}", "1"},
		{"#{insertCrseTermChanges.authCredentials.requiresAuth}", "true"},
		{"#{insertCrseTermChanges.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertCrseTermChanges.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{insertCrseTermChanges.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:insertCrseTermChanges_WSD"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdetails_wsd.GetCrseTermDetails_WSC getCrseTermDetails = null;
	private static final String[][] GETCRSETERMDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getCrseTermDetails.authCredentials.authenticationMethod}", "1"},
		{"#{getCrseTermDetails.authCredentials.requiresAuth}", "true"},
		{"#{getCrseTermDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCrseTermDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getCrseTermDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:getCrseTermDetails_WSD"},
	};
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider crseTermDetailsListProvider = null;
	private static final String[][] CRSETERMDETAILSLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{CrseTermDetailsListProvider.rowType}", "caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdetails_wsd.CrseTermDetails"},
		{"#{CrseTermDetailsListProvider.rowVariable}", "crseTermDetailsList"},
		{"#{CrseTermDetailsListProvider.array}", "#{Maintain_InstitutionCoursesView.getCrseTermDetails.result.crseTermDetailsList}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getstudcrsetermscount_wsd.GetStudCrseTermsCount_WSC getStudCrseTermsCount = null;
	private static final String[][] GETSTUDCRSETERMSCOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudCrseTermsCount.authCredentials.authenticationMethod}", "1"},
		{"#{getStudCrseTermsCount.authCredentials.requiresAuth}", "true"},
		{"#{getStudCrseTermsCount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudCrseTermsCount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getStudCrseTermsCount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:getStudCrseTermsCount_WSD"},
	};
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider warningMessagesProvider = null;
	private static final String[][] WARNINGMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{WarningMessagesProvider.rowType}", "java.lang.String"},
		{"#{WarningMessagesProvider.rowVariable}", "warningMessage"},
		{"#{WarningMessagesProvider.rowIdBinding}", "#{warningMessage}"},
		{"#{WarningMessagesProvider.list}", "#{Maintain_InstitutionCoursesView.courseTransaction.warningMessages}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getmaxtermdatessession_wsd.GetMaxTermDatesSession_WSC getMaxTermDatesSession = null;
	private static final String[][] GETMAXTERMDATESSESSION_PROPERTY_BINDINGS = new String[][] {
		{"#{getMaxTermDatesSession.authCredentials.authenticationMethod}", "1"},
		{"#{getMaxTermDatesSession.authCredentials.requiresAuth}", "true"},
		{"#{getMaxTermDatesSession.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getMaxTermDatesSession.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getMaxTermDatesSession.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:getMaxTermDatesSession_WSD"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getvacantcrsesessionyears_wsd.GetVacantCrseSessionYears_WSC getVacantCrseSessionYears = null;
	private static final String[][] GETVACANTCRSESESSIONYEARS_PROPERTY_BINDINGS = new String[][] {
		{"#{getVacantCrseSessionYears.authCredentials.authenticationMethod}", "1"},
		{"#{getVacantCrseSessionYears.authCredentials.requiresAuth}", "true"},
		{"#{getVacantCrseSessionYears.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getVacantCrseSessionYears.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getVacantCrseSessionYears.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:getVacantCrseSessionYears_WSD"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider vacantCourseSessionYearListProvider = null;
	private static final String[][] VACANTCOURSESESSIONYEARLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{VacantCourseSessionYearListProvider.rowVariable}", "vacantCourseSessionYearList"},
		{"#{VacantCourseSessionYearListProvider.valueBinding}", "#{vacantCourseSessionYearList.value}"},
		{"#{VacantCourseSessionYearListProvider.labelBinding}", "#{vacantCourseSessionYearList.value}"},
		{"#{VacantCourseSessionYearListProvider.array}", "#{Maintain_InstitutionCoursesView.getVacantCrseSessionYears.result.vacantCourseSessionYearList}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.lockrecord_wsd.LockRecord_WSC lockRecord = null;	
	private static final String[][] LOCKRECORD_PROPERTY_BINDINGS = new String[][] {
		{"#{lockRecord.authCredentials.authenticationMethod}", "1"},
		{"#{lockRecord.authCredentials.requiresAuth}", "true"},
		{"#{lockRecord.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{lockRecord.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{lockRecord.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/SAAS_Utilities.generallock.service:lockRecord_WSD"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.UnlockRecord_WSC unlockRecord = null;	
	private static final String[][] UNLOCKRECORD_PROPERTY_BINDINGS = new String[][] {
		{"#{unlockRecord.authCredentials.authenticationMethod}", "1"},
		{"#{unlockRecord.authCredentials.requiresAuth}", "true"},
		{"#{unlockRecord.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{unlockRecord.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{unlockRecord.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/SAAS_Utilities.generallock.service:unlockRecord_WSD"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.islocked_wsd.IsLocked_WSC isLocked = null;	
	private static final String[][] ISLOCKED_PROPERTY_BINDINGS = new String[][] {
		{"#{isLocked.authCredentials.authenticationMethod}", "1"},
		{"#{isLocked.authCredentials.requiresAuth}", "true"},
		{"#{isLocked.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{isLocked.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{isLocked.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/SAAS_Utilities.generallock.service:isLocked_WSD"},
	};
	private static final String[][] SETUNSAVEDCOURSECHANGES_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] GETGENERATEDCOURSECODE_PROPERTY_BINDINGS = new String[][] {
		{"#{getGeneratedCourseCode.authCredentials.authenticationMethod}", "1"},
		{"#{getGeneratedCourseCode.authCredentials.requiresAuth}", "true"},
		{"#{getGeneratedCourseCode.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getGeneratedCourseCode.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getGeneratedCourseCode.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:getGeneratedCourseCode_WSD"},
	};
	private static final String[][] GETHEICRSECODECOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{getHEICrseCodeCount.authCredentials.authenticationMethod}", "1"},
		{"#{getHEICrseCodeCount.authCredentials.requiresAuth}", "true"},
		{"#{getHEICrseCodeCount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getHEICrseCodeCount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getHEICrseCodeCount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:getHEICrseCodeCount_WSD"},
	};
	private static final String[][] ADDCOURSESESSION_PROPERTY_BINDINGS = new String[][] {
		{"#{addCourseSession.authCredentials.authenticationMethod}", "1"},
		{"#{addCourseSession.authCredentials.requiresAuth}", "true"},
		{"#{addCourseSession.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{addCourseSession.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{addCourseSession.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:addCourseSession_WSD"},
		{"#{addCourseSession.parameters.addCourseSession.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private static final String[][] INSERTCOURSE2_PROPERTY_BINDINGS = new String[][] {
		{"#{insertCourse2.authCredentials.authenticationMethod}", "1"},
		{"#{insertCourse2.authCredentials.requiresAuth}", "true"},
		{"#{insertCourse2.autoRefresh}", "false"},
		{"#{insertCourse2.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:insertCourse_WSD"},
		{"#{insertCourse2.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertCourse2.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{insertCourse2.parameters.insertCourse.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private static final String[][] SAVECRSETERMDATES_PROPERTY_BINDINGS = new String[][] {
		{"#{saveCrseTermDates.authCredentials.authenticationMethod}", "1"},
		{"#{saveCrseTermDates.authCredentials.requiresAuth}", "true"},
		{"#{saveCrseTermDates.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{saveCrseTermDates.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{saveCrseTermDates.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:saveCrseTermDates_WSD"},
	};
	private static final String[][] UPDATECOURSEDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{updateCourseDetails.authCredentials.authenticationMethod}", "1"},
		{"#{updateCourseDetails.authCredentials.requiresAuth}", "true"},
		{"#{updateCourseDetails.autoRefresh}", "false"},
		{"#{updateCourseDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:updateCourseDetails_WSD"},
		{"#{updateCourseDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateCourseDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateCourseDetails.parameters.updateCourseDetails.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private static final String[][] UPDATESESSIONDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{updateSessionDetails.authCredentials.authenticationMethod}", "1"},
		{"#{updateSessionDetails.authCredentials.requiresAuth}", "true"},
		{"#{updateSessionDetails.autoRefresh}", "false"},
		{"#{updateSessionDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:updateSessionDetails_WSD"},
		{"#{updateSessionDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateSessionDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateSessionDetails.parameters.updateSessionDetails.instCode_in}", "#{Maintain_InstitutionCoursesView.currentInst.currentInstCode}"},
		{"#{updateSessionDetails.parameters.updateSessionDetails.crseCode_in}", "#{Maintain_InstitutionCoursesView.currentCourseDetails.crse_Code}"},
		{"#{updateSessionDetails.parameters.updateSessionDetails.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private static final String[][] DELETECRSESESSION_PROPERTY_BINDINGS = new String[][] {
		{"#{deleteCrseSession.authCredentials.authenticationMethod}", "1"},
		{"#{deleteCrseSession.authCredentials.requiresAuth}", "true"},
		{"#{deleteCrseSession.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{deleteCrseSession.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{deleteCrseSession.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:deleteCrseSession_WSD"},
		{"#{deleteCrseSession.parameters.deleteCrseSession.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private static final String[][] DELETECRSETERMDATES_PROPERTY_BINDINGS = new String[][] {
		{"#{deleteCrseTermDates.authCredentials.authenticationMethod}", "1"},
		{"#{deleteCrseTermDates.authCredentials.requiresAuth}", "true"},
		{"#{deleteCrseTermDates.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{deleteCrseTermDates.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{deleteCrseTermDates.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:deleteCrseTermDates_WSD"},
		{"#{deleteCrseTermDates.parameters.deleteCrseTermDates.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private static final String[][] DELETECOURSEYEAR_PROPERTY_BINDINGS = new String[][] {
		{"#{deleteCourseYear.authCredentials.authenticationMethod}", "1"},
		{"#{deleteCourseYear.authCredentials.requiresAuth}", "true"},
		{"#{deleteCourseYear.autoRefresh}", "false"},
		{"#{deleteCourseYear.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:deleteCourseYear_WSD"},
		{"#{deleteCourseYear.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{deleteCourseYear.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{deleteCourseYear.parameters.deleteCourseYear.instCode_in}", "#{Maintain_InstitutionCoursesView.currentInst.currentInstCode}"},
		{"#{deleteCourseYear.parameters.deleteCourseYear.crseCode_in}", "#{Maintain_InstitutionCoursesView.currentCourseDetails.crse_Code}"},
		{"#{deleteCourseYear.parameters.deleteCourseYear.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatedefaulttermsflag_wsd.UpdateDefaultTermsFlag_WSC updateDefaultTermsFlag = null;
	private static final String[][] UPDATEDEFAULTTERMSFLAG_PROPERTY_BINDINGS = new String[][] {
		{"#{updateDefaultTermsFlag.authCredentials.authenticationMethod}", "1"},
		{"#{updateDefaultTermsFlag.authCredentials.requiresAuth}", "true"},
		{"#{updateDefaultTermsFlag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateDefaultTermsFlag.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateDefaultTermsFlag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:updateDefaultTermsFlag_WSD"},
		{"#{updateDefaultTermsFlag.parameters.updateDefaultTermsFlag.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};	
	private transient caf.war.STEPS_UI_Maintain_Institution.CurrentCourseDetails currentCourseDetails = null;
	private static final String[][] CURRENTCOURSEDETAILS_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.CourseSearchCriteria courseSearchCriteria = null;
	private static final String[][] COURSESEARCHCRITERIA_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.NewCourse newCourse = null;
	private static final String[][] NEWCOURSE_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.CourseTransaction courseTransaction = null;
	private static final String[][] COURSETRANSACTION_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.CurrentCrseYear currentCrseYear = null;
	private static final String[][] CURRENTCRSEYEAR_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.CurrentInst currentInst = null;
	private static final String[][] CURRENTINST_PROPERTY_BINDINGS = new String[][] {
	};
	
	
	public caf.war.STEPS_UI_Maintain_Institution.CurrentInst getCurrentInst()  {
		if (currentInst == null) {
		    currentInst = (caf.war.STEPS_UI_Maintain_Institution.CurrentInst)resolveExpression("#{currentInst}");
		}	
		
	    resolveDataBinding(CURRENTINST_PROPERTY_BINDINGS, currentInst, "currentInst", false, false);
		return currentInst;
	}	
	
		
	private transient caf.war.STEPS_UI_Maintain_Institution.maintain_institution.Maintain_Institution maintain_Institution = null;
	public caf.war.STEPS_UI_Maintain_Institution.maintain_institution.Maintain_Institution getMaintain_Institution()  {
		if (maintain_Institution == null) {
		    maintain_Institution = (caf.war.STEPS_UI_Maintain_Institution.maintain_institution.Maintain_Institution)resolveExpression("#{Maintain_Institution}");
		}
		return maintain_Institution;
	}

		
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcourselist_wsd.GetCourseList_WSC getGetCourseList()  {
		if (getCourseList == null) {
		    getCourseList = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcourselist_wsd.GetCourseList_WSC)resolveExpression("#{GetCourseList}");
		}
		
	    resolveDataBinding(GETCOURSELIST_PROPERTY_BINDINGS, getCourseList, "getCourseList", false, false);
		return getCourseList;
	}	
	

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getCrseListProvider()  {
		if (crseListProvider == null) {
		    crseListProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{CrseListProvider}");
		}
		
	    resolveDataBinding(CRSELISTPROVIDER_PROPERTY_BINDINGS, crseListProvider, "crseListProvider", false, false);
		return crseListProvider;
	}	
	

	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursedetails_wsd.GetCourseDetails_WSC getGetCourseDetails()  {
		if (getCourseDetails == null) {
		    getCourseDetails = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursedetails_wsd.GetCourseDetails_WSC)resolveExpression("#{GetCourseDetails}");
		}
		
	    resolveDataBinding(GETCOURSEDETAILS_PROPERTY_BINDINGS, getCourseDetails, "getCourseDetails", false, false);
		return getCourseDetails;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.CurrentCourseDetails getCurrentCourseDetails()  {
		if (currentCourseDetails == null) {
		    currentCourseDetails = (caf.war.STEPS_UI_Maintain_Institution.CurrentCourseDetails)resolveExpression("#{currentCourseDetails}");
		}	
		
	    resolveDataBinding(CURRENTCOURSEDETAILS_PROPERTY_BINDINGS, currentCourseDetails, "currentCourseDetails", false, false);
		return currentCourseDetails;
	}
	

	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd.GetSessionDetail_WSC getGetSessionDetail()  {
		if (getSessionDetail == null) {
		    getSessionDetail = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd.GetSessionDetail_WSC)resolveExpression("#{GetSessionDetail}");
		}
		
	    resolveDataBinding(GETSESSIONDETAIL_PROPERTY_BINDINGS, getSessionDetail, "getSessionDetail", false, false);
		return getSessionDetail;
	}
	

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getCrse_yearProvider()  {
		if (crse_yearProvider == null) {
		    crse_yearProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{Crse_yearProvider}");
		}
		
	    resolveDataBinding(CRSE_YEARPROVIDER_PROPERTY_BINDINGS, crse_yearProvider, "crse_yearProvider", false, false);	    
		return crse_yearProvider;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsubcategoryinfo_wsd.GetSubCategoryInfo_WSC getGetSubCategoryInfo()  {
		if (getSubCategoryInfo == null) {
		    getSubCategoryInfo = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsubcategoryinfo_wsd.GetSubCategoryInfo_WSC)resolveExpression("#{GetSubCategoryInfo}");
		}
		
	    resolveDataBinding(GETSUBCATEGORYINFO_PROPERTY_BINDINGS, getSubCategoryInfo, "getSubCategoryInfo", false, false);
		return getSubCategoryInfo;
	}
	

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getSubCategoryProvider()  {
		if (subCategoryProvider == null) {
		    subCategoryProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{SubCategoryProvider}");
		}
		
	    resolveDataBinding(SUBCATEGORYPROVIDER_PROPERTY_BINDINGS, subCategoryProvider, "subCategoryProvider", false, false);
		return subCategoryProvider;
	}
	
	
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCampusInfoProvider()  {
		if (campusInfoProvider == null) {
		    campusInfoProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{CampusInfoProvider}");
		}
		
	    resolveDataBinding(CAMPUSINFOPROVIDER_PROPERTY_BINDINGS, campusInfoProvider, "campusInfoProvider", false, false);
		return campusInfoProvider;
	}
	
	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.GetCampusInfo_WSC getGetCampusInfo()  {
		if (getCampusInfo == null) {
		    getCampusInfo = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.GetCampusInfo_WSC)resolveExpression("#{GetCampusInfo}");
		}
		
	    resolveDataBinding(GETCAMPUSINFO_PROPERTY_BINDINGS, getCampusInfo, "getCampusInfo", false, false);
		return getCampusInfo;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursesessionlist_wsd.GetCourseSessionList_WSC getGetCourseSessionList()  {
		if (getCourseSessionList == null) {
		    getCourseSessionList = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcoursesessionlist_wsd.GetCourseSessionList_WSC)resolveExpression("#{GetCourseSessionList}");
		}
		
	    resolveDataBinding(GETCOURSESESSIONLIST_PROPERTY_BINDINGS, getCourseSessionList, "getCourseSessionList", false, false);
		return getCourseSessionList;
	}
	
	
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getSessionListProvider()  {
		if (sessionListProvider == null) {
		    sessionListProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{SessionListProvider}");
		}
		
	    resolveDataBinding(SESSIONLISTPROVIDER_PROPERTY_BINDINGS, sessionListProvider, "sessionListProvider", false, false);
		return sessionListProvider;
	}
	
	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getlatestsessioncode_wsd.GetLatestSessionCode_WSC getGetLatestSessionCode()  {
		if (getLatestSessionCode == null) {
		    getLatestSessionCode = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getlatestsessioncode_wsd.GetLatestSessionCode_WSC)resolveExpression("#{GetLatestSessionCode}");
		}
		
	    resolveDataBinding(GETLATESTSESSIONCODE_PROPERTY_BINDINGS, getLatestSessionCode, "getLatestSessionCode", false, false);
		return getLatestSessionCode;
	}
	

	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.searchcourselist_wsd.SearchCourseList_WSC getSearchCourseList()  {
		if (searchCourseList == null) {
		    searchCourseList = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.searchcourselist_wsd.SearchCourseList_WSC)resolveExpression("#{SearchCourseList}");
		}
		
	    resolveDataBinding(SEARCHCOURSELIST_PROPERTY_BINDINGS, searchCourseList, "searchCourseList", false, false);
		return searchCourseList;
	}
	
	
	public caf.war.STEPS_UI_Maintain_Institution.CourseSearchCriteria getCourseSearchCriteria()  {
		if (courseSearchCriteria == null) {
		    courseSearchCriteria = (caf.war.STEPS_UI_Maintain_Institution.CourseSearchCriteria)resolveExpression("#{courseSearchCriteria}");
		}	
		
	    resolveDataBinding(COURSESEARCHCRITERIA_PROPERTY_BINDINGS, courseSearchCriteria, "courseSearchCriteria", false, false);
		return courseSearchCriteria;
	}
	
	
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getSearchCourseListProvider2()  {
		if (searchCourseListProvider2 == null) {
		    searchCourseListProvider2 = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{SearchCourseListProvider2}");
		}
		
	    resolveDataBinding(SEARCHCOURSELISTPROVIDER2_PROPERTY_BINDINGS, searchCourseListProvider2, "searchCourseListProvider2", false, false);
		return searchCourseListProvider2;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdates_wsd.GetInstTermDates2_WSC getGetInstTermDates2()  {
		if (getInstTermDates2 == null) {
		    getInstTermDates2 = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdates_wsd.GetInstTermDates2_WSC)resolveExpression("#{GetInstTermDates2}");
		}
		
	    resolveDataBinding(GETINSTTERMDATES2_PROPERTY_BINDINGS, getInstTermDates2, "getInstTermDates2", false, false);
		return getInstTermDates2;
	}
	
	
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getInstTermDatesProvider2()  {
		if (instTermDatesProvider2 == null) {
		    instTermDatesProvider2 = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{InstTermDatesProvider2}");
		}
		
	    resolveDataBinding(INSTTERMDATESPROVIDER2_PROPERTY_BINDINGS, instTermDatesProvider2, "instTermDatesProvider2", false, false);
		return instTermDatesProvider2;
	}
	
	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdates_wsd.GetCrseTermDates_WSC getGetCrseTermDates()  {
		if (getCrseTermDates == null) {
		    getCrseTermDates = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdates_wsd.GetCrseTermDates_WSC)resolveExpression("#{GetCrseTermDates}");
		}
		
	    resolveDataBinding(GETCRSETERMDATES_PROPERTY_BINDINGS, getCrseTermDates, "getCrseTermDates", false, false);
		return getCrseTermDates;
	}
	
	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd.GetQualTypesInfo_WSC getGetQualTypesInfo()  {
		if (getQualTypesInfo == null) {
		    getQualTypesInfo = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd.GetQualTypesInfo_WSC)resolveExpression("#{GetQualTypesInfo}");
		}
		
	    resolveDataBinding(GETQUALTYPESINFO_PROPERTY_BINDINGS, getQualTypesInfo, "getQualTypesInfo", false, false);
		return getQualTypesInfo;
	}
	
	
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getQualTypesProvider()  {
		if (qualTypesProvider == null) {
		    qualTypesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{QualTypesProvider}");
		}
		
	    resolveDataBinding(QUALTYPESPROVIDER_PROPERTY_BINDINGS, qualTypesProvider, "qualTypesProvider", false, false);
		return qualTypesProvider;
	}
	
	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatecoursedetails_wsd.UpdateCourseDetails_WSC updateCourseDetails = null;
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatecoursedetails_wsd.UpdateCourseDetails_WSC getUpdateCourseDetails()  {
		if (updateCourseDetails == null) {
		    updateCourseDetails = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatecoursedetails_wsd.UpdateCourseDetails_WSC)resolveExpression("#{UpdateCourseDetails}");
		}	
		
	    resolveDataBinding(UPDATECOURSEDETAILS_PROPERTY_BINDINGS, updateCourseDetails, "updateCourseDetails", false, false);
		return updateCourseDetails;
	}
	
	
	public caf.war.STEPS_UI_Maintain_Institution.CourseTransaction getCourseTransaction()  {
		if (courseTransaction == null) {
		    courseTransaction = (caf.war.STEPS_UI_Maintain_Institution.CourseTransaction)resolveExpression("#{courseTransaction}");
		}
		
	    resolveDataBinding(COURSETRANSACTION_PROPERTY_BINDINGS, courseTransaction, "courseTransaction", false, false);
		return courseTransaction;
	}
	
	
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getValidationMessagesProvider2()  {
		if (validationMessagesProvider2 == null) {
		    validationMessagesProvider2 = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ValidationMessagesProvider2}");
		}
		
	    resolveDataBinding(VALIDATIONMESSAGESPROVIDER2_PROPERTY_BINDINGS, validationMessagesProvider2, "validationMessagesProvider2", false, false);
		return validationMessagesProvider2;
	}
	
	
	public caf.war.STEPS_UI_Maintain_Institution.NewCourse getNewCourse()  {
		if (newCourse == null) {
		    newCourse = (caf.war.STEPS_UI_Maintain_Institution.NewCourse)resolveExpression("#{newCourse}");
		}
		
	    resolveDataBinding(NEWCOURSE_PROPERTY_BINDINGS, newCourse, "newCourse", false, false);
		return newCourse;
	}

	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.insertcourse_wsd.InsertCourse2_WSC insertCourse2 = null;
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.insertcourse_wsd.InsertCourse2_WSC getInsertCourse2()  {
		if (insertCourse2 == null) {
		    insertCourse2 = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.insertcourse_wsd.InsertCourse2_WSC)resolveExpression("#{InsertCourse2}");
		}
		
	    resolveDataBinding(INSERTCOURSE2_PROPERTY_BINDINGS, insertCourse2, "insertCourse2", false, false);
		return insertCourse2;
	}	
	
	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatesessiondetails_wsd.UpdateSessionDetails_WSC updateSessionDetails = null;
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatesessiondetails_wsd.UpdateSessionDetails_WSC getUpdateSessionDetails()  {
		if (updateSessionDetails == null) {
		    updateSessionDetails = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatesessiondetails_wsd.UpdateSessionDetails_WSC)resolveExpression("#{UpdateSessionDetails}");
		}
		
	    resolveDataBinding(UPDATESESSIONDETAILS_PROPERTY_BINDINGS, updateSessionDetails, "updateSessionDetails", false, false);
		return updateSessionDetails;
	}
	
	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecourseyear_wsd.DeleteCourseYear_WSC deleteCourseYear = null;
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecourseyear_wsd.DeleteCourseYear_WSC getDeleteCourseYear()  {
		if (deleteCourseYear == null) {
		    deleteCourseYear = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecourseyear_wsd.DeleteCourseYear_WSC)resolveExpression("#{DeleteCourseYear}");
		}
		
	    resolveDataBinding(DELETECOURSEYEAR_PROPERTY_BINDINGS, deleteCourseYear, "deleteCourseYear", false, false);
		return deleteCourseYear;
	}
	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getgeneratedcoursecode_wsd.GetGeneratedCourseCode_WSC getGeneratedCourseCode = null;
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getgeneratedcoursecode_wsd.GetGeneratedCourseCode_WSC getGetGeneratedCourseCode()  {
		if (getGeneratedCourseCode == null) {
		    getGeneratedCourseCode = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getgeneratedcoursecode_wsd.GetGeneratedCourseCode_WSC)resolveExpression("#{GetGeneratedCourseCode}");
		}
		
	    resolveDataBinding(GETGENERATEDCOURSECODE_PROPERTY_BINDINGS, getGeneratedCourseCode, "getGeneratedCourseCode", false, false);
		return getGeneratedCourseCode;
	}
	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getheicrsecodecount_wsd.GetHEICrseCodeCount_WSC getHEICrseCodeCount = null;
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getheicrsecodecount_wsd.GetHEICrseCodeCount_WSC getGetHEICrseCodeCount()  {
		if (getHEICrseCodeCount == null) {
		    getHEICrseCodeCount = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getheicrsecodecount_wsd.GetHEICrseCodeCount_WSC)resolveExpression("#{GetHEICrseCodeCount}");
		}
		
	    resolveDataBinding(GETHEICRSECODECOUNT_PROPERTY_BINDINGS, getHEICrseCodeCount, "getHEICrseCodeCount", false, false);
		return getHEICrseCodeCount;
	}
			
	
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getWarningMessagesProvider()  {
		if (warningMessagesProvider == null) {
		    warningMessagesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{WarningMessagesProvider}");
		}
		
	    resolveDataBinding(WARNINGMESSAGESPROVIDER_PROPERTY_BINDINGS, warningMessagesProvider, "warningMessagesProvider", false, false);
		return warningMessagesProvider;
	}
	
	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getmaxtermdatessession_wsd.GetMaxTermDatesSession_WSC getGetMaxTermDatesSession()  {
		if (getMaxTermDatesSession == null) {
		    getMaxTermDatesSession = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getmaxtermdatessession_wsd.GetMaxTermDatesSession_WSC)resolveExpression("#{GetMaxTermDatesSession}");
		}
		
	    resolveDataBinding(GETMAXTERMDATESSESSION_PROPERTY_BINDINGS, getMaxTermDatesSession, "getMaxTermDatesSession", false, false);
		return getMaxTermDatesSession;
	}
	
	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getvacantcrsesessionyears_wsd.GetVacantCrseSessionYears_WSC getGetVacantCrseSessionYears()  {
		if (getVacantCrseSessionYears == null) {
		    getVacantCrseSessionYears = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getvacantcrsesessionyears_wsd.GetVacantCrseSessionYears_WSC)resolveExpression("#{GetVacantCrseSessionYears}");
		}
		
	    resolveDataBinding(GETVACANTCRSESESSIONYEARS_PROPERTY_BINDINGS, getVacantCrseSessionYears, "getVacantCrseSessionYears", false, false);
		return getVacantCrseSessionYears;
	}
	
	
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getVacantCourseSessionYearListProvider()  {
		if (vacantCourseSessionYearListProvider == null) {
		    vacantCourseSessionYearListProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{VacantCourseSessionYearListProvider}");
		}
		
	    resolveDataBinding(VACANTCOURSESESSIONYEARLISTPROVIDER_PROPERTY_BINDINGS, vacantCourseSessionYearListProvider, "vacantCourseSessionYearListProvider", false, false);
		return vacantCourseSessionYearListProvider;
	}
	
	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.addcoursesession_wsd.AddCourseSession_WSC addCourseSession = null;
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.addcoursesession_wsd.AddCourseSession_WSC getAddCourseSession()  {
		if (addCourseSession == null) {
		    addCourseSession = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.addcoursesession_wsd.AddCourseSession_WSC)resolveExpression("#{AddCourseSession}");
		}
		
	    resolveDataBinding(ADDCOURSESESSION_PROPERTY_BINDINGS, addCourseSession, "addCourseSession", false, false);
		return addCourseSession;
	}
	

	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.savecrsetermdates_wsd.SaveCrseTermDates_WSC saveCrseTermDates = null;
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.savecrsetermdates_wsd.SaveCrseTermDates_WSC getSaveCrseTermDates()  {
		if (saveCrseTermDates == null) {
		    saveCrseTermDates = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.savecrsetermdates_wsd.SaveCrseTermDates_WSC)resolveExpression("#{SaveCrseTermDates}");
		}	
		
	    resolveDataBinding(SAVECRSETERMDATES_PROPERTY_BINDINGS, saveCrseTermDates, "saveCrseTermDates", false, false);
		return saveCrseTermDates;
	}
	
	
	public com.webmethods.caf.faces.data.object.ListTableContentProvider getCrseTermDatesProvider()  {
		if (crseTermDatesProvider == null) {
		    crseTermDatesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{CrseTermDatesProvider}");
		}
		
	    resolveDataBinding(CRSETERMDATESPROVIDER_PROPERTY_BINDINGS, crseTermDatesProvider, "crseTermDatesProvider", false, false);
		return crseTermDatesProvider;
	}		
	
	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd.GetStudInstTermsCount_WSC getGetStudInstTermsCount()  {
		if (getStudInstTermsCount == null) {
		    getStudInstTermsCount = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd.GetStudInstTermsCount_WSC)resolveExpression("#{GetStudInstTermsCount}");
		}
	
	    resolveDataBinding(GETSTUDINSTTERMSCOUNT_PROPERTY_BINDINGS, getStudInstTermsCount, "getStudInstTermsCount", false, false);
		return getStudInstTermsCount;
	}				
	
	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdetails_wsd.GetInstTermDetails_WSC getGetInstTermDetails()  {
		if (getInstTermDetails == null) {
		    getInstTermDetails = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdetails_wsd.GetInstTermDetails_WSC)resolveExpression("#{GetInstTermDetails}");
		}
		
	    resolveDataBinding(GETINSTTERMDETAILS_PROPERTY_BINDINGS, getInstTermDetails, "getInstTermDetails", false, false);
		return getInstTermDetails;
	}

	
	public com.webmethods.caf.faces.data.object.ListTableContentProvider getInstTermDetailsListProvider()  {
		if (instTermDetailsListProvider == null) {
		    instTermDetailsListProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{InstTermDetailsListProvider}");
		}
		
	    resolveDataBinding(INSTTERMDETAILSLISTPROVIDER_PROPERTY_BINDINGS, instTermDetailsListProvider, "instTermDetailsListProvider", false, false);
		return instTermDetailsListProvider;
	}
	
	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.insertcrsetermchanges_wsd.InsertCrseTermChanges_WSC insertCrseTermChanges = null;
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.insertcrsetermchanges_wsd.InsertCrseTermChanges_WSC getInsertCrseTermChanges()  {
		if (insertCrseTermChanges == null) {
		    insertCrseTermChanges = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.insertcrsetermchanges_wsd.InsertCrseTermChanges_WSC)resolveExpression("#{InsertCrseTermChanges}");
		}
	
	    resolveDataBinding(INSERTCRSETERMCHANGES_PROPERTY_BINDINGS, insertCrseTermChanges, "insertCrseTermChanges", false, false);
		return insertCrseTermChanges;
	}
	
	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdetails_wsd.GetCrseTermDetails_WSC getGetCrseTermDetails()  {
		if (getCrseTermDetails == null) {
		    getCrseTermDetails = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getcrsetermdetails_wsd.GetCrseTermDetails_WSC)resolveExpression("#{GetCrseTermDetails}");
		}
	
	    resolveDataBinding(GETCRSETERMDETAILS_PROPERTY_BINDINGS, getCrseTermDetails, "getCrseTermDetails", false, false);
		return getCrseTermDetails;
	}


	public com.webmethods.caf.faces.data.object.ListTableContentProvider getCrseTermDetailsListProvider()  {
		if (crseTermDetailsListProvider == null) {
		    crseTermDetailsListProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{CrseTermDetailsListProvider}");
		}
	
	    resolveDataBinding(CRSETERMDETAILSLISTPROVIDER_PROPERTY_BINDINGS, crseTermDetailsListProvider, "crseTermDetailsListProvider", false, false);
		return crseTermDetailsListProvider;
	}


	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getstudcrsetermscount_wsd.GetStudCrseTermsCount_WSC getGetStudCrseTermsCount()  {
		if (getStudCrseTermsCount == null) {
		    getStudCrseTermsCount = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getstudcrsetermscount_wsd.GetStudCrseTermsCount_WSC)resolveExpression("#{GetStudCrseTermsCount}");
		}
	
	    resolveDataBinding(GETSTUDCRSETERMSCOUNT_PROPERTY_BINDINGS, getStudCrseTermsCount, "getStudCrseTermsCount", false, false);
		return getStudCrseTermsCount;
	}


	public caf.war.STEPS_UI_Maintain_Institution.CurrentCrseYear getCurrentCrseYear()  {
		if (currentCrseYear == null) {
		    currentCrseYear = (caf.war.STEPS_UI_Maintain_Institution.CurrentCrseYear)resolveExpression("#{CurrentCrseYear}");
		}
	
	    resolveDataBinding(CURRENTCRSEYEAR_PROPERTY_BINDINGS, currentCrseYear, "currentCrseYear", false, false);
		return currentCrseYear;
	}

	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsetermdates_wsd.DeleteCrseTermDates_WSC deleteCrseTermDates = null;	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsetermdates_wsd.DeleteCrseTermDates_WSC getDeleteCrseTermDates()  {
		if (deleteCrseTermDates == null) {
		    deleteCrseTermDates = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsetermdates_wsd.DeleteCrseTermDates_WSC)resolveExpression("#{DeleteCrseTermDates}");
		}
	
	    resolveDataBinding(DELETECRSETERMDATES_PROPERTY_BINDINGS, deleteCrseTermDates, "deleteCrseTermDates", false, false);
		return deleteCrseTermDates;
	}


	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsesession_wsd.DeleteCrseSession_WSC deleteCrseSession = null;
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsesession_wsd.DeleteCrseSession_WSC getDeleteCrseSession()  {
		if (deleteCrseSession == null) {
		    deleteCrseSession = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.deletecrsesession_wsd.DeleteCrseSession_WSC)resolveExpression("#{DeleteCrseSession}");
		}
	
	    resolveDataBinding(DELETECRSESESSION_PROPERTY_BINDINGS, deleteCrseSession, "deleteCrseSession", false, false);
		return deleteCrseSession;
	}


	public caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.lockrecord_wsd.LockRecord_WSC getLockRecord()  {
		if (lockRecord == null) {
		    lockRecord = (caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.lockrecord_wsd.LockRecord_WSC)resolveExpression("#{LockRecord}");
		}
	
	    resolveDataBinding(LOCKRECORD_PROPERTY_BINDINGS, lockRecord, "lockRecord", false, false);
		return lockRecord;
	}


	public caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.UnlockRecord_WSC getUnlockRecord()  {
		if (unlockRecord == null) {
		    unlockRecord = (caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.UnlockRecord_WSC)resolveExpression("#{UnlockRecord}");
		}
	
	    resolveDataBinding(UNLOCKRECORD_PROPERTY_BINDINGS, unlockRecord, "unlockRecord", false, false);
		return unlockRecord;
	}


	public caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.islocked_wsd.IsLocked_WSC getIsLocked()  {
		if (isLocked == null) {
		    isLocked = (caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.islocked_wsd.IsLocked_WSC)resolveExpression("#{isLocked}");
		}
	
	    resolveDataBinding(ISLOCKED_PROPERTY_BINDINGS, isLocked, "isLocked", false, false);
		return isLocked;
	}
	
	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatedefaulttermsflag_wsd.UpdateDefaultTermsFlag_WSC getUpdateDefaultTermsFlag()  {
		if (updateDefaultTermsFlag == null) {
		    updateDefaultTermsFlag = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatedefaulttermsflag_wsd.UpdateDefaultTermsFlag_WSC)resolveExpression("#{UpdateDefaultTermsFlag}");
		}
	
	    resolveDataBinding(UPDATEDEFAULTTERMSFLAG_PROPERTY_BINDINGS, updateDefaultTermsFlag, "updateDefaultTermsFlag", false, false);
		return updateDefaultTermsFlag;
	}
	

	private java.lang.String courseLocked;
	private java.lang.String courseLockMessage;
	private java.lang.String courseLockedByAnother;
		
	private static final String TRANSACTION_TYPE_COURSE_ADD = "ADD_COURSE";
	private static final String TRANSACTION_TYPE_COURSE_UPDATE = "UPDATE_COURSE";
	private static final String TRANSACTION_TYPE_COURSE_TERM_DELETE = "COURSE_TERM_DELETE";
	private static final String TRANSACTION_TYPE_COURSE_TERM_SAVE = "COURSE_TERM_SAVE";
	private static final String TRANSACTION_TYPE_COURSE_SESSION_INSERT = "COURSE_SESSION_INSERT";
	private static final String TRANSACTION_TYPE_COURSE_SESSION_DELETE = "COURSE_SESSION_DELETE";
	private static final String TRANSACTION_TYPE_COURSE_SESSION_UPDATE = "COURSE_SESSION_UPDATE";
	private static final String TRANSACTION_TYPE_COURSE_YEAR_DELETE = "COURSE_YEAR_DELETE";
	private static final String TRANSACTION_TYPE_CLOSE_MAINTAIN_COURSE = "CLOSE_MAINTAIN_COURSE";
	private static final String TRANSACTION_TYPE_ADD_COURSE_YEAR = "ADD_COURSE_YEAR";
	
	private static final String CRSE_TERM_CHANGE_TYPE_INSERT = "I";
	private static final String CRSE_TERM_CHANGE_TYPE_UPDATE = "U";	
	private static final String CRSE_TERM_CHANGE_TYPE_DELETE = "D";	
	private static final String CRSE_TERM_CHANGE_STATUS_NEW = "NEW";
	private static final String CUT_OFF_TYPE_DEFAULT = "DEFAULT";
	private static final String CUT_OFF_TYPE_JAN_START = "JANUARY START";
	private static final String CUT_OFF_TYPE_OTHER = "OTHER";
			
	private java.lang.String showAllCourse;
	private java.lang.String showSearchResults;
	private java.lang.String sessionCodeParameter;	
	private java.lang.String generatedCourseCode = "";
	private java.lang.String selectedCrseYearId;
	private java.lang.String selectedCrseYearStudentCount = "";
	private java.lang.String viewDefaultDates;
	private java.lang.String viewTermDatesType = "";
	private java.lang.String studInstTermsCount;
	private java.lang.String termNoToBeDeleted = "";
	private java.lang.String crseYearNoToBeDeleted = "";
	private java.lang.String isTempCourseTerm = "";
	
	private boolean isUnsavedCourseChanges = false;
	// Used to flag scenario when final term date has been removed
	private boolean deletedCourseTermsIndicator = false; 
	//private java.lang.String totalDays;
	private int totalDays = 0;
	
	HashMap<String, Integer> daysInYear = new  HashMap<String, Integer>(); 
	
	private static boolean debugSwitch = false;
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getdsaonlyflagcount_wsd.GetDsaOnlyFlagCount_WSC getDsaOnlyFlagCount = null;
	private static final String[][] GETDSAONLYFLAGCOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{getDsaOnlyFlagCount.authCredentials.authenticationMethod}", "1"},
		{"#{getDsaOnlyFlagCount.authCredentials.requiresAuth}", "true"},
		{"#{getDsaOnlyFlagCount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDsaOnlyFlagCount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getDsaOnlyFlagCount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:getDsaOnlyFlagCount_WSD"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    //log("Initialize ...");
		    this.resetTransaction();
		    this.setShowAllCourse("true");
		    this.setShowSearchResults("false");
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;	
	}	

	
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.getGetCampusInfo().refresh();
		this.getGetQualTypesInfo().refresh();
		if(!(this.getShowSearchResults()=="true")){
			this.getGetCourseList().refresh();
		}	
		// If no results, don't display table
		if (this.getGetCourseList().getResult() != null && this.getGetCourseList().getResult().getCrseList() != null ) {
			if (this.getGetCourseList().getResult().getCrseList()[0] == null) {
				logDebug("No courses found");
				this.setShowAllCourse("false");
			}
			else {
				logDebug("Number of courses found is: " + this.getGetCourseList().getResult().getCrseList().length );				
			}
		}
	}


	/**
	 * Action Event Handler for the control with id='searchCourses'
	 */
	public String searchCourses_action() {
	    // Set search criteria
		this.getSearchCourseList().getParameters().getSearchCourseList().setCrseCode_in(this.getCourseSearchCriteria().getCourseCode());
		this.getSearchCourseList().getParameters().getSearchCourseList().setCrseName_in(this.getCourseSearchCriteria().getCourseName());
		this.getSearchCourseList().getParameters().getSearchCourseList().setSlcCode_in(this.getCourseSearchCriteria().getCourseSLCCode());
		// Refresh service		
		this.getSearchCourseList().refresh();
		// Hide all courses panel. Show search panel.
		this.setShowAllCourse("false");
		if (this.getSearchCourseList().getResult() != null && this.getSearchCourseList().getResult().getSearchCourseList() != null ) {
			if (this.getSearchCourseList().getResult().getSearchCourseList()[0] == null) {
				// If no results, do not show results table
				this.setShowSearchResults("false");
			}
			else {
				this.getAsyncTable().setFirst(0);
				this.getSearchCourseResult().setFirst(0);
				this.setShowSearchResults("true");
			}
		}
		return null;
	}
	

	/**
	 * Action Event Handler for the control with id='showAddCourseDialog'
	 */
	public String showAddCourseDialog_action() {
	    this.clearValidation_action();
	    this.prepareNewCourse();	    
	    return null;
	}

	
	/**
	 * Action Event Handler for the control with id='clearValidation'
	 */
	public String clearValidation_action() {
		this.resetTransaction();
	    return null;
	}	
	
	
	private void resetTransaction() {
		this.getCourseTransaction().getValidationMessages().clear();
		this.getCourseTransaction().getWarningMessages().clear();
		this.getCourseTransaction().setIsValid(null);
		this.getCourseTransaction().setIsWarnings(null);	
		this.getCourseTransaction().setSuccessMessage("");
		this.getCourseTransaction().setConfirmDeleteMessage("");
		this.getCourseTransaction().setTransactionType("");
	}


	public void prepareNewCourse(){
		this.getNewCourse().setCrse_Code("");
		this.getNewCourse().setCrse_Name("");
		this.getNewCourse().setHei_crse_code("");
		this.getNewCourse().setScheme_Type("");
		this.getNewCourse().setQual_Type("");
		this.getNewCourse().setFees_Campus("");
		this.getNewCourse().setMaint_Campus("");
		this.getNewCourse().setPams("false");
		this.getNewCourse().setGaStudent("false");
		this.getNewCourse().setDsaOnly("false");
		this.getNewCourse().setFeesOnly("false");
		this.getNewCourse().setPtPnmsb("false");
		
		// Retrieve and set generated course code for institution 
		this.generatedCourseCode = this.getGeneratedCourseCode(this.getCurrentInst().getCurrentInstCode());
		this.getNewCourse().setCrse_Code(generatedCourseCode);
	}
	
	
	// Returns a unique course code for the institution
	private String getGeneratedCourseCode(String instCode) {
		this.getGetGeneratedCourseCode().getParameters().getGetGeneratedCourseCode().setInstCode_in(instCode);
		this.getGetGeneratedCourseCode().refresh();
		return this.getGetGeneratedCourseCode().getResult().getGeneratedCrseCode();
	}

	
	/**
	 * Action Event Handler for the control with id='addNewCourse'
	 */
	public String addNewCourse_action() {
	    try {
	    	this.clearValidation_action();
			this.getCourseTransaction().setTransactionType(TRANSACTION_TYPE_COURSE_ADD);	    	
	    	this.validateAddCourse();
	    	//log("Size of validation message list is " + this.getCourseTransaction().getValidationMessages().size());	    	
	    	if (this.getCourseTransaction().getIsValid().equalsIgnoreCase("true") && this.getCourseTransaction().getIsWarnings().equalsIgnoreCase("false")) {
	    		this.addCourse();
	    	} 
	    } catch(Exception e) {
	    	log("Exception caught in addNewCourse_action");
	    }
	    return null;
	}
	
	
	// Populates course details and calls method to insert.
	private void addCourse() {
		this.populateAddCourse();
		this.getInsertCourse2().refresh();
		logDebug("Result of insert is ******************" + this.getInsertCourse2().getResult().getError_boolean());
		if (this.getInsertCourse2().getResult().getError_boolean().equalsIgnoreCase("false")) {
			this.getCourseTransaction().setSuccessMessage("Course " + this.getNewCourse().getCrse_Name() + " has successfully been added.");
		}
		else if (this.getInsertCourse2().getResult().getError_boolean().equalsIgnoreCase("true")) {
			log("Result of error check for insert is true, error text is: " + this.getInsertCourse2().getResult().getError_text());
		}
	}
	

	public void validateAddCourse() {

	    if (this.getNewCourse().getCrse_Code().equalsIgnoreCase("")) {
	        this.getCourseTransaction().getValidationMessages().add("Course Code cannot be empty.");
	    }

	    if (this.getNewCourse().getCrse_Name().equalsIgnoreCase("")) {
	        this.getCourseTransaction().getValidationMessages().add("Course Name cannot be empty.");
	    }

	    // Uncomment the line below if HEI course code is required
	    // if (this.getNewCourse().getHei_crse_code().equalsIgnoreCase("")) {
	    //     this.getCourseTransaction().getValidationMessages().add("New HEI Course Name cannot be Empty.");
	    // }

	    if (this.getNewCourse().getScheme_Type().equalsIgnoreCase("")) {
	        this.getCourseTransaction().getValidationMessages().add("Scheme Type cannot be empty.");
	    }

	    if (this.getNewCourse().getQual_Type().equalsIgnoreCase("")) {
	        this.getCourseTransaction().getValidationMessages().add("Qualification Type cannot be empty.");
	    }

	    if (this.getNewCourse().getFees_Campus().equalsIgnoreCase("")) {
	        this.getCourseTransaction().getValidationMessages().add("Campus Fees cannot be empty.");
	    }

	    if (this.getNewCourse().getMaint_Campus().equalsIgnoreCase("")) {
	        this.getCourseTransaction().getValidationMessages().add("Campus Maintenance cannot be empty.");
	    }

	    if (!this.getNewCourse().getHei_crse_code().equalsIgnoreCase("") && 
	        isHeiCodeDuplicatedInDiffInst(this.getNewCourse().getHei_crse_code(), this.getCurrentInst().getCurrentInstCode())) {
	        this.getCourseTransaction().getValidationMessages().add("This HEI Course Code cannot be used as it is already being used by a different institution.");
	    }

	    // DSA Only Flag Check
	    if (this.getNewCourse().getDsaOnly().equalsIgnoreCase("true")) {
	        if (this.isDsaOnlyFlagSetOnInstitution(null, this.getCurrentInst().getCurrentInstCode())) {
	            this.getCourseTransaction().getValidationMessages().add("The DSA Only flag has already been set for a course at this institution.");
	        }
	    }

	    // PT PNMSB Flag Check
	    if (this.getNewCourse().getPtPnmsb().equalsIgnoreCase("true") && 
	        !this.getNewCourse().getScheme_Type().equalsIgnoreCase("B")) {
	        this.getCourseTransaction().getValidationMessages().add("Please un-tick the Nursing Fees Only checkbox, Scheme Type must be - Student Nursing Bursary - Details have not been saved");
	    }

	    if (this.getCourseTransaction().getValidationMessages().isEmpty()) {
	        logDebug("Validation messages are empty, checking for warnings ...");
	        logDebug("HEI CRSE CODE - " + this.getNewCourse().getHei_crse_code());
	        logDebug("INST CODE - " + this.getCurrentInst().getCurrentInstCode());
	        
	        this.checkForWarningsCourseAdd(this.getNewCourse().getHei_crse_code(), this.getCurrentInst().getCurrentInstCode());

	        if (this.getCourseTransaction().getWarningMessages().isEmpty()) {
	            this.getCourseTransaction().setIsValid("true");
	            this.getCourseTransaction().setIsWarnings("false");
	        } else {
	            this.getCourseTransaction().setIsValid("true");
	            this.getCourseTransaction().setIsWarnings("true");
	            this.getWarningMessagesProvider().refresh();
	        }
	    } else {
	        this.getCourseTransaction().setIsValid("false");
	        this.getValidationMessagesProvider2().refresh();
	    }
	}
	


	public void populateAddCourse(){
		this.getInsertCourse2().getParameters().getInsertCourse().getCrseDetails().setCrse_code(this.getNewCourse().getCrse_Code());
		this.getInsertCourse2().getParameters().getInsertCourse().getCrseDetails().setCrse_name(this.getNewCourse().getCrse_Name());
		this.getInsertCourse2().getParameters().getInsertCourse().getCrseDetails().setHei_crse_name(this.getNewCourse().getHei_crse_code());
		this.getInsertCourse2().getParameters().getInsertCourse().getCrseDetails().setScheme_type(this.getNewCourse().getScheme_Type());
		this.getInsertCourse2().getParameters().getInsertCourse().getCrseDetails().setQual_type(this.getNewCourse().getQual_Type());
		this.getInsertCourse2().getParameters().getInsertCourse().getCrseDetails().setFees_campus(this.getNewCourse().getFees_Campus());
		this.getInsertCourse2().getParameters().getInsertCourse().getCrseDetails().setMaint_campus(this.getNewCourse().getMaint_Campus());
		this.getInsertCourse2().getParameters().getInsertCourse().getCrseDetails().setPams_course(this.getNewCourse().getPams().equalsIgnoreCase("true")?"Y":"N");
		this.getInsertCourse2().getParameters().getInsertCourse().getCrseDetails().setGraduate_apprentice(this.getNewCourse().getGaStudent().equalsIgnoreCase("true")?"Y":"N");
		this.getInsertCourse2().getParameters().getInsertCourse().getCrseDetails().setDsa_only(this.getNewCourse().getDsaOnly().equalsIgnoreCase("true")?"Y":"N");
		this.getInsertCourse2().getParameters().getInsertCourse().getCrseDetails().setFees_only(this.getNewCourse().getFeesOnly().equalsIgnoreCase("true")?"Y":"N");
		this.getInsertCourse2().getParameters().getInsertCourse().getCrseDetails().setPt_pnmsb(this.getNewCourse().getPtPnmsb().equalsIgnoreCase("true")?"Y":"N");
		this.getInsertCourse2().getParameters().getInsertCourse().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
		this.getInsertCourse2().getParameters().getInsertCourse().setInstName_in(this.getCurrentInst().getCurrentInstName());	
		
	}
	
	
	/* Warnings are similar to validation messages but these can be overridden */
	private void checkForWarningsCourseAdd(String heiCrseCode, String instCode) {
		if(isHeiCodeDuplicatedInSameInst(heiCrseCode, instCode, null)) {
			this.getCourseTransaction().getWarningMessages().add("This HEI Course Code is already used for another course for this Institution. Are you sure you want to proceed?");
		}		
	}
	
	
	/* Warnings are similar to validation messages but these can be overridden */
	private void checkForWarningsCourseUpdate(String heiCrseCode, String instCode, String crseId) {
		if(isHeiCodeDuplicatedInSameInst(heiCrseCode, instCode, crseId)) {
			this.getCourseTransaction().getWarningMessages().add("This HEI Course Code is already used for another course for this Institution. Are you sure you want to proceed?");
		}		
	}
	
	
	/*
	 * DSA Only Flag Check
	 * Checks if the HEI course code has been used by a DIFFERENT institution
	 */
	private boolean isDsaOnlyFlagSetOnInstitution(String crseId, String instCode) {
		//log("Validation check on DSA Only flag");
		//log("CRSE_ID: " + crseId + "   INST_CODE: " + instCode);		
		this.getGetDsaOnlyFlagCount().getParameters().getGetDsaOnlyFlagCount().setCrseId_in(crseId);
		this.getGetDsaOnlyFlagCount().getParameters().getGetDsaOnlyFlagCount().setInstCode_in(instCode);
		this.getGetDsaOnlyFlagCount().refresh();		
		if (this.getGetDsaOnlyFlagCount().getResult() != null && this.getGetDsaOnlyFlagCount().getResult().getDsaFlagCount() != null) {
			int numberOfDsaOnlyFlagsSetOnInst = Integer.parseInt(this.getGetDsaOnlyFlagCount().getResult().getDsaFlagCount()); 
			if (numberOfDsaOnlyFlagsSetOnInst == 0) {
				// Only return false if a valid count of 0 is returned from the check
				log("DSA Only flag has been set on course.");
				return false;
			}
			else {
				log("DSA Only flag has already been set on institution. Number of DSA flags on Inst: " + numberOfDsaOnlyFlagsSetOnInst );
			}
		}		
		return true;
	}
	
	
	/*
	 * Checks if the HEI course code has been used by a DIFFERENT institution
	 */
	private boolean isHeiCodeDuplicatedInDiffInst(String heiCrseCode, String instCode) {
		this.callHeiCrseCodeDuplicateChecker(heiCrseCode, instCode, null);
		if (this.getGetHEICrseCodeCount().getResult().getNumMatchesDiffInst() != null) {
			int numMatchesDiffInst = Integer.parseInt(this.getGetHEICrseCodeCount().getResult().getNumMatchesDiffInst());
			if (numMatchesDiffInst > 0) {
				return true;
			}
		}
		return false;
	}

	
	/*
	 * Checks if the HEI course code has already been used by the SAME institution
	 * Parameter crseId is only checked against for a course update, for add it is passed in as NULL so not checked against.
	 */
	private boolean isHeiCodeDuplicatedInSameInst(String heiCrseCode, String instCode, String crseId) {
		logDebug("isHeiCodeDuplicatedInSameInst");
		this.callHeiCrseCodeDuplicateChecker(heiCrseCode, instCode, crseId);
		if (this.getGetHEICrseCodeCount().getResult().getNumMatchesSameInst() != null) {
			int numMatchesSameInst = Integer.parseInt(this.getGetHEICrseCodeCount().getResult().getNumMatchesSameInst());
			if (numMatchesSameInst > 0) {
				return true;
			}	
		}	
		return false;
	}
	
	
	private void callHeiCrseCodeDuplicateChecker(String heiCrseCode, String instCode, String crseId) {
		if (heiCrseCode != null && !heiCrseCode.equalsIgnoreCase("") && instCode != null && !instCode.equalsIgnoreCase("")) {
			this.getGetHEICrseCodeCount().getParameters().getGetHEICrseCodeCount().setHeiCrseCode_in(heiCrseCode);
			this.getGetHEICrseCodeCount().getParameters().getGetHEICrseCodeCount().setInstCode_in(instCode);
			this.getGetHEICrseCodeCount().getParameters().getGetHEICrseCodeCount().setCrseId_in(crseId);
			this.getGetHEICrseCodeCount().refresh();
		}
		else {
			log("HEI duplicate checker could not be run due to missing parameters.");
		}
	}
	
	
	public void saveCourseOverrideWarnings() {
		if (this.getCourseTransaction().getTransactionType().equalsIgnoreCase(TRANSACTION_TYPE_COURSE_ADD)) {
			logDebug("ADD course override");
			this.addCourse();
			logDebug("Save override ... result of insert is ******************" + this.getInsertCourse2().getResult().getError_boolean());			
		}
		else if (this.getCourseTransaction().getTransactionType().equalsIgnoreCase(TRANSACTION_TYPE_COURSE_UPDATE)) {
			logDebug("UPDATE course override");
    		this.updateCourse();	
    		logDebug("Save override ... result of update is ******************" + this.getUpdateCourseDetails().getResult().getError_boolean());			   		
		}
		this.getCourseTransaction().setIsValid("true");
		this.getCourseTransaction().setIsWarnings("false");
	}
	
	
	/**
	 * Action Event Handler for the control with id='viewCourseInfo'
	 */
	public String viewCourseInfo_action() {	    
		this.clearValidation_action();
		String viewCrseCode = getCrseCodeParameter();
		//this.currentCourseDetails.setCrse_Code(viewCrseCode);
		this.getCurrentCourseDetails().setCrse_Code(viewCrseCode);
		logDebug("*** " + this.getCurrentCourseDetails().getCrse_Code());
		//this.getCurrentCrseYear().getCrseCode()
		
		logDebug("View Course Code: " + viewCrseCode);		
		if (viewCrseCode == null || viewCrseCode.equalsIgnoreCase("")) {
			viewCrseCode = this.generatedCourseCode;
		}
		String viewInstCode = this.getCurrentInst().getCurrentInstCode();
		logDebug("View Institution Code: " + viewInstCode);		

		// Refresh course details
		this.getGetCourseDetails().getParameters().getGetCourseDetails().setInstCode_in(viewInstCode);
	    this.getGetCourseDetails().getParameters().getGetCourseDetails().setCrseCode_in(viewCrseCode);
	    this.getGetCourseDetails().refresh();
	    
		// Get latest session code
	    this.getGetLatestSessionCode().getParameters().getGetLatestSessionCode().setCrseCode_in(viewCrseCode);
	    this.getGetLatestSessionCode().getParameters().getGetLatestSessionCode().setInstCode_in(viewInstCode);
	    this.getGetLatestSessionCode().refresh();
	    
	    // Get session list  
	    this.getGetCourseSessionList().getParameters().getGetCourseSessionList().setCrseCode_in(getCrseCodeParameter());
	    this.getGetCourseSessionList().getParameters().getGetCourseSessionList().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
	    this.getGetCourseSessionList().refresh();
	    	     
	    // Get session details
	    if(!this.getGetLatestSessionCode().getResult().getSessionCodeOut().equalsIgnoreCase("")) {
	    	this.getGetSessionDetail().getParameters().getGetSessionDetail().setSessionCode_in(this.getGetLatestSessionCode().getResult().getSessionCodeOut());
	    	this.getGetSessionDetail().getParameters().getGetSessionDetail().setCrseCode_in(viewCrseCode);
		    this.getGetSessionDetail().getParameters().getGetSessionDetail().setInstCode_in(viewInstCode);
		    this.getGetSessionDetail().refresh();		    		    		    
		    // Following line helps view term dates for latest term on viewing course for first time
		    this.setSessionCodeParameter(this.getGetLatestSessionCode().getResult().getSessionCodeOut());
	    }
	    else{
	    	this.getGetSessionDetail().getResult().getSessionDetails().setCrse_year(null);
	    	this.getGetSessionDetail().getResult().getSessionDetails().setMax_duration("");
	    	this.getGetSessionDetail().getResult().getSessionDetails().setSessionCode("");
	    }
	    	
	    this.formatSessionInformation();
	    this.populateCourseDetails();	   
	    this.getStudCrseTermsCount();
	    
		if (this.isUserInRole("STEPSTermDatesRestricted") || this.isUserInRole("STEPSTermDatesUnrestricted")
				|| this.isUserInRole("STEPSTermDatesEditAll")) {
			this.lockButton_action();
		}
		else {
			this.setCourseLocked("N"); 
			this.setCourseLockedByAnother("N");
		}
		
	    return null;
	}

	
	public String getCrseCodeParameter(){
		return PortalServlet.getCurrentRequest().getParameter("crseCodeParameter");
	}
	
		
	public void formatSessionInformation() {
		// Check if session information exist and format it		
		SimpleDateFormat newFormatter = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat sf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
		try {
			if (this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[0] == null) {
				logDebug("No course years for this session");
		    	this.getGetSessionDetail().getResult().getSessionDetails().setCrse_year(null);
			}
			if (this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year() != null ) {
				for (int i=0;i<this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year().length;i++) {
					if(this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].getCrse_year_no() != null 
							&& !this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].getCrse_year_no().equalsIgnoreCase("")){
						//Convert Y/N values for check box display.
						//this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].setStudy_abroad(this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].getStudy_abroad().equalsIgnoreCase("Y")?"true":"false");
						this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].setDefault_terms(this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].getDefault_terms().equalsIgnoreCase("Y")?"true":"false");
						this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].setEu_flag(this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].getEu_flag().equalsIgnoreCase("Y")?"true":"false");
						this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].setEu_fee_loan_flag(this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].getEu_fee_loan_flag().equalsIgnoreCase("Y")?"true":"false");
						if(!(this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].getCutoff_date()=="")){
							Date date = sf2.parse(this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].getCutoff_date());
							//log("This is Date " + date.toString());
							//log("This is final date" +newFormatter.format(date));
							this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].setCutoff_date(newFormatter.format(date));
							
							// Put in the logic for checking fee cut off type here
							String tmpCutOffType = this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].getCutoff_type();
							String tmpCutOffDate = this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].getCutoff_date();
							if (tmpCutOffType.trim().equalsIgnoreCase(CUT_OFF_TYPE_DEFAULT)) {
								if (tmpCutOffDate.equalsIgnoreCase(this.getCutOffDateForSession(CUT_OFF_TYPE_DEFAULT)) ) {
									this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].setCutoff_type(CUT_OFF_TYPE_DEFAULT);
								}
								else {
									this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].setCutoff_type(CUT_OFF_TYPE_OTHER);
								}
							}
							if (tmpCutOffType.trim().equalsIgnoreCase(CUT_OFF_TYPE_JAN_START)) {
								if (tmpCutOffDate.equalsIgnoreCase(this.getCutOffDateForSession(CUT_OFF_TYPE_JAN_START)) ) {
									this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].setCutoff_type(CUT_OFF_TYPE_JAN_START);
								}
								else {
									this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].setCutoff_type(CUT_OFF_TYPE_OTHER);
								}
							}						
						}
					}
				}
			}
		} catch (Exception e) {
			log("Exception in formatSessionInformation: " + e.getMessage());
		}
	}
	

	public void populateCourseDetails() {
		this.getCurrentCourseDetails().setCrse_id(this.getGetCourseDetails().getResult().getCourseDetails().getCrse_id());
		this.getCurrentCourseDetails().setCrse_Code(this.getGetCourseDetails().getResult().getCourseDetails().getCrse_code());
		this.getCurrentCourseDetails().setHei_crse_code(this.getGetCourseDetails().getResult().getCourseDetails().getHei_crse_name());
		this.getCurrentCourseDetails().setCrse_Name(this.getGetCourseDetails().getResult().getCourseDetails().getCrse_name());
		this.getCurrentCourseDetails().setScheme_Type(this.getGetCourseDetails().getResult().getCourseDetails().getScheme_type());
		this.getCurrentCourseDetails().setSubject_Cat_Id(this.getGetCourseDetails().getResult().getCourseDetails().getSubject_cat_id());
		this.getCurrentCourseDetails().setSubject_Descript(this.getGetCourseDetails().getResult().getCourseDetails().getSubject_description());
		this.getCurrentCourseDetails().setQual_Type(this.getGetCourseDetails().getResult().getCourseDetails().getQual_type());
		this.getCurrentCourseDetails().setFees_Campus(this.getGetCourseDetails().getResult().getCourseDetails().getFees_campus());
		this.getCurrentCourseDetails().setFees_Campus_name(this.getGetCourseDetails().getResult().getCourseDetails().getFees_campus_name());
		this.getCurrentCourseDetails().setMaint_Campus(this.getGetCourseDetails().getResult().getCourseDetails().getMaint_campus());
		this.getCurrentCourseDetails().setMaint_Campus_name(this.getGetCourseDetails().getResult().getCourseDetails().getMaint_campus_name());
		this.getCurrentCourseDetails().setPams(this.getGetCourseDetails().getResult().getCourseDetails().getPams_course().equalsIgnoreCase("Y")?"true":"false");
		this.getCurrentCourseDetails().setGaStudent(this.getGetCourseDetails().getResult().getCourseDetails().getGraduate_apprentice().equalsIgnoreCase("Y")?"true":"false");
		this.getCurrentCourseDetails().setApproved(this.getGetCourseDetails().getResult().getCourseDetails().getApproved().equalsIgnoreCase("Y")?"true":"false");
		this.getCurrentCourseDetails().setDsaOnly(this.getGetCourseDetails().getResult().getCourseDetails().getDsa_only().equalsIgnoreCase("Y")?"true":"false");
		this.getCurrentCourseDetails().setFeesOnly(this.getGetCourseDetails().getResult().getCourseDetails().getFees_only().equalsIgnoreCase("Y")?"true":"false");
		this.getCurrentCourseDetails().setPtPmsb(this.getGetCourseDetails().getResult().getCourseDetails().getPt_pnmsb().equalsIgnoreCase("Y")?"true":"false");
	}


	/**
	 * Action Event Handler for the control with id='updateCourse'
	 */
	public String updateCourse_action() {
		this.resetTransaction();
		this.getCourseTransaction().setIsValid("true");
		this.getCourseTransaction().setTransactionType(TRANSACTION_TYPE_COURSE_UPDATE);	    	
		this.validateUpdateCourseDetails();
		try {
			logDebug("Size of validation message list is " + this.getCourseTransaction().getValidationMessages().size());
	    	if(this.getCourseTransaction().getIsValid().equalsIgnoreCase("true") && this.getCourseTransaction().getIsWarnings().equalsIgnoreCase("false")) {
	    		this.updateCourse();
	    	}
	    	//log("Result of update action *************" + this.getUpdateInstDetails().getResult().getError_boolean());
	    } catch(Exception e) {
	    	log("Exception in updateCourse_action");
	    }
	    return null;
	}
	
	
	// Populates course details and calls method to insert.
	private void updateCourse() {
		this.populateUpdateCourseDetails();
		this.getUpdateCourseDetails().refresh();
		logDebug("Result of update is ******************" + this.getUpdateCourseDetails().getResult().getError_boolean());
		if (this.getUpdateCourseDetails().getResult().getError_boolean().equalsIgnoreCase("false")) {
			this.getCourseTransaction().setSuccessMessage("Course " + this.getCurrentCourseDetails().getCrse_Name() + " has successfully been updated.");
		}
	}	

	
	public void validateUpdateCourseDetails() {
		this.getCourseTransaction().getValidationMessages().clear();
		//get the course session data and then check each row for EU if fees only is checked
		
		String tmpFeesOnly = this.getCurrentCourseDetails().getFeesOnly();

		if (!tmpFeesOnly.equalsIgnoreCase("")) {
			for (int i=0; i<this.getCrse_yearProvider().getRowCount(); i++) {
				crseYearDetails tmpCrseYear = (crseYearDetails) this.getCrse_yearProvider().getArray()[i];
				String tmpEuFlag = tmpCrseYear.getEu_flag();
				if (tmpFeesOnly.equalsIgnoreCase("true") && tmpEuFlag.equalsIgnoreCase("true")) {
					this.getCourseTransaction().getValidationMessages().add("Fees Only and EU Flag cannot both be ticked");
					break;
				}
			}
		}
		if(this.getCurrentCourseDetails().getCrse_Code().equalsIgnoreCase("")){this.getCourseTransaction().getValidationMessages().add("Course Code cannot be empty.");}
		if(this.getCurrentCourseDetails().getCrse_Name().equalsIgnoreCase("")){this.getCourseTransaction().getValidationMessages().add("Course Name cannot be empty.");}
		//if(this.getCurrentCourseDetails().getHei_crse_code().equalsIgnoreCase("")){this.getCourseTransaction().getValidationMessages().add("HEI Course Code cannot be empty.");}
		if(this.getCurrentCourseDetails().getScheme_Type().equalsIgnoreCase("")){this.getCourseTransaction().getValidationMessages().add("Scheme Type cannot be empty.");}
		if(this.getCurrentCourseDetails().getQual_Type().equalsIgnoreCase("")){this.getCourseTransaction().getValidationMessages().add("Qualification Type cannot be empty.");}
		if(this.getCurrentCourseDetails().getFees_Campus().equalsIgnoreCase("")){this.getCourseTransaction().getValidationMessages().add("Campus Fees cannot be empty.");}
		if(this.getCurrentCourseDetails().getMaint_Campus().equalsIgnoreCase("")){this.getCourseTransaction().getValidationMessages().add("Campus Maintenance cannot be empty.");}
		// Part time PNMSB check
		if(this.getCurrentCourseDetails().getPtPmsb().equalsIgnoreCase("true") && !this.getCurrentCourseDetails().getScheme_Type().equalsIgnoreCase("B")) {
			this.getCourseTransaction().getValidationMessages().add("Please un-tick the Nursing Fees Only checkbox, Scheme Type must be - Student Nursing Bursary - Details have not been saved");
		}
		
		if(!this.getCurrentCourseDetails().getHei_crse_code().equalsIgnoreCase("") && isHeiCodeDuplicatedInDiffInst(this.getCurrentCourseDetails().getHei_crse_code(), this.getCurrentInst().getCurrentInstCode())) {
			this.getCourseTransaction().getValidationMessages().add("This HEI Course Code cannot be used as it is already being used by a different institution.");
		}		
		// DSA Only Flag Check
		// Check if institution already has a course that has been set to DSA Only (only 1 course per institution can have this flag set to 'Y')			
		if (this.getCurrentCourseDetails().getDsaOnly().equalsIgnoreCase("true")) {
			if (this.isDsaOnlyFlagSetOnInstitution(this.getCurrentCourseDetails().getCrse_id(), this.getCurrentInst().getCurrentInstCode())) {
				this.getCourseTransaction().getValidationMessages().add("The DSA Only flag has already been set for a course at this institution.");
			}
		}	
		if(this.getCourseTransaction().getValidationMessages().isEmpty()) {
			logDebug("Validation messages are empty, checking for warnings ...");
			logDebug("HEI CRSE CODE - " + this.getCurrentCourseDetails().getHei_crse_code());
			logDebug("INST CODE - " + this.getCurrentInst().getCurrentInstCode());
			this.checkForWarningsCourseUpdate(this.getCurrentCourseDetails().getHei_crse_code(), this.getCurrentInst().getCurrentInstCode(), this.getCurrentCourseDetails().getCrse_id());
			if (this.getCourseTransaction().getWarningMessages().isEmpty()) {
				this.getCourseTransaction().setIsValid("true");
				this.getCourseTransaction().setIsWarnings("false");
			}
			else {
				this.getCourseTransaction().setIsValid("true");
				this.getCourseTransaction().setIsWarnings("true");
				this.getWarningMessagesProvider().refresh();
			}
		}
		else {
			this.getCourseTransaction().setIsValid("false");
			this.getValidationMessagesProvider2().refresh();
		}
	}

	
	public void populateUpdateCourseDetails() {
	    this.getUpdateCourseDetails().getParameters().getUpdateCourseDetails().getCrseDetails().setCrse_code(this.getCurrentCourseDetails().getCrse_Code());
	    this.getUpdateCourseDetails().getParameters().getUpdateCourseDetails().getCrseDetails().setCrse_name(this.getCurrentCourseDetails().getCrse_Name());
	    this.getUpdateCourseDetails().getParameters().getUpdateCourseDetails().getCrseDetails().setHei_crse_name(this.getCurrentCourseDetails().getHei_crse_code());
	    this.getUpdateCourseDetails().getParameters().getUpdateCourseDetails().getCrseDetails().setScheme_type(this.getCurrentCourseDetails().getScheme_Type());
	    this.getUpdateCourseDetails().getParameters().getUpdateCourseDetails().getCrseDetails().setQual_type(this.getCurrentCourseDetails().getQual_Type());
	    this.getUpdateCourseDetails().getParameters().getUpdateCourseDetails().getCrseDetails().setPams_course(this.getCurrentCourseDetails().getPams().equalsIgnoreCase("true")?"Y":"N");
	    this.getUpdateCourseDetails().getParameters().getUpdateCourseDetails().getCrseDetails().setGraduate_apprentice(this.getCurrentCourseDetails().getGaStudent().equalsIgnoreCase("true")?"Y":"N");
	    this.getUpdateCourseDetails().getParameters().getUpdateCourseDetails().getCrseDetails().setDsa_only(this.getCurrentCourseDetails().getDsaOnly().equalsIgnoreCase("true")?"Y":"N");
	    this.getUpdateCourseDetails().getParameters().getUpdateCourseDetails().getCrseDetails().setMaint_campus(this.getCurrentCourseDetails().getMaint_Campus());
	    this.getUpdateCourseDetails().getParameters().getUpdateCourseDetails().getCrseDetails().setFees_campus(this.getCurrentCourseDetails().getFees_Campus());
	    this.getUpdateCourseDetails().getParameters().getUpdateCourseDetails().setInstCode_in(this.getCurrentInst().getCurrentInstCode());	
	    this.getUpdateCourseDetails().getParameters().getUpdateCourseDetails().getCrseDetails().setFees_only(this.getCurrentCourseDetails().getFeesOnly().equalsIgnoreCase("true")?"Y":"N");
	    this.getUpdateCourseDetails().getParameters().getUpdateCourseDetails().getCrseDetails().setPt_pnmsb(this.getCurrentCourseDetails().getPtPmsb().equalsIgnoreCase("true")?"Y":"N");
	}
	
	
	/**
	 * Action Event Handler for the control with id='refreshsessionpanel'
	 */
	public String refreshsessionpanel_action() {	    
		logDebug("New selected session code is ********************" + this.getSessionCodeParameter());
		//this.setIsUnsavedCourseChanges(false);		
		try {
			this.getGetSessionDetail().getParameters().getGetSessionDetail().setCrseCode_in(this.getCurrentCourseDetails().getCrse_Code());
			this.getGetSessionDetail().getParameters().getGetSessionDetail().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
			
			if (!(this.getSessionCodeParameter().equalsIgnoreCase(""))) {
				this.getGetSessionDetail().getParameters().getGetSessionDetail().setSessionCode_in(this.getSessionCodeParameter());
				this.getGetSessionDetail().refresh();
				this.formatSessionInformation();
			}
			else {
				this.getGetSessionDetail().getParameters().getGetSessionDetail().setSessionCode_in(this.getGetLatestSessionCode().getResult().getSessionCodeOut());
				this.getGetSessionDetail().refresh();
				this.formatSessionInformation();
			}			
			this.getStudCrseTermsCount();
			
		} catch(Exception e) {
			log("Exception Caught.");
		}
	    return null;
	}

	
	/**
	 * Action Event Handler for the control with id='addCourseSessionBtn'
	 */
	public String addCourseSessionBtn_action() {
	    // Initialise getAddCourseSession
	    this.getAddCourseSession().getParameters().getAddCourseSession().setCrse_code_in("");
	    this.getAddCourseSession().getParameters().getAddCourseSession().setInst_code_in("");
	    this.getAddCourseSession().getParameters().getAddCourseSession().setMax_duration_in("");
	    this.getAddCourseSession().getParameters().getAddCourseSession().setSession_code_in("");	    
	    this.populateVacantCourseSessionYearList();
	    return null;
	}

	
	private void populateVacantCourseSessionYearList() {
		String instCode = this.getCurrentInst().getCurrentInstCode();
		String crseCode = this.currentCourseDetails.getCrse_Code();
		this.getGetVacantCrseSessionYears().getParameters().getGetVacantCrseSessionYears().setCrseCode_in(crseCode);
		this.getGetVacantCrseSessionYears().getParameters().getGetVacantCrseSessionYears().setInstCode_in(instCode);
		this.getGetVacantCrseSessionYears().refresh();
	}


	private void validateAddCourseSession() {
	    String tmpCrseCode = this.getCurrentCourseDetails().getCrse_Code();
	    String tmpInstCode = this.getCurrentInst().getCurrentInstCode();
	    String tmpSelectedSessionCode = this.getAddCourseSession().getParameters().getAddCourseSession().getSession_code_in();	    
	    this.getCourseTransaction().setIsValid("true");
	    //log("validateAddCourseSession - selectedSessionCode: " + tmpSelectedSessionCode);	    
	    if (tmpCrseCode.equalsIgnoreCase("") || tmpInstCode.equalsIgnoreCase("") || tmpSelectedSessionCode.equalsIgnoreCase("")) {
	    	log("Error adding course session as mandatory values not set.");
	    	this.getCourseTransaction().getValidationMessages().add("Course Session Year must be selected.");
	    	this.getCourseTransaction().setIsValid("false");
	    }
	}
	
	
	/**
	 * Action Event Handler for the control with id='addCourseSession'
	 */
	public String addCourseSession_action() {
	    String tmpCrseCode = this.getCurrentCourseDetails().getCrse_Code();
	    String tmpInstCode = this.getCurrentInst().getCurrentInstCode();	    
	    
		this.validateAddCourseSession();
		this.getCourseTransaction().setTransactionType(TRANSACTION_TYPE_COURSE_SESSION_INSERT);
    	
		if (this.getCourseTransaction().getIsValid().equalsIgnoreCase("true")) {
		    this.getAddCourseSession().getParameters().getAddCourseSession().setCrse_code_in(tmpCrseCode);
		    this.getAddCourseSession().getParameters().getAddCourseSession().setInst_code_in(tmpInstCode);
		    		    
		    String selectedSessionCode = this.getAddCourseSession().getParameters().getAddCourseSession().getSession_code_in();	
		    String selectedMaxDuration = this.getAddCourseSession().getParameters().getAddCourseSession().getMax_duration_in();
	    
		    this.getAddCourseSession().refresh();
		    
		    if (this.getAddCourseSession().getResult().getError_boolean().equalsIgnoreCase("false")) {		    	
		    	logDebug("SUCCESSFULLY ADDED COURSE SESSION: " + selectedSessionCode);
			    this.getGetCourseSessionList().refresh();
			    
				 // Set dropdown to display session that has just been added 
			    this.setSessionCodeParameter(selectedSessionCode);
			    
			    // Retrieve the course year details (even though none will exist as this course session year has just been added)
			    this.refreshsessionpanel_action();		
			    
			    this.getCourseTransaction().setIsValid("true");
			    this.getCourseTransaction().setIsTransactionSuccessful("true");
			    this.getCourseTransaction().setSuccessMessage("Course Session " + selectedSessionCode + " has successfully been added.");
		    }
		    else {		    	
		    	log("ERROR ADDING COURSE SESSION: " + selectedSessionCode);
		    }
	    }
		else if (this.getCourseTransaction().getIsValid().equalsIgnoreCase("false")) {
			this.getValidationMessagesProvider2().refresh();
		}			
	    return null; 
	}


	private String getCutOffDateForSession(String cutOffType) {
		String feeCutOffDate = "";
		Integer tmpSessionCode = Integer.parseInt(this.getSessionCodeParameter());		
		if (cutOffType.equalsIgnoreCase(CUT_OFF_TYPE_DEFAULT)) {
			feeCutOffDate = "01/12/" + tmpSessionCode;
		}
		else if (cutOffType.equalsIgnoreCase(CUT_OFF_TYPE_JAN_START)) {
			tmpSessionCode = tmpSessionCode + 1;
			feeCutOffDate = "01/03/" + tmpSessionCode;
		}		
		return feeCutOffDate;
	}
	
	
	/**
	 * Action Event Handler for the control with id='addcrseyear'
	 */
	public String addcrseyear_action() {
		logDebug("addcrseyear_action");

		this.getCourseTransaction().setTransactionType(TRANSACTION_TYPE_ADD_COURSE_YEAR);
		
		this.setIsUnsavedCourseChanges(true);
		
	    // To find out Max Crse Year in DB. So new crse year can be set to +1. 
	    int max_crse_year=0;
	    
		if (this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year() != null ) {
		    for(int i=0;i<this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year().length;i++){
		    	if(max_crse_year<Integer.parseInt(this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].getCrse_year_no())){
		    		max_crse_year=Integer.parseInt(this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].getCrse_year_no());
		    		logDebug(this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].getCrse_year_no());
		    		logDebug(""+max_crse_year);
		    	}
		    }			
		}
				    
	    // Create a temp new element 
	    crseYearDetails newCrseYear= new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getsessiondetail_wsd.crseYearDetails();
	    newCrseYear.setIsTemp(true);
	    newCrseYear.setStudents("0");	    
	    newCrseYear.setDefault_terms("true");
	    newCrseYear.setCrse_year_no(Integer.toString(max_crse_year+1));
	    
	    newCrseYear.setCutoff_type(this.CUT_OFF_TYPE_DEFAULT);
	    newCrseYear.setCutoff_date(this.getCutOffDateForSession(this.CUT_OFF_TYPE_DEFAULT));
	
	    // Create a temp new array
	    crseYearDetails[] tempCrseYearDetails = this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year();

	    if (this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year() == null) {
		    tempCrseYearDetails = new crseYearDetails[1];
	    }
	    else {
	    	logDebug("length is: " + this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year().length);
	    	// Set the array length to result set plus 1
		    tempCrseYearDetails = new crseYearDetails[this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year().length+1];
	    }	    

	    // Copy all result set elements to temp array
	    for (int i=0; i<tempCrseYearDetails.length-1; i++) {
	    	tempCrseYearDetails[i] = this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i];
	    }
	    
	    // Add temp empty crse year element as last element of array
	    tempCrseYearDetails[tempCrseYearDetails.length-1]=newCrseYear;
	    
	    // Assign temp array to result set array. and hope it works
	    this.getGetSessionDetail().getResult().getSessionDetails().setCrse_year(tempCrseYearDetails);
	    
	    return null;
	}
	
	
	private void validateMaxDuration(String maxDurationVal) {
		// If value is null or empty or > 9 then add a validation message		
		if (maxDurationVal == null || maxDurationVal.equalsIgnoreCase("")) {
			this.getCourseTransaction().getValidationMessages().add("Max Duration cannot be empty.");
		}
		else {
			try {
				Integer tmpMaxDurationVal = Integer.parseInt(maxDurationVal);
				if (tmpMaxDurationVal < 1 || tmpMaxDurationVal > 9) {				
					this.getCourseTransaction().getValidationMessages().add("Max Duration must be between 1 and 9 years.");
				}
			}
			catch(NumberFormatException nfe) {
				this.getCourseTransaction().getValidationMessages().add("Max Duration must be between 1 and 9 years.");
			}
		}
	}
	
	
	private void validateCrseYearNoRange(String crseYearNoVal) {
		// If value is null or empty or > 9 then add a validation message		
		if (crseYearNoVal == null || crseYearNoVal.equalsIgnoreCase("")) {
			this.getCourseTransaction().getValidationMessages().add("Course Year No cannot be empty.");
		}
		else {
			try {
				Integer tmpCrseYearNoVal = Integer.parseInt(crseYearNoVal);
				if (tmpCrseYearNoVal < 1 || tmpCrseYearNoVal > 9) {				
					this.getCourseTransaction().getValidationMessages().add("Course Year No must be between 1 and 9 years.");
				}
			} 
			catch(NumberFormatException nfe) {
				this.getCourseTransaction().getValidationMessages().add("Course Year No must be between 1 and 9 years.");
			}
		}
	}
	
	
	private void validateDuplicateCrseYearNo() {
		ArrayList<String> tmpCrseYearNoList = new ArrayList<String>();
		for (int i=0;i<this.getCrse_yearProvider().getRowCount();i++) {
			crseYearDetails tmpCrseYear = (crseYearDetails) this.getCrse_yearProvider().getArray()[i];
			if (tmpCrseYearNoList.contains(tmpCrseYear.getCrse_year_no())) {
				//log("\n\n*****\nDuplicate found - " + tmpCrseYear.getCrse_year_no() + "\n*****\n\n");
				this.getCourseTransaction().getValidationMessages().add("Course Year No " + tmpCrseYear.getCrse_year_no() + " already exists.");
			}
			else {
				tmpCrseYearNoList.add(tmpCrseYear.getCrse_year_no());
			}
		}
	}
	
	
	private void validateTermDatesExist(String tmpSessionYear, String tmpCrseYearNo, String isDefaultTermsTicked) {		
		logDebug("validateTermDatesExist");
		/*
		log("sessionYear " + tmpSessionYear);
		log("crseCode " + this.getCurrentCourseDetails().getCrse_Code());
		log("crseYear " + tmpCrseYearNo);
		log("isDefaultTermsTicked " + isDefaultTermsTicked);
		*/						
		if (isDefaultTermsTicked.equalsIgnoreCase("false")) {
			// ENSURE COURSE TERMS EXIST
			this.getGetCrseTermDetails().getParameters().getGetCrseTermDetails().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
			this.getGetCrseTermDetails().getParameters().getGetCrseTermDetails().setCrseCode_in(this.getCurrentCourseDetails().getCrse_Code());
			this.getGetCrseTermDetails().getParameters().getGetCrseTermDetails().setCrseYearNo_in(tmpCrseYearNo);
			this.getGetCrseTermDetails().getParameters().getGetCrseTermDetails().setSessionCode_in(tmpSessionYear);
			this.getGetCrseTermDetails().refresh();

			if (this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[0] == null) {				
				logDebug("*** No term dates added for this course year ***");
				this.getGetCrseTermDetails().getResult().setCrseTermDetailsList(null);
				this.getCourseTransaction().getValidationMessages().add("No course terms dates have been added for course year " + tmpCrseYearNo + ".");
			}		
		} 
		/*
		else if (isDefaultTermsTicked.equalsIgnoreCase("true")) {
			// ENSURE DEFAULT INSTITUTION TERMS EXIST
			this.getGetInstTermDetails().getParameters().getGetInstTermDetails().setInstCode_in(this.getCurrentInst().getCurrentInstCode());			
			this.getGetInstTermDetails().getParameters().getGetInstTermDetails().setSessionCode_in(tmpSessionYear);			
			this.getGetInstTermDetails().refresh();
			
			if (this.getGetInstTermDetails().getResult().getInstTermDetailsList()[0] == null) {
				log("\n*****************No default inst term dates added for this course year\n*****************\n\n");
				this.getCourseTransaction().getValidationMessages().add("No default institution terms dates have been added for this session year - see course year " + tmpCrseYearNo + ".");
			}
		}
		*/
	}
	
	

	private CrseTermDetails[] getCurrentCourseTermDetails(crseYearDetails tmpCrseYear) {
		logDebug("getCurrentCourseTermDetails");		
		//log("getCurrentInstCode - " + this.getCurrentInst().getCurrentInstCode());
		//log("getCrse_Code - " + this.getCurrentCourseDetails().getCrse_Code());
		//log("getCrse_year_no - " + tmpCrseYear.getCrse_year_no());
		//log("getSessionCodeParameter - " + this.getSessionCodeParameter());
		this.getGetCrseTermDetails().getParameters().getGetCrseTermDetails().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
		this.getGetCrseTermDetails().getParameters().getGetCrseTermDetails().setCrseCode_in(this.getCurrentCourseDetails().getCrse_Code());
		this.getGetCrseTermDetails().getParameters().getGetCrseTermDetails().setCrseYearNo_in(tmpCrseYear.getCrse_year_no());
		this.getGetCrseTermDetails().getParameters().getGetCrseTermDetails().setSessionCode_in(this.getSessionCodeParameter());
		this.getGetCrseTermDetails().refresh();		
		/*
		int courseTermsListSize = this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy().length;		
		log("courseTermsListSize is " + courseTermsListSize);
		for (int i=0; i<courseTermsListSize; i++) {
			log("term no: " + this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[i].getTERM_NO());
			log("start date: " + this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[i].getNEW_START_DATE());
			log("end date: " + this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[i].getNEW_END_DATE());
		}
		*/
		return this.getCrseTermDetails.getResult().getCrseTermDetailsListCopy();
	}
	
	
	private CrseTermDetails[] getCurrentInstitutionTermDetails() {
		logDebug("getCurrentInstitutionTermDetails");
		CrseTermDetails[] tmpCrseTermDetailsList = null;		
		try {
			this.getGetInstTermDates2().getParameters().getGetInstTermDates().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
			this.getGetInstTermDates2().getParameters().getGetInstTermDates().setSessionCode_in(this.getSessionCodeParameter());
			this.getGetInstTermDates2().refresh();
			
			int institutionTermsListSize = this.getGetInstTermDates2().getResult().getInstTermDates().length;
			tmpCrseTermDetailsList = new CrseTermDetails[institutionTermsListSize];
	
			if (institutionTermsListSize > 0 && this.getGetInstTermDates2().getResult().getInstTermDates()[0]!=null) {
				SimpleDateFormat dbFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
				SimpleDateFormat uiFormat = new SimpleDateFormat("dd/MM/yyyy");
				for (int i=0; i<institutionTermsListSize; i++) {
					String tmpNewStartDate = uiFormat.format(dbFormat.parse(this.getGetInstTermDates2().getResult().getInstTermDates()[i].getStartDate()));
					String tmpNewEndDate = uiFormat.format(dbFormat.parse(this.getGetInstTermDates2().getResult().getInstTermDates()[i].getEndDate()));
					CrseTermDetails tmpCrseTermDetails = new CrseTermDetails();
					tmpCrseTermDetails.setTERM_NO(this.getGetInstTermDates2().getResult().getInstTermDates()[i].getTermNo());
					tmpCrseTermDetails.setNEW_START_DATE(tmpNewStartDate);
					tmpCrseTermDetails.setNEW_END_DATE(tmpNewEndDate);
					tmpCrseTermDetailsList[i] = tmpCrseTermDetails;			
				}
			}
			else {
				log("No Institution Term Dates found");
			}
		}
		catch (Exception e) {
			log("Exception in getCurrentInstitutionTermDetails - " + e.getMessage());
		}
		
		return tmpCrseTermDetailsList;
	}
	

	// Compare existing terms (whether that be default institution terms or course terms) with the terms to be updated to.
	// Determine which dates are to be Inserted, Updated, Deleted
	private ArrayList<CrseTermChange> registerUnsafeDefaultTermsChange(String defaultTermsFlagYN, crseYearDetails tmpCrseYear) {
		logDebug("registerUnsafeDefaultTermsChange - Default Terms Flag has been updated to value of: " + defaultTermsFlagYN);

		CrseTermDetails[] oldCrseTermDetails = null;
		CrseTermDetails[] newCrseTermDetails = null;
		
		if (defaultTermsFlagYN.equalsIgnoreCase("Y")) {
			logDebug("Course Terms (OLD) to be updated to Default Institution Terms (NEW)");			
			oldCrseTermDetails = this.getCurrentCourseTermDetails(tmpCrseYear);
			newCrseTermDetails = this.getCurrentInstitutionTermDetails();			
		}
		else if (defaultTermsFlagYN.equalsIgnoreCase("N")) {
			logDebug("Default Institution Terms (OLD) to be updated to Course Terms (NEW)");
			oldCrseTermDetails = this.getCurrentInstitutionTermDetails();
			newCrseTermDetails = this.getCurrentCourseTermDetails(tmpCrseYear); 						
		}
				
		ArrayList<CrseTermChange> crseTermChangesList = new ArrayList();
		this.setUpdatesForCrseTermChangeDefTerms(crseTermChangesList, tmpCrseYear.getCrse_year_no(), this.getSessionCodeParameter(), tmpCrseYear.getHei_crse_code(),  oldCrseTermDetails, newCrseTermDetails);
		this.setInsertsForCrseTermChangeDefTerms(crseTermChangesList, tmpCrseYear.getCrse_year_no(), this.getSessionCodeParameter(), tmpCrseYear.getHei_crse_code(),  oldCrseTermDetails, newCrseTermDetails);
		this.setDeletesForCrseTermChangeDefTerms(crseTermChangesList, tmpCrseYear.getCrse_year_no(), this.getSessionCodeParameter(),  tmpCrseYear.getHei_crse_code(),  oldCrseTermDetails, newCrseTermDetails);

		return crseTermChangesList;
	}	
	
	
	private void applyUnsafeDefaultTermsChange(ArrayList<CrseTermChange> crseTermChangesList) {
		int noOfChanges = crseTermChangesList.size();
		logDebug("applyUnsafeDefaultTermsChange - noOfChanges: " + noOfChanges);
		if (noOfChanges > 0) {			
			CrseTermChange[] crseTermChanges = new CrseTermChange[crseTermChangesList.size()];			
			for (int i=0; i<noOfChanges; i++) {
				crseTermChanges[i] = crseTermChangesList.get(i);
			}			
	 		this.getInsertCrseTermChanges().getParameters().setInsertCrseTermChanges(crseTermChanges);
	 		this.getInsertCrseTermChanges().refresh();	 		
			if (this.getInsertCrseTermChanges().getResult().getError_boolean().equalsIgnoreCase("false")) {
				logDebug("Successful insert of unsafe changes into TERM_CHANGE");
			}
			else {
				log("Error during insert of unsafe changes into TERM_CHANGE");				
			}
		}
	}
	

	private boolean checkIfMaxDurationWarnings() {
		boolean isMaxDurationWarnings = false;		
		Integer studentsOnSessionCount = 0;
		if (this.getGetSessionDetail().getResult().getSessionDetails().getStudentsOnSessionCount() != null) {
			studentsOnSessionCount = Integer.parseInt(this.getGetSessionDetail().getResult().getSessionDetails().getStudentsOnSessionCount());
		}	
		
		if (studentsOnSessionCount > 0) {
			if (this.getGetSessionDetail().getResult().getSessionDetails().getMax_duration() != null && this.getGetSessionDetail().getResult().getSessionDetails().getMax_duration_orig() != null) {
				if (!this.getGetSessionDetail().getResult().getSessionDetails().getMax_duration().equalsIgnoreCase(this.getGetSessionDetail().getResult().getSessionDetails().getMax_duration_orig())) {
					isMaxDurationWarnings = true;
					this.getCourseTransaction().setIsWarnings("true");
					this.getCourseTransaction().getWarningMessages().add("Changing the Max Duration with students on the course will result in batch recalculation. Are you sure you want to continue?");
					this.getWarningMessagesProvider().refresh();
				}
			}
		}		
		return isMaxDurationWarnings;
	}
	
	
	private boolean checkIfSlcCourseCodeWarnings() {
		boolean isSlcCourseCodeWarnings = false;

		for (int i=0; i<this.getCrse_yearProvider().getRowCount(); i++) {
			crseYearDetails tmpCrseYear = (crseYearDetails) this.getCrse_yearProvider().getArray()[i];
			String tmpSLCCourseCode = tmpCrseYear.getHei_crse_code();
			String tmpSLCCourseCodeOriginal = tmpCrseYear.getHei_crse_code_orig();
			String tmpEuFlag = tmpCrseYear.getEu_flag();
			String tmpSchemeType = this.getCurrentCourseDetails().getScheme_Type();
			String tmpCrseYearNo = tmpCrseYear.getCrse_year_no();
			Integer tmpCrseYrStudentCount = 0;
			
			if (tmpCrseYear.getStudents() != null) {
				tmpCrseYrStudentCount = Integer.parseInt(tmpCrseYear.getStudents());
			}
			if (tmpCrseYrStudentCount > 0) {
				if (tmpSLCCourseCode != null && tmpSLCCourseCodeOriginal != null && !tmpSLCCourseCode.equalsIgnoreCase(tmpSLCCourseCodeOriginal)) {
					isSlcCourseCodeWarnings = true;					
					this.getCourseTransaction().getWarningMessages().add("Changing the SLC Course Code with students on the course will result in batch recalculation (Year " + tmpCrseYearNo + "). Are you sure you want to continue?");
				}
			}						
			if (tmpSchemeType.equalsIgnoreCase("B") && tmpSLCCourseCode != null && tmpSLCCourseCode != "" && tmpSLCCourseCode.length() > 0) {
				// Set warning message because value HAS been entered for SLC Course Code and the Scheme Type is NMSB
				isSlcCourseCodeWarnings = true;
				this.getCourseTransaction().getWarningMessages().add("SLC Course Code should not be entered for NMSB (Year " + tmpCrseYearNo + "). Are you sure you want to continue?");
			}			
			if (tmpEuFlag.equalsIgnoreCase("true") && tmpSLCCourseCode != null && tmpSLCCourseCode != "" && tmpSLCCourseCode.length() > 0) {
				// Set warning message because value HAS been entered for SLC Course Code and EU Flag is checked
				isSlcCourseCodeWarnings = true;
				this.getCourseTransaction().getWarningMessages().add("SLC Course Code should not be entered for EU course (Year " + tmpCrseYearNo + "). Are you sure you want to continue?");
			}						
			if (!tmpSchemeType.equalsIgnoreCase("B") && !tmpEuFlag.equalsIgnoreCase("true") && (tmpSLCCourseCode == null || tmpSLCCourseCode == "" || tmpSLCCourseCode.length() == 0)) {
				// Set warning message because SLC Course Code has NOT been entered but it should be for non-NMSB and non-EU courses
				isSlcCourseCodeWarnings = true;
				this.getCourseTransaction().getWarningMessages().add("SLC Course Code should be entered for all courses except NMSB and EU courses (Year " + tmpCrseYearNo + "). Are you sure you want to continue?");
			}							
		}			
		if (isSlcCourseCodeWarnings == true) {
			this.getCourseTransaction().setIsWarnings("true");
			this.getWarningMessagesProvider().refresh();
		}		
		return isSlcCourseCodeWarnings;		
	}
	
	private boolean isEuFlagAndFeesOnlySet() {
		boolean isEuFlagAndFeesOnlySet = false;
		this.getGetCourseDetails().refresh();
		String fees_only = this.getGetCourseDetails().getResult().getCourseDetails().getFees_only();

		for (int i=0; i<this.getCrse_yearProvider().getRowCount(); i++) {
		crseYearDetails tmpCrseYear = (crseYearDetails) this.getCrse_yearProvider().getArray()[i];	
		String tmpCrseYearNo = tmpCrseYear.getCrse_year_no();
		String tmpEuFlag = tmpCrseYear.getEu_flag();

			if (fees_only.equalsIgnoreCase("Y") &&  tmpEuFlag.equalsIgnoreCase("true")) {
				isEuFlagAndFeesOnlySet = true;
			}
		}				
		return isEuFlagAndFeesOnlySet;
	}
	
	
	public String updateSession_action() {
		logDebug("updateSession_action");
		this.getCourseTransaction().setTransactionType(TRANSACTION_TYPE_COURSE_SESSION_UPDATE);
		
		boolean isSlcCourseCodeWarnings = checkIfSlcCourseCodeWarnings();
		boolean isMaxDurationWarnings = checkIfMaxDurationWarnings();
		
		if (isSlcCourseCodeWarnings == false && isMaxDurationWarnings == false) {
			this.updateSession();
		}		
		return null;
	}
	
	
	/*
	 * Action Event Handler for the control with id='confirmUpdateSessionDatesButton'
	 */
	public String confirmUpdateSessionDatesButton_action() {
	    this.updateSession();
	    if (this.getCourseTransaction().getValidationMessages().isEmpty()) {
	    	this.getCourseTransaction().setIsValid("true");
	    }
	    if (this.getCourseTransaction().getWarningMessages().isEmpty()) {
	    	this.getCourseTransaction().setIsWarnings("false");
	    	this.getCourseTransaction().getWarningMessages().clear();
	    }
	    return null;
	}	
	
	
	/**
	 * Checks if criteria is met to display fields for FEE CUT OFF
	 */
	private boolean isFeeCutOffCriteriaMet() {
		boolean feeCutOffCriteriaMet = false;
		Integer tmpSelectedSessionVal = Integer.parseInt(this.getGetSessionDetail().getResult().getSessionDetails().getSessionCode());
		if ((this.getCurrentCourseDetails().getScheme_Type().equalsIgnoreCase("U"))
				|| (this.getCurrentCourseDetails().getScheme_Type().equalsIgnoreCase("B") && tmpSelectedSessionVal > 2020)) {
			feeCutOffCriteriaMet = true;
		}
		return feeCutOffCriteriaMet;
	}
	
	
	/**
	 * Action Event Handler for the control with id='updateSession'
	 */
	public String updateSession() {
		logDebug("updateSession");
		this.getCourseTransaction().setTransactionType(TRANSACTION_TYPE_COURSE_SESSION_UPDATE);
		
		// Clear validation messages 	
		this.getCourseTransaction().setIsValid("true");
		this.getCourseTransaction().getValidationMessages().clear();
		
		this.getCourseTransaction().setIsWarnings("false");
		this.getCourseTransaction().getWarningMessages().clear();
	
		// This is used to build up a list of course term changes when default term checkbox is updated 'unsafely' (ie students are on the course year) 
		ArrayList<CrseTermChange> crseTermDefTermChangesList = new ArrayList();
		
		// Validate Max Duration
		//log("Max Duration: " + this.getGetSessionDetail().getResult().getSessionDetails().getMax_duration());
		//log("Max Duration Orig: " + this.getGetSessionDetail().getResult().getSessionDetails().getMax_duration_orig());
		this.validateMaxDuration(this.getGetSessionDetail().getResult().getSessionDetails().getMax_duration());
		
		// Check for duplicate course year number
		this.validateDuplicateCrseYearNo();
		
		// Set this up for EU Flag validation
		String euFlagControlValue = "";
		Boolean isEUFlagValid = true;
		//Set up Fees only and Eu flag
		boolean isEuFlagAndFeesOnlySet = isEuFlagAndFeesOnlySet();
		
		// Date formats
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat newFormatter = new SimpleDateFormat("dd/MMM/yyyy");
		
		this.getUpdateSessionDetails().getParameters().getUpdateSessionDetails().setMax_duration_in(this.getGetSessionDetail().getResult().getSessionDetails().getMax_duration());
		this.getUpdateSessionDetails().getParameters().getUpdateSessionDetails().setSessionCode_in(this.getGetSessionDetail().getResult().getSessionDetails().getSessionCode());
		 
		// Create a temporary array of course year type to pass to the web service call
		caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatesessiondetails_wsd.crseYearDetails[] tmpCrseYearUpdate = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatesessiondetails_wsd.crseYearDetails[this.getCrse_yearProvider().getRowCount()];
		 
		logDebug("Row count for this.getCrse_yearProvider()" + this.getCrse_yearProvider().getRowCount());
	 
		for (int i=0;i<this.getCrse_yearProvider().getRowCount();i++) {
			crseYearDetails tmpCrseYear = (crseYearDetails) this.getCrse_yearProvider().getArray()[i];
			 		
			// Validate Course Year No (should only have to update course year number if it is being added, otherwise existing courses > 9 years will fail update)
			logDebug("Course Year No: " + tmpCrseYear.getCrse_year_no());
			if (tmpCrseYear.getIsTemp()==true) {
				this.validateCrseYearNoRange(tmpCrseYear.getCrse_year_no());
			}
			
			if (this.isFeeCutOffCriteriaMet()) {
				if (tmpCrseYear.getCutoff_type().equalsIgnoreCase(this.CUT_OFF_TYPE_DEFAULT)) {
					tmpCrseYear.setCutoff_date(this.getCutOffDateForSession(CUT_OFF_TYPE_DEFAULT));
				}
				else if (tmpCrseYear.getCutoff_type().equalsIgnoreCase(this.CUT_OFF_TYPE_JAN_START)) {
					tmpCrseYear.setCutoff_date(this.getCutOffDateForSession(CUT_OFF_TYPE_JAN_START));
				}
			}
			
			if (i==0) {
				euFlagControlValue = tmpCrseYear.getEu_flag();
				//log("** value of control EU flag is " + euFlagControlValue);
			}
			else if (i>0 && isEUFlagValid) {
				String currentEUFlag = tmpCrseYear.getEu_flag();
				if (!euFlagControlValue.equalsIgnoreCase(currentEUFlag)) {
					isEUFlagValid = false;
					//log("Invalid EU flag");
		 			this.getCourseTransaction().getValidationMessages().add("EU flag must be the same value for all course years");
				}
			
				
			}		 
			//Initialise null array element to create empty object.
			tmpCrseYearUpdate[i]= new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.updatesessiondetails_wsd.crseYearDetails();
		 
			try {
				tmpCrseYearUpdate[i].setCrse_year_no(tmpCrseYear.getCrse_year_no());
				//tmpCrseYearUpdate[i].setStudy_abroad(tmpCrseYear.getStudy_abroad());
				tmpCrseYearUpdate[i].setVar_amount(tmpCrseYear.getVar_amount());
				tmpCrseYearUpdate[i].setSandwich_amount(tmpCrseYear.getSandwich_amount());
				tmpCrseYearUpdate[i].setCutoff_type(tmpCrseYear.getCutoff_type());
				
				if (isFeeCutOffCriteriaMet()) {					
					if (null==tmpCrseYear.getCutoff_date() || "".equalsIgnoreCase(tmpCrseYear.getCutoff_date())) {
						this.getCourseTransaction().getValidationMessages().add("Fee cut off date cannot be empty for Year "+ tmpCrseYear.getCrse_year_no()+".");
					} else {
						 //Covert Date into correct format before saving to DB.
						 tmpCrseYearUpdate[i].setCutoff_date(newFormatter.format(formatter.parse(tmpCrseYear.getCutoff_date())));
					}
				}
				 				
				//Convert boolean values in Y/N format.
				tmpCrseYearUpdate[i].setEu_flag(tmpCrseYear.getEu_flag().equalsIgnoreCase("true")?"Y":"N");
				tmpCrseYearUpdate[i].setEu_fee_loan_flag(tmpCrseYear.getEu_fee_loan_flag().equalsIgnoreCase("true")?"Y":"N");
				tmpCrseYearUpdate[i].setDefault_terms(tmpCrseYear.getDefault_terms().equalsIgnoreCase("true")?"Y":"N");
				tmpCrseYearUpdate[i].setHei_crse_code(tmpCrseYear.getHei_crse_code());

				// Ensures that term dates have been added 
				this.validateTermDatesExist(this.getSessionCodeParameter(), tmpCrseYear.getCrse_year_no(), tmpCrseYear.getDefault_terms());
				
				// If default terms flag has been modified and there are students on course year, collate unsafe changes to be inserted into TERM_CHANGE table  
				String tmpDefTermsYN = tmpCrseYear.getDefault_terms().equalsIgnoreCase("true")?"Y":"N";				
				Integer tmpCrseYearStudentCount = 0;
				try {
					tmpCrseYearStudentCount = Integer.parseInt(tmpCrseYear.getStudents());						
				}
				catch (NumberFormatException studentCountNFE) {
					log("Error formatting student count: " + studentCountNFE.getMessage());
				}				
				//if (!this.getCurrentCourseDetails().getScheme_Type().equalsIgnoreCase("B") && !tmpDefTermsYN.equalsIgnoreCase(tmpCrseYear.getDefault_terms_orig()) && tmpCrseYearStudentCount > 0) {
				if (!tmpDefTermsYN.equalsIgnoreCase(tmpCrseYear.getDefault_terms_orig()) && tmpCrseYearStudentCount > 0) {
					logDebug("Course Year " + tmpCrseYear.getCrse_year_no() + " default terms flag has been modified and students are on course year.");
					crseTermDefTermChangesList.addAll(this.registerUnsafeDefaultTermsChange(tmpDefTermsYN, tmpCrseYear));
					// If default terms was originally ticked (Y), then the checkbox for the course year needs to be reverted to this
					if (tmpCrseYear.getDefault_terms_orig().equalsIgnoreCase("Y")) {
						tmpCrseYearUpdate[i].setDefault_terms("Y");
					}
					// If default terms was originally unticked (N), then the checkbox for the course year needs to be reverted to this
					else if (tmpCrseYear.getDefault_terms_orig().equalsIgnoreCase("N")) {
						tmpCrseYearUpdate[i].setDefault_terms("N");
					}
				}
			}	
			
			catch (Exception e) {
				log("Exception in updateSession_action. Iteration " + i + "\n" + e.getMessage());
				this.getCourseTransaction().getValidationMessages().add("Please check data for Year "+ tmpCrseYear.getCrse_year_no()+".");
			}
						
		}	

		//check of fees Only and Eu Flag both checked
		 if (isEuFlagAndFeesOnlySet) {
				this.getCourseTransaction().getValidationMessages().add("Fees Only and EU Flag cannot both be ticked");
			}
		
		//Refresh validation message provider
		if (this.getCourseTransaction().getValidationMessages().isEmpty()) {			
			this.getCourseTransaction().setIsValid("true");
			this.setIsUnsavedCourseChanges(false);
		}	
		else {
			this.getCourseTransaction().setIsValid("false");
			this.getValidationMessagesProvider2().refresh();
			this.setIsUnsavedCourseChanges(true);
		}	
	 
		try{
			//log("Size of validation message list is " + this.getCourseTransaction().getValidationMessages().size());
	    	if (this.getCourseTransaction().getIsValid().equalsIgnoreCase("true")) {
	    		
	    		if (crseTermDefTermChangesList != null && crseTermDefTermChangesList.size() > 0) {
	    			// If any unsafe changes related to Def Terms checkbox were identified, then apply these as all other validation for update has passed
	    			this.applyUnsafeDefaultTermsChange(crseTermDefTermChangesList);	    			
	    		}
	    		
	    		this.getUpdateSessionDetails().getParameters().getUpdateSessionDetails().setCrseYearDetails(tmpCrseYearUpdate);
	    		this.getUpdateSessionDetails().refresh();
	    		if (this.getUpdateSessionDetails().getResult().getError_boolean().equalsIgnoreCase("false")) {
	    			this.getCourseTransaction().setSuccessMessage("Course Session " + this.getSessionCodeParameter() + " has successfully been updated.");
	    			this.refreshsessionpanel_action();
	    			//this.setIsUnsavedCourseChanges(false);
	    		}
	    		else {
	    			log("Error updating course session.");
	    		}	    		
	    	}
		} catch(Exception e) {
			log("Exception within update session action " + e.getMessage()); 
		}
		//log("Result of update session is " + this.getUpdateSessionDetails().getResult().getError_boolean());
		return null;
	}

	
	// Default Institution Terms
	private void formatTermDetails() {		
		this.getGetStudInstTermsCount().getParameters().getGetStudInstTermsCount().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
		this.getGetStudInstTermsCount().getParameters().getGetStudInstTermsCount().setSessionCode_in(this.getSessionCodeParameter());
		this.getGetStudInstTermsCount().refresh();
		this.setStudInstTermsCount(this.getGetStudInstTermsCount().getResult().getStudInstTermsCount());		
		
		int total_days=0;
		try {
			for (int i=0;i<this.getGetInstTermDetails().getResult().getInstTermDetailsList().length;i++) {
				if (this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i] != null) {
					if (this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getTERM_NO() !=null && !(this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getTERM_NO().equalsIgnoreCase(""))) {
						if (!(this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getNEW_DAYS()=="")) {
							total_days=total_days+Integer.parseInt(this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getNEW_DAYS());
						}
					}					
				}
			}
			this.setTotalDays(total_days);
		}
		catch (Exception e) {
			log("Exception in Courses - formatTermDetails: " + e.getMessage());
		}
	}
	
	
	private void setCurrentCrseYear() {
	    String tmpDefaultTerms = PortalServlet.getCurrentRequest().getParameter("defaultTerms");
	    String tmpCrseYearNo = PortalServlet.getCurrentRequest().getParameter("crseYearNo");
		String tmpCrseYearId = PortalServlet.getCurrentRequest().getParameter("crseYearIdParam");		
		String tmpCrseYearStudentCount = PortalServlet.getCurrentRequest().getParameter("crseYearStudentCount");		
		String tmpSessionYear = this.getSessionCodeParameter();
		String tmpCrseCode = this.getCurrentCourseDetails().getCrse_Code();
		String tmpRowNum = PortalServlet.getCurrentRequest().getParameter("rowNum");	
		String tmpSlcCourseCode = PortalServlet.getCurrentRequest().getParameter("slcCourseCode");		
		int rowNum = Integer.parseInt(tmpRowNum);	
	    String tmpDefaultTermsUI = this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[rowNum-1].getDefault_terms();	    
	    /*
	    logDebug("Value of tmpRowNum is: " + tmpRowNum);
	    logDebug("Value of tmpDefaultTerms is: " + tmpDefaultTerms);
	    logDebug("Value of tmpCrseYearNo is: " + tmpCrseYearNo);
	    logDebug("Value of tmpCrseYearId is: " + tmpCrseYearId);	
	    logDebug("Value of tmpCrseYearStudentCount is: " + tmpCrseYearStudentCount);
	    logDebug("Value of tmpSessionYear is: " + tmpSessionYear);
	    logDebug("Value of tmpCrseCode is: " + tmpCrseCode);	    
	    logDebug("Value of tmpSlcCourseCode is: " + tmpSlcCourseCode);
	    */	    	    
	    this.currentCrseYear = new CurrentCrseYear();
	    this.getCurrentCrseYear().setCrseCode(tmpCrseCode);
	    this.getCurrentCrseYear().setCrseYearId(tmpCrseYearId);
	    this.getCurrentCrseYear().setCrseYearNo(tmpCrseYearNo);
	    this.getCurrentCrseYear().setSessionYear(tmpSessionYear);
	    this.getCurrentCrseYear().setIsDefaultTermsUI(tmpDefaultTermsUI);
	    this.getCurrentCrseYear().setStudentCount(Integer.parseInt(tmpCrseYearStudentCount));
	    this.getCurrentCrseYear().setSlcCourseCode(tmpSlcCourseCode);
	}
	
	
	private void setCourseTermsTotalDays() {
		int tmpTotalDays = 0;
		if (this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[0] != null) {
			for(int i=0; i<this.getGetCrseTermDetails().getResult().getCrseTermDetailsList().length; i++) {
				tmpTotalDays = tmpTotalDays + Integer.parseInt(this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[i].getNEW_DAYS());
			}
		}
		this.setTotalDays(tmpTotalDays);
	}
	
	
	/**
	 * Action Event Handler for the control with id='button'
	 */
	public String viewTermDates_action() {
		this.setCurrentCrseYear();
		this.setTotalDays(0);		
	    try {	    
    		if(this.getCurrentCrseYear().getIsDefaultTermsUI().equalsIgnoreCase("true")){			
    			// Display Institution Terms 
				this.setViewDefaultDates("true");
				this.setViewTermDatesType("INSTITUTION");

				this.getGetInstTermDetails().getParameters().getGetInstTermDetails().setInstCode_in(this.getCurrentInst().getCurrentInstCode());			
				this.getGetInstTermDetails().getParameters().getGetInstTermDetails().setSessionCode_in(this.getSessionCodeParameter());			
				this.getGetInstTermDetails().refresh();
				this.formatTermDetails();				
    		}
    		else{
    			// Display Course Terms 		
    			this.setViewDefaultDates("false");
    			this.setViewTermDatesType("COURSE");
    			    			
    			// COURSE TERM DETAILS
    			this.getGetCrseTermDetails().getParameters().getGetCrseTermDetails().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
    			this.getGetCrseTermDetails().getParameters().getGetCrseTermDetails().setCrseCode_in(this.getCurrentCrseYear().getCrseCode());
    			this.getGetCrseTermDetails().getParameters().getGetCrseTermDetails().setCrseYearNo_in(this.getCurrentCrseYear().getCrseYearNo());
    			this.getGetCrseTermDetails().getParameters().getGetCrseTermDetails().setSessionCode_in(this.getCurrentCrseYear().getSessionYear());
    			this.getGetCrseTermDetails().refresh();
    			
    			if (this.getGetCrseTermDetails().getResult().getCrseTermDetailsList() == null || this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[0] == null) {
    				logDebug("No term dates added for this course year");
    				this.getGetCrseTermDetails().getResult().setCrseTermDetailsList(null);
    			}
    			else {
	    			this.setCourseTermsTotalDays();
    			}
    		}
	    }
	    catch(Exception e){
	    	log("error: " + e.getMessage());
	    }
	    return null;
	}


	/**
	 * Action Event Handler for the control with id='DeleteCourseYearButton'
	 */
	public String DeleteCourseYearButton_action() {
		crseYearNoToBeDeleted = PortalServlet.getCurrentRequest().getParameter("CourseYearNo");
		logDebug("CRSE YEAR NUMBER TO BE DELETED: " + crseYearNoToBeDeleted);
    	this.getCourseTransaction().setTransactionType(TRANSACTION_TYPE_COURSE_YEAR_DELETE);
    	this.getCourseTransaction().setConfirmDeleteMessage("Are you sure you want to delete this course year?");    	
	    return null;
	}
	

	public void setWarningMessagesProvider(com.webmethods.caf.faces.data.object.SelectableListTableContentProvider warningMessagesProvider) {
		this.warningMessagesProvider = warningMessagesProvider;
	}


	/**
	 * Action Event Handler for the control with id='button1'
	 */
	public String addCourseSuccessBtn() {
		logDebug("course code " + this.generatedCourseCode + " has successfully been added");
		//PortalServlet.getCurrentRequest().getParameter("crseCodeParameter");
		viewCourseInfo_action();
	    return null;
	}


	private void saveCrseTermDates() {
		logDebug("saveCrseTermDates...");
		// If safe change then apply the update, otherwise the change needs to be recorded in the TERM_CHANGE table so it can be sent for authorisation
		if (this.isSafeChange()) {
			logDebug("SAFE CHANGE");
			this.populateCrseTermDetails();
			this.getSaveCrseTermDates().refresh();
			if (this.getSaveCrseTermDates().getResult().getError_boolean().equalsIgnoreCase("false")) {
				this.getCourseTransaction().setIsTransactionSuccessful("true");				
				this.getCourseTransaction().setSuccessMessage("Course Terms have successfully been updated.");
				// Refresh details so that day totals are displayed with updated values
				this.getGetCrseTermDetails().refresh();
				this.setCourseTermsTotalDays();
				this.deletedCourseTermsIndicator = false;
			}
		}
		else {
			logDebug("UNSAFE CHANGE");
			if (this.populateCourseTermChangeData() > 0) {
				// Insert into TERM_CHANGE
				this.getInsertCrseTermChanges().refresh();
				if (this.getInsertCrseTermChanges().getResult().getError_boolean().equalsIgnoreCase("false")) {
					this.getCourseTransaction().setIsTransactionSuccessful("true");
					this.getCourseTransaction().setSuccessMessage("Course Term changes have been sent for authorisation.");
					this.deletedCourseTermsIndicator = false;
					this.getGetCrseTermDetails().refresh();
					this.setCourseTermsTotalDays();
					this.refreshsessionpanel_action();
				}
				else if (this.getInsertCrseTermChanges().getResult().getError_boolean().equalsIgnoreCase("true")) {
					logDebug("Error inserting into TERM_CHANGE - " + this.getInsertCrseTermChanges().getResult().getError_text());
				}
			}
			else {
				this.getCourseTransaction().setSuccessMessage("No Course Terms changes identified");
				log("No Course Terms changes identified");
			}			
			this.getGetCrseTermDetails().refresh();
		}
	}
	
	
	public void saveCrseTermDatesOverrideWarnings() {
		// log("saveCrseTermDatesOverrideWarnings");
		this.saveCrseTermDates();
		this.getCourseTransaction().setIsValid("true");
		this.getCourseTransaction().setIsWarnings("false");
	}
	
	
	/**
	 * Action Event Handler for the control with id='saveCrseTermDates'
	 */
	public String saveCrseTermDates_action() {
		logDebug("saveCrseTermDates_action");
		this.resetTransaction();
		this.getCourseTransaction().setTransactionType(TRANSACTION_TYPE_COURSE_TERM_SAVE);	
		this.daysInYear.clear();
		this.validateCourseTermData();		
		logDebug("validation result - isValid: " + this.getCourseTransaction().getIsValid());
		if (this.getCourseTransaction().getIsValid().equalsIgnoreCase("true") && this.getCourseTransaction().getIsWarnings().equalsIgnoreCase("false")) {			
			this.saveCrseTermDates();
		}
		else {
			// log("validation or warning checks failed...");
		}
	    return null;
	}
	
	
	private int getDifferenceInDays(String startDateString_ddMMyyyy, String endDateString_ddMMyyyy) throws ParseException {
		SimpleDateFormat convertToDateFormatter = new SimpleDateFormat("dd/MM/yyyy");
		Date formattedStartDate = convertToDateFormatter.parse(startDateString_ddMMyyyy);
		Date formattedEndDate = convertToDateFormatter.parse(endDateString_ddMMyyyy);
		
		SimpleDateFormat updateDatePatternFormatter = new SimpleDateFormat("yyyy-MM-dd");
		String newFormatStringStartDate = updateDatePatternFormatter.format(formattedStartDate);
		String newFormatStringEndDate = updateDatePatternFormatter.format(formattedEndDate);		
		
		LocalDate start_date = LocalDate.parse(newFormatStringStartDate);
		LocalDate end_date = LocalDate.parse(newFormatStringEndDate);		
		
		// Calculate difference in days 
		int diffInDays = (int) ChronoUnit.DAYS.between(start_date, end_date);		
		diffInDays = diffInDays + 1; // Number of days is to be inclusive
		return diffInDays;
	}
	
	
	private void populateCrseTermDetails() {		
		try {
			int noOfTerms = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList().length;			
			CrseTermDates[] saveCrseTermDates = new CrseTermDates[noOfTerms];
			
			// Populates updateTermDates with the updated data from UI
			for (int i=0; i<noOfTerms; i++) {			
				saveCrseTermDates[i] = new CrseTermDates();  				
				String tmpCrseYearId = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[i].getCRSE_YEAR_ID();				
				String tmpTermNo = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[i].getTERM_NO();
				String tmpStartDate = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[i].getNEW_START_DATE();		
				String tmpEndDate = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[i].getNEW_END_DATE();								
				String tmpDays = Integer.toString(this.getDifferenceInDays(tmpStartDate, tmpEndDate));
				/*
				log("tmpCrseYearId: " + tmpCrseYearId);
				log("tmpTermNo: " + tmpTermNo);
				log("tmpStartDate: " + tmpStartDate);
				log("tmpEndDate: " + tmpEndDate);
				log("tmpDays: " + tmpDays);
				*/
				saveCrseTermDates[i].setCrse_year_no(tmpCrseYearId);				
				saveCrseTermDates[i].setTermNo(tmpTermNo);								
				saveCrseTermDates[i].setStartDate(tmpStartDate);
				saveCrseTermDates[i].setEndDate(tmpEndDate);
				saveCrseTermDates[i].setDays(tmpDays);
				saveCrseTermDates[i].setUser_in(this.getUserId());
			}
			
			this.getSaveCrseTermDates().getParameters().setSaveCrseTermDates(saveCrseTermDates);
		}			
		catch (Exception e) {
			log("Exception in populateCrseTermDetails **********************" + e.getMessage());
		}
	}	
	
	
	// This will handle term date updates and added terms
   	// The terms list will be checked to identify which rows have been UPDATED and which rows have been ADDED 
	private int populateCourseTermChangeData() {		
		ArrayList<CrseTermChange> crseTermChangesList = new ArrayList();
		this.setUpdatesForCrseTermChange(crseTermChangesList);
		this.setInsertsForCrseTermChange(crseTermChangesList);
		int noOfChanges = crseTermChangesList.size();
		
		if (noOfChanges > 0) {
			CrseTermChange[] crseTermChanges = new CrseTermChange[crseTermChangesList.size()];			
			for (int i=0; i<noOfChanges; i++) {
				crseTermChanges[i] = crseTermChangesList.get(i);
			}			
	 		this.getInsertCrseTermChanges().getParameters().setInsertCrseTermChanges(crseTermChanges);
		}
		return noOfChanges;		
	}

	
	// This will handle term date deletes that need to be sent for authorisation (added to TERM_CHANGE)
	private int populateCrseTermDeleteData() {
		ArrayList<CrseTermChange> crseTermChangesList = new ArrayList();
		this.setDeleteForCrseTermChange(crseTermChangesList);
		int noOfChanges = crseTermChangesList.size();
		if (noOfChanges > 0) {
			CrseTermChange[] crseTermChanges = new CrseTermChange[crseTermChangesList.size()];			
			for (int i=0; i<noOfChanges; i++) {
				crseTermChanges[i] = crseTermChangesList.get(i);
			}			
	 		this.getInsertCrseTermChanges().getParameters().setInsertCrseTermChanges(crseTermChanges);
		}
		return noOfChanges;		
	}
		
	
	private String getUserId() {
		String userId = "";
		if (this.getFacesContext() != null && this.getFacesContext().getExternalContext() != null && this.getFacesContext().getExternalContext().getUserPrincipal() != null
				&& this.getFacesContext().getExternalContext().getUserPrincipal().getName() != null) {
			userId = this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase();
		}
		return userId;
	}
	
	
	// The terms dates lists will be checked to identify which rows have been UPDATED
	private void setUpdatesForCrseTermChange(ArrayList<CrseTermChange> crseTermChangesListUpdates) {
		try {
			int numberOfCrseTermsOld = this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy().length; 
			int numberOfCrseTermsNew = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList().length; 
										
			//String tmpHeiCrseCode = this.getCurrentCourseDetails().getHei_crse_code();
			String tmpHeiCrseCode = this.getCurrentCrseYear().getSlcCourseCode();
			String tmpAcademicYear = this.getCurrentCrseYear().getCrseYearNo();
			String tmpSessionCode = this.getCurrentCrseYear().getSessionYear();
			String tmpHeiInstCode = this.getCurrentInst().getCurrentHEIInstCode();
			String tmpCrseId = this.getCurrentCourseDetails().getCrse_id();
			log("Value being set for CRSE ID for unsafe UPDATE is: " + tmpCrseId);

			// Loop around the copied term dates list containing originally retrieved values
			// This loop will be the same or less than number of objects in the 'new' list as the 'new' list may contain rows that have been added
			for (int i=0; i<numberOfCrseTermsOld; i++) {				
				if (this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[i] != null) {
					// Set original values that will be compared against the new values
					String tmpOldTermNo = this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[i].getTERM_NO();
					String tmpOldStartDate = this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[i].getNEW_START_DATE();
					String tmpOldEndDate = this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[i].getNEW_END_DATE();
					String tmpOldDays = this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[i].getNEW_DAYS();			
			
					// Loop around the list of new term date values to find the term date match for further comparison
					for (int j=0; j<numberOfCrseTermsNew; j++) {
						if (this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[j] != null) {
							String tmpNewTermNo = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[j].getTERM_NO();
							if (tmpOldTermNo.equalsIgnoreCase(tmpNewTermNo)) {
								// Term number has been matched in 'new' list so check if dates are different to determine if update is required
								String tmpNewStartDate = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[j].getNEW_START_DATE();
								String tmpNewEndDate = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[j].getNEW_END_DATE();
								// If either start date or end date is different then an update is required
								if (!tmpOldStartDate.equalsIgnoreCase(tmpNewStartDate) || !tmpOldEndDate.equalsIgnoreCase(tmpNewEndDate)) {
									// The difference in days for the dates entered requires to be calculated									
									String tmpNewDays = Integer.toString(this.getDifferenceInDays(tmpNewStartDate, tmpNewEndDate));									
									String userId = this.getUserId();
																		
									CrseTermChange crseTermChange = new CrseTermChange();
									crseTermChange.setAcademicYear(tmpAcademicYear);
									crseTermChange.setChangeType(CRSE_TERM_CHANGE_TYPE_UPDATE);
									crseTermChange.setCreatedBy(userId); 
									crseTermChange.setCreatedDate(""); // This will be populated by DB procedure using SYSDATE
									crseTermChange.setCrseTermChangeId(""); // This will be generated by a DB trigger
									crseTermChange.setHeiCrseCode(tmpHeiCrseCode);
									crseTermChange.setHeiInstCode(tmpHeiInstCode);
									crseTermChange.setNewFees("");
									crseTermChange.setNewTermEnd(tmpNewEndDate);
									crseTermChange.setNewTermStart(tmpNewStartDate);
									crseTermChange.setOldFees("");
									crseTermChange.setOldTermEnd(tmpOldEndDate);
									crseTermChange.setOldTermStart(tmpOldStartDate);
									crseTermChange.setSessionCode(tmpSessionCode);
									crseTermChange.setStatus(CRSE_TERM_CHANGE_STATUS_NEW);
									crseTermChange.setStatusBy(userId);
									crseTermChange.setTerm(tmpOldTermNo);
									crseTermChange.setCrseId(tmpCrseId);
									
									crseTermChangesListUpdates.add(crseTermChange);					
								}
							}
						}
					}
				}	
			}
		} catch (Exception e) {
			log("Exception identifying updates: " + e);
		}
	}
	
	
	// The terms dates lists will be checked to identify which rows have been UPDATED
	private void setUpdatesForCrseTermChangeDefTerms(ArrayList<CrseTermChange> crseTermChangesListUpdates, String academicYear, String sessionCode, String slcCourseCode, CrseTermDetails[] oldCrseTermDetailsList, CrseTermDetails[] newCrseTermDetailsList) {
		try {
			int numberOfCrseTermsOld = oldCrseTermDetailsList.length; 
			int numberOfCrseTermsNew = newCrseTermDetailsList.length; 
										
			//String tmpHeiCrseCode = this.getCurrentCourseDetails().getHei_crse_code();
			String tmpHeiCrseCode = slcCourseCode;
			String tmpAcademicYear = academicYear;
			String tmpSessionCode = sessionCode;
			String tmpHeiInstCode = this.getCurrentInst().getCurrentHEIInstCode();
			String tmpCrseId = this.getCurrentCourseDetails().getCrse_id();
			log("Value being set for CRSE ID for unsafe UPDATE (DEF TERMS) is: " + tmpCrseId);			

			// Loop around the old term dates list containing originally retrieved values			
			for (int i=0; i<numberOfCrseTermsOld; i++) {				
				if (oldCrseTermDetailsList[i] != null) {
					// Set original values that will be compared against the new values
					String tmpOldTermNo = oldCrseTermDetailsList[i].getTERM_NO();
					String tmpOldStartDate = oldCrseTermDetailsList[i].getNEW_START_DATE();
					String tmpOldEndDate = oldCrseTermDetailsList[i].getNEW_END_DATE();
					String tmpOldDays = oldCrseTermDetailsList[i].getNEW_DAYS();			
			
					// Loop around the list of new term date values to find the term date match for further comparison
					for (int j=0; j<numberOfCrseTermsNew; j++) {
						if (newCrseTermDetailsList[j] != null) {
							String tmpNewTermNo = newCrseTermDetailsList[j].getTERM_NO();
							if (tmpOldTermNo.equalsIgnoreCase(tmpNewTermNo)) {
								// Term number has been matched in 'new' list so check if dates are different to determine if update is required
								String tmpNewStartDate = newCrseTermDetailsList[j].getNEW_START_DATE();
								String tmpNewEndDate = newCrseTermDetailsList[j].getNEW_END_DATE();
								// If either start date or end date is different then an update is required
								if (!tmpOldStartDate.equalsIgnoreCase(tmpNewStartDate) || !tmpOldEndDate.equalsIgnoreCase(tmpNewEndDate)) {
									// The difference in days for the dates entered requires to be calculated									
									String tmpNewDays = Integer.toString(this.getDifferenceInDays(tmpNewStartDate, tmpNewEndDate));									
									String userId = this.getUserId();
																		
									CrseTermChange crseTermChange = new CrseTermChange();
									crseTermChange.setAcademicYear(tmpAcademicYear);
									crseTermChange.setChangeType(CRSE_TERM_CHANGE_TYPE_UPDATE);
									crseTermChange.setCreatedBy(userId); 
									crseTermChange.setCreatedDate(""); // This will be populated by DB procedure using SYSDATE
									crseTermChange.setCrseTermChangeId(""); // This will be generated by a DB trigger
									crseTermChange.setHeiCrseCode(tmpHeiCrseCode);
									crseTermChange.setHeiInstCode(tmpHeiInstCode);
									crseTermChange.setNewFees("");
									crseTermChange.setNewTermEnd(tmpNewEndDate);
									crseTermChange.setNewTermStart(tmpNewStartDate);
									crseTermChange.setOldFees("");
									crseTermChange.setOldTermEnd(tmpOldEndDate);
									crseTermChange.setOldTermStart(tmpOldStartDate);
									crseTermChange.setSessionCode(tmpSessionCode);
									crseTermChange.setStatus(CRSE_TERM_CHANGE_STATUS_NEW);
									crseTermChange.setStatusBy(userId);
									crseTermChange.setTerm(tmpOldTermNo);
									crseTermChange.setCrseId(tmpCrseId);

									crseTermChangesListUpdates.add(crseTermChange);					
								}
							}
						}
					}
				}	
			}
		} catch (Exception e) {
			log("Exception identifying updates: " + e);
		}
	}	
	
	
	// The terms dates lists will be checked to identify which rows have been ADDED
	private void setInsertsForCrseTermChange(ArrayList<CrseTermChange> crseTermChangesListInserts) {
		try {
			int numberOfCrseTermsOld = this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy().length; 
			int numberOfCrseTermsNew = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList().length; 
			
			//String tmpHeiCrseCode = this.getCurrentCourseDetails().getHei_crse_code();
			String tmpHeiCrseCode = this.getCurrentCrseYear().getSlcCourseCode();
			String tmpAcademicYear = this.getCurrentCrseYear().getCrseYearNo();
			String tmpSessionCode = this.getCurrentCrseYear().getSessionYear();
			String tmpHeiInstCode = this.getCurrentInst().getCurrentHEIInstCode();
			String tmpCrseId = this.getCurrentCourseDetails().getCrse_id();
			log("Value being set for CRSE ID for unsafe INSERT is: " + tmpCrseId);
			
			// Loop around the new term dates list; 'new' meaning the list that contains any added/updated values
			// Check whether every term number in the new list appears in the old list.
			// Any term numbers that exist in the new list but not matched in the old list should be identified as Inserts
			for (int i=0; i<numberOfCrseTermsNew; i++) {					
				if (this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[i] != null) {
					// Set original values that will be compared against the new values
					String tmpNewTermNo = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[i].getTERM_NO();
					String tmpNewStartDate = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[i].getNEW_START_DATE();
					String tmpNewEndDate = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[i].getNEW_END_DATE();
					Boolean isTermNoMatched = false;
					// Loop around the list of new term date values to find the term date match for further comparison
					for (int j=0; j<numberOfCrseTermsOld; j++) {
						if (this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[j] != null) {
							String tmpOldTermNo = this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[j].getTERM_NO();
							if (tmpNewTermNo.equalsIgnoreCase(tmpOldTermNo)) {
								isTermNoMatched = true;
							}	
						}
					}
					// If the term number was not found in the old (original) list, then this is a row that has been added
					if (!isTermNoMatched) {
						// The difference in days for the dates entered requires to be calculated									
						String tmpNewDays = Integer.toString(this.getDifferenceInDays(tmpNewStartDate, tmpNewEndDate));									
						String userId = this.getUserId();
					
						CrseTermChange crseTermChange = new CrseTermChange();
						crseTermChange.setAcademicYear(tmpAcademicYear);
						crseTermChange.setChangeType(CRSE_TERM_CHANGE_TYPE_INSERT);
						crseTermChange.setCreatedBy(userId); 
						crseTermChange.setCreatedDate(""); // This will be populated by DB procedure using SYSDATE
						crseTermChange.setCrseTermChangeId(""); // This will be generated by a DB trigger
						crseTermChange.setHeiCrseCode(tmpHeiCrseCode);
						crseTermChange.setHeiInstCode(tmpHeiInstCode);
						crseTermChange.setNewFees("");
						crseTermChange.setNewTermEnd(tmpNewEndDate);
						crseTermChange.setNewTermStart(tmpNewStartDate);
						crseTermChange.setOldFees("");
						crseTermChange.setOldTermEnd(""); // Only the 'new' values are relevant for an Insert
						crseTermChange.setOldTermStart(""); // Only the 'new' values are relevant for an Insert
						crseTermChange.setSessionCode(tmpSessionCode);
						crseTermChange.setStatus(CRSE_TERM_CHANGE_STATUS_NEW);
						crseTermChange.setStatusBy(userId);
						crseTermChange.setTerm(tmpNewTermNo);
						crseTermChange.setCrseId(tmpCrseId);
						
						crseTermChangesListInserts.add(crseTermChange);								
					}
				}	
			}			
		} catch (Exception e) {			
			log("Exception identifying inserts: " + e);
		}
	}

	
	// The terms dates lists will be checked to identify which rows have been ADDED
	private void setInsertsForCrseTermChangeDefTerms(ArrayList<CrseTermChange> crseTermChangesListInserts, String academicYear, String sessionCode, String slcCourseCode, CrseTermDetails[] oldCrseTermDetailsList, CrseTermDetails[] newCrseTermDetailsList) {
		try {
			int numberOfCrseTermsOld = oldCrseTermDetailsList.length; 
			int numberOfCrseTermsNew = newCrseTermDetailsList.length; 
			
			//String tmpHeiCrseCode = this.getCurrentCourseDetails().getHei_crse_code();
			String tmpHeiCrseCode = slcCourseCode;
			String tmpAcademicYear = academicYear;
			String tmpSessionCode = sessionCode;
			String tmpHeiInstCode = this.getCurrentInst().getCurrentHEIInstCode();
			String tmpCrseId = this.getCurrentCourseDetails().getCrse_id();
			log("Value being set for CRSE ID for unsafe INSERT (DEF TERMS) is: " + tmpCrseId);
			
			// Loop around the new term dates list; 'new' meaning the list that contains any added/updated values
			// Check whether every term number in the new list appears in the old list.
			// Any term numbers that exist in the new list but not matched in the old list should be identified as Inserts
			for (int i=0; i<numberOfCrseTermsNew; i++) {					
				if (newCrseTermDetailsList[i] != null) {
					// Set original values that will be compared against the new values
					String tmpNewTermNo = newCrseTermDetailsList[i].getTERM_NO();
					String tmpNewStartDate = newCrseTermDetailsList[i].getNEW_START_DATE();
					String tmpNewEndDate = newCrseTermDetailsList[i].getNEW_END_DATE();
					Boolean isTermNoMatched = false;
					// Loop around the list of new term date values to find the term date match for further comparison
					for (int j=0; j<numberOfCrseTermsOld; j++) {
						if (oldCrseTermDetailsList[j] != null) {
							String tmpOldTermNo = oldCrseTermDetailsList[j].getTERM_NO();
							if (tmpNewTermNo.equalsIgnoreCase(tmpOldTermNo)) {
								isTermNoMatched = true;
							}	
						}
					}
					// If the term number was not found in the old (original) list, then this is a row that has been added
					if (!isTermNoMatched) {
						// The difference in days for the dates entered requires to be calculated									
						String tmpNewDays = Integer.toString(this.getDifferenceInDays(tmpNewStartDate, tmpNewEndDate));									
						String userId = this.getUserId();
					
						CrseTermChange crseTermChange = new CrseTermChange();
						crseTermChange.setAcademicYear(tmpAcademicYear);
						crseTermChange.setChangeType(CRSE_TERM_CHANGE_TYPE_INSERT);
						crseTermChange.setCreatedBy(userId); 
						crseTermChange.setCreatedDate(""); // This will be populated by DB procedure using SYSDATE
						crseTermChange.setCrseTermChangeId(""); // This will be generated by a DB trigger
						crseTermChange.setHeiCrseCode(tmpHeiCrseCode);
						crseTermChange.setHeiInstCode(tmpHeiInstCode);
						crseTermChange.setNewFees("");
						crseTermChange.setNewTermEnd(tmpNewEndDate);
						crseTermChange.setNewTermStart(tmpNewStartDate);
						crseTermChange.setOldFees("");
						crseTermChange.setOldTermEnd(""); // Only the 'new' values are relevant for an Insert
						crseTermChange.setOldTermStart(""); // Only the 'new' values are relevant for an Insert
						crseTermChange.setSessionCode(tmpSessionCode);
						crseTermChange.setStatus(CRSE_TERM_CHANGE_STATUS_NEW);
						crseTermChange.setStatusBy(userId);
						crseTermChange.setTerm(tmpNewTermNo);
						crseTermChange.setCrseId(tmpCrseId);
						
						crseTermChangesListInserts.add(crseTermChange);								
					}
				}	
			}			
		} catch (Exception e) {			
			log("Exception identifying inserts: " + e);
		}
	}	
		
	
	// This creates a CrseTermChange set with details of a course term record to be deleted  
	private void setDeleteForCrseTermChange(ArrayList<CrseTermChange> crseTermChangesListDeletes) {
		try {		
			int numberOfCrseTermsOld = this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy().length;			
			//String tmpHeiCrseCode = this.getCurrentCourseDetails().getHei_crse_code();
			String tmpHeiCrseCode = this.getCurrentCrseYear().getSlcCourseCode();
			String tmpAcademicYear = this.getCurrentCrseYear().getCrseYearNo();
			String tmpSessionCode = this.getCurrentCrseYear().getSessionYear();
			String tmpHeiInstCode = this.getCurrentInst().getCurrentHEIInstCode();			
			String termNo = this.termNoToBeDeleted;
			String tmpOldStartDate = "";
			String tmpOldEndDate = "";
			String tmpOldDays = "";
			String tmpStartDate = ""; 
			String tmpEndDate = "";
			String tmpDays = "";
			String tmpCrseId = this.getCurrentCourseDetails().getCrse_id();
			log("Value being set for CRSE ID for unsafe DELETE is: " + tmpCrseId);
			
			for (int i=0; i<numberOfCrseTermsOld; i++) {	
				//String tmpOldTermNo, tmpOldStartDate, tmpOldEndDate, tmpNewTermNo, tmpNewStartDate, tmpNewEndDate = "";
				if (this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[i] != null) {
					if (this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[i].getTERM_NO().equalsIgnoreCase(termNo)) {
						// TERM RECORD TO BE REMOVED IDENTIFIED ... SET ANY OTHER REQUIRED FIELDS FOR TERM_CHANGE						
						tmpStartDate = this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[i].getNEW_START_DATE();
						tmpEndDate = this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[i].getNEW_END_DATE();
						tmpDays = this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[i].getNEW_DAYS();
						/*
						tmpOldStartDate = this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[i].getNEW_START_DATE();
						tmpOldEndDate = this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[i].getNEW_END_DATE();
						tmpOldDays = this.getGetCrseTermDetails().getResult().getCrseTermDetailsListCopy()[i].getNEW_DAYS();
						*/
					}
				}
			}
			
			String userId = this.getUserId();			
			CrseTermChange crseTermChange = new CrseTermChange();
			crseTermChange.setAcademicYear(tmpAcademicYear);
			crseTermChange.setChangeType(CRSE_TERM_CHANGE_TYPE_DELETE);
			crseTermChange.setCreatedBy(userId); 
			crseTermChange.setCreatedDate(""); // This will be populated by DB procedure using SYSDATE
			crseTermChange.setCrseTermChangeId(""); // This will be generated by a DB trigger
			crseTermChange.setHeiCrseCode(tmpHeiCrseCode);
			crseTermChange.setHeiInstCode(tmpHeiInstCode);
			crseTermChange.setNewFees("");
			crseTermChange.setNewTermEnd(""); // The 'new' value is not relevant for a Delete
 			crseTermChange.setNewTermStart(""); // The 'new' value  is not relevant for a Delete
			crseTermChange.setOldFees("");
			crseTermChange.setOldTermEnd(tmpEndDate);
			crseTermChange.setOldTermStart(tmpStartDate); 
			crseTermChange.setSessionCode(tmpSessionCode);
			crseTermChange.setStatus(CRSE_TERM_CHANGE_STATUS_NEW);
			crseTermChange.setStatusBy(userId);
			crseTermChange.setTerm(termNo);			
			crseTermChange.setCrseId(tmpCrseId);
			
			crseTermChangesListDeletes.add(crseTermChange);					
		} catch (Exception e) {
			log("Exception in setDeleteForCrseTermChange: " + e);
		}
	}		
	

	// The terms dates lists will be checked to identify which rows have been DELETED
	private void setDeletesForCrseTermChangeDefTerms(ArrayList<CrseTermChange> crseTermChangesListDeletes, String academicYear, String sessionCode, String slcCourseCode, CrseTermDetails[] oldCrseTermDetailsList, CrseTermDetails[] newCrseTermDetailsList) {
		try {
			int numberOfCrseTermsOld = oldCrseTermDetailsList.length; 
			int numberOfCrseTermsNew = newCrseTermDetailsList.length; 
			
			//String tmpHeiCrseCode = this.getCurrentCourseDetails().getHei_crse_code();
			String tmpHeiCrseCode = slcCourseCode;
			String tmpAcademicYear = academicYear;
			String tmpSessionCode = sessionCode;
			String tmpHeiInstCode = this.getCurrentInst().getCurrentHEIInstCode();
			String tmpCrseId = this.getCurrentCourseDetails().getCrse_id();
			log("Value being set for CRSE ID for unsafe DELETE (DEF TERMS) is: " + tmpCrseId);
			
			// Loop around the old term dates list 
			// Check whether every term number in the old list appears in the new list.
			// Any term numbers that exist in the old list but not matched in the new list should be identified as Deletes
			for (int i=0; i<numberOfCrseTermsOld; i++) {					
				if (oldCrseTermDetailsList[i] != null) {
					// Set original values that will be compared against the new values
					String tmpOldTermNo = oldCrseTermDetailsList[i].getTERM_NO();
					String tmpStartDate = oldCrseTermDetailsList[i].getNEW_START_DATE();
					String tmpEndDate = oldCrseTermDetailsList[i].getNEW_END_DATE();
					Boolean isTermNoMatched = false;
					// Loop around the list of new term date values to find the term date match for further comparison
					for (int j=0; j<numberOfCrseTermsNew; j++) {
						if (newCrseTermDetailsList[j] != null) {
							String tmpNewTermNo = newCrseTermDetailsList[j].getTERM_NO();
							if (tmpOldTermNo.equalsIgnoreCase(tmpNewTermNo)) {
								isTermNoMatched = true;
							}	
						}
					}
					// If the term number was not found in the new list, then this is a row that needs to be deleted
					if (!isTermNoMatched) {
						// The difference in days for the dates entered requires to be calculated									
						String tmpNewDays = Integer.toString(this.getDifferenceInDays(tmpStartDate, tmpEndDate));									
						String userId = this.getUserId();
					
						CrseTermChange crseTermChange = new CrseTermChange();
						crseTermChange.setAcademicYear(tmpAcademicYear);
						crseTermChange.setChangeType(CRSE_TERM_CHANGE_TYPE_DELETE);
						crseTermChange.setCreatedBy(userId); 
						crseTermChange.setCreatedDate(""); // This will be populated by DB procedure using SYSDATE
						crseTermChange.setCrseTermChangeId(""); // This will be generated by a DB trigger
						crseTermChange.setHeiCrseCode(tmpHeiCrseCode);
						crseTermChange.setHeiInstCode(tmpHeiInstCode);
						crseTermChange.setNewFees("");
						crseTermChange.setNewTermEnd(""); // The 'new' value is not relevant for a Delete
						crseTermChange.setNewTermStart(""); // The 'new' value is not relevant for a Delete
						crseTermChange.setOldFees("");
						crseTermChange.setOldTermEnd(tmpEndDate); 
						crseTermChange.setOldTermStart(tmpStartDate); 
						crseTermChange.setSessionCode(tmpSessionCode);
						crseTermChange.setStatus(CRSE_TERM_CHANGE_STATUS_NEW);
						crseTermChange.setStatusBy(userId);
						crseTermChange.setTerm(tmpOldTermNo);
						crseTermChange.setCrseId(tmpCrseId);
						
						crseTermChangesListDeletes.add(crseTermChange);								
					}
				}	
			}			
		} catch (Exception e) {			
			log("Exception identifying inserts: " + e);
		}
	}		
		
	
	private Integer getStudCrseTermsCount() {
		logDebug("getStudCrseTermsCount");
		Integer tmpStudCrseTermsCount = 0;
		
		String tmpInstCode = this.getCurrentInst().getCurrentInstCode();		
		String tmpCrseCode = this.getCurrentCourseDetails().getCrse_Code();
		String tmpSessionCode = this.getSessionCodeParameter();
		String tmpCrseYearNo = this.getCurrentCrseYear().getCrseYearNo();

		logDebug("setInstCode_in " + tmpInstCode );
		logDebug("setCrseCode_in " + tmpCrseCode );
		logDebug("setSessionCode_in " + tmpSessionCode );
		logDebug("setCrseYearNo_in " + tmpCrseYearNo );

		this.getGetStudCrseTermsCount().getParameters().getGetStudCrseTermsCount().setInstCode_in(tmpInstCode);
		this.getGetStudCrseTermsCount().getParameters().getGetStudCrseTermsCount().setCrseCode_in(tmpCrseCode);
		this.getGetStudCrseTermsCount().getParameters().getGetStudCrseTermsCount().setSessionCode_in(tmpSessionCode);
		this.getGetStudCrseTermsCount().getParameters().getGetStudCrseTermsCount().setCrseYearNo_in(tmpCrseYearNo);
		this.getGetStudCrseTermsCount().refresh();		
		
		if (this.getGetStudCrseTermsCount().getResult().getError_boolean().equalsIgnoreCase("false")) {
			tmpStudCrseTermsCount = Integer.parseInt(this.getGetStudCrseTermsCount().getResult().getStudCrseTermsCount());
		}
		else {
			// There was an error retrieving the count
			tmpStudCrseTermsCount = -1;
		}
		logDebug("getStudCrseTermsCount tmpStudCrseTermsCount: " + tmpStudCrseTermsCount);
		return tmpStudCrseTermsCount;
	}
	
	
	// Checks if any students are enrolled on this course year and using the course terms
	// If any students are found, this is NOT a safe change 
	// All NMSB changes will be marked as safe
	private boolean isSafeChange() {
		boolean isSafe = false;				
		//if (this.getCurrentCourseDetails().getScheme_Type().equalsIgnoreCase("B") || this.getStudCrseTermsCount()==0) {			
		if (this.getStudCrseTermsCount()==0) {
			isSafe = true;
		}
		return isSafe;
	}
	
		
	private void validateCourseTermData(){		
		logDebug("validateCourseTermData");
	
		// Initialise valid flag to true and if any validation checks fail, set to false		
		this.getCourseTransaction().setIsValid("true");

		// Initialise warnings flag to false and if any warning checks fail, set to true 
		this.getCourseTransaction().setIsWarnings("false");

		if (this.getGetCrseTermDetails().getResult() == null || this.getGetCrseTermDetails().getResult().getCrseTermDetailsList() == null) {
			this.getCourseTransaction().setIsValid("false");
			this.getCourseTransaction().getValidationMessages().add("No terms have been added.");				
		}
		else {
			int noOfTerms = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList().length;	 
			int total_days = 0;
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			
			// The following section validates new data for date overlap and total number of days
			for (int i=0; i<noOfTerms; i++) {
				try {	
					CrseTermDetails tmpCrseTermDetails = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[i];					
					/*
					String tmpTermNo = tmpCrseTermDetails.getTERM_NO();
					Date tmpNewStartDate = formatter.parse(tmpCrseTermDetails.getNEW_START_DATE());
					Date tmpNewEndDate = formatter.parse(tmpCrseTermDetails.getNEW_END_DATE());
					Date tmpPreviousTermNewEndDate = null;
					*/
					String tmpTermNo = tmpCrseTermDetails.getTERM_NO();
					Date tmpNewStartDate = null;
					Date tmpNewEndDate = null;
					Date tmpPreviousTermNewEndDate = null;
					
					if ((tmpCrseTermDetails.getNEW_START_DATE() == null && tmpCrseTermDetails.getNEW_END_DATE() != null) ||
						(tmpCrseTermDetails.getNEW_START_DATE() != null && tmpCrseTermDetails.getNEW_END_DATE() == null) ||
						(tmpCrseTermDetails.getNEW_START_DATE() == null && tmpCrseTermDetails.getNEW_END_DATE() == null)) {
						this.getCourseTransaction().setIsValid("false");
						this.getCourseTransaction().getValidationMessages().add("Valid set of dates have not been entered for Term " + tmpTermNo);					
					}								
					else if (tmpCrseTermDetails.getTERM_NO() == null || tmpCrseTermDetails.getTERM_NO().equalsIgnoreCase("")) {
						this.getCourseTransaction().setIsValid("false");
						this.getCourseTransaction().getValidationMessages().add("Valid term number is required");										
					}				
					else {
						tmpNewStartDate = formatter.parse(tmpCrseTermDetails.getNEW_START_DATE());
						tmpNewEndDate = formatter.parse(tmpCrseTermDetails.getNEW_END_DATE());
						
						if (i>0) {
							tmpPreviousTermNewEndDate = formatter.parse(this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[i-1].getNEW_END_DATE());
						}
						// End date is before start date
						if (tmpNewStartDate.after(tmpNewEndDate) || tmpNewStartDate.equals(tmpNewEndDate)) {
							this.getCourseTransaction().setIsValid("false");
							this.getCourseTransaction().getValidationMessages().add("Start Date must be prior to End Date for Term " + tmpTermNo + ".");					
						}
						// Next term starts before previous ends
						else if (i>0 && (tmpNewStartDate.before(tmpPreviousTermNewEndDate) || tmpNewStartDate.equals(tmpPreviousTermNewEndDate) ) ) {
							this.getCourseTransaction().setIsValid("false");
							this.getCourseTransaction().getValidationMessages().add("Start Date for Term " + tmpTermNo + " cannot be prior to End Date of previous term.");					
						}
						// Should not start before 01/08/[current session]
						else if ((tmpTermNo.equalsIgnoreCase("1") || i==0) && tmpNewStartDate.before(formatter.parse("01/08/"+ this.getSessionCodeParameter())) ) {
							// Only a warning so user can override
							/*
					    	this.getCourseTransaction().setIsValid("false");
							this.getCourseTransaction().getValidationMessages().add("Warning - First Term has start date before first of August.");
							*/
							this.getCourseTransaction().setIsWarnings("true");
							this.getCourseTransaction().getWarningMessages().add("Warning - First Term has start date before first of August.");
							this.getWarningMessagesProvider().refresh();
						}				
						// Total term days should be below 366 days
						else {
							//add the amount of days to the year
							/*
							long days = TimeUnit.DAYS.convert(tmpNewEndDate.getTime() - (tmpNewStartDate).getTime(), TimeUnit.MILLISECONDS);
							Integer idays = (int) days + 1;
							if (daysInYear.containsKey(this.getSessionCodeParameter())) {
								daysInYear.put(this.getSessionCodeParameter(), daysInYear.get(this.getSessionCodeParameter())+idays);
							} else { 
								daysInYear.put(this.getSessionCodeParameter(),idays);
							}
												
							for (String j : daysInYear.keySet()) {
								if (366 < daysInYear.get(j) ) {
							    	this.getCourseTransaction().setIsValid("false");
									this.getCourseTransaction().getValidationMessages().add("Warning - Total term days are more than 366 days.");	
								}
							}
							*/
						}								
					}
				}
				catch (Exception e) {
					log("Exception Caught **********************" + e.getMessage());
				}
			}		
			
			// Total term days should be below 366 days 
			try {
				if (!this.getCourseTransaction().getIsValid().equalsIgnoreCase("false") && noOfTerms > 0) {
					Date startDateFirstTerm = formatter.parse(this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[0].getNEW_START_DATE());
					Date endDateLastTerm = formatter.parse(this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[noOfTerms-1].getNEW_END_DATE());
					
					long days = TimeUnit.DAYS.convert(endDateLastTerm.getTime() - (startDateFirstTerm).getTime(), TimeUnit.MILLISECONDS);
					Integer idays = (int) days + 1;
					
					if (366 < idays ) {
						// Only a warning so user can override
						/*
				    	this.getCourseTransaction().setIsValid("false");
						this.getCourseTransaction().getValidationMessages().add("Warning - Term dates exceed 366 days.");
						*/
						this.getCourseTransaction().setIsWarnings("true");
						this.getCourseTransaction().getWarningMessages().add("Warning - Term dates exceed 366 days.");
						this.getWarningMessagesProvider().refresh();
					}
				}
			} catch (ParseException e) {			
				e.printStackTrace();
			}		
		}		
		if(this.getCourseTransaction().getIsValid().equalsIgnoreCase("false")) {
			this.getValidationMessagesProvider2().refresh();
		}								
	}

	
	public String addCrseTermDates_action() {
		logDebug("addCrseTermDates_action");	    
	    int maxCrseTermDates = 0;
	    	   
	    if (this.getGetCrseTermDetails().getResult().getCrseTermDetailsList() != null) {
	  	    for (int i=0;i<this.getGetCrseTermDetails().getResult().getCrseTermDetailsList().length;i++) {
		    	int termNo = Integer.parseInt(this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[i].getTERM_NO());
		    	if (maxCrseTermDates < termNo) {
		    		maxCrseTermDates = termNo;
		    	}
		    }		    
	  	  logDebug("Value of maxCrseTermDates: " + maxCrseTermDates);	  	    
	    }
	    else {
	    	// List was set to null as no term dates added; only headings are displayed	    	
	    }
  	    	    
	    // Create a temp new element
	    CrseTermDetails newCrseTermDetails = new CrseTermDetails();	
	    newCrseTermDetails.setIsTemp(true);
	    newCrseTermDetails.setTERM_NO(Integer.toString(maxCrseTermDates+1));
	    //newCrseTermDetails.setCRSE_YEAR_ID(this.getSelectedCrseYearId());
	    newCrseTermDetails.setCRSE_YEAR_ID(this.getCurrentCrseYear().getCrseYearId());
	    	    
	    CrseTermDetails[] tempCrseTermDetails = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList();

	    if (this.getGetCrseTermDetails().getResult().getCrseTermDetailsList() == null) {
	    	tempCrseTermDetails = new CrseTermDetails[1];
	    }
	    else {	    	
	    	int tmpArraySize = this.getGetCrseTermDetails().getResult().getCrseTermDetailsList().length + 1;
	    	tempCrseTermDetails = new CrseTermDetails[tmpArraySize];
	    }
	    
	    for(int i=0;i<tempCrseTermDetails.length-1;i++){
	    	tempCrseTermDetails[i]=this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[i];
	    }	 
	    
	    // Add temp empty crse term element as last element of array
	    tempCrseTermDetails[tempCrseTermDetails.length-1] = newCrseTermDetails;	    		
	    
	    // Assign temp array to result set array
	    this.getGetCrseTermDetails().getResult().setCrseTermDetailsList(tempCrseTermDetails);
	    	     
	    return null;
	}
	

	/**
	 * Action Event Handler for the control with id='deleteRowBtn'
	 */
	public String deleteRowBtn_action() {
	    // TODO: perform your action logic here
		this.termNoToBeDeleted = PortalServlet.getCurrentRequest().getParameter("termNoParam");
		logDebug("TERM TO BE DELETED: " + termNoToBeDeleted);
    	this.isTempCourseTerm = PortalServlet.getCurrentRequest().getParameter("isTempTerm");
    	logDebug("TERM TO BE DELETED - IS TEMP? " + isTempCourseTerm);	    	    	
    	this.getCourseTransaction().setTransactionType(TRANSACTION_TYPE_COURSE_TERM_DELETE);
    	this.getCourseTransaction().setConfirmDeleteMessage("Are you sure you want to delete this Term?");
	    return null;
	}

	
	/**
	 * Action Event Handler for the control with id='confirmDeleteBtn'
	 */
	public String confirmDeleteTermBtn_action() {
		logDebug("DELETE CONFIRMED!!!");
	    if (this.isSafeChange() || this.isTempCourseTerm.equalsIgnoreCase("true") ) { 
	    	// Proceed with delete of term date
	    	logDebug("SAFE CHANGE ... PROCEEDING WITH DELETE");	    	
	    	logDebug("TERM TO BE DELETED: " + termNoToBeDeleted);
	    	logDebug("CRSE YEAR ID: " + this.getCurrentCrseYear().getCrseYearId());	    	
	    	logDebug("DELETING ...........................");
	    	
	    	if (this.getCurrentCrseYear().getCrseYearId() != null && !this.getCurrentCrseYear().getCrseYearId().equalsIgnoreCase("") &&
	    			this.termNoToBeDeleted != null && !this.termNoToBeDeleted.equalsIgnoreCase("")) {
	    		this.getCourseTransaction().setIsValid("true");
	    		this.getCourseTransaction().setIsWarnings("false");
		    	this.getDeleteCrseTermDates().getParameters().getDeleteCrseTermDates().setCrseYearId_in(this.getCurrentCrseYear().getCrseYearId());
		    	this.getDeleteCrseTermDates().getParameters().getDeleteCrseTermDates().setTermNo_in(termNoToBeDeleted);		    	
		    	this.getDeleteCrseTermDates().refresh();	    		
		    	
		    	if (this.getDeleteCrseTermDates().getResult().getError_boolean().equalsIgnoreCase("false")) {
		    		logDebug("SUCCESSFUL DELETE!");
					this.getCourseTransaction().setIsTransactionSuccessful("true");
					this.getCourseTransaction().setSuccessMessage("Term Number " + termNoToBeDeleted + " successfully deleted.");
		    		//this.refreshTermDetails();	
					this.getGetCrseTermDetails().refresh();
	    			if (this.getGetCrseTermDetails().getResult() !=null && this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[0] == null) {
	    				logDebug("No term dates remaining for this course year ...");
	    				this.getGetCrseTermDetails().getResult().setCrseTermDetailsList(null);
	    				this.setTotalDays(0);
	    				this.deletedCourseTermsIndicator = true;
	    				this.getCourseTransaction().setSuccessMessage("Term Number " + termNoToBeDeleted + " successfully deleted.\nThis course year now has no course terms.\nCourse Terms should either be added or the Course Year will automatically be set to use default institution terms.");
	    			}
	    			else {				
	    				this.setCourseTermsTotalDays();
	    			}
		    	}
		    	else {
		    		log("Error deleting term: " + this.getDeleteCrseTermDates().getResult().getError_text());
		    	}
	    	} else {
	    		log("Error deleting terms, required fields not set.");
	    	}	    	
	    } else {
	    	// Proceed with adding a record into TERM_CHANGE as delete requires to be authorised
	    	logDebug("UNSAFE CHANGE ... PROCEEDING WITH PUTTING RECORD INTO TERM_CHANGE");
	    	if (this.populateCrseTermDeleteData() > 0) {
	    		// Insert into TERM_CHANGE
				this.getInsertCrseTermChanges().refresh();
				if (this.getInsertCrseTermChanges().getResult().getError_boolean().equalsIgnoreCase("false")) {
					this.getCourseTransaction().setIsTransactionSuccessful("true");
					this.getCourseTransaction().setSuccessMessage("Course Term changes have been sent for authorisation.");		
		    		//this.refreshTermDetails();	
					this.getGetCrseTermDetails().refresh();

					this.setCourseTermsTotalDays();
					// Refresh following delete of unsafe change to ensure Default Terms checkbox is disabled
					this.refreshsessionpanel_action();					
				}
				else if (this.getInsertCrseTermChanges().getResult().getError_boolean().equalsIgnoreCase("true")) {
					log("Error inserting into TERM_CHANGE - " + this.getInsertCrseTermChanges().getResult().getError_text());
				}
			}
			else {
				log("No Course Terms changes identified");
			}			    	
	    }
	    this.termNoToBeDeleted = "";
	    this.isTempCourseTerm = "";
	    return null;
	}	
	
	
	public java.lang.String getShowAllCourse() {	
		return showAllCourse;
	}
	

	public void setShowAllCourse(java.lang.String showAllCourse) {
		this.showAllCourse = showAllCourse;
	}


	public java.lang.String getShowSearchResults() {
		return showSearchResults;
	}


	public void setShowSearchResults(java.lang.String showSearchResults) {
		this.showSearchResults = showSearchResults;
	}

	
	public java.lang.String getSessionCodeParameter() {	
		return sessionCodeParameter;
	}


	public void setSessionCodeParameter(java.lang.String sessionCodeParameter) {
		this.sessionCodeParameter = sessionCodeParameter;
	}

	
	public int getTotalDays() {
		return totalDays;
	}

	
	public void setTotalDays(int totalDays) {
		this.totalDays = totalDays;
	}	

	
	public java.lang.String getSelectedCrseYearId() {	
		return selectedCrseYearId;
	}
	

	public void setSelectedCrseYearId(java.lang.String selectedCrseYearId) {
		this.selectedCrseYearId = selectedCrseYearId;
	}
	
	
	public java.lang.String getGeneratedCourseCode() {		
		return generatedCourseCode;
	}


	public void setSelectedCrseYearStudentCount(java.lang.String selectedCrseYearStudentCount) {
		this.selectedCrseYearStudentCount = selectedCrseYearStudentCount;
	}
	
	
	public java.lang.String getSelectedCrseYearStudentCount() {
		return selectedCrseYearStudentCount;
	}
	
	
	/**
	 * Action Event Handler for the control with id='addCourseSuccessOKBtn'
	 */
	public String courseSuccessOK_action() {
		logDebug("courseSuccessOK_action clicked");
	    this.resetTransaction();
	    return null;
	}


	public java.lang.String getViewDefaultDates() {
		return viewDefaultDates;
	}


	public void setViewDefaultDates(java.lang.String viewDefaultDates) {
		this.viewDefaultDates = viewDefaultDates;
	}

	
	public java.lang.String getViewTermDatesType()  {
		return viewTermDatesType;
	}


	public void setViewTermDatesType(java.lang.String viewTermDatesType)  {
		this.viewTermDatesType = viewTermDatesType;
	}


	public java.lang.String getStudInstTermsCount()  {		
		return studInstTermsCount;
	}


	public void setStudInstTermsCount(java.lang.String studInstTermsCount)  {
		this.studInstTermsCount = studInstTermsCount;
	}


	/**
	 * Action Event Handler for the control with id='clearCourseSearchBtn'
	 */
	public String clearCourseSearchBtn_action() {
		this.setShowAllCourse("true");
		this.setShowSearchResults("false");
		this.getCourseSearchCriteria().setCourseCode("");
		this.getCourseSearchCriteria().setCourseSLCCode("");
		this.getCourseSearchCriteria().setCourseName("");	    	    
	    return null;
	}


	/**
	 * Action Event Handler for the control with id='closeMaintainCourseButton'
	 */
	public String closeMaintainCourseButton_action() {
		this.resetTransaction();
		this.getCourseTransaction().setTransactionType(TRANSACTION_TYPE_CLOSE_MAINTAIN_COURSE);
		
		if (isUnsavedChanges()) {
			logDebug("There are unsaved changes");		
			this.getCourseTransaction().getWarningMessages().add("There are unsaved course changes. Are you sure you want to exit without saving?");
			this.getCourseTransaction().setIsWarnings("true");
			this.getWarningMessagesProvider().refresh();
		}
		else {
			logDebug("No unsaved changes");
			this.getCourseTransaction().setIsWarnings("false");			
			this.closeMaintainCourse();
		}
		this.setIsUnsavedCourseChanges(false);
		return null;
	}
	
	
	private void closeMaintainCourse() {
	    // Reset maintain course state fields
		this.setSessionCodeParameter("");
		//this.resetTransaction();		
		if (this.isUserInRole("STEPSTermDatesRestricted") || this.isUserInRole("STEPSTermDatesUnrestricted")
				|| this.isUserInRole("STEPSTermDatesEditAll")) {
			// Only unlock if course is locked to the user that has clicked on Close
			if (this.getCourseLocked().equalsIgnoreCase("Y")) {
				this.unLockButton_action();				
			}
		}
	}
	
	
	private boolean isUnsavedChanges() {
		boolean unsavedChanged = false;		
		if (this.getIsUnsavedCourseChanges()==true) {
			unsavedChanged = true;
		}
		return unsavedChanged;
	}


	/**
	 * Action Event Handler for the control with id='removeCourseSessionBtn'
	 */
	public String removeCourseSessionBtn_action() {
		logDebug("COURSE SESSION TO BE DELETED: " + this.sessionCodeParameter);
    	this.getCourseTransaction().setTransactionType(TRANSACTION_TYPE_COURSE_SESSION_DELETE);
    	this.getCourseTransaction().setConfirmDeleteMessage("Are you sure you want to delete this Course Session?");    	
	    return null;
	}
	
	
	private void setLatestSessionCodeParameter(String crseCode, String instCode) {
	    this.getGetLatestSessionCode().getParameters().getGetLatestSessionCode().setCrseCode_in(crseCode);
	    this.getGetLatestSessionCode().getParameters().getGetLatestSessionCode().setInstCode_in(instCode);
	    this.getGetLatestSessionCode().refresh();		    
	    this.setSessionCodeParameter(this.getGetLatestSessionCode().getResult().getSessionCodeOut());
	}
	
	
	/**
	 * Action Event Handler for the control with id='confirmDeleteCourseSessionBtn'
	 */
	public String confirmDeleteCourseSessionBtn_action() {
		String tmpCrseCode = this.getCurrentCourseDetails().getCrse_Code();
		String tmpInstCode = this.getCurrentInst().getCurrentInstCode();
		String tmpSessionCode = this.getSessionCodeParameter();
		
		logDebug("tmpCrseCode: " + tmpCrseCode);
		logDebug("tmpInstCode: " + tmpInstCode);
		logDebug("tmpSessionCode: " + tmpSessionCode);
		
	    this.getDeleteCrseSession().getParameters().getDeleteCrseSession().setCrse_code_in(tmpCrseCode);
	    this.getDeleteCrseSession().getParameters().getDeleteCrseSession().setInst_code_in(tmpInstCode);
	    this.getDeleteCrseSession().getParameters().getDeleteCrseSession().setSession_code_in(tmpSessionCode);
	    this.getDeleteCrseSession().refresh();
	    
	    if (this.getDeleteCrseSession().getResult().getError_boolean().equalsIgnoreCase("false")) {
	    	logDebug("SUCCESSFUL DELETE");
		    this.getGetCourseSessionList().refresh();		
		    this.setLatestSessionCodeParameter(tmpCrseCode, tmpInstCode);
		    this.refreshsessionpanel_action();		    
		    //this.setSessionCodeParameter("");
	    	this.getCourseTransaction().setIsValid("true");
			this.getCourseTransaction().setIsTransactionSuccessful("true");
			this.getCourseTransaction().setSuccessMessage("Course Year Session " + tmpSessionCode + " successfully deleted.");			
	    }
	    else if (this.getDeleteCrseSession().getResult().getError_boolean().equalsIgnoreCase("true")) {
	    	log("ERROR DELETING: " + this.getDeleteCrseSession().getResult().getError_text());
	    }   		    
	    return null;
	}


	public java.lang.String getCourseLocked()  {
		return courseLocked;
	}


	public void setCourseLocked(java.lang.String courseLocked)  {
		this.courseLocked = courseLocked;
	}


	public java.lang.String getCourseLockMessage()  {
		return courseLockMessage;
	}


	public void setCourseLockMessage(java.lang.String courseLockMessage)  {
		this.courseLockMessage = courseLockMessage;
	}


	public java.lang.String getCourseLockedByAnother()  {
		
		return courseLockedByAnother;
	}


	public void setCourseLockedByAnother(java.lang.String courseLockedByAnother)  {
		this.courseLockedByAnother = courseLockedByAnother;
	}
	

	/**
	 * Action Event Handler for the control with id='lockButton'
	 */
	public String lockButton_action() {
		logDebug("lockButton_action");	
		//logDebug(" PortalServlet.getCurrentRequest().getParameter(lockCrseId)"+  PortalServlet.getCurrentRequest().getParameter("lockCrseId"));	    
		//logDebug("this.getCurrentCourseDetails().getCrse_id()"+this.getCurrentCourseDetails().getCrse_id());
		//logDebug(" PortalServlet.getCurrentRequest().getParameter(queryChange)"+  PortalServlet.getCurrentRequest().getParameter("queryChange"));	
		//logDebug("this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase() " + this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
	    String crseId = PortalServlet.getCurrentRequest().getParameter("lockCrseId");
	    if (crseId == null && 
	        this.getCurrentCourseDetails() != null && 
	    	this.getCurrentCourseDetails().getCrse_id() != null ){
	    	crseId = this.getCurrentCourseDetails().getCrse_id();
	    	logDebug("crseId val is: " + crseId);
	    }	    
	    if (crseId != null){
			this.getLockRecord().getParameters().getFs_lockrecord().setREFERENCE_ID_IN(crseId);
			this.getLockRecord().getParameters().getFs_lockrecord().setREFERENCE_TYPE_IN("COURSE");
			this.getLockRecord().getParameters().getFs_lockrecord().setUSERNAME_IN(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
			this.getLockRecord().refresh();			
			
			logDebug("this.getLockrecord().getResult().getLOCKED_STATUS()"+this.getLockRecord().getResult().getLOCKED_STATUS());
			logDebug("this.getLockrecord().getResult().getLOCKED_MESSAGE()"+this.getLockRecord().getResult().getLOCKED_MESSAGE());
			if ("TRUE".equalsIgnoreCase(this.getLockRecord().getResult().getLOCKED_STATUS())){
				this.setCourseLocked("Y"); 
				this.setCourseLockedByAnother("N");
			}
			else{
				this.setCourseLocked("N"); 
			}
			if ("FAILED".equalsIgnoreCase(this.getLockRecord().getResult().getLOCKED_STATUS())){
				this.setCourseLockedByAnother("Y");
			}
			this.setCourseLockMessage(this.getLockRecord().getResult().getLOCKED_MESSAGE());			
	    }
	    return null;
	}
	
		
 	public String unLockButton_action() {
	    String crseId = PortalServlet.getCurrentRequest().getParameter("lockCrseId");
	    if (crseId == null && 
		        this.getGetCourseDetails() != null && 
		    	this.getGetCourseDetails().getResult() != null && 
		    	this.getGetCourseDetails().getResult().getCourseDetails() != null){
	    		crseId = this.getGetCourseDetails().getResult().getCourseDetails().getCrse_id();
		    }
	    
	    if (this.getCourseLockedByAnother().equalsIgnoreCase("Y")) {
	    	// ONLY SEND THE crse_id IF THE USER IS A SUPERUSER AND THIS COURSE IS LOCKED BY SOMEONE ELSE.	
	    	this.getUnlockRecord().getParameters().getFs_unlockrecord().setREFERENCE_ID_IN(crseId);
	    }
		else {
			this.getUnlockRecord().getParameters().getFs_unlockrecord().setREFERENCE_ID_IN(null);
		}
	    
		this.getUnlockRecord().getParameters().getFs_unlockrecord().setREFERENCE_TYPE_IN("COURSE");
		this.getUnlockRecord().getParameters().getFs_unlockrecord().setUSERNAME_IN(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
		this.getUnlockRecord().refresh();
		
		logDebug("this.getLockrecord().getResult().getLOCKED_STATUS()"+this.getUnlockRecord().getResult().getLOCKED_STATUS());
		logDebug("this.getLockrecord().getResult().getLOCKED_MESSAGE()"+this.getUnlockRecord().getResult().getLOCKED_MESSAGE());
		if ("TRUE".equalsIgnoreCase(this.getUnlockRecord().getResult().getLOCKED_STATUS())){
			this.setCourseLocked("Y"); 
		}
		else{
			this.setCourseLocked("N"); 
			this.setCourseLockedByAnother("N");
		}
		if ("FAILED".equalsIgnoreCase(this.getLockRecord().getResult().getLOCKED_STATUS())){
			this.setCourseLockedByAnother("Y");
		}		
		this.setCourseLockMessage(this.getUnlockRecord().getResult().getLOCKED_MESSAGE());
	    return null;
	}		
	

	private void isLocked() {
		logDebug("isLocked");
	    String lockInstCode = PortalServlet.getCurrentRequest().getParameter("lockInstCode");
	    if (lockInstCode == null && 
	    	this.getCurrentInst() != null && 
	    	this.getCurrentInst().getCurrentInstCode() != null){
	    	lockInstCode = this.getCurrentInst().getCurrentInstCode();
	    }
	    if (lockInstCode != null){	    	
	    	this.getIsLocked().getParameters().getFs_islocked().setREFERENCE_ID_IN(lockInstCode);
			this.getIsLocked().getParameters().getFs_islocked().setREFERENCE_TYPE_IN("INSTITUTION");
			this.getIsLocked().getParameters().getFs_islocked().setUSERNAME_IN(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
			this.getIsLocked().refresh();
			
			logDebug("this.getIsLocked().getResult().getLOCKED_STATUS()"+this.getIsLocked().getResult().getLOCKED_STATUS());
			logDebug("this.getIsLocked().getResult().getLOCKED_MESSAGE()"+this.getIsLocked().getResult().getLOCKED_MESSAGE());
			if ("TRUE".equalsIgnoreCase(this.getIsLocked().getResult().getLOCKED_STATUS())){
				this.setCourseLocked("Y");
				if (this.getIsLocked().getResult().getLOCKED_BY().equalsIgnoreCase(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase())) {
					this.setCourseLockedByAnother("N");
				}
				else {
					this.setCourseLockedByAnother("Y");
				}
			}
			else{
				this.setCourseLocked("N"); 
			}
			this.setCourseLockMessage(this.getIsLocked().getResult().getLOCKED_MESSAGE());
	    }
	}

	
	/**
	 * Action Event Handler for the control with id='confirmCloseMaintainCourse'
	 */
	public String confirmCloseMaintainCourse_action() {
		logDebug("confirmCloseMaintainCourse_action - confirm close");		
		this.closeMaintainCourse();
		this.resetTransaction();	
	    return null;
	}


	/**
	 * Action Event Handler for the control with id='confirmDeleteCrseYearBtn'
	 */
	public String confirmDeleteCrseYearBtn_action() {
		this.getCourseTransaction().setIsValid("true");
		this.getCourseTransaction().getValidationMessages().clear();
		
		this.getDeleteCourseYear().getParameters().getDeleteCourseYear().setSessionCode_in(this.getGetSessionDetail().getResult().getSessionDetails().getSessionCode());
		//this.getDeleteCourseYear().getParameters().getDeleteCourseYear().setCrse_year_no_in(PortalServlet.getCurrentRequest().getParameter("CourseYearNo"));
		this.getDeleteCourseYear().getParameters().getDeleteCourseYear().setCrse_year_no_in(this.crseYearNoToBeDeleted);		
		
		try{
			if(this.getDeleteCourseYear().getParameters().getDeleteCourseYear().getCrse_year_no_in().equalsIgnoreCase("") || this.getDeleteCourseYear().getParameters().getDeleteCourseYear().getCrseCode_in().equalsIgnoreCase("")
					|| this.getDeleteCourseYear().getParameters().getDeleteCourseYear().getInstCode_in().equalsIgnoreCase("") || this.getDeleteCourseYear().getParameters().getDeleteCourseYear().getSessionCode_in().equalsIgnoreCase("")
					){
				this.getCourseTransaction().getValidationMessages().add("Course Year not removed. Check record." );
			}
			
			if(this.getCourseTransaction().getValidationMessages().isEmpty()){this.getCourseTransaction().setIsValid("true");}
			else{this.getCourseTransaction().setIsValid("false"); this.getValidationMessagesProvider2().refresh();}

			if (this.getCourseTransaction().getIsValid().equalsIgnoreCase("true")) {
		    	this.getDeleteCourseYear().refresh();
		    	logDebug("Result of delete is " + this.getDeleteCourseYear().getResult().getError_boolean());

		    	this.getCourseTransaction().setIsValid("true");
				this.getCourseTransaction().setIsTransactionSuccessful("true");
				this.getCourseTransaction().setSuccessMessage("Course Year " + this.crseYearNoToBeDeleted + " successfully deleted.");		
				this.crseYearNoToBeDeleted = "";
				
				//Refresh session info.
				this.getGetSessionDetail().getParameters().getGetSessionDetail().setSessionCode_in(this.getSessionCodeParameter());
				this.getGetSessionDetail().refresh();
				this.formatSessionInformation();
	    	}
		} catch(Exception e) {
			log("Delete Course Year Action failed "+e.getMessage());
		}
		return null;	     
	}

	
	public void setIsUnsavedCourseChanges(java.lang.Boolean isUnsavedCourseChanges) {
		this.isUnsavedCourseChanges = isUnsavedCourseChanges;
	}	
	
	
	public java.lang.Boolean getIsUnsavedCourseChanges() {
		return isUnsavedCourseChanges;
	}


	/**
	 * Action Event Handler for the control with id='signalCourseDetailsChangeHiddenCmd'
	 */
	public String signalCourseDetailsChangeHiddenCmd() {
		this.setIsUnsavedCourseChanges(true);
	    return null;
	}


	/**
	 * Action Event Handler for the control with id='warningMessageNoButton'
	 */
	public String warningMessageNoButton_action() {	    
	    this.setIsUnsavedCourseChanges(false);		
	    this.getCourseTransaction().setIsWarnings("false");
	    return null;
	}


	/**
	 * Action Event Handler for the control with id='setFeeCutOffTypeHiddenCmd'
	 */
	public String setFeeCutOffTypeHiddenCmd_action() {
	    crseYearDetails[] tempCrseYearDetails = this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year();

	    for (int i=0; i<tempCrseYearDetails.length; i++) {	    	
	    	tempCrseYearDetails[i] = this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i];
	    	
	    	if (tempCrseYearDetails[i].getCutoff_type().equalsIgnoreCase(CUT_OFF_TYPE_DEFAULT)) {
	    		this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].setCutoff_date(this.getCutOffDateForSession(CUT_OFF_TYPE_DEFAULT));
	    	}
	    	else if (tempCrseYearDetails[i].getCutoff_type().equalsIgnoreCase(CUT_OFF_TYPE_JAN_START)) {
	    		this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year()[i].setCutoff_date(this.getCutOffDateForSession(CUT_OFF_TYPE_JAN_START));
	    	}
	    }
	    return null;
	}


	/**
	 * Getter method for the control with id='coursesForm:asyncTable'
	 */
	public com.webmethods.caf.faces.component.table.html.AsyncTable getAsyncTable()  {
		return (com.webmethods.caf.faces.component.table.html.AsyncTable)findComponentInRoot("coursesForm:asyncTable");
	}


	/**
	 * Getter method for the control with id='coursesForm:searchCourseResult'
	 */
	public com.webmethods.caf.faces.component.table.html.AsyncTable getSearchCourseResult()  {
		return (com.webmethods.caf.faces.component.table.html.AsyncTable)findComponentInRoot("coursesForm:searchCourseResult");
	}


	/**
	 * Action Event Handler for the control with id='cancelSaveTermDatesButton'
	 */
	public String cancelSaveTermDatesButton_action() {
	    this.getCourseTransaction().setIsWarnings("false");
	    return null;
	}


	/**
	 * Action Event Handler for the control with id='closeCourseTermsPopupButton'
	 */
	public String closeCourseTermsPopupButton_action() {
		logDebug("Closing course terms pop up ...");	    
	    if (this.getCurrentCrseYear().getCrseYearId() != null && !this.getCurrentCrseYear().getCrseYearId().equalsIgnoreCase("") ) {
			//this.getGetCrseTermDetails().refresh();
			//if (this.getGetCrseTermDetails().getResult() !=null && this.getGetCrseTermDetails().getResult().getCrseTermDetailsList()[0] == null) {
	    	if (this.deletedCourseTermsIndicator == true) {	    		
	    		logDebug("No term dates remaining for this course year ... setting default terms to ticked for course year ID: " + this.getCurrentCrseYear().getCrseYearId());				
				this.getUpdateDefaultTermsFlag().getParameters().getUpdateDefaultTermsFlag().setCrse_year_id_in(this.getCurrentCrseYear().getCrseYearId());
				this.getUpdateDefaultTermsFlag().getParameters().getUpdateDefaultTermsFlag().setDefault_terms_flag_in("Y");
				this.getUpdateDefaultTermsFlag().refresh();
				// Refresh the course session details to reflect the update
				this.refreshsessionpanel_action();
				if (this.getUpdateDefaultTermsFlag().getResult().getError_boolean().equalsIgnoreCase("true")) {
					log("Error updating default terms flag: " + this.getUpdateCourseDetails().getResult().getError_text());
				}
				else {
					this.deletedCourseTermsIndicator = false;
					logDebug("Successfully updated default terms flag");
				}
			}
	    }	    	
	    return null;
	}


	/**
	 * Action Event Handler for the control with id='cancelUpdateSessionButton'
	 */
	public String cancelUpdateSessionButton_action() {
		this.getCourseTransaction().getWarningMessages().clear();
	    this.getCourseTransaction().setIsWarnings("false");
	    return null;
	}

	
	private void logDebug(String debugMsg) {
		if (debugSwitch) {
			log(debugMsg);
		}
	}


	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getdsaonlyflagcount_wsd.GetDsaOnlyFlagCount_WSC getGetDsaOnlyFlagCount()  {
		if (getDsaOnlyFlagCount == null) {
		    getDsaOnlyFlagCount = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.course.wsd.getdsaonlyflagcount_wsd.GetDsaOnlyFlagCount_WSC)resolveExpression("#{GetDsaOnlyFlagCount}");
		}
	
	    resolveDataBinding(GETDSAONLYFLAGCOUNT_PROPERTY_BINDINGS, getDsaOnlyFlagCount, "getDsaOnlyFlagCount", false, false);
		return getDsaOnlyFlagCount;
	}	
	
}