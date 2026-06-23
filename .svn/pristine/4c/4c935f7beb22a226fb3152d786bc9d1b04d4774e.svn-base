package caf.war.STEPS_UI_TermDatesAudit.termdatesaudit;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;


@ManagedBean(name = "InstitutionResultsView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "TermDatesAudit/InstitutionResults", beanType = BeanType.PAGE)
public class InstitutionResultsView  extends   com.webmethods.caf.faces.bean.BasePortletPageBean {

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
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider institutionResultsProvider = null;
	private static final String[][] INSTITUTIONRESULTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{InstitutionResultsProvider.rowType}", "caf.war.STEPS_UI_TermDatesAudit.wsclient.steps_ui_maintenance.termdatesaudit.wsd.executesearch_wsd.SearchResult"},
		{"#{InstitutionResultsProvider.rowVariable}", "institutionResult"},
		{"#{InstitutionResultsProvider.array}", "#{TermDatesAuditDefaultviewView.executeSearch.result.searchResults.institutionResults}"},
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
	
	public com.webmethods.caf.faces.data.object.ListTableContentProvider getInstitutionResultsProvider()  {
		if (institutionResultsProvider == null) {
		    institutionResultsProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{InstitutionResultsProvider}");
		}
	
	    resolveDataBinding(INSTITUTIONRESULTSPROVIDER_PROPERTY_BINDINGS, institutionResultsProvider, "institutionResultsProvider", false, false);
		return institutionResultsProvider;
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
		//log("InstitutionResultsView - initialize");		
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
		//log("InstitutionResultsView - beforeRenderResponse");
		if (this.getTabInitialiser().isResetTabInstitutionResults() == true) {
			this.getInstitutionResultsTable().setFirst(0);
			this.getTabInitialiser().setResetTabInstitutionResults(false);
		}
		super.beforeRenderResponse();		
	}

	/**
	 * Getter method for the control with id='institutionResultsForm:institutionResultsTable'
	 */
	public com.webmethods.caf.faces.component.table.html.CategorizedTable getInstitutionResultsTable()  {
		return (com.webmethods.caf.faces.component.table.html.CategorizedTable)findComponentInRoot("institutionResultsForm:institutionResultsTable");
	}
	
}