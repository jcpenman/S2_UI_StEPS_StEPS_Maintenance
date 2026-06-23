package caf.war.STEPS_UI_Authorise_Termdates.authorise_termdate;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.portal.framework.impl.PortalServlet;

import caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessiondetails_wsd.SessionDetails;
import caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourseterms_wsd.CourseTerms;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;


@ManagedBean(name = "Authorise_TermdateCoursesView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Authorise_Termdate/Courses", beanType = BeanType.PAGE)
public class Authorise_TermdateCoursesView  extends   com.webmethods.caf.faces.bean.BasePortletPageBean {

	 
	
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
	private transient caf.war.STEPS_UI_Authorise_Termdates.SearchSelection searchSelection = null;
	private static final String[][] SEARCHSELECTION_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider courseChangesListProvider2 = null;
	private static final String[][] COURSECHANGESLISTPROVIDER2_PROPERTY_BINDINGS = new String[][] {
		{"#{CourseChangesListProvider2.rowType}", "caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcoursechanges_wsd.CourseChangeDetails"},
		{"#{CourseChangesListProvider2.rowVariable}", "courseChangesList"},
		{"#{CourseChangesListProvider2.rowIdBinding}", "#{courseChangesList.COURSE_CHANGE_ID}"},
		{"#{CourseChangesListProvider2.array}", "#{Authorise_TermdateCoursesView.getCourseChanges.result.courseChangesList}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectcoursechanges_wsd.RejectCourseChanges1 rejectCourseChanges = null;
	private static final String[][] REJECTCOURSECHANGES_PROPERTY_BINDINGS = new String[][] {
		{"#{rejectCourseChanges.authCredentials.authenticationMethod}", "1"},
		{"#{rejectCourseChanges.authCredentials.requiresAuth}", "true"},
		{"#{rejectCourseChanges.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:rejectCourseChanges_WSD"},
		{"#{rejectCourseChanges.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{rejectCourseChanges.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider coursesListProvider = null;
	private static final String[][] COURSESLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{CoursesListProvider.rowType}", "caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourses_wsd.Courses"},
		{"#{CoursesListProvider.rowVariable}", "coursesList"},
		{"#{CoursesListProvider.rowIdBinding}", "#{coursesList.CRSE_ID}"},
		{"#{CoursesListProvider.array}", "#{Authorise_TermdateCoursesView.getCourses.result.coursesList}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcoursechanges_wsd.GetCourseChanges1 getCourseChanges = null;
	private static final String[][] GETCOURSECHANGES_PROPERTY_BINDINGS = new String[][] {
		{"#{getCourseChanges.authCredentials.authenticationMethod}", "1"},
		{"#{getCourseChanges.authCredentials.requiresAuth}", "true"},
		{"#{getCourseChanges.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:getCourseChanges_WSD"},
		{"#{getCourseChanges.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCourseChanges.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider campusInfoProvider = null;
	private static final String[][] CAMPUSINFOPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{CampusInfoProvider.rowVariable}", "campusInfo"},
		{"#{CampusInfoProvider.valueBinding}", "#{campusInfo.value}"},
		{"#{CampusInfoProvider.labelBinding}", "#{campusInfo.label}"},
		{"#{CampusInfoProvider.array}", "#{Authorise_TermdateCoursesView.getCampusInfo.result.campusInfo}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider qualTypesProvider = null;
	private static final String[][] QUALTYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{QualTypesProvider.rowVariable}", "qualType"},
		{"#{QualTypesProvider.valueBinding}", "#{qualType.value}"},
		{"#{QualTypesProvider.labelBinding}", "#{qualType.label}"},
		{"#{QualTypesProvider.array}", "#{Authorise_TermdateCoursesView.getQualTypesInfo.result.qualTypes}"},
	};
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider courseTermsProvider = null;
	private static final String[][] COURSETERMSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{CourseTermsProvider.rowType}", "caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourseterms_wsd.CourseTerms"},
		{"#{CourseTermsProvider.rowVariable}", "courseTerm"},
		{"#{CourseTermsProvider.rowIdBinding}", "#{courseTerm.ROWNUM}"},
		{"#{CourseTermsProvider.array}", "#{Authorise_TermdateCoursesView.getCourseTerms.result.courseTerms}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.AuthoriseTransation authoriseTransation = null;
	private static final String[][] AUTHORISETRANSATION_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider validationMessagesProvider = null;
	private static final String[][] VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ValidationMessagesProvider.rowType}", "java.lang.String"},
		{"#{ValidationMessagesProvider.rowVariable}", "validationMessage"},
		{"#{ValidationMessagesProvider.rowIdBinding}", "#{validationMessage}"},
		{"#{ValidationMessagesProvider.list}", "#{Authorise_TermdateCoursesView.authoriseTransation.validationMessages}"},
	};
	private  List<SessionDetails> deleteSessionDetails = new ArrayList<SessionDetails>();
	private List<CourseTerms> deleteCourseTerms = new ArrayList<CourseTerms>();
	private String warnings = "N";
	private Boolean overrideWarnings = false;

	Integer daysInCourse = 0;
	String earliestStartDate = null;
	String latestEndDate = null;

	private String changeCommited = "N";
	private String courseLocked = "N";
	private String courseLockedByAnother = "N";
	private String courseLockMessage;
	private String allCoursesViewed;
	private String courseIds = " ";

	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.GetCampusInfo1 getCampusInfo = null;
	private static final String[][] GETCAMPUSINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getCampusInfo.authCredentials.authenticationMethod}", "1"},
		{"#{getCampusInfo.authCredentials.requiresAuth}", "true"},
		{"#{getCampusInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:getCampusInfo_WSD"},
		{"#{getCampusInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getCampusInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCampusInfo.parameters.getCampusInfo.instCode_in}", "#{Authorise_TermdateCoursesView.courseDetailsProvider.INST_CODE}"},				
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd.GetQualTypesInfo1 getQualTypesInfo = null;
	private static final String[][] GETQUALTYPESINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getQualTypesInfo.authCredentials.authenticationMethod}", "1"},
		{"#{getQualTypesInfo.authCredentials.requiresAuth}", "true"},
		{"#{getQualTypesInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Course.WSD:getQualTypesInfo_WSD"},
		{"#{getQualTypesInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getQualTypesInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.authorisechange_wsd.AuthoriseChange1 authoriseChange = null;
	private static final String[][] AUTHORISECHANGE_PROPERTY_BINDINGS = new String[][] {
		{"#{authoriseChange.authCredentials.authenticationMethod}", "1"},
		{"#{authoriseChange.authCredentials.requiresAuth}", "true"},
		{"#{authoriseChange.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:authoriseChange_WSD"},
		{"#{authoriseChange.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{authoriseChange.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourseterms_wsd.GetCourseTerms getCourseTerms = null;
	private static final String[][] GETCOURSETERMS_PROPERTY_BINDINGS = new String[][] {
		{"#{getCourseTerms.authCredentials.authenticationMethod}", "1"},
		{"#{getCourseTerms.authCredentials.requiresAuth}", "true"},
		{"#{getCourseTerms.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:getCourseTerms_WSD"},
		{"#{getCourseTerms.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCourseTerms.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.UpdateCourse1 updateCourse = null;
	private static final String[][] UPDATECOURSE_PROPERTY_BINDINGS = new String[][] {
		{"#{updateCourse.authCredentials.authenticationMethod}", "1"},
		{"#{updateCourse.authCredentials.requiresAuth}", "true"},
		{"#{updateCourse.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:updateCourse_WSD"},
		{"#{updateCourse.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateCourse.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.saas_utilities.generallock.service.lockrecord_wsd.Lockrecord lockrecord = null;
	private static final String[][] LOCKRECORD_PROPERTY_BINDINGS = new String[][] {
		{"#{lockrecord.authCredentials.authenticationMethod}", "1"},
		{"#{lockrecord.authCredentials.requiresAuth}", "true"},
		{"#{lockrecord.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/SAAS_Utilities.generallock.service:lockRecord_WSD"},
		{"#{lockrecord.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{lockrecord.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.Unlockrecord unlockrecord = null;
	private static final String[][] UNLOCKRECORD_PROPERTY_BINDINGS = new String[][] {
		{"#{unlockrecord.authCredentials.authenticationMethod}", "1"},
		{"#{unlockrecord.authCredentials.requiresAuth}", "true"},
		{"#{unlockrecord.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/SAAS_Utilities.generallock.service:unlockRecord_WSD"},
		{"#{unlockrecord.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{unlockrecord.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourses_wsd.GetCourses getCourses = null;
	private static final String[][] GETCOURSES_PROPERTY_BINDINGS = new String[][] {
		{"#{getCourses.authCredentials.authenticationMethod}", "1"},
		{"#{getCourses.authCredentials.requiresAuth}", "true"},
		{"#{getCourses.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:getCourses_WSD"},
		{"#{getCourses.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getCourses.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcoursedetails_wsd.GetCourseDetails getCourseDetails = null;
	private static final String[][] GETCOURSEDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getCourseDetails.authCredentials.authenticationMethod}", "1"},
		{"#{getCourseDetails.authCredentials.requiresAuth}", "true"},
		{"#{getCourseDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:getCourseDetails_WSD"},
		{"#{getCourseDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getCourseDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessiondetails_wsd.GetSessionDetails getSessionDetails = null;
	private static final String[][] GETSESSIONDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getSessionDetails.authCredentials.authenticationMethod}", "1"},
		{"#{getSessionDetails.authCredentials.requiresAuth}", "true"},
		{"#{getSessionDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:getSessionDetails_WSD"},
		{"#{getSessionDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getSessionDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider sessionDetailsProvider = null;
	private static final String[][] SESSIONDETAILSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{SessionDetailsProvider.rowType}", "caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessiondetails_wsd.SessionDetails"},
		{"#{SessionDetailsProvider.rowVariable}", "sessionDetail"},
		{"#{SessionDetailsProvider.rowIdBinding}", "#{sessionDetail.CRSE_YEAR_NO}"},
		{"#{SessionDetailsProvider.array}", "#{Authorise_TermdateCoursesView.getSessionDetails.result.sessionDetails}"},
	};
	private transient com.webmethods.caf.faces.data.object.ELPropertyContentProvider courseDetailsProvider = null;
	private static final String[][] COURSEDETAILSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{CourseDetailsProvider.object}", "#{Authorise_TermdateCoursesView.getCourseDetails.result.courseDetails}"},
	};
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
	
	

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();

		if (!("N".equalsIgnoreCase(PortalServlet.getCurrentRequest().getParameter("queryChange")))){
			try {
				if (!(this.getSearchSelection().getCurrentSession() == null) && !(this.getSearchSelection().getCurrentSession().equalsIgnoreCase(""))) {
					this.populateSearchCriteria();
					this.getGetCourseChanges().refresh();
	
					this.getGetCampusInfo().refresh();
					this.getGetQualTypesInfo().refresh();
	
				}
			} catch (Exception e) {
				log("Exception Caught.**** Authorise_TermdateCoursesView.beforeRenderResponse" + e.getMessage());
			}
		}
		this.getGetCampusInfo().refresh();
		this.getGetQualTypesInfo().refresh();

	}

	public void  populateSearchCriteria(){
		
		this.getGetCourseChanges().getParameters().getGetCourseChanges().setCHANGE_ALL_IN(this.getSearchSelection().getAllChanges());
		this.getGetCourseChanges().getParameters().getGetCourseChanges().setCHANGE_ALL_BATCH_IN(this.getSearchSelection().getAllBatchChanges());
		this.getGetCourseChanges().getParameters().getGetCourseChanges().setCHANGE_LATEST_ONLY_IN(this.getSearchSelection().getLatestChangesOnly());
		this.getGetCourseChanges().getParameters().getGetCourseChanges().setCHANGE_STEPS_ONLY_IN(this.getSearchSelection().getStepsChangesOnly());
		this.getGetCourseChanges().getParameters().getGetCourseChanges().setCHANGE_TYPE_DELETED_IN(this.getSearchSelection().getChangeTypeDeleted());
		this.getGetCourseChanges().getParameters().getGetCourseChanges().setCHANGE_TYPE_INSERTED_IN(this.getSearchSelection().getChangeTypeInserted());
		this.getGetCourseChanges().getParameters().getGetCourseChanges().setCHANGE_TYPE_UPDATED_IN(this.getSearchSelection().getChangeTypeUpdated());
		this.getGetCourseChanges().getParameters().getGetCourseChanges().setSESSION_CODE_IN(this.getSearchSelection().getCurrentSession());
		this.getGetCourseChanges().getParameters().getGetCourseChanges().setSTATUS_AUTHORISED_IN(this.getSearchSelection().getStatusAuthorised());
		this.getGetCourseChanges().getParameters().getGetCourseChanges().setSTATUS_NEW_IN(this.getSearchSelection().getStatusNew());
		this.getGetCourseChanges().getParameters().getGetCourseChanges().setSTATUS_REJECTED_IN(this.getSearchSelection().getStatusRejected());
		this.getGetCourseChanges().getParameters().getGetCourseChanges().setHEI_INST_CODE_IN(this.getSearchSelection().getHeiInstCode());
		this.getGetCourseChanges().getParameters().getGetCourseChanges().setMAX_SEARCH_RESULTS_IN(this.getSearchSelection().getMaxSearchResults());
		
		
	}

	public caf.war.STEPS_UI_Authorise_Termdates.SearchSelection getSearchSelection()  {
		if (searchSelection == null) {
		    searchSelection = (caf.war.STEPS_UI_Authorise_Termdates.SearchSelection)resolveExpression("#{SearchSelection}");
		}
	
	    resolveDataBinding(SEARCHSELECTION_PROPERTY_BINDINGS, searchSelection, "searchSelection", false, false);
		return searchSelection;
	}



	/**
	 * Action Event Handler for the control with id='ViewCourseInfo'
	 */
	public String viewCourseInfo_action() {
		cleareValidation_action();
		deleteSessionDetails.clear();
//		changeCommited = "N";	
		courseLocked = "N";
		courseLockedByAnother = "N";
		courseLockMessage = "";

		String courseChangeId = PortalServlet.getCurrentRequest().getParameter("courseChangeId");
		String sessionCode = PortalServlet.getCurrentRequest().getParameter("sessionCode");
		if (courseChangeId == null){
			courseChangeId = this.getSessionDetails.getParameters().getGetCoursesInput().getCOURSECHANGEID_IN();
			sessionCode = this.getCourseDetails.getParameters().getGetCoursesInput().getSESSION_CODE_IN();
			setOverrideWarnings(false);
			setWarnings("N");

		}
		else{
		    this.getCourses.getParameters().getGetCoursesInput().setCHANGETYPE_IN(PortalServlet.getCurrentRequest().getParameter("changeType"));
		    this.getCourses.getParameters().getGetCoursesInput().setCOURSECHANGEID_IN(  BigDecimal.valueOf(Long.parseLong( courseChangeId )));
		    this.getCourses.getParameters().getGetCoursesInput().setNEWHEICRSECODE_IN(PortalServlet.getCurrentRequest().getParameter("newHeiCrseCode"));
		    this.getCourses.getParameters().getGetCoursesInput().setOLDHEICRSECODE_IN(PortalServlet.getCurrentRequest().getParameter("oldHeiCrseCode"));
		    this.getCourses.getParameters().getGetCoursesInput().setSESSIONCODE_IN(PortalServlet.getCurrentRequest().getParameter("sessionCode"));
		}
		this.getCourses.getParameters().getGetCoursesInput().setCRSEID_IN("");
	    this.getCourses.refresh();
	    
	    this.getCoursesListProvider().refresh();
    	caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourses_wsd.Courses[] courses =  this.getCourses.getResult().getCoursesList();
			
		if (courses[0] == null){
			this.getCourseDetails.getParameters().getGetCoursesInput().setCRSE_ID_IN("-1");
		}
		else{
			this.getCourseDetails.getParameters().getGetCoursesInput().setCRSE_ID_IN(courses[0].getCRSE_ID());
		}
		this.getCourseDetails.getParameters().getGetCoursesInput().setCOURSECHANGEID_IN( courseChangeId   );
		this.getCourseDetails.getParameters().getGetCoursesInput().setTERMCHANGEID_IN("-1");
		this.getCourseDetails.getParameters().getGetCoursesInput().setSESSION_CODE_IN(sessionCode);
		this.getCourseDetails.refresh();
		lockButton_action();
		
		if (courses[0] != null && (!courseIds.contains(courses[0].getCRSE_ID()))){
			allCoursesViewed = "Y";
			courseIds = " ";
			changeCommited = "N";

			for (int i=0; i<this.getGetCourses().getResult().getCoursesList().length  ; i++){
				caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourses_wsd.Courses course = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourses_wsd.Courses();
				course = this.getGetCourses().getResult().getCoursesList()[i];
	
				if (course != null && course.getCRSE_ID() != null && 
						(!courseIds.contains(course.getCRSE_ID()))  && 
						(!courseIds.contains(courses[0].getCRSE_ID()))){
					courseIds = courseIds + "; "+course.getCRSE_ID();
				}
	
				if (course != null && course.getCRSE_ID() != null && (!courseIds.contains(course.getCRSE_ID()))){
					allCoursesViewed = "N";
				}
			}
		}

		if (this.getGetCourseDetails() == null || 
			this.getCourseDetails.getResult() == null || 
			this.getCourseDetails.getResult().getCourseDetails() == null ||
			this.getCourseDetails.getResult().getCourseDetails().getCRSE_SESSION_ID() == null){
				this.getSessionDetails.getParameters().getGetCoursesInput().setCOURSECHANGEID_IN(courseChangeId );
				this.getSessionDetails.getParameters().getGetCoursesInput().setCRSESESSIONID_IN("-1");
		}
		else{
				this.getSessionDetails.getParameters().getGetCoursesInput().setCOURSECHANGEID_IN( courseChangeId);
				this.getSessionDetails.getParameters().getGetCoursesInput().setCRSESESSIONID_IN(this.getCourseDetails.getResult().getCourseDetails().getCRSE_SESSION_ID());
		}
		this.getSessionDetails.refresh();

		if (this.getCourseDetails == null || 
			this.getCourseDetails.getResult() == null ||
			this.getCourseDetails.getResult().getCourseDetails() == null ||
			this.getCourseDetails.getResult().getCourseDetails().getCRSE_SESSION_ID() == null){
				this.getCourseTerms.getParameters().getGetCoursesInput().setCOURSECHANGEID_IN(courseChangeId  );
				this.getCourseTerms.getParameters().getGetCoursesInput().setCRSESESSIONID_IN("-1");
		}
		else{
				this.getCourseTerms.getParameters().getGetCoursesInput().setCOURSECHANGEID_IN(courseChangeId  );
				this.getCourseTerms.getParameters().getGetCoursesInput().setCRSESESSIONID_IN(this.getCourseDetails.getResult().getCourseDetails().getCRSE_SESSION_ID());
		}
		this.getCourseTerms.refresh();

	    
	    
	    return null;
	}



	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getCourseChangesListProvider2()  {
		if (courseChangesListProvider2 == null) {
		    courseChangesListProvider2 = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{CourseChangesListProvider2}");
		}
	
	    resolveDataBinding(COURSECHANGESLISTPROVIDER2_PROPERTY_BINDINGS, courseChangesListProvider2, "courseChangesListProvider2", false, false);
		return courseChangesListProvider2;
	}



	/**
	 * Action Event Handler for the control with id='button'
	 */
	public String reject_button_action() {
		initializeCourseChanges();
		Collection<String> selectedRows = this.getCourseChangesListProvider2().getRowSelectedIds();
		
		String needsUpdate = "Y";
	    int i = 0;

	    for (String s : selectedRows){
	    	i = i +1;
	    	needsUpdate = "Y";
	    	if (i==1){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID1_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==2){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID2_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==3){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID3_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==4){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID4_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==5){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID5_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==6){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID6_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==7){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID7_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==8){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID8_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==9){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID9_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==10){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID10_IN(BigDecimal.valueOf(Long.parseLong(s))  );}

	    	if (i==11){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID11_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==12){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID12_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==13){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID13_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==14){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID14_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==15){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID15_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==16){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID16_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==17){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID17_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==18){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID18_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==19){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID19_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==20){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID20_IN(BigDecimal.valueOf(Long.parseLong(s))  );}

	    	if (i==21){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID21_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==22){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID22_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==23){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID23_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==24){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID24_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==25){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID25_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==26){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID26_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==27){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID27_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==28){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID28_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==29){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID29_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==30){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID30_IN(BigDecimal.valueOf(Long.parseLong(s))  );}

	    	if (i==31){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID31_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==32){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID32_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==33){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID33_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==34){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID34_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==35){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID35_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==36){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID36_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==37){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID37_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==38){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID38_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==39){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID39_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==40){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID40_IN(BigDecimal.valueOf(Long.parseLong(s))  );}

	    	if (i==41){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID41_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==42){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID42_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==43){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID43_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==44){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID44_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==45){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID45_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==46){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID46_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==47){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID47_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==48){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID48_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==49){this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID49_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==50){
	    		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID50_IN(BigDecimal.valueOf(Long.parseLong(s))  );
	    		this.getRejectCourseChanges().refresh();
	    		i=0;
	    		initializeCourseChanges();
	    		needsUpdate = "N";
	    	}

	    }
	    if ("Y".equals(needsUpdate)){
	    	rejectCourseChanges = null;
	    	this.getRejectCourseChanges().refresh();
	    	initializeCourseChanges();
	    }
	    this.getCourseChangesListProvider2().setRowSelectedIds(null);
	    this.getCourseChangesListProvider2().refresh();

	    return null;
	}

	
	public void initializeCourseChanges(){
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID1_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID2_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID3_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID4_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID5_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID6_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID7_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID8_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID9_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID10_IN(BigDecimal.valueOf( 0));

		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID11_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID12_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID13_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID14_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID15_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID16_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID17_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID18_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID19_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID20_IN(BigDecimal.valueOf( 0));

		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID21_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID22_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID23_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID24_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID25_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID26_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID27_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID28_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID29_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID30_IN(BigDecimal.valueOf( 0));

		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID31_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID32_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID33_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID34_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID35_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID36_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID37_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID38_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID39_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID40_IN(BigDecimal.valueOf( 0));

		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID41_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID42_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID43_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID44_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID45_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID46_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID47_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID48_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID49_IN(BigDecimal.valueOf( 0));
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setCHANGE_ID50_IN(BigDecimal.valueOf( 0));

		
		this.getRejectCourseChanges().getParameters().getRejectCourseChanges().getRejectChanges().setUSER_IN(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
		}



	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectcoursechanges_wsd.RejectCourseChanges1 getRejectCourseChanges()  {
		if (rejectCourseChanges == null) {
		    rejectCourseChanges = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectcoursechanges_wsd.RejectCourseChanges1)resolveExpression("#{RejectCourseChanges}");
		}
	
	    resolveDataBinding(REJECTCOURSECHANGES_PROPERTY_BINDINGS, rejectCourseChanges, "rejectCourseChanges", false, false);
		return rejectCourseChanges;
	}



	/**
	 * Action Event Handler for the control with id='button'
	 */
	public String viewCoursedetailButtonaction() {
		deleteSessionDetails.clear();
		this.getCourseDetails.getParameters().getGetCoursesInput().setCRSE_ID_IN(PortalServlet.getCurrentRequest().getParameter("crseId"));
		this.getCourseDetails.getParameters().getGetCoursesInput().setSESSION_CODE_IN(PortalServlet.getCurrentRequest().getParameter("sessionCode"));
		this.getCourseDetails.refresh();
		courseLocked = "N";
		courseLockedByAnother = "N";
		courseLockMessage = "";
		lockButton_action();
		setWarnings("N");
		setOverrideWarnings(false);
		
		allCoursesViewed = "Y";

		for (int i=0; i<this.getGetCourses().getResult().getCoursesList().length  ; i++){
			caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourses_wsd.Courses course = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourses_wsd.Courses();
			course = this.getGetCourses().getResult().getCoursesList()[i];

			if (course != null && course.getCRSE_ID() != null && 
					(!courseIds.contains(course.getCRSE_ID()))  && 
					(!courseIds.contains(PortalServlet.getCurrentRequest().getParameter("crseId")))){
				courseIds = courseIds + "; "+course.getCRSE_ID();
			}

			if (course != null && course.getCRSE_ID() != null && (!courseIds.contains(course.getCRSE_ID()))){
				allCoursesViewed = "N";
			}
		}

		String courseChangeId = PortalServlet.getCurrentRequest().getParameter("courseChangeId");
		if (courseChangeId == null){
			courseChangeId = this.getSessionDetails.getParameters().getGetCoursesInput().getCOURSECHANGEID_IN();
		}

		if (this.getCourseDetails.getResult().getCourseDetails().getCRSE_SESSION_ID() == null){
			this.getSessionDetails.getParameters().getGetCoursesInput().setCOURSECHANGEID_IN(courseChangeId  );
			this.getSessionDetails.getParameters().getGetCoursesInput().setCRSESESSIONID_IN("-1");
		}
		else{
			this.getSessionDetails.getParameters().getGetCoursesInput().setCOURSECHANGEID_IN(courseChangeId );
			this.getSessionDetails.getParameters().getGetCoursesInput().setCRSESESSIONID_IN(this.getCourseDetails.getResult().getCourseDetails().getCRSE_SESSION_ID());
		}
		this.getSessionDetails.refresh();

		if (this.getCourseDetails.getResult().getCourseDetails().getCRSE_SESSION_ID() == null){
			this.getCourseTerms.getParameters().getGetCoursesInput().setCOURSECHANGEID_IN(courseChangeId  );
			this.getCourseTerms.getParameters().getGetCoursesInput().setCRSESESSIONID_IN("-1");
		}
		else{
			this.getCourseTerms.getParameters().getGetCoursesInput().setCOURSECHANGEID_IN(courseChangeId  );
			this.getCourseTerms.getParameters().getGetCoursesInput().setCRSESESSIONID_IN(this.getCourseDetails.getResult().getCourseDetails().getCRSE_SESSION_ID());
		}
		this.getCourseTerms.refresh();

		return null;
	}



	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getCoursesListProvider()  {
		if (coursesListProvider == null) {
		    coursesListProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{CoursesListProvider}");
		}
	
	    resolveDataBinding(COURSESLISTPROVIDER_PROPERTY_BINDINGS, coursesListProvider, "coursesListProvider", false, false);
		return coursesListProvider;
	}



	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcoursechanges_wsd.GetCourseChanges1 getGetCourseChanges()  {
		if (getCourseChanges == null) {
		    getCourseChanges = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcoursechanges_wsd.GetCourseChanges1)resolveExpression("#{GetCourseChanges}");
		}
	
	    resolveDataBinding(GETCOURSECHANGES_PROPERTY_BINDINGS, getCourseChanges, "getCourseChanges", false, false);
		return getCourseChanges;
	}

	public String getChangeCommited() {
		return changeCommited;
	}



	public void setChangeCommited(String changeCommited) {
		this.changeCommited = changeCommited;
	}

	/**
	 * Action Event Handler for the control with id='updateCourse'
	 */
	public String updateCourse_action() {
	    
	    return null;
	}



	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCampusInfoProvider()  {
		if (campusInfoProvider == null) {
		    campusInfoProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{CampusInfoProvider}");
		}
	
	    resolveDataBinding(CAMPUSINFOPROVIDER_PROPERTY_BINDINGS, campusInfoProvider, "campusInfoProvider", false, false);
		return campusInfoProvider;
	}



	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getQualTypesProvider()  {
		if (qualTypesProvider == null) {
		    qualTypesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{QualTypesProvider}");
		}
	
	    resolveDataBinding(QUALTYPESPROVIDER_PROPERTY_BINDINGS, qualTypesProvider, "qualTypesProvider", false, false);
		return qualTypesProvider;
	}



	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getCourseTermsProvider()  {
		if (courseTermsProvider == null) {
		    courseTermsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{CourseTermsProvider}");
		}
	
	    resolveDataBinding(COURSETERMSPROVIDER_PROPERTY_BINDINGS, courseTermsProvider, "courseTermsProvider", false, false);
		return courseTermsProvider;
	}



	/**
	 * Action Event Handler for the control with id='refreshsessionpanel'
	 */
	public String refreshsessionpanel_action() {
		
		for(int i=0;i<this.getGetSessionDetails().getResult().getSessionDetails().length;i++){
			this.getGetSessionDetails().getResult().getSessionDetails()[i].setSANDWICH_AMOUNT(this.getGetSessionDetails().getResult().getSessionDetails()[i].getSLC_SANDWICH_AMOUNT());
			this.getGetSessionDetails().getResult().getSessionDetails()[i].setVAR_AMOUNT(this.getGetSessionDetails().getResult().getSessionDetails()[i].getSLC_VAR_AMOUNT());
		}
	    return null;
	}

	public String refreshsessionpanel_action1() {
		
//		this is needed to refresh the panels on screen
	    return null;
	}



	public caf.war.STEPS_UI_Authorise_Termdates.AuthoriseTransation getAuthoriseTransation()  {
		if (authoriseTransation == null) {
		    authoriseTransation = (caf.war.STEPS_UI_Authorise_Termdates.AuthoriseTransation)resolveExpression("#{AuthoriseTransation}");
		}
	
	    resolveDataBinding(AUTHORISETRANSATION_PROPERTY_BINDINGS, authoriseTransation, "authoriseTransation", false, false);
		return authoriseTransation;
	}



	/**
	 * Action Event Handler for the control with id='applyCourseChanges'
	 */
	public String applyCourseChanges_action() {
	    
		//Validate Course Details.
		this.getAuthoriseTransation().setIsValid(true);
		this.getAuthoriseTransation().getValidationMessages().clear();
		UpdateValidateCourseDetails();
		
		if (this.getAuthoriseTransation().getValidationMessages().isEmpty()) {
			this.getAuthoriseTransation().setIsValid(true);
			
			populateCourseDetails();			
			this.getUpdateCourse().refresh();
			if ("true".equalsIgnoreCase( this.getUpdateCourse().getResult().getError_boolean())){
				this.getAuthoriseTransation().setIsValid(false);
				if (this.getUpdateCourse().getResult().getError_text().contains("cannot be deleted while it has students on it ")){
					this.getAuthoriseTransation().getValidationMessages().add("Course year cannot be deleted while it has students on it.");
				}
				else{
					this.getAuthoriseTransation().getValidationMessages().add("Changes may not tbe saved. Please check using the Maintain Institution screen.");
					this.getAuthoriseTransation().getValidationMessages().add(this.getUpdateCourse().getResult().getError_text());					
				}
				this.getValidationMessagesProvider().refresh();
			}
			else{
				deleteCourseTerms.clear(); 
				deleteSessionDetails.clear(); 

				viewCourseInfo_action();
				setOverrideWarnings(false);
				setWarnings("N");
				changeCommited = "Y"; 
			}
		} 
		else {
			this.getAuthoriseTransation().setIsValid(false);
			this.getValidationMessagesProvider().refresh();
		}
		lockButton_action();
	    return null;
	}

	public void populateCourseDetails(){

		caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.updateCourse updateCourse = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.updateCourse();
		caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.CourseDetails courseDetail = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.CourseDetails();
		int sessionSize = this.getSessionDetails.getResult().getSessionDetails().length + deleteSessionDetails.size();
		int termSize = this.getCourseTerms.getResult().getCourseTerms().length + deleteCourseTerms.size();
		caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.SessionDetails[] sessionDetails = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.SessionDetails[sessionSize];
		caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.CourseTerms[]  courseTerms = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.CourseTerms[termSize]; 
		
		
		courseDetail.setAPPROVED(this.getGetCourseDetails().getResult().getCourseDetails().getAPPROVED());
		courseDetail.setCRSE_CODE(this.getGetCourseDetails().getResult().getCourseDetails().getCRSE_CODE());
		courseDetail.setCRSE_ID(this.getGetCourseDetails().getResult().getCourseDetails().getCRSE_ID());
		courseDetail.setCRSE_NAME(this.getGetCourseDetails().getResult().getCourseDetails().getCRSE_NAME());
		courseDetail.setCRSE_SESSION_ID(this.getGetCourseDetails().getResult().getCourseDetails().getCRSE_SESSION_ID());
		courseDetail.setFEES_CAMPUS(this.getGetCourseDetails().getResult().getCourseDetails().getFEES_CAMPUS());
		courseDetail.setFEES_CAMPUS_NAME(this.getGetCourseDetails().getResult().getCourseDetails().getFEES_CAMPUS_NAME());
		courseDetail.setHEI_CRSE_CODE(this.getGetCourseDetails().getResult().getCourseDetails().getHEI_CRSE_CODE());
		courseDetail.setINST_CODE(this.getGetCourseDetails().getResult().getCourseDetails().getINST_CODE());
		courseDetail.setINST_NAME(this.getGetCourseDetails().getResult().getCourseDetails().getINST_NAME());
		courseDetail.setMAINT_CAMPUS(this.getGetCourseDetails().getResult().getCourseDetails().getMAINT_CAMPUS());
		courseDetail.setMAINT_CAMPUS_NAME(this.getGetCourseDetails().getResult().getCourseDetails().getMAINT_CAMPUS_NAME());
		courseDetail.setMAX_DURATION(this.getGetCourseDetails().getResult().getCourseDetails().getMAX_DURATION());
		courseDetail.setOLD_MAX_DURATION(this.getGetCourseDetails().getResult().getCourseDetails().getOLD_MAX_DURATION());
		courseDetail.setPAMS_COURSE("true".equalsIgnoreCase(this.getGetCourseDetails().getResult().getCourseDetails().getPAMS_COURSE()) ? "Y" : "N"   );
		courseDetail.setGRADUATE_APPRENTICE("true".equalsIgnoreCase(this.getGetCourseDetails().getResult().getCourseDetails().getGRADUATE_APPRENTICE())?"Y":"N");
		courseDetail.setQUAL_TYPE(this.getGetCourseDetails().getResult().getCourseDetails().getQUAL_TYPE());
		courseDetail.setRUK(this.getGetCourseDetails().getResult().getCourseDetails().getRUK());
		courseDetail.setSCHEME_TYPE(this.getGetCourseDetails().getResult().getCourseDetails().getSCHEME_TYPE());
		courseDetail.setSESSION_CODE(this.getGetCourseDetails().getResult().getCourseDetails().getSESSION_CODE());
		courseDetail.setSLC_COURSE_NAME(this.getGetCourseDetails().getResult().getCourseDetails().getSLC_COURSE_NAME());
		courseDetail.setSTUDENT_LIST(this.getGetCourseDetails().getResult().getCourseDetails().getSTUDENT_LIST());
		courseDetail.setSUBJECT_CAT_ID(this.getGetCourseDetails().getResult().getCourseDetails().getSUBJECT_CAT_ID());
		courseDetail.setSUBJECT_DESCRIPTION(this.getGetCourseDetails().getResult().getCourseDetails().getSUBJECT_DESCRIPTION());
		
		int deletedSess = 0;
		if (!deleteSessionDetails.isEmpty()){
			for (int i=0; i<deleteSessionDetails.size()  ; i++){
				caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.SessionDetails sessionDetail = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.SessionDetails();
				sessionDetail.setCRSE_YEAR_ID(deleteSessionDetails.get(i).getCRSE_YEAR_ID());
				sessionDetail.setDELETE_FLAG("Y");
				sessionDetails[i] = sessionDetail;
				deletedSess = deletedSess + 1;
			}

		}
		for (int i=0; i<this.getSessionDetails.getResult().getSessionDetails().length; i++){
			if (this.getSessionDetails.getResult().getSessionDetails()[i] != null){
				caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.SessionDetails sessionDetail = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.SessionDetails();
				sessionDetail.setCRSE_YEAR_ID(this.getSessionDetails.getResult().getSessionDetails()[i].getCRSE_YEAR_ID())  ;
				sessionDetail.setCRSE_YEAR_NO(this.getSessionDetails.getResult().getSessionDetails()[i].getCRSE_YEAR_NO());
				if ("JANUARY START".equalsIgnoreCase(this.getSessionDetails.getResult().getSessionDetails()[i].getCUTOFF_TYPE())){
					int sess = Integer.parseInt(this.getGetCourseDetails().getResult().getCourseDetails().getSESSION_CODE() );
					sess = sess + 1;
					sessionDetail.setCUTOFF_DATE("01/03/"+sess );
				}
				else if ("DEFAULT".equalsIgnoreCase(this.getSessionDetails.getResult().getSessionDetails()[i].getCUTOFF_TYPE())){
					sessionDetail.setCUTOFF_DATE("01/12/"+this.getGetCourseDetails().getResult().getCourseDetails().getSESSION_CODE());
				}
				else{
					sessionDetail.setCUTOFF_DATE(this.getSessionDetails.getResult().getSessionDetails()[i].getCUTOFF_DATE());				
				}
				sessionDetail.setCHANGE_TYPE(this.getSessionDetails.getResult().getSessionDetails()[i].getCHANGE_TYPE());
	
				if ("D".equalsIgnoreCase(sessionDetail.getCHANGE_TYPE())){
					sessionDetail.setDELETE_FLAG("Y");
				}
				sessionDetail.setCUTOFF_TYPE(this.getSessionDetails.getResult().getSessionDetails()[i].getCUTOFF_TYPE());
				sessionDetail.setDEFAULT_TERMS("true".equalsIgnoreCase(this.getSessionDetails.getResult().getSessionDetails()[i].getDEFAULT_TERMS()) ? "Y" : "N"  );
				sessionDetail.setEU_FLAG("true".equalsIgnoreCase(this.getSessionDetails.getResult().getSessionDetails()[i].getEU_FLAG()) ? "Y" : "N"  );
				sessionDetail.setHEI_CRSE_CODE(this.getSessionDetails.getResult().getSessionDetails()[i].getHEI_CRSE_CODE());
				sessionDetail.setSANDWICH_AMOUNT(this.getSessionDetails.getResult().getSessionDetails()[i].getSANDWICH_AMOUNT());
				sessionDetail.setSLC_SANDWICH_AMOUNT(this.getSessionDetails.getResult().getSessionDetails()[i].getSLC_SANDWICH_AMOUNT());
				sessionDetail.setSLC_VAR_AMOUNT(this.getSessionDetails.getResult().getSessionDetails()[i].getSLC_VAR_AMOUNT());
				sessionDetail.setSTUDENTS(this.getSessionDetails.getResult().getSessionDetails()[i].getSTUDENTS());
				sessionDetail.setSTUDY_ABROAD(this.getSessionDetails.getResult().getSessionDetails()[i].getSTUDY_ABROAD());
				sessionDetail.setVAR_AMOUNT(this.getSessionDetails.getResult().getSessionDetails()[i].getVAR_AMOUNT());
	
				sessionDetails[i+deletedSess] = sessionDetail;
			}
		}
		

		int deletedTerm = 0;
		if (!deleteCourseTerms.isEmpty()){
			for (int i=0; i<deleteCourseTerms.size()  ; i++){
				caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.CourseTerms courseTerm = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.CourseTerms();
				courseTerm.setCRSE_YEAR_ID(deleteCourseTerms.get(i).getCRSE_YEAR_ID());
				courseTerm.setTERM_NO(deleteCourseTerms.get(i).getTERM_NO());
				courseTerm.setDELETE_FLAG("Y");
				courseTerms[i] = courseTerm;
				deletedTerm = deletedTerm + 1;
			}

		}
		
		for (int i=0; i<this.getCourseTerms.getResult().getCourseTerms().length; i++){
			if (this.getCourseTerms.getResult().getCourseTerms()[i] != null){
				caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.CourseTerms courseTerm = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.CourseTerms();
				courseTerm.setCRSE_YEAR_ID(this.getCourseTerms.getResult().getCourseTerms()[i].getCRSE_YEAR_ID());
				courseTerm.setCRSE_YEAR_NO(this.getCourseTerms.getResult().getCourseTerms()[i].getCRSE_YEAR_NO());
				courseTerm.setDAYS(this.getCourseTerms.getResult().getCourseTerms()[i].getDAYS());
				courseTerm.setDELETE_FLAG(this.getCourseTerms.getResult().getCourseTerms()[i].getDELETE_FLAG());
				courseTerm.setEND_DATE(this.getCourseTerms.getResult().getCourseTerms()[i].getEND_DATE());
				courseTerm.setROWNUM(this.getCourseTerms.getResult().getCourseTerms()[i].getROWNUM());
				courseTerm.setSTART_DATE(this.getCourseTerms.getResult().getCourseTerms()[i].getSTART_DATE());
				courseTerm.setTERM_NO(this.getCourseTerms.getResult().getCourseTerms()[i].getTERM_NO());
				courseTerm.setCHANGE_TYPE(this.getCourseTerms.getResult().getCourseTerms()[i].getCHANGE_TYPE());
	
				if ("D".equalsIgnoreCase(courseTerm.getCHANGE_TYPE())){
					courseTerm.setDELETE_FLAG("Y");
				}
				courseTerms[i+deletedTerm] =  courseTerm;
			}
			
		}

		
		updateCourse.getUpdateCourseDetails().setUser_id_in(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
		updateCourse.getUpdateCourseDetails().setCourseDetails(courseDetail);
		updateCourse.getUpdateCourseDetails().setSessionDetails(sessionDetails);
		updateCourse.getUpdateCourseDetails().setCourseTerms(courseTerms);
		this.getUpdateCourse().getParameters().setUpdateCourse(updateCourse);
	}
	public void UpdateValidateCourseDetails(){
		
		if(this.getGetCourseDetails() == null ||
		   this.getGetCourseDetails().getResult() == null ||
		   this.getGetCourseDetails().getResult().getCourseDetails() == null ||
		   this.getGetCourseDetails().getResult().getCourseDetails().getCRSE_CODE() == null){
			this.getAuthoriseTransation().getValidationMessages().add("Course details cannot be Empty.");
			return; // this will exit from this procedure. If the course details are null, there is nothing to validate.
		}
		
		if(this.getGetCourseDetails().getResult().getCourseDetails().getCRSE_CODE().equalsIgnoreCase("")){this.getAuthoriseTransation().getValidationMessages().add("Course Code cannot be Empty.");}
		if(this.getGetCourseDetails().getResult().getCourseDetails().getCRSE_NAME().equalsIgnoreCase("")){this.getAuthoriseTransation().getValidationMessages().add("Course Name cannot be Empty.");}
//		if(this.getGetCourseDetails().getResult().getCourseDetails().getHEI_CRSE_CODE().equalsIgnoreCase("")){this.getAuthoriseTransation().getValidationMessages().add("Course HEI code cannot be Empty.");}
		if(this.getGetCourseDetails().getResult().getCourseDetails().getFEES_CAMPUS().equalsIgnoreCase("")){this.getAuthoriseTransation().getValidationMessages().add("Course Campus (Fees) cannot be Empty.");}
		if(this.getGetCourseDetails().getResult().getCourseDetails().getMAINT_CAMPUS().equalsIgnoreCase("")){this.getAuthoriseTransation().getValidationMessages().add("Course  Campus (Maint) cannot be Empty.");}
		if(this.getGetCourseDetails().getResult().getCourseDetails().getSCHEME_TYPE().equalsIgnoreCase("")){this.getAuthoriseTransation().getValidationMessages().add("Course Scheme Type cannot be Empty.");}
		if(this.getGetCourseDetails().getResult().getCourseDetails().getQUAL_TYPE().equalsIgnoreCase("")){this.getAuthoriseTransation().getValidationMessages().add("Course Qual Type cannot be Empty.");}
		if(this.getGetCourseDetails().getResult().getCourseDetails().getMAX_DURATION().equalsIgnoreCase("")){this.getAuthoriseTransation().getValidationMessages().add("Max Duration cannot be Empty.");}

		if((!this.getGetCourseDetails().getResult().getCourseDetails().getORIG_MAX_DURATION().equalsIgnoreCase(this.getGetCourseDetails().getResult().getCourseDetails().getMAX_DURATION())) &&
		   (this.getGetCourseDetails().getResult().getCourseDetails().getSTUDENT_LIST() != null && 
		   this.getGetCourseDetails().getResult().getCourseDetails().getSTUDENT_LIST() != "" && 
		   this.getGetCourseDetails().getResult().getCourseDetails().getSTUDENT_LIST() != null) &&
				(!this.getOverrideWarnings()) ){
			this.getAuthoriseTransation().getValidationMessages().add("Warning - Changing the Max Duration with students on the course will result in batch recalculation.");
		}
		
		lockButton_action();
		if ("Y".equalsIgnoreCase(this.getCourseLockedByAnother())){
 			this.getAuthoriseTransation().getValidationMessages().add("Course is locked by another. "+ this.getCourseLockMessage()+".");
 			unLockButton_action();
		}
		 
		 for(int i=0;i<this.getSessionDetailsProvider().getRowCount();i++){
			SessionDetails tmpSessionDetails = (SessionDetails) this.getSessionDetailsProvider().getArray()[i];
			
			
			if(tmpSessionDetails != null){
				int startCheck = i + 1;
				for(int j=startCheck; j<this.getSessionDetailsProvider().getRowCount(); j++){
	
					if (tmpSessionDetails.getCRSE_YEAR_NO() != null &&
						tmpSessionDetails.getCRSE_YEAR_NO().equalsIgnoreCase(((SessionDetails) this.getSessionDetailsProvider().getArray()[j]).getCRSE_YEAR_NO()	)){
			 			this.getAuthoriseTransation().getValidationMessages().add("Session has duplicate Year No for year "+ tmpSessionDetails.getCRSE_YEAR_NO()+".");
					}
				}
				if ("U".equalsIgnoreCase(this.getGetCourseDetails().getResult().getCourseDetails().getSCHEME_TYPE()) && !("JANUARY START".equalsIgnoreCase(tmpSessionDetails.getCUTOFF_TYPE()) || "DEFAULT".equalsIgnoreCase(tmpSessionDetails.getCUTOFF_TYPE())) ){
					if(null==tmpSessionDetails.getCUTOFF_DATE() || "".equalsIgnoreCase(tmpSessionDetails.getCUTOFF_DATE())){
			 			this.getAuthoriseTransation().getValidationMessages().add("Fee cut off date cannot be empty for Year "+ tmpSessionDetails.getCRSE_YEAR_NO()+".");
				 	}
				}
				if ("B".equalsIgnoreCase(this.getGetCourseDetails().getResult().getCourseDetails().getSCHEME_TYPE()) && !("JANUARY START".equalsIgnoreCase(tmpSessionDetails.getCUTOFF_TYPE()) || "DEFAULT".equalsIgnoreCase(tmpSessionDetails.getCUTOFF_TYPE())) ){
					int sess = Integer.parseInt(this.getGetCourseDetails().getResult().getCourseDetails().getSESSION_CODE() );				
					if( sess >= 2021 && (null==tmpSessionDetails.getCUTOFF_DATE() || "".equalsIgnoreCase(tmpSessionDetails.getCUTOFF_DATE()) ) ) {					
			 			this.getAuthoriseTransation().getValidationMessages().add("Fee cut off date cannot be empty for Year "+ tmpSessionDetails.getCRSE_YEAR_NO()+".");
				 	}					
				}				
			 	if(null==tmpSessionDetails.getCRSE_YEAR_NO()  || "".equalsIgnoreCase(tmpSessionDetails.getCRSE_YEAR_NO())){
		 			this.getAuthoriseTransation().getValidationMessages().add("Year no cannot be empty.");
			 	}	
			 	log("B.equalsIgnoreCase(this.getGetCourseDetails().getResult().getCourseDetails().getSCHEME_TYPE()) "+"B".equalsIgnoreCase(this.getGetCourseDetails().getResult().getCourseDetails().getSCHEME_TYPE()) );
			 	log("tmpSessionDetails.getHEI_CRSE_CODE()"+tmpSessionDetails.getHEI_CRSE_CODE()+"x");
			 	log("!this.getOverrideWarnings()"+!this.getOverrideWarnings());
			 	log("tmpSessionDetails.getEU_FLAG()"+tmpSessionDetails.getEU_FLAG());
			 	if ("B".equalsIgnoreCase(this.getGetCourseDetails().getResult().getCourseDetails().getSCHEME_TYPE()) &&
			 			(tmpSessionDetails.getHEI_CRSE_CODE() != null && tmpSessionDetails.getHEI_CRSE_CODE() != "" && tmpSessionDetails.getHEI_CRSE_CODE().length() > 0) && 
			 			(!this.getOverrideWarnings())	){
		 			this.getAuthoriseTransation().getValidationMessages().add("Warning - SLC COURSE CODE should not be entered for NMSB (Year "+ tmpSessionDetails.getCRSE_YEAR_NO()  +").");
		 			setWarnings("Y");
			 	}
			 	if ("true".equalsIgnoreCase(tmpSessionDetails.getEU_FLAG())  &&
			 			(tmpSessionDetails.getHEI_CRSE_CODE() != null && tmpSessionDetails.getHEI_CRSE_CODE() != "" && tmpSessionDetails.getHEI_CRSE_CODE().length() > 0) && 
			 			(!this.getOverrideWarnings())	){
		 			this.getAuthoriseTransation().getValidationMessages().add("Warning - SLC COURSE CODE should not be entered for EU course (Year "+ tmpSessionDetails.getCRSE_YEAR_NO()  +").");
		 			setWarnings("Y");
			 	}
			 	if ((!"true".equalsIgnoreCase(tmpSessionDetails.getEU_FLAG())) && 
			 			(!"B".equalsIgnoreCase(this.getGetCourseDetails().getResult().getCourseDetails().getSCHEME_TYPE()))  &&
			 			(tmpSessionDetails.getHEI_CRSE_CODE() == null || tmpSessionDetails.getHEI_CRSE_CODE() == "" || tmpSessionDetails.getHEI_CRSE_CODE().length() == 0)  && 
			 			(!this.getOverrideWarnings())	){
		 			this.getAuthoriseTransation().getValidationMessages().add("Warning - SLC COURSE CODE should be entered for all courses except NMSB and EU courses (Year "+ tmpSessionDetails.getCRSE_YEAR_NO()  +").");
		 			setWarnings("Y");
			 	}		
			 	String newHeiCrseCode = ((tmpSessionDetails.getHEI_CRSE_CODE() == null || tmpSessionDetails.getHEI_CRSE_CODE() == "" || tmpSessionDetails.getHEI_CRSE_CODE().length() == 0) ? "null" : tmpSessionDetails.getHEI_CRSE_CODE());
			 	String origHeiCrseCode = ((tmpSessionDetails.getORIG_HEI_CRSE_CODE() == null || tmpSessionDetails.getORIG_HEI_CRSE_CODE() == "" || tmpSessionDetails.getORIG_HEI_CRSE_CODE().length() == 0) ? "null" : tmpSessionDetails.getORIG_HEI_CRSE_CODE());
			
			 	try{
				 	if ((!newHeiCrseCode.equalsIgnoreCase(origHeiCrseCode) && 
				 			tmpSessionDetails.getSTUDENTS() != null &&
						 	tmpSessionDetails.getSTUDENTS() != "" &&
							tmpSessionDetails.getSTUDENTS().length() > 0 &&
				 			Integer.valueOf(tmpSessionDetails.getSTUDENTS()) > 0 &&
				 			(!this.getOverrideWarnings())	)){
						this.getAuthoriseTransation().getValidationMessages().add("Warning - Changing the SLC COURSE CODE with students on the course will result in batch recalculation.");
				 	}
			 	}
			 	catch( Exception e){log("Exception Caught Integer.valueOf(tmpSessionDetails.getSTUDENTS() **********************"+e.getMessage());
			 		
			 	}
		 	
			}

		 }
	 
		 
		 SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		 String dataMissing = "N";
		 daysInCourse = 0;
		 earliestStartDate = null;
		 latestEndDate = null;
		 String crse_yearNo = "0";
		 for(int i=0;i<this.getCourseTermsProvider().getRowCount();i++){
			 CourseTerms tmpCourseTerm = (CourseTerms) this.getCourseTermsProvider().getArray()[i];
			 if (tmpCourseTerm != null){
				 int startCheck = i + 1;
	
//				 for(int j=startCheck; j<this.getCourseTermsProvider().getRowCount(); j++){ 
//					if (tmpCourseTerm.getCRSE_YEAR_NO() != null &&
//						tmpCourseTerm.getTERM_NO() != null &&
//						tmpCourseTerm.getCRSE_YEAR_NO().equalsIgnoreCase(((CourseTerms) this.getCourseTermsProvider().getArray()[j]).getCRSE_YEAR_NO()) &&
//						tmpCourseTerm.getTERM_NO().equalsIgnoreCase(((CourseTerms) this.getCourseTermsProvider().getArray()[j]).getTERM_NO())){
//			 			this.getAuthoriseTransation().getValidationMessages().add("Term Dates has duplicate for year/term "+ tmpCourseTerm.getCRSE_YEAR_NO()+"/"+tmpCourseTerm.getTERM_NO()+".");
//					}
//				 }
				 dataMissing = "N";
				 if (null == tmpCourseTerm.getSTART_DATE() || "".equalsIgnoreCase(tmpCourseTerm.getSTART_DATE())){
			 			this.getAuthoriseTransation().getValidationMessages().add("Term Start Date cannot be empty for Year/Term "+ tmpCourseTerm.getCRSE_YEAR_NO() +"/" + tmpCourseTerm.getTERM_NO() +".");
			 			dataMissing = "Y";					 
				 }
				 if (null == tmpCourseTerm.getEND_DATE() || "".equalsIgnoreCase(tmpCourseTerm.getEND_DATE())){
			 			this.getAuthoriseTransation().getValidationMessages().add("Term End Date cannot be empty for Year/Term "+ tmpCourseTerm.getCRSE_YEAR_NO() +"/" + tmpCourseTerm.getTERM_NO() +".");
			 			dataMissing = "Y";				 					 
				 }
				 if (null == tmpCourseTerm.getTERM_NO() || "".equalsIgnoreCase(tmpCourseTerm.getTERM_NO())){
			 			this.getAuthoriseTransation().getValidationMessages().add("Term Dates Term No cannot be empty" +".");
			 			dataMissing = "Y";					 					 
				 }
				 if (null == tmpCourseTerm.getCRSE_YEAR_NO() || "".equalsIgnoreCase(tmpCourseTerm.getCRSE_YEAR_NO())){
			 			this.getAuthoriseTransation().getValidationMessages().add("Term Dates Year No cannot be empty " +".");
			 			dataMissing = "Y";					 					 
				 }
				 
				 if ("N".equalsIgnoreCase(dataMissing) ){
						try{	
							//start date is not prior to the end date
							if(formatter.parse(tmpCourseTerm.getSTART_DATE()).after(formatter.parse(tmpCourseTerm.getEND_DATE())) || 
							   formatter.parse(tmpCourseTerm.getSTART_DATE()).equals(formatter.parse(tmpCourseTerm.getEND_DATE())))
							{
					 			this.getAuthoriseTransation().getValidationMessages().add("Start Date must be prior to End Date for Year/Term "+ tmpCourseTerm.getCRSE_YEAR_NO() +"/" + tmpCourseTerm.getTERM_NO() +".");
							}
						 for(int j=startCheck; j<this.getCourseTermsProvider().getRowCount(); j++){ 
								if (tmpCourseTerm.getCRSE_YEAR_NO() != null &&
									tmpCourseTerm.getTERM_NO() != null &&
									tmpCourseTerm.getCRSE_YEAR_NO().equalsIgnoreCase(  ((CourseTerms) this.getCourseTermsProvider().getArray()[j]).getCRSE_YEAR_NO()  ) &&
									tmpCourseTerm.getTERM_NO().equalsIgnoreCase(((CourseTerms) this.getCourseTermsProvider().getArray()[j]).getTERM_NO())){
						 			this.getAuthoriseTransation().getValidationMessages().add("Term Dates has duplicate for year/term "+ tmpCourseTerm.getCRSE_YEAR_NO()+"/"+tmpCourseTerm.getTERM_NO()+".");
								}
								Integer currentTermPlusOne = Integer.parseInt(tmpCourseTerm.getTERM_NO());
								currentTermPlusOne = currentTermPlusOne + 1;
								Integer nextTerm = Integer.parseInt(((CourseTerms) this.getCourseTermsProvider().getArray()[j]).getTERM_NO());
		
								if (tmpCourseTerm.getCRSE_YEAR_NO() != null &&
										tmpCourseTerm.getTERM_NO() != null && 
										tmpCourseTerm.getCRSE_YEAR_NO().equalsIgnoreCase(((CourseTerms) this.getCourseTermsProvider().getArray()[j]).getCRSE_YEAR_NO() ) &&
										currentTermPlusOne == nextTerm &&
												(formatter.parse(((CourseTerms) this.getCourseTermsProvider().getArray()[j]).getSTART_DATE()).before(formatter.parse(tmpCourseTerm.getEND_DATE())) || 
														   formatter.parse( ((CourseTerms) this.getCourseTermsProvider().getArray()[j]).getSTART_DATE()).equals(formatter.parse(tmpCourseTerm.getEND_DATE())))
										){
						 			this.getAuthoriseTransation().getValidationMessages().add("End Date must be prior to Start Date of next term for Year/Term "+ tmpCourseTerm.getCRSE_YEAR_NO() +"/" + tmpCourseTerm.getTERM_NO() +".");
		
								}
						 }
						}
						catch(Exception e){log("Exception Caught **********************"+e.getMessage());
						}
							
					}
				 
				 
				 
				 if ("N".equalsIgnoreCase(dataMissing) && !this.getOverrideWarnings()){
						try{	

							if ("1".equalsIgnoreCase(tmpCourseTerm.getTERM_NO()) && formatter.parse(tmpCourseTerm.getSTART_DATE()).before(formatter.parse("01/08/"+this.getGetCourseDetails().getResult().getCourseDetails().getSESSION_CODE()))	 ){
					 			this.getAuthoriseTransation().getValidationMessages().add("Warning - Term 1 start date is before first of August for Year "+ tmpCourseTerm.getCRSE_YEAR_NO()  +".");
					 			setWarnings("Y");
							}
							

							if (!crse_yearNo.equals(tmpCourseTerm.getCRSE_YEAR_NO())   ){
								crse_yearNo = tmpCourseTerm.getCRSE_YEAR_NO();
								earliestStartDate = null;
								latestEndDate = null;
							}
							//add the amount of days to the year
							if (earliestStartDate == null){
								earliestStartDate = tmpCourseTerm.getSTART_DATE();
							}
							if (latestEndDate == null){
								latestEndDate = tmpCourseTerm.getEND_DATE();
							}
			//				log("earliestStartDate = "+earliestStartDate);
			//				log("latestEndDate"+latestEndDate);
							if (formatter.parse(tmpCourseTerm.getSTART_DATE()).before(formatter.parse(earliestStartDate))   ){
								earliestStartDate = tmpCourseTerm.getSTART_DATE();
							}
							if (formatter.parse(tmpCourseTerm.getEND_DATE()).after(formatter.parse(latestEndDate))   ){
								latestEndDate = tmpCourseTerm.getEND_DATE();
							}
			//				log("earliestStartDate = "+earliestStartDate);
			//				log("latestEndDate"+latestEndDate);

							long days = TimeUnit.DAYS.convert(formatter.parse(latestEndDate).getTime() -  formatter.parse(earliestStartDate).getTime(), TimeUnit.MILLISECONDS);
							Integer idays = (int) days + 1;
							daysInCourse = idays;
							 if ("N".equalsIgnoreCase(dataMissing) && !this.getOverrideWarnings()){
								 if (366 < daysInCourse && (!this.getAuthoriseTransation().getValidationMessages().toString().matches(".*Warning - Total term days are more than 366 for Year "+ tmpCourseTerm.getCRSE_YEAR_NO()+".*"))){
								 			this.getAuthoriseTransation().getValidationMessages().add("Warning - Total term days are more than 366 for Year "+ tmpCourseTerm.getCRSE_YEAR_NO()  +".");
								 			setWarnings("Y");
									}
 
							 }
			//				log("amount of days = "+daysInCourse);

						}
						catch(Exception e){log("Exception Caught **********************"+e.getStackTrace());//   .getMessage());
						}
							
					}
	
				 }
				 
			 }


			 
		 }
	


	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getValidationMessagesProvider()  {
		if (validationMessagesProvider == null) {
		    validationMessagesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ValidationMessagesProvider}");
		}
	
	    resolveDataBinding(VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, validationMessagesProvider, "validationMessagesProvider", false, false);
		return validationMessagesProvider;
	}



	/**
	 * Action Event Handler for the control with id='cleareValidation'
	 */
	public String cleareValidation_action() {
		this.getAuthoriseTransation().getValidationMessages().clear();
		this.getAuthoriseTransation().setIsValid(null);

	    
	    return null;
	}



	/**
	 * Action Event Handler for the control with id='deleteCourseYearbutton'
	 */
	public String deleteCourseYearbutton_action() {
		SessionDetails[] sessionDetails = new SessionDetails[this.getSessionDetails.getResult().getSessionDetails().length - 1];
		
		int sessionDetailsRow = 0;
		String courseYearNo  = PortalServlet.getCurrentRequest().getParameter("CourseYearNo");
		
		for (int i=0; i<this.getSessionDetails.getResult().getSessionDetails().length; i++){
			SessionDetails sess = new SessionDetails();
			sess = this.getSessionDetails.getResult().getSessionDetails()[i];
			
			if (courseYearNo.equalsIgnoreCase( sess.getCRSE_YEAR_NO())){
				sess.setDELETE_FLAG("Y");
				deleteSessionDetails.add(sess);
				deleteCourseTerms(sess);				
			}
			else{
				sessionDetails[sessionDetailsRow] = sess;
				sessionDetailsRow = sessionDetailsRow + 1;
			}

		}
		this.getSessionDetails.getResult().setSessionDetails(sessionDetails);
		
	//	this.getSessionDetailsProvider().refresh();
		
		this.getGetSessionDetails().getResult().setSessionDetails(sessionDetails);
		
	    return null;
	}

	public void deleteCourseTerms(SessionDetails sess) {
		int deleteCount = 0;
		for (int i=0; i<this.getCourseTerms.getResult().getCourseTerms().length; i++){
			CourseTerms courseTerm = new CourseTerms();
			courseTerm = this.getCourseTerms.getResult().getCourseTerms()[i];
			
			if (  courseTerm != null && courseTerm.getCRSE_YEAR_NO() != null && courseTerm.getCRSE_YEAR_NO().equalsIgnoreCase( sess.getCRSE_YEAR_NO())){
				deleteCount = deleteCount + 1;				
			}
		}

		CourseTerms[] courseTerms = new CourseTerms[this.getCourseTerms.getResult().getCourseTerms().length - deleteCount];

		int courseTermsRow = 0;
		String courseYearNo  = PortalServlet.getCurrentRequest().getParameter("CourseYearNo");
		
		for (int i=0; i<this.getCourseTerms.getResult().getCourseTerms().length; i++){
			CourseTerms courseTerm = new CourseTerms();
			courseTerm = this.getCourseTerms.getResult().getCourseTerms()[i];
			
			if (  courseTerm != null && courseTerm.getCRSE_YEAR_NO() != null && courseTerm.getCRSE_YEAR_NO().equalsIgnoreCase( sess.getCRSE_YEAR_NO())){
				courseTerm.setDELETE_FLAG("Y");
				deleteCourseTerms.add(courseTerm);
				
			}
			else{
				courseTerms[courseTermsRow] = courseTerm;
				courseTermsRow = courseTermsRow + 1;
			}

		}
		this.getCourseTerms.getResult().setCourseTerms(courseTerms);
		
	//	this.getSessionDetailsProvider().refresh();
		
		this.getGetCourseTerms().getResult().setCourseTerms(courseTerms);

	}

	/**
	 * Action Event Handler for the control with id='deleteCourseTermbutton'
	 */
	public String deleteCourseTermbutton_action() {
		CourseTerms[] courseTerms = new CourseTerms[this.getCourseTerms.getResult().getCourseTerms().length - 1];

		int courseTermsRow = 0;
		String courseYearNo  = PortalServlet.getCurrentRequest().getParameter("CourseYearNo");
		String termNo = PortalServlet.getCurrentRequest().getParameter("TermNo");
		
		for (int i=0; i<this.getCourseTerms.getResult().getCourseTerms().length; i++){
			CourseTerms courseTerm = new CourseTerms();
			courseTerm = this.getCourseTerms.getResult().getCourseTerms()[i];
			
			if (  courseTerm != null && courseTerm.getCRSE_YEAR_NO() != null && courseTerm.getCRSE_YEAR_NO().equalsIgnoreCase( courseYearNo) &&
					courseTerm.getTERM_NO() != null && courseTerm.getTERM_NO().equalsIgnoreCase( termNo) ){
				courseTerm.setDELETE_FLAG("Y");
				deleteCourseTerms.add(courseTerm);
				
			}
			else{
				courseTerms[courseTermsRow] = courseTerm;
				courseTermsRow = courseTermsRow + 1;
			}

		}
		this.getCourseTerms.getResult().setCourseTerms(courseTerms);
		
		this.getGetCourseTerms().getResult().setCourseTerms(courseTerms);
		return null;
	}



	/**
	 * Action Event Handler for the control with id='addCourseYearbutton'
	 */
	public String addCourseYearbutton_action() {
	    
	    //To find out Max Crse Year in DB. So new crse year can be set to +1. 
	    int max_crse_year=0;
	    for(int i=0;i<this.getGetSessionDetails().getResult().getSessionDetails().length;i++){
	    	if(max_crse_year < Integer.parseInt(this.getGetSessionDetails().getResult().getSessionDetails()[i].getCRSE_YEAR_NO())){
	    		max_crse_year=Integer.parseInt(this.getGetSessionDetails().getResult().getSessionDetails()[i].getCRSE_YEAR_NO());
	    	}
	    }
	    
	    
		SessionDetails[] sessionDetails = new SessionDetails[this.getSessionDetails.getResult().getSessionDetails().length + 1];
		SessionDetails newSessionDetails = new SessionDetails();
		newSessionDetails.setCRSE_YEAR_NO(Integer.toString(  max_crse_year + 1));
		newSessionDetails.setCUTOFF_TYPE(this.getGetSessionDetails().getResult().getSessionDetails()[0].getCUTOFF_TYPE());
		newSessionDetails.setCUTOFF_DATE(this.getGetSessionDetails().getResult().getSessionDetails()[0].getCUTOFF_DATE());
		newSessionDetails.setHEI_CRSE_CODE(this.getGetSessionDetails().getResult().getSessionDetails()[0].getHEI_CRSE_CODE());
		newSessionDetails.setADD_FLAG("Y");
		
		for(int i=0; i<this.getSessionDetails.getResult().getSessionDetails().length; i++){
			sessionDetails[i] = this.getGetSessionDetails().getResult().getSessionDetails()[i];
		}
		
		sessionDetails[this.getSessionDetails.getResult().getSessionDetails().length ] = newSessionDetails;
		this.getSessionDetails.getResult().setSessionDetails(sessionDetails);
		this.getGetSessionDetails().getResult().setSessionDetails(sessionDetails);
	    return null;
	}



	/**
	 * Action Event Handler for the control with id='addCourseTermbutton'
	 */
	public String addCourseTermbutton_action() {

	    //To find out Max Crse Year in DB. So new crse year can be set to +1. 
	    int max_crse_year=0;
	    for(int i=0;i<this.getGetCourseTerms().getResult().getCourseTerms().length;i++){
	    	if(max_crse_year < Integer.parseInt(this.getGetCourseTerms().getResult().getCourseTerms()[i].getCRSE_YEAR_NO())){
	    		max_crse_year=Integer.parseInt(this.getGetCourseTerms().getResult().getCourseTerms()[i].getCRSE_YEAR_NO());
	    	}
	    }
	    
		CourseTerms[]  courseTerms = new CourseTerms[this.getCourseTerms.getResult().getCourseTerms().length + 1]; 

		CourseTerms newCourseTerms = new CourseTerms();
		newCourseTerms.setROWNUM(Integer.toString(this.getCourseTerms.getResult().getCourseTerms().length + 1));
		newCourseTerms.setADD_FLAG("Y");
		
		courseTerms[0] = newCourseTerms;
		for(int i=0; i<this.getCourseTerms.getResult().getCourseTerms().length; i++){
			courseTerms[i + 1] = this.getGetCourseTerms().getResult().getCourseTerms()[i];
		}
		
		this.getCourseTerms.getResult().setCourseTerms(courseTerms);
		this.getGetCourseTerms().getResult().setCourseTerms(courseTerms);
		
	    return null;
	}



	/**
	 * Action Event Handler for the control with id='authButton'
	 */
	public String authButton_action() {
	    if ("Y".equalsIgnoreCase(changeCommited) ){
			String courseChangeId = PortalServlet.getCurrentRequest().getParameter("courseChangeId");
			if (courseChangeId == null){
				courseChangeId = this.getSessionDetails.getParameters().getGetCoursesInput().getCOURSECHANGEID_IN();
			}
			
			caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.authorisechange_wsd.authoriseChange authChange = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.authorisechange_wsd.authoriseChange();
			authChange.setCOURSECHANGEID_IN(courseChangeId);
			authChange.setUSER_ID_IN(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
			
			this.getAuthoriseChange().getParameters().setAuthoriseChange(authChange);
			
			this.getAuthoriseChange().refresh();
	//	    this.getCourseChangesListProvider2().refresh();


	    }
	    else {
 			this.getAuthoriseTransation().getValidationMessages().add("Cannot authorise change. It has not been applied yet.");
	    }
	    unLockButton_action();
		changeCommited = "N"; 

	    return null;
	}



	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.GetCampusInfo1 getGetCampusInfo()  {
		if (getCampusInfo == null) {
		    getCampusInfo = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.GetCampusInfo1)resolveExpression("#{GetCampusInfo}");
		}
	
	    resolveDataBinding(GETCAMPUSINFO_PROPERTY_BINDINGS, getCampusInfo, "getCampusInfo", false, false);
		return getCampusInfo;
	}



	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd.GetQualTypesInfo1 getGetQualTypesInfo()  {
		if (getQualTypesInfo == null) {
		    getQualTypesInfo = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_student.maintaininstitution.course.wsd.getqualtypesinfo_wsd.GetQualTypesInfo1)resolveExpression("#{GetQualTypesInfo}");
		}
	
	    resolveDataBinding(GETQUALTYPESINFO_PROPERTY_BINDINGS, getQualTypesInfo, "getQualTypesInfo", false, false);
		return getQualTypesInfo;
	}



	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.authorisechange_wsd.AuthoriseChange1 getAuthoriseChange()  {
		if (authoriseChange == null) {
		    authoriseChange = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.authorisechange_wsd.AuthoriseChange1)resolveExpression("#{AuthoriseChange}");
		}
	
	    resolveDataBinding(AUTHORISECHANGE_PROPERTY_BINDINGS, authoriseChange, "authoriseChange", false, false);
		return authoriseChange;
	}



	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourseterms_wsd.GetCourseTerms getGetCourseTerms()  {
		if (getCourseTerms == null) {
		    getCourseTerms = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourseterms_wsd.GetCourseTerms)resolveExpression("#{GetCourseTerms}");
		}
	
	    resolveDataBinding(GETCOURSETERMS_PROPERTY_BINDINGS, getCourseTerms, "getCourseTerms", false, false);
		return getCourseTerms;
	}



	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.UpdateCourse1 getUpdateCourse()  {
		if (updateCourse == null) {
		    updateCourse = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updatecourse_wsd.UpdateCourse1)resolveExpression("#{UpdateCourse}");
		}
	
	    resolveDataBinding(UPDATECOURSE_PROPERTY_BINDINGS, updateCourse, "updateCourse", false, false);
		return updateCourse;
	}



	public String getCourseLocked() {
		return courseLocked;
	}



	public void setCourseLocked(String courseLocked) {
		this.courseLocked = courseLocked;
	}



	public String getCourseLockMessage() {
		return courseLockMessage;
	}



	public void setCourseLockMessage(String courseLockMessage) {
		this.courseLockMessage = courseLockMessage;
	}



	/**
	 * Action Event Handler for the control with id='lockButton'
	 */
	public String lockButton_action() {
	    String crseId = PortalServlet.getCurrentRequest().getParameter("lockCrseId");
	    if (crseId == null && 
	        this.getGetCourseDetails() != null && 
	    	this.getGetCourseDetails().getResult() != null && 
	    	this.getGetCourseDetails().getResult().getCourseDetails() != null){
	    	crseId = this.getGetCourseDetails().getResult().getCourseDetails().getCRSE_ID();
	    }
	    if (crseId != null){
			this.getLockrecord().getParameters().getFs_lockrecord().setREFERENCE_ID_IN(crseId);
			this.getLockrecord().getParameters().getFs_lockrecord().setREFERENCE_TYPE_IN("COURSE");
			this.getLockrecord().getParameters().getFs_lockrecord().setUSERNAME_IN(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
			this.getLockrecord().refresh();
			
			if ("TRUE".equalsIgnoreCase(this.getLockrecord().getResult().getLOCKED_STATUS())){
				this.setCourseLocked("Y"); 
				this.setCourseLockedByAnother("N");
			}
			else{
				this.setCourseLocked("N"); 
			}
			if ("FAILED".equalsIgnoreCase(this.getLockrecord().getResult().getLOCKED_STATUS())){
				this.setCourseLockedByAnother("Y");
			}
			this.setCourseLockMessage(this.getLockrecord().getResult().getLOCKED_MESSAGE());
	    }

	    return null;
	}



	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.saas_utilities.generallock.service.lockrecord_wsd.Lockrecord getLockrecord()  {
		if (lockrecord == null) {
		    lockrecord = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.saas_utilities.generallock.service.lockrecord_wsd.Lockrecord)resolveExpression("#{lockrecord}");
		}
	
	    resolveDataBinding(LOCKRECORD_PROPERTY_BINDINGS, lockrecord, "lockrecord", false, false);
		return lockrecord;
	}



	/**
	 * Action Event Handler for the control with id='unLockButton'
	 */
	public String unLockButton_action() {
	    String crseId = PortalServlet.getCurrentRequest().getParameter("lockCrseId");
	    if (crseId == null && 
		        this.getGetCourseDetails() != null && 
		    	this.getGetCourseDetails().getResult() != null && 
		    	this.getGetCourseDetails().getResult().getCourseDetails() != null){
		    	crseId = this.getGetCourseDetails().getResult().getCourseDetails().getCRSE_ID();
		    }

	    if ("Y".equalsIgnoreCase(this.getCourseLockedByAnother())){
			this.getUnlockrecord().getParameters().getFs_unlockrecord().setREFERENCE_ID_IN(crseId);
//          ONLY SEND THE crse_id IF THE USER IS A SUPERUSER AND THIS COURSE IS LOCKED BY SOMEONE ELSE.	
	    }
			else{
			this.getUnlockrecord().getParameters().getFs_unlockrecord().setREFERENCE_ID_IN(null);
	    }
		this.getUnlockrecord().getParameters().getFs_unlockrecord().setREFERENCE_TYPE_IN("COURSE");
		this.getUnlockrecord().getParameters().getFs_unlockrecord().setUSERNAME_IN(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
		this.getUnlockrecord().refresh();
		
		if ("TRUE".equalsIgnoreCase(this.getUnlockrecord().getResult().getLOCKED_STATUS())){
			this.setCourseLocked("Y"); 
		}
		else{
			this.setCourseLocked("N"); 
			this.setCourseLockedByAnother("N");
		}
//		if ("FAILED".equalsIgnoreCase(this.getLockrecord().getResult().getLOCKED_STATUS())){
//			this.setCourseLockedByAnother("Y");
//		}

		
		this.setCourseLockMessage(this.getUnlockrecord().getResult().getLOCKED_MESSAGE());

	    return null;
	}



	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.Unlockrecord getUnlockrecord()  {
		if (unlockrecord == null) {
		    unlockrecord = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.Unlockrecord)resolveExpression("#{unlockrecord}");
		}
	
	    resolveDataBinding(UNLOCKRECORD_PROPERTY_BINDINGS, unlockrecord, "unlockrecord", false, false);
		return unlockrecord;
	}



	public String getCourseLockedByAnother() {
		return courseLockedByAnother;
	}



	public void setCourseLockedByAnother(String courseLockedByAnother) {
		this.courseLockedByAnother = courseLockedByAnother;
	}



	/**
	 * Action Event Handler for the control with id='cancelCoursebutton'
	 */
	public String cancelCoursebutton_action() {
	    if (!"Y".equalsIgnoreCase(this.getCourseLockedByAnother())){
	    	unLockButton_action();
	    }
		setOverrideWarnings(false);
		setWarnings("N");
		changeCommited = "N"; 
	    return null;
	}



	public String getAllCoursesViewed() {
		return allCoursesViewed;
	}



	public void setAllCoursesViewed(String allCoursesViewed) {
		this.allCoursesViewed = allCoursesViewed;
	}



	public String getCourseIds() {
		return courseIds;
	}



	public void setCourseIds(String courseIds) {
		this.courseIds = courseIds;
	}


	public String getWarnings() {
		return warnings;
	}



	public void setWarnings(String warnings) {
		this.warnings = warnings;
	}



	public Boolean getOverrideWarnings() {
		return overrideWarnings;
	}



	public void setOverrideWarnings(Boolean overrideWarnings) {
		this.overrideWarnings = overrideWarnings;
	}



	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourses_wsd.GetCourses getGetCourses()  {
		if (getCourses == null) {
		    getCourses = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcourses_wsd.GetCourses)resolveExpression("#{GetCourses}");
		}
	
	    resolveDataBinding(GETCOURSES_PROPERTY_BINDINGS, getCourses, "getCourses", false, false);
		return getCourses;
	}



	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcoursedetails_wsd.GetCourseDetails getGetCourseDetails()  {
		if (getCourseDetails == null) {
		    getCourseDetails = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getcoursedetails_wsd.GetCourseDetails)resolveExpression("#{GetCourseDetails}");
		}
	
	    resolveDataBinding(GETCOURSEDETAILS_PROPERTY_BINDINGS, getCourseDetails, "getCourseDetails", false, false);
		return getCourseDetails;
	}



	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessiondetails_wsd.GetSessionDetails getGetSessionDetails()  {
		if (getSessionDetails == null) {
		    getSessionDetails = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessiondetails_wsd.GetSessionDetails)resolveExpression("#{GetSessionDetails}");
		}
	
	    resolveDataBinding(GETSESSIONDETAILS_PROPERTY_BINDINGS, getSessionDetails, "getSessionDetails", false, false);
		return getSessionDetails;
	}



	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getSessionDetailsProvider()  {
		if (sessionDetailsProvider == null) {
		    sessionDetailsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{SessionDetailsProvider}");
		}
	
	    resolveDataBinding(SESSIONDETAILSPROVIDER_PROPERTY_BINDINGS, sessionDetailsProvider, "sessionDetailsProvider", false, false);
		return sessionDetailsProvider;
	}



	public com.webmethods.caf.faces.data.object.ELPropertyContentProvider getCourseDetailsProvider()  {
		if (courseDetailsProvider == null) {
		    courseDetailsProvider = (com.webmethods.caf.faces.data.object.ELPropertyContentProvider)resolveExpression("#{CourseDetailsProvider}");
		}
	
	    resolveDataBinding(COURSEDETAILSPROVIDER_PROPERTY_BINDINGS, courseDetailsProvider, "courseDetailsProvider", false, false);
		return courseDetailsProvider;
	}





	
}