/**
 * 
 */
package caf.war.STEPS_UI_TermDatesAudit.termdatesaudit;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;
import com.webmethods.sc.directory.DirectorySystemFactory;
import com.webmethods.sc.directory.IDirectoryPrincipal;
import com.webmethods.sc.directory.IDirectoryRole;
import com.webmethods.sc.directory.IDirectorySession;
import java.util.ArrayList;

/**
 * @author BSU-Dev
 *
 */

@ManagedBean(name = "TermDatesAuditDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "TermDatesAudit/default", beanType = BeanType.PAGE)
public class TermDatesAuditDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private static final String[][] VIEWS_PROPERTY_BINDINGS = new String[][] {
	};	
	private transient caf.war.STEPS_UI_TermDatesAudit.termdatesaudit.TermDatesAudit termDatesAudit = null;
	private transient caf.war.STEPS_UI_TermDatesAudit.termdatesaudit.TabInitialiser tabInitialiser = null;
	private static final String[][] TABINITIALISER_PROPERTY_BINDINGS = new String[][] {
	};	
	private transient caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd.ExecuteSearch_WSC executeSearch = null;
	private static final String[][] EXECUTESEARCH_PROPERTY_BINDINGS = new String[][] {
		{"#{executeSearch.authCredentials.authenticationMethod}", "1"},
		{"#{executeSearch.authCredentials.requiresAuth}", "true"},
		{"#{executeSearch.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{executeSearch.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{executeSearch.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.TermDatesAudit.WSD:executeSearch_WSD"},
	};
	
	public caf.war.STEPS_UI_TermDatesAudit.termdatesaudit.TermDatesAudit getTermDatesAudit()  {
		if (termDatesAudit == null) {
		    termDatesAudit = (caf.war.STEPS_UI_TermDatesAudit.termdatesaudit.TermDatesAudit)resolveExpression("#{TermDatesAudit}");
		}
		return termDatesAudit;
	}	
	
	public caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd.ExecuteSearch_WSC getExecuteSearch()  {
		if (executeSearch == null) {
		    executeSearch = (caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd.ExecuteSearch_WSC)resolveExpression("#{ExecuteSearch}");
		}
	
	    resolveDataBinding(EXECUTESEARCH_PROPERTY_BINDINGS, executeSearch, "executeSearch", false, false);
		return executeSearch;
	}

	public caf.war.STEPS_UI_TermDatesAudit.termdatesaudit.TabInitialiser getTabInitialiser()  {
		if (tabInitialiser == null) {
		    tabInitialiser = (caf.war.STEPS_UI_TermDatesAudit.termdatesaudit.TabInitialiser)resolveExpression("#{TabInitialiser}");
		}
	
	    resolveDataBinding(TABINITIALISER_PROPERTY_BINDINGS, tabInitialiser, "tabInitialiser", false, false);
		return tabInitialiser;
	}
	
	private java.lang.String displayedView;
	private java.util.ArrayList<String[]> views = null;
	
	/**
	 * Initialize page
	 */
	public String initialize() {
		//log("TermDatesAuditDefaultviewView - initialize");
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.resetSearchFields();
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;	
	}
	
	public java.lang.String getDisplayedView() {
		if (displayedView == null) {
			displayedView = getViews().get(0)[0];
		}
		return displayedView;
	}

	public void setDisplayedView(java.lang.String displayedView) {
		this.displayedView = displayedView;
	}	

	private boolean hasFinanceRole() {
		IDirectorySession ids = DirectorySystemFactory.getDirectorySystem().createSession();
		IDirectoryPrincipal user = ids.lookupPrincipalByName(this.getFacesContext().getExternalContext().getUserPrincipal().getName(), IDirectoryPrincipal.TYPE_USER);
		ArrayList<IDirectoryRole> roles = (ArrayList<IDirectoryRole>)ids.getRoleMembership(user.getID());
		ArrayList<String> rolenames = new ArrayList<String>();
		
		if (!roles.isEmpty()) {
			for (IDirectoryRole role : roles) {
				rolenames.add(role.getName());
			}			
			if (rolenames.contains("STEPSFinRole") || rolenames.contains("STEPSTermDatesFinEditAll")) {
				return true;
			}
		}		
		return false;
	}
	
	public java.util.ArrayList<String[]> getViews()  {
		if (views == null) {
			views = new java.util.ArrayList<String[]>();
			views.add(new String[] { "/TermDatesAudit/InstitutionResults.view", "Institution" });
			views.add(new String[] { "/TermDatesAudit/InstitutionTermResults.view", "Institution Terms" });
			views.add(new String[] { "/TermDatesAudit/CampusResults.view", "Campus" });
			if (hasFinanceRole()) {
				views.add(new String[] { "/TermDatesAudit/FinanceResults.view", "Finance" });
			}
			views.add(new String[] { "/TermDatesAudit/CourseResults.view", "Course" });
			views.add(new String[] { "/TermDatesAudit/CourseSessionResults.view", "Course Session" });
			views.add(new String[] { "/TermDatesAudit/CourseYearResults.view", "Course Year" });
			views.add(new String[] { "/TermDatesAudit/CourseTermResults.view", "Course Term" });			
		}
		resolveDataBinding(VIEWS_PROPERTY_BINDINGS, views, "views", false, false);
		return views;
	}	
	
	/**
	 * Initialises the Tab Status flags which are used to ensure each tabs results are displayed from the first page
	 */
	private void resetTabViews() {		
		this.getTabInitialiser().resetTabs();
	}
	
	/**
	 * Action Event Handler for the control with id='executeSearchButton'
	 */
	public String executeSearchButton_action() {
		//log("executeSearchButton_action");
	    this.getExecuteSearch().refresh();
	    this.resetTabViews();
	    return null;
	}
	
	/**
	 * Reset all search fields
	 */
	private void resetSearchFields() {
		//log("resetSearchFields");
	    this.getExecuteSearch().getParameters().getExecuteSearch().getSearchCriteria().setAction("");
	    this.getExecuteSearch().getParameters().getExecuteSearch().getSearchCriteria().setCrseCode("");
	    this.getExecuteSearch().getParameters().getExecuteSearch().getSearchCriteria().setDateFrom("");
	    this.getExecuteSearch().getParameters().getExecuteSearch().getSearchCriteria().setDateTo("");
	    this.getExecuteSearch().getParameters().getExecuteSearch().getSearchCriteria().setInstCode("");
	    this.getExecuteSearch().getParameters().getExecuteSearch().getSearchCriteria().setUsername("");	    
	    this.getExecuteSearch().getResult().getSearchCriteriaValidation().setMatchedInstitutionName("Institution Name");		
	    this.getExecuteSearch().getResult().getSearchCriteriaValidation().setMatchedCourseName("Course Name");		
	    this.getExecuteSearch().getResult().getSearchCriteriaValidation().setMatchedEmployeeName("Employee Name");
	    this.getExecuteSearch().getResult().getSearchCriteriaValidation().setSearchCriteriaValidationMsg("");
	    this.getExecuteSearch().getResult().getSearchResults().setCampusResults(null);
	    this.getExecuteSearch().getResult().getSearchResults().setCourseResults(null);
	    this.getExecuteSearch().getResult().getSearchResults().setCourseSessionResults(null);
	    this.getExecuteSearch().getResult().getSearchResults().setCourseTermResults(null);
	    this.getExecuteSearch().getResult().getSearchResults().setCourseYearResults(null);
	    this.getExecuteSearch().getResult().getSearchResults().setFinanceResults(null);
	    this.getExecuteSearch().getResult().getSearchResults().setInstitutionResults(null);
	    this.getExecuteSearch().getResult().getSearchResults().setInstitutionTermResults(null);	    
	    this.resetTabViews();
	}
		
	/**
	 * Action Event Handler for the control with id='clearSearchButton'
	 */
	public String clearSearchButton_action() {
		//log("clearSearchButton_action");		
		this.resetSearchFields();
		this.setDisplayedView("/TermDatesAudit/InstitutionResults.view");
		return null;
	}

}