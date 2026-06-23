/**
 * 
 */
package caf.war.STEPS_UI_Authorise_Termdates.authorise_termdate;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;

import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.portal.framework.impl.PortalServlet;

import caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_student.maintaininstitution.inst.wsd.searchinstitute_wsd.Inst;

import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author BSU-dev
 *
 */

@ManagedBean(name = "Authorise_TermdateDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Authorise_Termdate/default", beanType = BeanType.PAGE)
public class Authorise_TermdateDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private transient caf.war.STEPS_UI_Authorise_Termdates.authorise_termdate.Authorise_Termdate authorise_Termdate = null;
	private java.lang.String displayedView;
	private java.util.ArrayList<String[]> views = null;
	private static final String[][] VIEWS_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessionlist_wsd.GetSessionList_WSC getSessionList = null;
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider sessionListProvider = null;
	private static final String[][] SESSIONLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{sessionListProvider.rowVariable}", "sessionList"},
		{"#{sessionListProvider.valueBinding}", "#{sessionList.value}"},
		{"#{sessionListProvider.labelBinding}", "#{sessionList.label}"},
		{"#{sessionListProvider.array}", "#{Authorise_TermdateDefaultviewView.getSessionList.result.sessionList}"},
	};
	private java.lang.String currentSession;
	private static final String[][] GETSESSIONLIST_PROPERTY_BINDINGS = new String[][] {
		{"#{getSessionList.authCredentials.authenticationMethod}", "1"},
		{"#{getSessionList.authCredentials.requiresAuth}", "true"},
		{"#{getSessionList.autoRefresh}", "true"},
		{"#{getSessionList.needRefresh}", "true"},
		{"#{getSessionList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:getSessionList_WSD"},
		{"#{getSessionList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getSessionList.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.Status status = null;
	private static final String[][] STATUS_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.ChangeType changeType = null;
	private static final String[][] CHANGETYPE_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.ChangeGroup changeGroup = null;
	private static final String[][] CHANGEGROUP_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String changeGroupSelected;
	private transient caf.war.STEPS_UI_Authorise_Termdates.SearchSelection searchSelection = null;
	private static final String[][] SEARCHSELECTION_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String searchInstName;
	private java.lang.String searchInstCode;
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_student.maintaininstitution.inst.wsd.searchinstitute_wsd.SearchInstitute1 searchInstitute = null;
	private static final String[][] SEARCHINSTITUTE_PROPERTY_BINDINGS = new String[][] {
		{"#{searchInstitute.authCredentials.authenticationMethod}", "1"},
		{"#{searchInstitute.authCredentials.requiresAuth}", "true"},
		{"#{searchInstitute.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{searchInstitute.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{searchInstitute.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:searchInstitute_WSD"},
	};
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider instListProvider = null;
	private static final String[][] INSTLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{InstListProvider.rowType}", "caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_student.maintaininstitution.inst.wsd.searchinstitute_wsd.Inst"},
		{"#{InstListProvider.rowVariable}", "instList"},
		{"#{InstListProvider.array}", "#{Authorise_TermdateDefaultviewView.searchInstitute.result.instList}"},
	};
	private java.lang.String viewInstSearchResults;
	private java.lang.Boolean instpopulated;
	private java.lang.String searchHEIInstCode;
	private java.lang.String viewHEIInstSearchResults;
	private java.lang.String maxSearchResults;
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
		this.setViewInstSearchResults("false");
		this.setViewHEIInstSearchResults("false");
		this.setMaxSearchResults("100");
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
		if (this.getGetSessionList() == null){
			this.getGetSessionList().refresh();			
		}
		if (   this.getChangeGroupSelected() == null){
			
			this.setChangeGroupSelected("latestchangesonly");
			
		}
	
	}
	
	public caf.war.STEPS_UI_Authorise_Termdates.authorise_termdate.Authorise_Termdate getAuthorise_Termdate()  {
		if (authorise_Termdate == null) {
		    authorise_Termdate = (caf.war.STEPS_UI_Authorise_Termdates.authorise_termdate.Authorise_Termdate)resolveExpression("#{Authorise_Termdate}");
		}
		return authorise_Termdate;
	}
	
	public java.lang.String getDisplayedView()  {
		
		if (displayedView == null) {
			displayedView = getViews().get(0)[0];
		}
		return displayedView;
	}



	public void setDisplayedView(java.lang.String displayedView)  {
		this.displayedView = displayedView;
	}



	public java.util.ArrayList<String[]> getViews()  {
		if (views == null) {
			views = new java.util.ArrayList<String[]>();
			views.add(new String[] { "/Authorise_Termdate/Institute.view", "Institution" });
			views.add(new String[] { "/Authorise_Termdate/Courses.view", "Courses" });
			views.add(new String[] { "/Authorise_Termdate/Terms.view", "Course Terms" });
			views.add(new String[] { "/Authorise_Termdate/InstTerms.view", "Institution Terms" });
		}

		resolveDataBinding(VIEWS_PROPERTY_BINDINGS, views, "views", false, false);
		return views;
	}

	

	public void setViews(java.util.ArrayList<String[]> views)  {
		this.views = views;
	}
	
	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessionlist_wsd.GetSessionList_WSC getGetSessionList()  {
		if (getSessionList == null) {
		    getSessionList = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getsessionlist_wsd.GetSessionList_WSC)resolveExpression("#{GetSessionList}");
		}
	
	    resolveDataBinding(GETSESSIONLIST_PROPERTY_BINDINGS, getSessionList, "getSessionList", false, false);
		return getSessionList;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getSessionListProvider()  {
		if (sessionListProvider == null) {
		    sessionListProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{SessionListProvider}");
		}
	
	    resolveDataBinding(SESSIONLISTPROVIDER_PROPERTY_BINDINGS, sessionListProvider, "sessionListProvider", false, false);
		return sessionListProvider;
	}

	public java.lang.String getCurrentSession()  {
		
		return currentSession;
	}

	public void setCurrentSession(java.lang.String currentSession)  {
		this.currentSession = currentSession;
	}

	public caf.war.STEPS_UI_Authorise_Termdates.Status getStatus()  {
		if (status == null) {
		    status = (caf.war.STEPS_UI_Authorise_Termdates.Status)resolveExpression("#{Status}");
		}
	
	    resolveDataBinding(STATUS_PROPERTY_BINDINGS, status, "status", false, false);
		return status;
	}

	/**
	 * Action Event Handler for the control with id='SearchButton'
	 */
	public String SearchButton_action() {
	//	this.setViewSearchResult("true");

	    this.getSearchSelection().initialiseSelection();
	    if ("true".equals(this.getStatus().getStatusNew())){
		    this.getSearchSelection().setStatusNew("NEW");	    	
	    }
	    if ("true".equals(this.getStatus().getStatusAuthorised())){
		    this.getSearchSelection().setStatusAuthorised("AUTHORISED");	    	
	    }
	    if ("true".equals(this.getStatus().getStatusRejected())){
		    this.getSearchSelection().setStatusRejected("REJECTED");	    	
	    }
	    
	    this.getSearchSelection().setCurrentSession(this.getCurrentSession());
	    
	    if ("true".equals(this.getChangeType().getChangeTypeInserted())){
		    this.getSearchSelection().setChangeTypeInserted("I");	    	
	    }
	    if ("true".equals(this.getChangeType().getChangeTypeDeleted())){
		    this.getSearchSelection().setChangeTypeDeleted("D");	    	
	    }
	    if ("true".equals(this.getChangeType().getChangeTypeUpdated())){
		    this.getSearchSelection().setChangeTypeUpdated("U");	    	
	    }
	    if ("allchanges".equals(this.getChangeGroupSelected())){
	    	this.getSearchSelection().setAllChanges("TRUE");
	    }
	    if ("allbatchchanges".equals(this.getChangeGroupSelected())){
	    	this.getSearchSelection().setAllBatchChanges("TRUE");
	    }
	    if ("stepschangesonly".equals(this.getChangeGroupSelected())){
	    	this.getSearchSelection().setStepsChangesOnly("TRUE");
	    }
	    if ("latestchangesonly".equals(this.getChangeGroupSelected())){
	    	this.getSearchSelection().setLatestChangesOnly("TRUE");
	    }
	    this.getSearchSelection().setHeiInstCode(this.getSearchHEIInstCode());
	    this.getSearchSelection().setInstCode(this.getSearchInstCode());
	   	this.getSearchSelection().setMaxSearchResults(this.getMaxSearchResults());

	   	FacesContext context = FacesContext.getCurrentInstance();
	   	Authorise_TermdateCoursesView courseBean = context.getApplication().evaluateExpressionGet(context, "#{Authorise_TermdateCoursesView}", Authorise_TermdateCoursesView.class);
	   	if (courseBean != null){
	   		courseBean.getCourseChangesListProvider2().setRowSelectedIds(null);
	   	}
	   	Authorise_TermdateTermsView termBean = context.getApplication().evaluateExpressionGet(context, "#{Authorise_TermdateTermsView}", Authorise_TermdateTermsView.class);
	   	if (termBean != null){
	   		termBean.getTermChangesListProvider2().setRowSelectedIds(null);
	   	}
	   	Authorise_TermdateInstTermView instTermBean = context.getApplication().evaluateExpressionGet(context, "#{Authorise_TermdateInstTermView}", Authorise_TermdateInstTermView.class);	
	   	if (instTermBean != null){
	   		instTermBean.getInstTermChangesListProvider().setRowSelectedIds(null);
	   	}
	   	Authorise_TermdateInstituteView instBean = context.getApplication().evaluateExpressionGet(context, "#{Authorise_TermdateInstituteView}", Authorise_TermdateInstituteView.class);	
	   	if (instBean != null){
	   		instBean.getInstChangesListProvider2().setRowSelectedIds(null);
	   	}

	   	return null;
	}

	public caf.war.STEPS_UI_Authorise_Termdates.ChangeType getChangeType()  {
		if (changeType == null) {
		    changeType = (caf.war.STEPS_UI_Authorise_Termdates.ChangeType)resolveExpression("#{ChangeType}");
		}
	
	    resolveDataBinding(CHANGETYPE_PROPERTY_BINDINGS, changeType, "changeType", false, false);
		return changeType;
	}

	public caf.war.STEPS_UI_Authorise_Termdates.ChangeGroup getChangeGroup()  {
		if (changeGroup == null) {
		    changeGroup = (caf.war.STEPS_UI_Authorise_Termdates.ChangeGroup)resolveExpression("#{ChangeGroup}");
		}
	
	    resolveDataBinding(CHANGEGROUP_PROPERTY_BINDINGS, changeGroup, "changeGroup", false, false);
		return changeGroup;
	}

	public java.lang.String getChangeGroupSelected()  {
		
		return changeGroupSelected;
	}

	public void setChangeGroupSelected(java.lang.String changeGroupSelected)  {
		this.changeGroupSelected = changeGroupSelected;
	}

	public caf.war.STEPS_UI_Authorise_Termdates.SearchSelection getSearchSelection()  {
		if (searchSelection == null) {
		    searchSelection = (caf.war.STEPS_UI_Authorise_Termdates.SearchSelection)resolveExpression("#{SearchSelection}");
		}
	
	    resolveDataBinding(SEARCHSELECTION_PROPERTY_BINDINGS, searchSelection, "searchSelection", false, false);
		return searchSelection;
	}

	public java.lang.String getSearchInstName()  {
		
		return searchInstName;
	}

	public void setSearchInstName(java.lang.String searchInstName)  {
		this.searchInstName = searchInstName;
	}

	public java.lang.String getSearchInstCode()  {
		
		return searchInstCode;
	}

	public void setSearchInstCode(java.lang.String searchInstCode)  {
		this.searchInstCode = searchInstCode;
	}

	/**
	 * Action Event Handler for the control with id='ClearInstButton'
	 */
	public String ClearInstButton_action() {
	    // TODO: perform your action logic here
	    this.setSearchInstCode("");   
	    this.setSearchInstName("");
	    this.setViewInstSearchResults("false");
	    this.setViewHEIInstSearchResults("false");
	    this.setSearchHEIInstCode("");
	    return null;
	}

	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_student.maintaininstitution.inst.wsd.searchinstitute_wsd.SearchInstitute1 getSearchInstitute()  {
		if (searchInstitute == null) {
		    searchInstitute = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_student.maintaininstitution.inst.wsd.searchinstitute_wsd.SearchInstitute1)resolveExpression("#{SearchInstitute}");
		}
	
	    resolveDataBinding(SEARCHINSTITUTE_PROPERTY_BINDINGS, searchInstitute, "searchInstitute", false, false);
		return searchInstitute;
	}

	/**
	 * Action Event Handler for the control with id='SearchInstButton1'
	 */

	public String SearchInstButton1_action() {
//		this.getSearchSelection().setCurrentSession("");
		
		//Set NULL values to empty String.		
		if(this.getSearchInstCode()==null){
			this.setSearchInstCode("");
		}
		if(this.getSearchInstName()==null){
			this.setSearchInstName("");
		}
		if (this.getSearchInstCode()==null){
			this.setSearchHEIInstCode("");
		}
		
		this.getSearchInstitute().getParameters().getSearchInstitute().setInstCode_in(this.getSearchInstCode());
		this.getSearchInstitute().getParameters().getSearchInstitute().setInstName_in(this.getSearchInstName());
		
		this.getSearchInstitute().refresh();

		if(this.getInstListProvider().getArray().length==1)
		{
			Inst[] instList = this.getSearchInstitute().getResult().getInstList();

			// Check there are award objects returned
			boolean instExist = (instList != null && instList.length > 0);
			// Check the objects are not empty placeholders
			this.setInstpopulated( instExist && instList[0] != null && instList[0].getInstCode() != null && instList[0].getInstCode().length() > 0 ); 
	
			if (instExist && getInstpopulated()) {
				for (Inst inst : instList) {
					this.setSearchInstCode(inst.getInstCode());
					this.setSearchInstName(inst.getInstName());
					this.setSearchHEIInstCode(inst.getHeiInstCode());
				}
			}
			this.setViewInstSearchResults("false");
			this.setViewHEIInstSearchResults("true");
		} else if(this.getInstListProvider().getArray().length>1)
		{
			this.setViewInstSearchResults("true");
			this.setViewHEIInstSearchResults("false");
		}
	    return null;
	    }

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getInstListProvider()  {
		if (instListProvider == null) {
		    instListProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{InstListProvider}");
		}
	
	    resolveDataBinding(INSTLISTPROVIDER_PROPERTY_BINDINGS, instListProvider, "instListProvider", false, false);
		return instListProvider;
	}

	public java.lang.String getViewInstSearchResults()  {
		
		return viewInstSearchResults;
	}

	public void setViewInstSearchResults(java.lang.String viewInstSearchResults)  {
		this.viewInstSearchResults = viewInstSearchResults;
	}

	public java.lang.Boolean getInstpopulated()  {
		
		return instpopulated;
	}

	public void setInstpopulated(java.lang.Boolean instpopulated)  {
		this.instpopulated = instpopulated;
	}

	public java.lang.String getSearchHEIInstCode()  {
		
		return searchHEIInstCode;
	}

	public void setSearchHEIInstCode(java.lang.String searchHEIInstCode)  {
		this.searchHEIInstCode = searchHEIInstCode;
	}

	public java.lang.String getViewHEIInstSearchResults()  {
		
		return viewHEIInstSearchResults;
	}

	public void setViewHEIInstSearchResults(java.lang.String viewHEIInstSearchResults)  {
		this.viewHEIInstSearchResults = viewHEIInstSearchResults;
	}

	/**
	 * Action Event Handler for the control with id='viewInstButton'
	 */
	public String viewInstButton_action() {

		Inst currentInst = (Inst) this.getInstListProvider().getCurrentRow();
		this.setSearchInstCode(currentInst.getInstCode());
		this.setSearchInstName(currentInst.getInstName());
		this.setSearchHEIInstCode(currentInst.getHeiInstCode());
		this.setViewInstSearchResults("false");
		this.setViewHEIInstSearchResults("true");	    
		return null;
	}
	
	public String getInstCodeParameter(){
		return PortalServlet.getCurrentRequest().getParameter("InstCodeParameter");
	}

	public java.lang.String getMaxSearchResults()  {
		
		return maxSearchResults;
	}

	public void setMaxSearchResults(java.lang.String maxSearchResults)  {
		this.maxSearchResults = maxSearchResults;
	}

	/**
	 * Action Event Handler for the control with id='refreshSessionHidden'
	 */
	public String refreshSessionHidden_action() {
	    // TODO: perform your action logic here
	    
	    return null;
	}


	
}