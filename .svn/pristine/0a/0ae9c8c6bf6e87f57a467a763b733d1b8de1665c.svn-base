package caf.war.STEPS_UI_TermDatesAudit.termdatesaudit;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;


@ManagedBean(name = "CourseTermResultsView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "TermDatesAudit/CourseTermResults", beanType = BeanType.PAGE)
public class CourseTermResultsView  extends   com.webmethods.caf.faces.bean.BasePortletPageBean {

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
	private transient caf.war.STEPS_UI_TermDatesAudit.termdatesaudit.TermDatesAudit termDatesAudit = null;
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider courseTermResultsProvider = null;
	private static final String[][] COURSETERMRESULTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{CourseTermResultsProvider.rowType}", "caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd.SearchResult"},
		{"#{CourseTermResultsProvider.rowVariable}", "courseTermResult"},
		{"#{CourseTermResultsProvider.array}", "#{TermDatesAuditDefaultviewView.executeSearch.result.searchResults.courseTermResults}"},
	};
	private transient caf.war.STEPS_UI_TermDatesAudit.termdatesaudit.TabInitialiser tabInitialiser = null;
	private static final String[][] TABINITIALISER_PROPERTY_BINDINGS = new String[][] {
	};
	
	public caf.war.STEPS_UI_TermDatesAudit.termdatesaudit.TermDatesAudit getTermDatesAudit()  {
		if (termDatesAudit == null) {
		    termDatesAudit = (caf.war.STEPS_UI_TermDatesAudit.termdatesaudit.TermDatesAudit)resolveExpression("#{TermDatesAudit}");
		}
		return termDatesAudit;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getCourseTermResultsProvider()  {
		if (courseTermResultsProvider == null) {
		    courseTermResultsProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{CourseTermResultsProvider}");
		}
	
	    resolveDataBinding(COURSETERMRESULTSPROVIDER_PROPERTY_BINDINGS, courseTermResultsProvider, "courseTermResultsProvider", false, false);
		return courseTermResultsProvider;
	}
	
	public caf.war.STEPS_UI_TermDatesAudit.termdatesaudit.TabInitialiser getTabInitialiser()  {
		if (tabInitialiser == null) {
		    tabInitialiser = (caf.war.STEPS_UI_TermDatesAudit.termdatesaudit.TabInitialiser)resolveExpression("#{TabInitialiser}");
		}
	
	    resolveDataBinding(TABINITIALISER_PROPERTY_BINDINGS, tabInitialiser, "tabInitialiser", false, false);
		return tabInitialiser;
	}
		
	/**
	 * Initialize page
	 */
	public String initialize() {
		//log("CourseTermResultsView - initialize");
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;	
	}

	@Override
	protected void beforeRenderResponse() {		
		//log("CourseTermResultsView - beforeRenderResponse");
		if (this.getTabInitialiser().isResetTabCourseTermResults() == true) {
			this.getCourseTermResultsTable().setFirst(0);
			this.getTabInitialiser().setResetTabCourseTermResults(false);
		}
		super.beforeRenderResponse();		
	}
	
	/**
	 * Getter method for the control with id='courseTermResultsForm:courseTermResultsTable'
	 */
	public com.webmethods.caf.faces.component.table.html.CategorizedTable getCourseTermResultsTable()  {
		return (com.webmethods.caf.faces.component.table.html.CategorizedTable)findComponentInRoot("courseTermResultsForm:courseTermResultsTable");
	}

}