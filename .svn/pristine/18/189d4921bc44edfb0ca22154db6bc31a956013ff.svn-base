/**
 * 
 */
package caf.war.STEPS_UI_Maintain_Institution.maintain_institution;

import java.util.ArrayList;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.portal.framework.impl.PortalServlet;
import com.webmethods.sc.directory.DirectorySystemFactory;
import com.webmethods.sc.directory.IDirectoryPrincipal;
import com.webmethods.sc.directory.IDirectoryRole;
import com.webmethods.sc.directory.IDirectorySession;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author BSU_User
 *
 */

@ManagedBean(name = "Maintain_InstitutionDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Maintain_Institution/default", beanType = BeanType.PAGE)
public class Maintain_InstitutionDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private static final String[][] CURRENTINST_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CURRENTINSTDETAILS_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.maintain_institution.Maintain_Institution maintain_Institution = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.CurrentInst currentInst = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.CurrentInstDetails currentInstDetails = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.searchinstitute_wsd.SearchInstitute_WSC searchInstitute = null;
	private static final String[][] SEARCHINSTITUTE_PROPERTY_BINDINGS = new String[][] {
		{"#{searchInstitute.authCredentials.authenticationMethod}", "1"},
		{"#{searchInstitute.authCredentials.requiresAuth}", "true"},
		{"#{searchInstitute.autoRefresh}", "false"},
		{"#{searchInstitute.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:searchInstitute_WSD"},
		{"#{searchInstitute.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{searchInstitute.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstitutedetails_wsd.GetInstituteDetails_WSC getInstituteDetails = null;
	private static final String[][] GETINSTITUTEDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getInstituteDetails.authCredentials.authenticationMethod}", "1"},
		{"#{getInstituteDetails.authCredentials.requiresAuth}", "true"},
		{"#{getInstituteDetails.autoRefresh}", "false"},
		{"#{getInstituteDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getInstituteDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getInstituteDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:getInstituteDetails_WSD"},
	};
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider instListProvider = null;
	private static final String[][] INSTLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{InstListProvider.rowType}", "caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.searchinstitute_wsd.Inst"},
		{"#{InstListProvider.rowVariable}", "instList"},
		{"#{InstListProvider.rowIdBinding}", "#{instList.instCode}"},
		{"#{InstListProvider.array}", "#{Maintain_InstitutionDefaultviewView.searchInstitute.result.instList}"},
	};
	
	
	public caf.war.STEPS_UI_Maintain_Institution.maintain_institution.Maintain_Institution getMaintain_Institution()  {
		if (maintain_Institution == null) {
		    maintain_Institution = (caf.war.STEPS_UI_Maintain_Institution.maintain_institution.Maintain_Institution)resolveExpression("#{Maintain_Institution}");
		}
		return maintain_Institution;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.searchinstitute_wsd.SearchInstitute_WSC getSearchInstitute()  {
		if (searchInstitute == null) {
		    searchInstitute = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.searchinstitute_wsd.SearchInstitute_WSC)resolveExpression("#{SearchInstitute}");
		}
		
	    resolveDataBinding(SEARCHINSTITUTE_PROPERTY_BINDINGS, searchInstitute, "searchInstitute", false, false);
		return searchInstitute;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstitutedetails_wsd.GetInstituteDetails_WSC getGetInstituteDetails()  {
		if (getInstituteDetails == null) {
		    getInstituteDetails = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstitutedetails_wsd.GetInstituteDetails_WSC)resolveExpression("#{GetInstituteDetails}");
		}
		
	    resolveDataBinding(GETINSTITUTEDETAILS_PROPERTY_BINDINGS, getInstituteDetails, "getInstituteDetails", false, false);
		return getInstituteDetails;
	}
	
	
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getInstListProvider()  {
		if (instListProvider == null) {
		    instListProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{InstListProvider}");
		}
		
	    resolveDataBinding(INSTLISTPROVIDER_PROPERTY_BINDINGS, instListProvider, "instListProvider", false, false);
		return instListProvider;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.CurrentInst getCurrentInst()  {
		if (currentInst == null) {
		    currentInst = (caf.war.STEPS_UI_Maintain_Institution.CurrentInst)resolveExpression("#{currentInst}");
		}
		
	    resolveDataBinding(CURRENTINST_PROPERTY_BINDINGS, currentInst, "currentInst", false, false);
		return currentInst;
	}
	
	
	public caf.war.STEPS_UI_Maintain_Institution.CurrentInstDetails getCurrentInstDetails()  {
		if (currentInstDetails == null) {
		    currentInstDetails = (caf.war.STEPS_UI_Maintain_Institution.CurrentInstDetails)resolveExpression("#{currentInstDetails}");
		}	
		
	    resolveDataBinding(CURRENTINSTDETAILS_PROPERTY_BINDINGS, currentInstDetails, "currentInstDetails", false, false);
		return currentInstDetails;
	}

	
	private java.lang.String displayedView;
	private java.lang.String viewSearchResult;
	private java.lang.String searchInstCode;
	private java.lang.String searchInstName;
	private java.util.ArrayList<String[]> views = null;
	
	private static boolean debugSwitch = false;

	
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
		this.setViewSearchResult("false");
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
	}
	

	public java.lang.String getDisplayedView()  {	
		if (displayedView == null) {
			displayedView = getViews().get(0)[0];
		}
		return displayedView;
	}

	
	public java.util.ArrayList<String[]> getViews()  {
		if (views == null) {
			views = new java.util.ArrayList<String[]>();
			views.add(new String[] { "/Maintain_Institution/Institute.view", "Institution" });
			views.add(new String[] { "/Maintain_Institution/Courses.view", "Courses" });
			views.add(new String[] { "/Maintain_Institution/Terms.view", "Terms" });
			views.add(new String[] { "/Maintain_Institution/Campus.view", "Campus" });
			if (hasFinanceRole()) {
				views.add(new String[] { "/Maintain_Institution/Bank.view", "Bank" });
			}
		}
		resolveDataBinding(VIEWS_PROPERTY_BINDINGS, views, "views", false, false);
		return views;
	}	

	
	private boolean hasFinanceRole() {
		// Determine which pop up menu items are available for this users roles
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
	
	
	/**
	 * Action Event Handler for the control with id='SearchInstButton'
	 */
	public String SearchInstButton_action() {
		this.getCurrentInst().setCurrentHEIInstCode("");
		this.getCurrentInst().setCurrentInstCode("");
		this.getCurrentInst().setCurrentInstName("");
		this.clearInstDetails();
		
		this.setViewSearchResult("false");
		
		if (this.getSearchInstCode()==null) { 
			this.setSearchInstCode("");
		}
		if (this.getSearchInstName()==null) {
			this.setSearchInstName("");
		}
		
		this.getSearchInstitute().getParameters().getSearchInstitute().setInstCode_in(this.getSearchInstCode());
		this.getSearchInstitute().getParameters().getSearchInstitute().setInstName_in(this.getSearchInstName());		
		this.getSearchInstitute().refresh();
	
		Integer resultsCount = this.getInstListProvider().getArray().length;
		logDebug("length of the result is **************" + resultsCount);
		if(resultsCount > 1) {
			this.setViewSearchResult("true");
		}
		else {
			try {
				if(this.getSearchInstitute().getResult().getInstList()[0] == null ) {
					log("No results found");
				}
				else if (!(this.getSearchInstitute().getResult().getInstList()[0].getInstCode().equalsIgnoreCase("")) && 
						  (this.getSearchInstitute().getResult().getInstList()[0].getInstCode()!=null)) {
					//This means only one result was returned and there is no need to display search results and show institute details directly.				
					this.getCurrentInst().setCurrentInstCode(this.getSearchInstitute().getResult().getInstList()[0].getInstCode());
					this.getGetInstituteDetails().getParameters().getGetInstituteDetails().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
					this.getGetInstituteDetails().refresh();
					this.populateInsituteDetails();
					this.setViewSearchResult("false");
				}
			} catch(Exception e){
				log("Exception in search\n: " + e.getMessage());
			}
		}
		this.setDisplayedView("/Maintain_Institution/Institute.view");
	    return null;
	}
	
	
	/**
	 * Action Event Handler for the control with id='button'
	 */
	public String viewInstitute_action() {
		this.getCurrentInst().setCurrentInstCode(getInstCodeParameter());
		logDebug("Selected Institute Code is *****************"+ this.getCurrentInst().getCurrentInstCode());
		this.getGetInstituteDetails().getParameters().getGetInstituteDetails().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
		this.getGetInstituteDetails().refresh();				
		this.populateInsituteDetails();
		this.setViewSearchResult("false");
		this.setDisplayedView("/Maintain_Institution/Institute.view");
	    return null;
	}

	
	public void populateInsituteDetails(){		
		this.getCurrentInst().setCurrentHEIInstCode(this.getGetInstituteDetails().getResult().getInstDetails().getHeiInstCode());
		this.getCurrentInst().setCurrentInstName(this.getGetInstituteDetails().getResult().getInstDetails().getInstName());
		this.getCurrentInstDetails().setPostCode(this.getGetInstituteDetails().getResult().getInstDetails().getPostCode());
		this.getCurrentInstDetails().setPropertyID(this.getGetInstituteDetails().getResult().getInstDetails().getPropertyID());
		this.getCurrentInstDetails().setAddressOne(this.getGetInstituteDetails().getResult().getInstDetails().getAddr_L1());
		this.getCurrentInstDetails().setAddressTwo(this.getGetInstituteDetails().getResult().getInstDetails().getAddr_L2());
		this.getCurrentInstDetails().setAddressThree(this.getGetInstituteDetails().getResult().getInstDetails().getAddr_L3());
		this.getCurrentInstDetails().setAddressFour(this.getGetInstituteDetails().getResult().getInstDetails().getAddr_L4());
		this.getCurrentInstDetails().setTelephone(this.getGetInstituteDetails().getResult().getInstDetails().getTele_No());
		this.getCurrentInstDetails().setInstType(this.getGetInstituteDetails().getResult().getInstDetails().getInst_Type_Id());
		this.getCurrentInstDetails().setPaymentMethod(this.getGetInstituteDetails().getResult().getInstDetails().getPay_method());
		this.getCurrentInstDetails().setInstLocation(this.getGetInstituteDetails().getResult().getInstDetails().getLocation_Ind());
		this.getCurrentInstDetails().setPams(this.getGetInstituteDetails().getResult().getInstDetails().getPams().equalsIgnoreCase("Y")?"true":"false");
		this.getCurrentInstDetails().setNonPublicFunded(this.getGetInstituteDetails().getResult().getInstDetails().getNon_Public_Fund().equalsIgnoreCase("Y")?"true":"false");
		this.getCurrentInstDetails().setDsaOnly(this.getGetInstituteDetails().getResult().getInstDetails().getDSA_Only().equalsIgnoreCase("Y")?"true":"false");
	}
	
	
	public void clearInstDetails(){
		this.getCurrentInstDetails().setPostCode("");
		this.getCurrentInstDetails().setPropertyID("");
		this.getCurrentInstDetails().setAddressOne("");
		this.getCurrentInstDetails().setAddressTwo("");
		this.getCurrentInstDetails().setAddressThree("");
		this.getCurrentInstDetails().setAddressFour("");
		this.getCurrentInstDetails().setTelephone("");
		this.getCurrentInstDetails().setInstLocation("");
		this.getCurrentInstDetails().setInstType("");
		this.getCurrentInstDetails().setNonPublicFunded("false");
		this.getCurrentInstDetails().setPams("false");
		this.getCurrentInstDetails().setDsaOnly("false");
		this.getCurrentInstDetails().setPaymentMethod("");
		
		this.getQasyncTable().setFirst(0);
	}
	
	
	/**
	 * Action Event Handler for the control with id='ClearInstButton'
	 */
	public String ClearInstButton_action() {
	    this.setSearchInstCode("");
	    this.setSearchInstName("");
	    this.setViewSearchResult("false");
	    this.getCurrentInst().setCurrentHEIInstCode("");
		this.getCurrentInst().setCurrentInstCode("");
		this.getCurrentInst().setCurrentInstName("");	    
		this.clearInstDetails();
		return null;
	}


	private void logDebug(String debugMsg) {
		if (debugSwitch) {
			log(debugMsg);
		}
	}
	
	
	public String getInstCodeParameter(){
		return PortalServlet.getCurrentRequest().getParameter("InstCodeParameter");
	}

	
	public java.lang.String getViewSearchResult() {		
		return viewSearchResult;
	}

	
	public void setViewSearchResult(java.lang.String viewSearchResult) {
		this.viewSearchResult = viewSearchResult;
	}
	
	
	public void setViews(java.util.ArrayList<String[]> views)  {
		this.views = views;
	}
	
	
	public void setDisplayedView(java.lang.String displayedView)  {
		this.displayedView = displayedView;
	}

	
	public java.lang.String getSearchInstCode()  {		
		return searchInstCode;
	}

	
	public void setSearchInstCode(java.lang.String searchInstCode)  {
		this.searchInstCode = searchInstCode;
	}

	
	public java.lang.String getSearchInstName()  {	
		return searchInstName;
	}

	
	public void setSearchInstName(java.lang.String searchInstName)  {
		this.searchInstName = searchInstName;
	}


	/**
	 * Getter method for the control with id='searchInstitutionForm:qasyncTable'
	 */
	public com.webmethods.caf.faces.component.table.html.AsyncTable getQasyncTable()  {
		return (com.webmethods.caf.faces.component.table.html.AsyncTable)findComponentInRoot("searchInstitutionForm:qasyncTable");
	}
		
}