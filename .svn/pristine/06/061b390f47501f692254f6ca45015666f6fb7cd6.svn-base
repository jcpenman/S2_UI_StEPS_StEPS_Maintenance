package caf.war.STEPS_UI_Authorise_Termdates.authorise_termdate;

import java.math.BigDecimal;
import java.util.Collection;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;


@ManagedBean(name = "Authorise_TermdateInstituteView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Authorise_Termdate/Institute", beanType = BeanType.PAGE)
public class Authorise_TermdateInstituteView  extends   com.webmethods.caf.faces.bean.BasePortletPageBean {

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
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider instChangesListProvider = null;
	private static final String[][] INSTCHANGESLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{InstChangesListProvider.rowType}", "caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinstitutechanges_wsd.InstChangeDetails"},
		{"#{InstChangesListProvider.rowVariable}", "instChangesList"},
		{"#{InstChangesListProvider.array}", "#{Authorise_TermdateInstituteView.getInstituteChanges.result.instChangesList}"},
	};
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider instChangesListProvider2 = null;
	private static final String[][] INSTCHANGESLISTPROVIDER2_PROPERTY_BINDINGS = new String[][] {
		{"#{InstChangesListProvider2.rowType}", "caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinstitutechanges_wsd.InstChangeDetails"},
		{"#{InstChangesListProvider2.rowVariable}", "instChangesList"},
		{"#{InstChangesListProvider2.rowIdBinding}", "#{instChangesList.COLLEGE_CHANGE_ID}"},
		{"#{InstChangesListProvider2.array}", "#{Authorise_TermdateInstituteView.getInstituteChanges.result.instChangesList}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectcollegechanges_wsd.RejectCollegeChanges1 rejectCollegeChanges = null;
	private static final String[][] REJECTCOLLEGECHANGES_PROPERTY_BINDINGS = new String[][] {
		{"#{rejectCollegeChanges.authCredentials.authenticationMethod}", "1"},
		{"#{rejectCollegeChanges.authCredentials.requiresAuth}", "true"},
		{"#{rejectCollegeChanges.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:rejectCollegeChanges_WSD"},
		{"#{rejectCollegeChanges.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{rejectCollegeChanges.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinstitutechanges_wsd.GetInstituteChanges1 getInstituteChanges = null;
	private static final String[][] GETINSTITUTECHANGES_PROPERTY_BINDINGS = new String[][] {
		{"#{getInstituteChanges.authCredentials.authenticationMethod}", "1"},
		{"#{getInstituteChanges.authCredentials.requiresAuth}", "true"},
		{"#{getInstituteChanges.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:getInstituteChanges_WSD"},
		{"#{getInstituteChanges.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getInstituteChanges.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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
	
	
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		
		try{
//			if(!(this.getSearchSelection().getCurrentSession().equalsIgnoreCase("")) && !(this.getSearchSelection().getCurrentSession()==null)){
			if(  !(this.getSearchSelection().getCurrentSession()==null) && !(this.getSearchSelection().getCurrentSession().equalsIgnoreCase(""))){
				this.populateSearchCriteria();
				this.getGetInstituteChanges().refresh();
			
			}
		}catch(Exception e){
			log("Exception Caught.**** Authorise_TermdateInstituteView.beforeRenderResponse"  +e.getMessage());
		}
		
	
	}

	public void  populateSearchCriteria(){
	
		this.getGetInstituteChanges().getParameters().getGetInstituteChanges().setCHANGE_ALL_IN(this.getSearchSelection().getAllChanges());
		this.getGetInstituteChanges().getParameters().getGetInstituteChanges().setCHANGE_ALL_BATCH_IN(this.getSearchSelection().getAllBatchChanges());
		this.getGetInstituteChanges().getParameters().getGetInstituteChanges().setCHANGE_LATEST_ONLY_IN(this.getSearchSelection().getLatestChangesOnly());
		this.getGetInstituteChanges().getParameters().getGetInstituteChanges().setCHANGE_STEPS_ONLY_IN(this.getSearchSelection().getStepsChangesOnly());
		this.getGetInstituteChanges().getParameters().getGetInstituteChanges().setCHANGE_TYPE_DELETED_IN(this.getSearchSelection().getChangeTypeDeleted());
		this.getGetInstituteChanges().getParameters().getGetInstituteChanges().setCHANGE_TYPE_INSERTED_IN(this.getSearchSelection().getChangeTypeInserted());
		this.getGetInstituteChanges().getParameters().getGetInstituteChanges().setCHANGE_TYPE_UPDATED_IN(this.getSearchSelection().getChangeTypeUpdated());
		this.getGetInstituteChanges().getParameters().getGetInstituteChanges().setSESSION_CODE_IN(this.getSearchSelection().getCurrentSession());
		this.getGetInstituteChanges().getParameters().getGetInstituteChanges().setSTATUS_AUTHORISED_IN(this.getSearchSelection().getStatusAuthorised());
		this.getGetInstituteChanges().getParameters().getGetInstituteChanges().setSTATUS_NEW_IN(this.getSearchSelection().getStatusNew());
		this.getGetInstituteChanges().getParameters().getGetInstituteChanges().setSTATUS_REJECTED_IN(this.getSearchSelection().getStatusRejected());
		this.getGetInstituteChanges().getParameters().getGetInstituteChanges().setMAX_SEARCH_RESULTS_IN(this.getSearchSelection().getMaxSearchResults());
		this.getGetInstituteChanges().getParameters().getGetInstituteChanges().setHEI_INST_CODE_IN(this.getSearchSelection().getHeiInstCode());
				
	}

	public caf.war.STEPS_UI_Authorise_Termdates.SearchSelection getSearchSelection()  {
		if (searchSelection == null) {
		    searchSelection = (caf.war.STEPS_UI_Authorise_Termdates.SearchSelection)resolveExpression("#{SearchSelection}");
		}
	
	    resolveDataBinding(SEARCHSELECTION_PROPERTY_BINDINGS, searchSelection, "searchSelection", false, false);
		return searchSelection;
	}


	public com.webmethods.caf.faces.data.object.ListTableContentProvider getInstChangesListProvider()  {
		if (instChangesListProvider == null) {
		    instChangesListProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{InstChangesListProvider}");
		}
	
	    resolveDataBinding(INSTCHANGESLISTPROVIDER_PROPERTY_BINDINGS, instChangesListProvider, "instChangesListProvider", false, false);
		return instChangesListProvider;
	}


	/**
	 * Action Event Handler for the control with id='button'
	 */
	public String button_action() {
		initializeCollegeChanges();
		Collection<String> selectedRows = this.getInstChangesListProvider2().getRowSelectedIds();
		
		String needsUpdate = "Y";
	    int i = 0;

	    for (String s : selectedRows){
	    	i = i +1;
	    	needsUpdate = "Y";
	    	if (i==1){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID1_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==2){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID2_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==3){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID3_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==4){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID4_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==5){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID5_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==6){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID6_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==7){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID7_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==8){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID8_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==9){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID9_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==10){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID10_IN(BigDecimal.valueOf(Long.parseLong(s))  );}

	    	if (i==11){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID11_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==12){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID12_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==13){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID13_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==14){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID14_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==15){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID15_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==16){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID16_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==17){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID17_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==18){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID18_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==19){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID19_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==20){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID20_IN(BigDecimal.valueOf(Long.parseLong(s))  );}

	    	if (i==21){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID21_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==22){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID22_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==23){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID23_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==24){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID24_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==25){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID25_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==26){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID26_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==27){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID27_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==28){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID28_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==29){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID29_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==30){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID30_IN(BigDecimal.valueOf(Long.parseLong(s))  );}

	    	if (i==31){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID31_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==32){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID32_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==33){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID33_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==34){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID34_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==35){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID35_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==36){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID36_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==37){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID37_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==38){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID38_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==39){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID39_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==40){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID40_IN(BigDecimal.valueOf(Long.parseLong(s))  );}

	    	if (i==41){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID41_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==42){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID42_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==43){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID43_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==44){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID44_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==45){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID45_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==46){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID46_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==47){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID47_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==48){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID48_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==49){this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID49_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==50){
	    		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID50_IN(BigDecimal.valueOf(Long.parseLong(s))  );
	    		this.getRejectCollegeChanges().refresh();
	    		i=0;
	    		initializeCollegeChanges();
	    		needsUpdate = "N";
	    	}

	    }
	    if ("Y".equals(needsUpdate)){
	  //  	rejectCollegeChanges = null;
    		this.getRejectCollegeChanges().refresh();
	    	initializeCollegeChanges();
	    }
	    this.getInstChangesListProvider2().setRowSelectedIds(null);
	    this.getInstChangesListProvider2().refresh();

	    return null;
	}

	
	public void initializeCollegeChanges(){
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID1_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID2_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID3_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID4_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID5_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID6_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID7_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID8_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID9_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID10_IN(BigDecimal.valueOf( 0));

		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID11_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID12_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID13_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID14_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID15_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID16_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID17_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID18_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID19_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID20_IN(BigDecimal.valueOf( 0));

		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID21_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID22_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID23_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID24_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID25_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID26_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID27_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID28_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID29_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID30_IN(BigDecimal.valueOf( 0));

		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID31_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID32_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID33_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID34_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID35_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID36_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID37_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID38_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID39_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID40_IN(BigDecimal.valueOf( 0));

		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID41_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID42_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID43_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID44_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID45_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID46_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID47_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID48_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID49_IN(BigDecimal.valueOf( 0));
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setCHANGE_ID50_IN(BigDecimal.valueOf( 0));

		
		this.getRejectCollegeChanges().getParameters().getRejectCollegeChanges().getRejectChanges().setUSER_IN(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
		}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getInstChangesListProvider2()  {
		if (instChangesListProvider2 == null) {
		    instChangesListProvider2 = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{InstChangesListProvider2}");
		}
	
	    resolveDataBinding(INSTCHANGESLISTPROVIDER2_PROPERTY_BINDINGS, instChangesListProvider2, "instChangesListProvider2", false, false);
		return instChangesListProvider2;
	}


	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectcollegechanges_wsd.RejectCollegeChanges1 getRejectCollegeChanges()  {
		if (rejectCollegeChanges == null) {
		    rejectCollegeChanges = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectcollegechanges_wsd.RejectCollegeChanges1)resolveExpression("#{RejectCollegeChanges}");
		}
	
	    resolveDataBinding(REJECTCOLLEGECHANGES_PROPERTY_BINDINGS, rejectCollegeChanges, "rejectCollegeChanges", false, false);
		return rejectCollegeChanges;
	}


	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinstitutechanges_wsd.GetInstituteChanges1 getGetInstituteChanges()  {
		if (getInstituteChanges == null) {
		    getInstituteChanges = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinstitutechanges_wsd.GetInstituteChanges1)resolveExpression("#{GetInstituteChanges}");
		}
	
	    resolveDataBinding(GETINSTITUTECHANGES_PROPERTY_BINDINGS, getInstituteChanges, "getInstituteChanges", false, false);
		return getInstituteChanges;
	}


	
}