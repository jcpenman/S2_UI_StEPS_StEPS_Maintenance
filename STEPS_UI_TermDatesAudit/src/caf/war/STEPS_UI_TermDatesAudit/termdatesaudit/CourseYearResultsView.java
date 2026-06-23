package caf.war.STEPS_UI_TermDatesAudit.termdatesaudit;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;


@ManagedBean(name = "CourseYearResultsView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "TermDatesAudit/CourseYearResults", beanType = BeanType.PAGE)
public class CourseYearResultsView  extends   com.webmethods.caf.faces.bean.BasePortletPageBean {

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
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider courseYearResultsProvider = null;
	private static final String[][] COURSEYEARRESULTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{CourseYearResultsProvider.rowType}", "caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd.SearchResult"},
		{"#{CourseYearResultsProvider.rowVariable}", "courseYearResult"},
		{"#{CourseYearResultsProvider.array}", "#{TermDatesAuditDefaultviewView.executeSearch.result.searchResults.courseYearResults}"},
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

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getCourseYearResultsProvider()  {
		if (courseYearResultsProvider == null) {
		    courseYearResultsProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{CourseYearResultsProvider}");
		}
	
	    resolveDataBinding(COURSEYEARRESULTSPROVIDER_PROPERTY_BINDINGS, courseYearResultsProvider, "courseYearResultsProvider", false, false);
		return courseYearResultsProvider;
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
		//log("CourseYearResultsView - initialize");		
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
		//log("CourseYearResultsView - beforeRenderResponse");
		if (this.getTabInitialiser().isResetTabCourseYearResults() == true) {
			this.getCourseYearResultsTable().setFirst(0);
			this.getTabInitialiser().setResetTabCourseYearResults(false);
		}
		super.beforeRenderResponse();		
	}
	
	/**
	 * Getter method for the control with id='courseYearResultsForm:courseYearResultsTable'
	 */
	public com.webmethods.caf.faces.component.table.html.CategorizedTable getCourseYearResultsTable()  {
		return (com.webmethods.caf.faces.component.table.html.CategorizedTable)findComponentInRoot("courseYearResultsForm:courseYearResultsTable");
	}

}