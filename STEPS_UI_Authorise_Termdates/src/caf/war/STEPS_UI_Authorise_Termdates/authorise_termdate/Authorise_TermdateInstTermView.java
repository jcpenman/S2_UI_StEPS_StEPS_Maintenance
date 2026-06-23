package caf.war.STEPS_UI_Authorise_Termdates.authorise_termdate;


import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.portal.framework.impl.PortalServlet;

import caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermdetails_wsd.InstTermDetails;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;


@ManagedBean(name = "Authorise_TermdateInstTermView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Authorise_Termdate/InstTerm", beanType = BeanType.PAGE)
public class Authorise_TermdateInstTermView  extends   com.webmethods.caf.faces.bean.BasePortletPageBean {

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
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider instTermChangesListProvider = null;
	private static final String[][] INSTTERMCHANGESLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{InstTermChangesListProvider.rowType}", "caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermchanges_wsd.InstTermChangeDetails"},
		{"#{InstTermChangesListProvider.rowVariable}", "instTermChangesList"},
		{"#{InstTermChangesListProvider.rowIdBinding}", "#{instTermChangesList.INST_TERM_CHANGE_ID}"},
		{"#{InstTermChangesListProvider.array}", "#{Authorise_TermdateInstTermView.getInstTermChanges.result.instTermChangesList}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectinsttermchanges_wsd.RejectInstTermChanges1 rejectInstTermChanges = null;
	private static final String[][] REJECTINSTTERMCHANGES_PROPERTY_BINDINGS = new String[][] {
		{"#{rejectInstTermChanges.authCredentials.authenticationMethod}", "1"},
		{"#{rejectInstTermChanges.authCredentials.requiresAuth}", "true"},
		{"#{rejectInstTermChanges.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:rejectInstTermChanges_WSD"},
		{"#{rejectInstTermChanges.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{rejectInstTermChanges.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.AuthoriseTransation authoriseTransation = null;
	private List<InstTermDetails> deleteInstTerms = new ArrayList<InstTermDetails>();

	private static final String[][] AUTHORISETRANSATION_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider validationMessagesProvider = null;
	private static final String[][] VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ValidationMessagesProvider.rowType}", "java.lang.String"},
		{"#{ValidationMessagesProvider.rowVariable}", "validationMessage"},
		{"#{ValidationMessagesProvider.rowIdBinding}", "#{validationMessage}"},
		{"#{ValidationMessagesProvider.list}", "#{Authorise_TermdateTermsView.authoriseTransation.validationMessages}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.authorise_termdate.CurrentInstitution currentInstitution = null;
	private static final String[][] CURRENTINSTITUTION_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf.faces.data.object.ELPropertyContentProvider currentInstitutionProvider = null;
	private static final String[][] CURRENTINSTITUTIONPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{CurrentInstitutionProvider.object}", "#{Authorise_TermdateInstTermView.currentInstitution}"},
	};
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider instTermDetailsListProvider = null;
	private static final String[][] INSTTERMDETAILSLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{InstTermDetailsListProvider.rowType}", "caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermdetails_wsd.InstTermDetails"},
		{"#{InstTermDetailsListProvider.rowVariable}", "instTermDetailsList"},
		{"#{InstTermDetailsListProvider.rowIdBinding}", "#{instTermDetailsList.ROWNUM}"},
		{"#{InstTermDetailsListProvider.array}", "#{Authorise_TermdateInstTermView.getInstTermDetails.result.instTermDetailsList}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermdetails_wsd.GetInstTermDetails1 getInstTermDetails = null;
	private static final String[][] GETINSTTERMDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getInstTermDetails.authCredentials.authenticationMethod}", "1"},
		{"#{getInstTermDetails.authCredentials.requiresAuth}", "true"},
		{"#{getInstTermDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:getInstTermDetails_WSD"},
		{"#{getInstTermDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getInstTermDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider validationMessagesProvider1 = null;
	private static final String[][] VALIDATIONMESSAGESPROVIDER1_PROPERTY_BINDINGS = new String[][] {
		{"#{ValidationMessagesProvider1.rowType}", "java.lang.String"},
		{"#{ValidationMessagesProvider1.rowVariable}", "validationMessage"},
		{"#{ValidationMessagesProvider1.rowIdBinding}", "#{validationMessage}"},
		{"#{ValidationMessagesProvider1.list}", "#{Authorise_TermdateInstTermView.authoriseTransation.validationMessages}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermchanges_wsd.GetInstTermChanges getInstTermChanges = null;
	private static final String[][] GETINSTTERMCHANGES_PROPERTY_BINDINGS = new String[][] {
		{"#{getInstTermChanges.authCredentials.authenticationMethod}", "1"},
		{"#{getInstTermChanges.authCredentials.requiresAuth}", "true"},
		{"#{getInstTermChanges.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:getInstTermChanges_WSD"},
		{"#{getInstTermChanges.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getInstTermChanges.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.UpdateInstTermDetails1 updateInstTermDetails = null;
	private String warnings = "N";
	private Boolean overrideWarnings = false;
	Integer daysInCourse = 0;
	String earliestStartDate = null;
	String latestEndDate = null;
	
	private String changeCommited = "N";
	private String courseLocked = "N";
	private String courseLockedByAnother = "N";
	private String courseLockMessage;

	private static final String[][] UPDATEINSTTERMDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{updateInstTermDetails.authCredentials.authenticationMethod}", "1"},
		{"#{updateInstTermDetails.authCredentials.requiresAuth}", "true"},
		{"#{updateInstTermDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:updateInstTermDetails_WSD"},
		{"#{updateInstTermDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateInstTermDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.authorisechange_wsd.AuthoriseChange1 authoriseChange = null;
	private static final String[][] AUTHORISECHANGE_PROPERTY_BINDINGS = new String[][] {
		{"#{authoriseChange.authCredentials.authenticationMethod}", "1"},
		{"#{authoriseChange.authCredentials.requiresAuth}", "true"},
		{"#{authoriseChange.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{authoriseChange.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{authoriseChange.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:authoriseChange_WSD"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.saas_utilities.generallock.service.lockrecord_wsd.Lockrecord lockrecord = null;
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.Unlockrecord unlockrecord = null;
	private static final String[][] LOCKRECORD_PROPERTY_BINDINGS = new String[][] {
		{"#{lockrecord.authCredentials.authenticationMethod}", "1"},
		{"#{lockrecord.authCredentials.requiresAuth}", "true"},
		{"#{lockrecord.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{lockrecord.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{lockrecord.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/SAAS_Utilities.generallock.service:lockRecord_WSD"},
	};
	private static final String[][] UNLOCKRECORD_PROPERTY_BINDINGS = new String[][] {
		{"#{unlockrecord.authCredentials.authenticationMethod}", "1"},
		{"#{unlockrecord.authCredentials.requiresAuth}", "true"},
		{"#{unlockrecord.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{unlockrecord.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{unlockrecord.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/SAAS_Utilities.generallock.service:unlockRecord_WSD"},
	};
	private transient caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getchangecreatedby_wsd.GetChangeCreatedBy1 getChangeCreatedBy = null;
	private static final String[][] GETCHANGECREATEDBY_PROPERTY_BINDINGS = new String[][] {
		{"#{getChangeCreatedBy.authCredentials.authenticationMethod}", "1"},
		{"#{getChangeCreatedBy.authCredentials.requiresAuth}", "true"},
		{"#{getChangeCreatedBy.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getChangeCreatedBy.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getChangeCreatedBy.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.AuthoriseTermDates.WSD:getChangeCreatedBy_WSD"},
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
		
		
		if (!("N".equalsIgnoreCase(PortalServlet.getCurrentRequest().getParameter("queryChange")))){	
			try{
	//			if(!(this.getSearchSelection().getCurrentSession().equalsIgnoreCase("")) && !(this.getSearchSelection().getCurrentSession()==null)){
				if(  !(this.getSearchSelection().getCurrentSession()==null) && !(this.getSearchSelection().getCurrentSession().equalsIgnoreCase(""))){
					this.populateSearchCriteria();
					this.getGetInstTermChanges().refresh();
				
				}
			}catch(Exception e){
				log("Exception Caught.**** Authorise_TermdateInstituteView.beforeRenderResponse"  +e.getMessage());
			}
		}
		
	
	}

	public void  populateSearchCriteria(){
	
		this.getGetInstTermChanges().getParameters().getGetInstTermChangesInput().setCHANGE_ALL_IN(this.getSearchSelection().getAllChanges());
		this.getGetInstTermChanges().getParameters().getGetInstTermChangesInput().setCHANGE_ALL_BATCH_IN(this.getSearchSelection().getAllBatchChanges());
		this.getGetInstTermChanges().getParameters().getGetInstTermChangesInput().setCHANGE_LATEST_ONLY_IN(this.getSearchSelection().getLatestChangesOnly());
		this.getGetInstTermChanges().getParameters().getGetInstTermChangesInput().setCHANGE_STEPS_ONLY_IN(this.getSearchSelection().getStepsChangesOnly());
		this.getGetInstTermChanges().getParameters().getGetInstTermChangesInput().setCHANGE_TYPE_DELETED_IN(this.getSearchSelection().getChangeTypeDeleted());
		this.getGetInstTermChanges().getParameters().getGetInstTermChangesInput().setCHANGE_TYPE_INSERTED_IN(this.getSearchSelection().getChangeTypeInserted());
		this.getGetInstTermChanges().getParameters().getGetInstTermChangesInput().setCHANGE_TYPE_UPDATED_IN(this.getSearchSelection().getChangeTypeUpdated());
		this.getGetInstTermChanges().getParameters().getGetInstTermChangesInput().setSESSION_CODE_IN(this.getSearchSelection().getCurrentSession());
		this.getGetInstTermChanges().getParameters().getGetInstTermChangesInput().setSTATUS_AUTHORISED_IN(this.getSearchSelection().getStatusAuthorised());
		this.getGetInstTermChanges().getParameters().getGetInstTermChangesInput().setSTATUS_NEW_IN(this.getSearchSelection().getStatusNew());
		this.getGetInstTermChanges().getParameters().getGetInstTermChangesInput().setSTATUS_REJECTED_IN(this.getSearchSelection().getStatusRejected());
		this.getGetInstTermChanges().getParameters().getGetInstTermChangesInput().setMAX_SEARCH_RESULTS_IN(this.getSearchSelection().getMaxSearchResults());
		this.getGetInstTermChanges().getParameters().getGetInstTermChangesInput().setHEI_INST_CODE_IN(this.getSearchSelection().getHeiInstCode());
		this.getGetInstTermChanges().getParameters().getGetInstTermChangesInput().setINST_CODE_IN(this.getSearchSelection().getInstCode());		

	}

	public caf.war.STEPS_UI_Authorise_Termdates.SearchSelection getSearchSelection()  {
		if (searchSelection == null) {
		    searchSelection = (caf.war.STEPS_UI_Authorise_Termdates.SearchSelection)resolveExpression("#{SearchSelection}");
		}
	
	    resolveDataBinding(SEARCHSELECTION_PROPERTY_BINDINGS, searchSelection, "searchSelection", false, false);
		return searchSelection;
	}


	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getInstTermChangesListProvider()  {
		if (instTermChangesListProvider == null) {
		    instTermChangesListProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{InstTermChangesListProvider}");
		}
	
	    resolveDataBinding(INSTTERMCHANGESLISTPROVIDER_PROPERTY_BINDINGS, instTermChangesListProvider, "instTermChangesListProvider", false, false);
		return instTermChangesListProvider;
	}


	/**
	 * Action Event Handler for the control with id='button'
	 */
	public String rejectButton_action() {
		initializeTermChanges();
		Collection<String> selectedRows = this.getInstTermChangesListProvider().getRowSelectedIds();
		
		String needsUpdate = "Y";
	    int i = 0;

	    for (String s : selectedRows){
	    	i = i +1;
	    	needsUpdate = "Y";
	    	if (i==1){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID1_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==2){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID2_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==3){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID3_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==4){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID4_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==5){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID5_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==6){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID6_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==7){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID7_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==8){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID8_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==9){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID9_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==10){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID10_IN(BigDecimal.valueOf(Long.parseLong(s))  );}

	    	if (i==11){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID11_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==12){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID12_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==13){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID13_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==14){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID14_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==15){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID15_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==16){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID16_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==17){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID17_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==18){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID18_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==19){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID19_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==20){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID20_IN(BigDecimal.valueOf(Long.parseLong(s))  );}

	    	if (i==21){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID21_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==22){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID22_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==23){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID23_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==24){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID24_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==25){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID25_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==26){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID26_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==27){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID27_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==28){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID28_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==29){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID29_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==30){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID30_IN(BigDecimal.valueOf(Long.parseLong(s))  );}

	    	if (i==31){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID31_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==32){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID32_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==33){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID33_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==34){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID34_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==35){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID35_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==36){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID36_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==37){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID37_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==38){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID38_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==39){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID39_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==40){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID40_IN(BigDecimal.valueOf(Long.parseLong(s))  );}

	    	if (i==41){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID41_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==42){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID42_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==43){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID43_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==44){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID44_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==45){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID45_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==46){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID46_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==47){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID47_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==48){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID48_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==49){this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID49_IN(BigDecimal.valueOf(Long.parseLong(s))  );}
	    	if (i==50){
	    		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID50_IN(BigDecimal.valueOf(Long.parseLong(s))  );
	    		this.getRejectInstTermChanges().refresh();
	    		i=0;
	    		initializeTermChanges();
	    		needsUpdate = "N";
	    	}

	    }
	    if ("Y".equals(needsUpdate)){
	    	rejectInstTermChanges = null;
	    	
	    	this.getRejectInstTermChanges().refresh();
	    	initializeTermChanges();
	    }
	    this.getInstTermChangesListProvider().setRowSelectedIds(null);
	    this.getInstTermChangesListProvider().refresh();

	    return null;
	}

	
	public void initializeTermChanges(){
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID1_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID2_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID3_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID4_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID5_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID6_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID7_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID8_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID9_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID10_IN(BigDecimal.valueOf( 0));

		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID11_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID12_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID13_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID14_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID15_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID16_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID17_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID18_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID19_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID20_IN(BigDecimal.valueOf( 0));

		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID21_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID22_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID23_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID24_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID25_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID26_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID27_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID28_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID29_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID30_IN(BigDecimal.valueOf( 0));

		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID31_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID32_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID33_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID34_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID35_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID36_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID37_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID38_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID39_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID40_IN(BigDecimal.valueOf( 0));

		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID41_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID42_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID43_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID44_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID45_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID46_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID47_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID48_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID49_IN(BigDecimal.valueOf( 0));
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setCHANGE_ID50_IN(BigDecimal.valueOf( 0));

		
		this.getRejectInstTermChanges().getParameters().getRejectInstTermChanges().getRejectChanges().setUSER_IN(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
		}


	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectinsttermchanges_wsd.RejectInstTermChanges1 getRejectInstTermChanges()  {
		if (rejectInstTermChanges == null) {
		    rejectInstTermChanges = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.rejectinsttermchanges_wsd.RejectInstTermChanges1)resolveExpression("#{RejectInstTermChanges}");
		}
	
	    resolveDataBinding(REJECTINSTTERMCHANGES_PROPERTY_BINDINGS, rejectInstTermChanges, "rejectInstTermChanges", false, false);
		return rejectInstTermChanges;
	}


	/**
	 * Action Event Handler for the control with id='viewInstTermsInfo'
	 */
	public String viewInstTermsInfo_action() {
		clearValidation_action();
		setChangeCommited("N");
		courseLocked = "N";
		courseLockedByAnother = "N";
		courseLockMessage = "";

		if (PortalServlet.getCurrentRequest().getParameter("instCode") != null){
			this.getCurrentInstitution().setInstCode(PortalServlet.getCurrentRequest().getParameter("instCode"));
			this.getCurrentInstitution().setInstName(PortalServlet.getCurrentRequest().getParameter("instName"));
			this.getCurrentInstitution().setSessionCode(PortalServlet.getCurrentRequest().getParameter("sessionCode"));
			this.getCurrentInstitution().setStudentList(PortalServlet.getCurrentRequest().getParameter("studentList"));
			this.getCurrentInstitution().setStudents(PortalServlet.getCurrentRequest().getParameter("students"));
			this.getCurrentInstitutionProvider().setObject(this.getCurrentInstitution());
	//		setOverrideWarnings(false);
			setWarnings("N");
		}
		
		this.getGetInstTermDetails().getParameters().getGetInstTermDetails().setINST_CODE_IN(this.getCurrentInstitution().getInstCode());
		this.getGetInstTermDetails().getParameters().getGetInstTermDetails().setSESSION_CODE_IN(this.getCurrentInstitution().getSessionCode());

		this.getGetInstTermDetails().refresh();
		lockButton_action();
		
		return null;
	}

	public String clearValidation_action() {
		this.getAuthoriseTransation().getValidationMessages().clear();
		this.getAuthoriseTransation().setIsValid(null);
	    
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
	 * Action Event Handler for the control with id='applyInstTermChanges'
	 */
	public String applyInstTermChanges_action() {
		//Validate Course Details.
		this.getAuthoriseTransation().setIsValid(true);
		this.getAuthoriseTransation().getValidationMessages().clear();
		UpdateValidateCourseDetails();
		
		if (this.getAuthoriseTransation().getValidationMessages().isEmpty()) {
			this.getAuthoriseTransation().setIsValid(true);
			populateInstTermDetails();		
			this.getUpdateInstTermDetails().refresh();
			if ("true".equalsIgnoreCase( this.getUpdateInstTermDetails().getResult().getError_boolean())){
				this.getAuthoriseTransation().setIsValid(false);
				this.getAuthoriseTransation().getValidationMessages().add("Changes may not be saved. Please check using the Maintain Institution screen.");
				this.getAuthoriseTransation().getValidationMessages().add(this.getUpdateInstTermDetails().getResult().getError_text());
				this.getValidationMessagesProvider1().refresh();
			}
			else{
			    viewInstTermsInfo_action();
	//			setOverrideWarnings(false);
				setWarnings("N");
				setChangeCommited("Y");
			}
		} 
		else {
			this.getAuthoriseTransation().setIsValid(false);
			this.getValidationMessagesProvider1().refresh();
		}
	    return null;
	}

	public void UpdateValidateCourseDetails(){
		
		String instCode = null;
		String sessionCode = null;
		 
		 SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		 String dataMissing = "N";

		 daysInCourse = 0;
		 earliestStartDate = null;
		 latestEndDate = null;	

		 for(int i=0;i<this.getInstTermDetailsListProvider().getRowCount();i++){
			 InstTermDetails temInstTerm = (InstTermDetails) this.getInstTermDetailsListProvider().getArray()[i];
			 int startCheck = i + 1;

			 if(temInstTerm != null && instCode == null && temInstTerm.getINST_CODE() != null){
					instCode = temInstTerm.getINST_CODE();
					sessionCode = temInstTerm.getSESSION_CODE();
			 }

//			 for(int j=startCheck; j<this.getInstTermDetailsListProvider().getRowCount(); j++){ 
//				if (temInstTerm.getTERM_NO() != null &&
//						temInstTerm.getTERM_NO().equalsIgnoreCase(((InstTermDetails) this.getInstTermDetailsListProvider().getArray()[j]).getTERM_NO())){
//		 			this.getAuthoriseTransation().getValidationMessages().add("Term Dates has duplicate for term"+ temInstTerm.getTERM_NO()+".");
//				}
//			 }

			 dataMissing = "N";
			 if (null == temInstTerm.getNEW_START_DATE() || "".equalsIgnoreCase(temInstTerm.getNEW_START_DATE())){
		 			this.getAuthoriseTransation().getValidationMessages().add("Term Start Date cannot be empty for Term "+ temInstTerm.getTERM_NO() +".");
		 			dataMissing = "Y";					 
				 
			 }
			 if (null == temInstTerm.getNEW_END_DATE() || "".equalsIgnoreCase(temInstTerm.getNEW_END_DATE())){
		 			this.getAuthoriseTransation().getValidationMessages().add("Term End Date cannot be empty for Term "+ temInstTerm.getTERM_NO() +".");
		 			dataMissing = "Y";					 
				 
			 }
			 if (null == temInstTerm.getTERM_NO() || "".equalsIgnoreCase(temInstTerm.getTERM_NO())){
		 			this.getAuthoriseTransation().getValidationMessages().add("Term Dates Term No cannot be empty.");
		 			dataMissing = "Y";					 

			 }

			 if ("N".equalsIgnoreCase(dataMissing) ){
					try{	
						//start date is not prior to the end date
						if(formatter.parse(temInstTerm.getNEW_START_DATE()).after(formatter.parse(temInstTerm.getNEW_END_DATE())) || 
						   formatter.parse(temInstTerm.getNEW_START_DATE()).equals(formatter.parse(temInstTerm.getNEW_END_DATE())))
						{
				 			this.getAuthoriseTransation().getValidationMessages().add("Start Date must be prior to End Date for Term "+ temInstTerm.getTERM_NO() +".");
						}
					 for(int j=startCheck; j<this.getInstTermDetailsListProvider().getRowCount(); j++){ 
							if (temInstTerm.getTERM_NO() != null &&
								temInstTerm.getTERM_NO().equalsIgnoreCase(((InstTermDetails) this.getInstTermDetailsListProvider().getArray()[j]).getTERM_NO())){
					 			this.getAuthoriseTransation().getValidationMessages().add("Term Dates has duplicate for term "+ temInstTerm.getTERM_NO()+".");
							}
							Integer currentTermPlusOne = Integer.parseInt(temInstTerm.getTERM_NO());
							currentTermPlusOne = currentTermPlusOne + 1;
							Integer nextTerm = Integer.parseInt(((InstTermDetails) this.getInstTermDetailsListProvider().getArray()[j]).getTERM_NO());
	
							if (temInstTerm.getTERM_NO() != null && 
								currentTermPlusOne == nextTerm &&
											(formatter.parse(((InstTermDetails) this.getInstTermDetailsListProvider().getArray()[j]).getNEW_START_DATE()).before(formatter.parse(temInstTerm.getNEW_END_DATE())) || 
													   formatter.parse( ((InstTermDetails) this.getInstTermDetailsListProvider().getArray()[j]).getNEW_START_DATE()).equals(formatter.parse(temInstTerm.getNEW_END_DATE())))
									){
					 			this.getAuthoriseTransation().getValidationMessages().add("End Date must be prior to Start Date of next term for Term "+ temInstTerm.getTERM_NO() +".");
							}
					 }
					}
					catch(Exception e){log("Exception Caught **********************"+e.getMessage());
					}
						
				}
			 
			 
			 if ("N".equalsIgnoreCase(dataMissing) && !this.getOverrideWarnings()){
					try{	

						if ("1".equalsIgnoreCase(temInstTerm.getTERM_NO()) && formatter.parse(temInstTerm.getNEW_START_DATE()).before(formatter.parse("01/08/"+temInstTerm.getSESSION_CODE()))	 ){
				 			this.getAuthoriseTransation().getValidationMessages().add("Warning - Term 1 start date is before first of August.");
				 			setWarnings("Y");
						}

						//add the amount of days to the year
						if (earliestStartDate == null){
							earliestStartDate = temInstTerm.getNEW_START_DATE();
						}
						if (latestEndDate == null){
							latestEndDate = temInstTerm.getNEW_END_DATE();
						}
		//				log("earliestStartDate = "+earliestStartDate);
		//				log("latestEndDate"+latestEndDate);
						if (formatter.parse(temInstTerm.getNEW_START_DATE()).before(formatter.parse(earliestStartDate))   ){
							earliestStartDate = temInstTerm.getNEW_START_DATE();
						}
						if (formatter.parse(temInstTerm.getNEW_END_DATE()).after(formatter.parse(latestEndDate))   ){
							latestEndDate = temInstTerm.getNEW_END_DATE();
						}
		//				log("earliestStartDate = "+earliestStartDate);
		//				log("latestEndDate"+latestEndDate);

						long days = TimeUnit.DAYS.convert(formatter.parse(latestEndDate).getTime() -  formatter.parse(earliestStartDate).getTime(), TimeUnit.MILLISECONDS);
						Integer idays = (int) days + 1;
						daysInCourse = idays;
						 if ("N".equalsIgnoreCase(dataMissing) && !this.getOverrideWarnings()){
								if (366 < daysInCourse && (!this.getAuthoriseTransation().getValidationMessages().toString().matches(".*Warning - Total term days are more than 366"+".*"))){
						 			this.getAuthoriseTransation().getValidationMessages().add("Warning - Total term days are more than 366.");
						 			setWarnings("Y");
							}

						 }
		//				log("amount of days = "+daysInCourse);						

						


					}
					catch(Exception e){log("Exception Caught **********************"+e.getMessage());
					}
						
				}
			 
		 }
		 

		 caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getchangecreatedby_wsd.getChangeCreatedBy getChangeCreatedBy = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getchangecreatedby_wsd.getChangeCreatedBy();

		 getChangeCreatedBy.setHEI_CRSE_CODE_IN(null);
		 getChangeCreatedBy.setCRSE_ID_IN(null);
		 getChangeCreatedBy.setINST_CODE_IN(instCode);
		 getChangeCreatedBy.setSESSION_CODE_IN(sessionCode);
		 getChangeCreatedBy.setUSER_ID_IN(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
		 this.getGetChangeCreatedBy().getParameters().setGetChangeCreatedBy(getChangeCreatedBy);
		 
		 this.getGetChangeCreatedBy().refresh();
		 if ("Y".equalsIgnoreCase(this.getChangeCreatedBy.getResult().getCHANGEDBYUSER()) ){
	 			this.getAuthoriseTransation().getValidationMessages().add("You cannot authorise a change made by yourself.");
		 }
		lockButton_action();
		if ("Y".equalsIgnoreCase(this.getCourseLockedByAnother())){
 			this.getAuthoriseTransation().getValidationMessages().add("Course is locked by another. "+ this.getCourseLockMessage()+".");
 		//	unLockButton_action();
		}

	}
	
	public void populateInstTermDetails(){
		int termSize = this.getInstTermDetails.getResult().getInstTermDetailsList().length + deleteInstTerms.size();
		caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.updateInstTermDetails updateInstTerms = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.updateInstTermDetails();
		caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.InstTermDetails[] instTerms = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.InstTermDetails[termSize];

		

		int deletedTerm = 0;
		if (!deleteInstTerms.isEmpty()){
			for (int i=0; i<deleteInstTerms.size()  ; i++){
				caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.InstTermDetails  instTerm = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.InstTermDetails();
				instTerm.setDELETE_FLAG("Y");
				instTerm.setTERM_NO(deleteInstTerms.get(i).getTERM_NO());
				instTerm.setINST_CODE(deleteInstTerms.get(i).getINST_CODE());
				instTerm.setSESSION_CODE(deleteInstTerms.get(i).getSESSION_CODE());
				instTerms[i] = instTerm;
				deletedTerm = deletedTerm + 1;
			}

		}
		
		for (int i=0; i< this.getInstTermDetails.getResult().getInstTermDetailsList().length; i++){
			caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.InstTermDetails  instTerm = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.InstTermDetails();
			instTerm.setDELETE_FLAG(this.getInstTermDetails.getResult().getInstTermDetailsList()[i].getDELETE_FLAG());
			if ("D".equalsIgnoreCase(this.getInstTermDetails.getResult().getInstTermDetailsList()[i].getCHANGE_TYPE())){
				instTerm.setDELETE_FLAG("Y");
			}
			
			instTerm.setTERM_NO(this.getInstTermDetails.getResult().getInstTermDetailsList()[i].getTERM_NO());
			instTerm.setINST_CODE(this.getInstTermDetails.getResult().getInstTermDetailsList()[i].getINST_CODE());
			instTerm.setSESSION_CODE(this.getInstTermDetails.getResult().getInstTermDetailsList()[i].getSESSION_CODE());
			instTerm.setCHANGE_TYPE(this.getInstTermDetails.getResult().getInstTermDetailsList()[i].getCHANGE_TYPE());
			instTerm.setNEW_DAYS(this.getInstTermDetails.getResult().getInstTermDetailsList()[i].getNEW_DAYS());
			instTerm.setNEW_END_DATE(this.getInstTermDetails.getResult().getInstTermDetailsList()[i].getNEW_END_DATE());
			instTerm.setNEW_START_DATE(this.getInstTermDetails.getResult().getInstTermDetailsList()[i].getNEW_START_DATE());
			instTerm.setOLD_DAYS(this.getInstTermDetails.getResult().getInstTermDetailsList()[i].getOLD_DAYS());
			instTerm.setOLD_END_DATE(this.getInstTermDetails.getResult().getInstTermDetailsList()[i].getOLD_END_DATE());
			instTerm.setOLD_START_DATE(this.getInstTermDetails.getResult().getInstTermDetailsList()[i].getOLD_START_DATE());
			instTerm.setROWNUM(this.getInstTermDetails.getResult().getInstTermDetailsList()[i].getROWNUM());
			instTerms[i+deletedTerm] = instTerm;

		}
		
		updateInstTerms.getUpdateInstTerms().setUser_id_in(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
		updateInstTerms.getUpdateInstTerms().setInstTerms(instTerms);
		this.getUpdateInstTermDetails().getParameters().setUpdateInstTermDetails(updateInstTerms);
	}
	
	/**
	 * Action Event Handler for the control with id='addInstTermbutton'
	 */
	public String addInstTermbutton_action() {
	    
	    InstTermDetails[]  instTerms = new InstTermDetails[this.getInstTermDetails.getResult().getInstTermDetailsList().length + 1]; 
	    int maxInstTerm=0;
	    for(int i=0;i<this.getGetInstTermDetails().getResult().getInstTermDetailsList().length;i++){
	    	if(maxInstTerm < Integer.parseInt(this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getTERM_NO())){
	    		maxInstTerm=Integer.parseInt(this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getTERM_NO());
	    	}
	    }
	    maxInstTerm = maxInstTerm + 1;

	    InstTermDetails newInstTerms = new InstTermDetails();
		newInstTerms.setROWNUM(Integer.toString(this.getInstTermDetails.getResult().getInstTermDetailsList().length + 1));
		newInstTerms.setADD_FLAG("Y");
		newInstTerms.setTERM_NO(Integer.toString( maxInstTerm)  );
		newInstTerms.setINST_CODE(this.getCurrentInstitution().getInstCode());
		newInstTerms.setSESSION_CODE(this.getCurrentInstitution().getSessionCode());
		
		instTerms[0] = newInstTerms;
		for(int i=0; i<this.getInstTermDetails.getResult().getInstTermDetailsList().length; i++){
			instTerms[i + 1] = this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i];
		}
		
		this.getInstTermDetails.getResult().setInstTermDetailsList(instTerms);
		this.getGetInstTermDetails().getResult().setInstTermDetailsList(instTerms);
		
	    return null; 
	}


	/**
	 * Action Event Handler for the control with id='deleteInstTermbutton'
	 */
	public String deleteInstTermbutton_action() {

		InstTermDetails[] instTerms = new InstTermDetails[this.getInstTermDetails.getResult().getInstTermDetailsList().length - 1];

		int instTermsRow = 0;
		String termNo = PortalServlet.getCurrentRequest().getParameter("TermNo");
		
		for (int i=0; i<this.getInstTermDetails.getResult().getInstTermDetailsList().length; i++){
			InstTermDetails instTerm = new InstTermDetails();
			instTerm = this.getInstTermDetails.getResult().getInstTermDetailsList()[i];
			
			if (  instTerm != null && instTerm.getTERM_NO() != null && instTerm.getTERM_NO().equalsIgnoreCase( termNo) ){
				instTerm.setDELETE_FLAG("Y");
				deleteInstTerms.add(instTerm);
				
			}
			else{
				instTerms[instTermsRow] = instTerm;
				instTermsRow = instTermsRow + 1;
			}

		}
		this.getInstTermDetails.getResult().setInstTermDetailsList(instTerms);				
		this.getGetInstTermDetails().getResult().setInstTermDetailsList(instTerms);

		return null;	
	}


	public caf.war.STEPS_UI_Authorise_Termdates.authorise_termdate.CurrentInstitution getCurrentInstitution()  {
		if (currentInstitution == null) {
		    currentInstitution = (caf.war.STEPS_UI_Authorise_Termdates.authorise_termdate.CurrentInstitution)resolveExpression("#{currentInstitution}");
		}
	
	    resolveDataBinding(CURRENTINSTITUTION_PROPERTY_BINDINGS, currentInstitution, "currentInstitution", false, false);
		return currentInstitution;
	}


	public com.webmethods.caf.faces.data.object.ELPropertyContentProvider getCurrentInstitutionProvider()  {
		if (currentInstitutionProvider == null) {
		    currentInstitutionProvider = (com.webmethods.caf.faces.data.object.ELPropertyContentProvider)resolveExpression("#{CurrentInstitutionProvider}");
		}
	
	    resolveDataBinding(CURRENTINSTITUTIONPROVIDER_PROPERTY_BINDINGS, currentInstitutionProvider, "currentInstitutionProvider", false, false);
		return currentInstitutionProvider;
	}


	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getInstTermDetailsListProvider()  {
		if (instTermDetailsListProvider == null) {
		    instTermDetailsListProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{InstTermDetailsListProvider}");
		}
	
	    resolveDataBinding(INSTTERMDETAILSLISTPROVIDER_PROPERTY_BINDINGS, instTermDetailsListProvider, "instTermDetailsListProvider", false, false);
		return instTermDetailsListProvider;
	}


	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermdetails_wsd.GetInstTermDetails1 getGetInstTermDetails()  {
		if (getInstTermDetails == null) {
		    getInstTermDetails = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermdetails_wsd.GetInstTermDetails1)resolveExpression("#{GetInstTermDetails}");
		}
	
	    resolveDataBinding(GETINSTTERMDETAILS_PROPERTY_BINDINGS, getInstTermDetails, "getInstTermDetails", false, false);
		return getInstTermDetails;
	}


	/**
	 * Action Event Handler for the control with id='refreshtermpanel'
	 */
	public String refreshtermpanel_action() {
	    // TODO: perform your action logic here
	    
	    return null;
	}


	/**
	 * Action Event Handler for the control with id='insttermcommand'
	 */
	public String insttermcommand_action() {
	    // TODO: perform your action logic here
	    
	    return null;
	}


	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getValidationMessagesProvider1()  {
		if (validationMessagesProvider1 == null) {
		    validationMessagesProvider1 = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ValidationMessagesProvider1}");
		}
	
	    resolveDataBinding(VALIDATIONMESSAGESPROVIDER1_PROPERTY_BINDINGS, validationMessagesProvider1, "validationMessagesProvider1", false, false);
		return validationMessagesProvider1;
	}


	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermchanges_wsd.GetInstTermChanges getGetInstTermChanges()  {
		if (getInstTermChanges == null) {
		    getInstTermChanges = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getinsttermchanges_wsd.GetInstTermChanges)resolveExpression("#{GetInstTermChanges}");
		}
	
	    resolveDataBinding(GETINSTTERMCHANGES_PROPERTY_BINDINGS, getInstTermChanges, "getInstTermChanges", false, false);
		return getInstTermChanges;
	}


	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.UpdateInstTermDetails1 getUpdateInstTermDetails()  {
		if (updateInstTermDetails == null) {
		    updateInstTermDetails = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.updateinsttermdetails_wsd.UpdateInstTermDetails1)resolveExpression("#{UpdateInstTermDetails}");
		}
	
	    resolveDataBinding(UPDATEINSTTERMDETAILS_PROPERTY_BINDINGS, updateInstTermDetails, "updateInstTermDetails", false, false);
		return updateInstTermDetails;
	}


	public String getChangeCommited() {
		return changeCommited;
	}


	public void setChangeCommited(String changeCommited) {
		this.changeCommited = changeCommited;
	}


	/**
	 * Action Event Handler for the control with id='authButton'
	 */
	public String authButton_action() {
		    if ("Y".equalsIgnoreCase(changeCommited) ){
			
				caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.authorisechange_wsd.authoriseChange authChange = new caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.authorisechange_wsd.authoriseChange();
				authChange.setCOURSECHANGEID_IN(null);
				authChange.setTERMCHANGEID_IN(null);
				authChange.setUSER_ID_IN(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
				authChange.setINST_CODE_IN(this.getCurrentInstitution().getInstCode());
				authChange.setSESSION_CODE_IN(this.getCurrentInstitution().getSessionCode());
				
				
				this.getAuthoriseChange().getParameters().setAuthoriseChange(authChange);
				
				this.getAuthoriseChange().refresh();
			    unLockButton_action();

		    }
		    else {
	 			this.getAuthoriseTransation().getValidationMessages().add("Cannot authorise change. It has not been applied yet.");
		    }
		    return null;
		}


	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.authorisechange_wsd.AuthoriseChange1 getAuthoriseChange()  {
		if (authoriseChange == null) {
		    authoriseChange = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.authorisechange_wsd.AuthoriseChange1)resolveExpression("#{AuthoriseChange}");
		}
	
	    resolveDataBinding(AUTHORISECHANGE_PROPERTY_BINDINGS, authoriseChange, "authoriseChange", false, false);
		return authoriseChange;
	}


	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.saas_utilities.generallock.service.lockrecord_wsd.Lockrecord getLockrecord()  {
		if (lockrecord == null) {
		    lockrecord = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.saas_utilities.generallock.service.lockrecord_wsd.Lockrecord)resolveExpression("#{lockrecord}");
		}
	
	    resolveDataBinding(LOCKRECORD_PROPERTY_BINDINGS, lockrecord, "lockrecord", false, false);
		return lockrecord;
	}


	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.Unlockrecord getUnlockrecord()  {
		if (unlockrecord == null) {
		    unlockrecord = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.saas_utilities.generallock.service.unlockrecord_wsd.Unlockrecord)resolveExpression("#{unlockrecord}");
		}
	
	    resolveDataBinding(UNLOCKRECORD_PROPERTY_BINDINGS, unlockrecord, "unlockrecord", false, false);
		return unlockrecord;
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

	    String lockInstCode = PortalServlet.getCurrentRequest().getParameter("lockInstCode");
	    if (lockInstCode == null && 
	        this.getCurrentInstitution() != null && 
	    	this.getCurrentInstitution().getInstCode() != null){
	    	lockInstCode = this.getCurrentInstitution().getInstCode();
	    }
	    if (lockInstCode != null){
			this.getLockrecord().getParameters().getFs_lockrecord().setREFERENCE_ID_IN(lockInstCode);
			this.getLockrecord().getParameters().getFs_lockrecord().setREFERENCE_TYPE_IN("INSTITUTION");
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
	
	/**
	 * Action Event Handler for the control with id='unLockButton'
	 */
	public String unLockButton_action() {
	    String lockInstCode = PortalServlet.getCurrentRequest().getParameter("lockInstCode");
	    if (lockInstCode == null && 
		        this.getCurrentInstitution() != null && 
		    	this.getCurrentInstitution().getInstCode() != null){
		    	lockInstCode = this.getCurrentInstitution().getInstCode();
		    }

	    if ("Y".equalsIgnoreCase(this.getCourseLockedByAnother())){
			this.getUnlockrecord().getParameters().getFs_unlockrecord().setREFERENCE_ID_IN(lockInstCode);
//          ONLY SEND THE inst code IF THE USER IS A SUPERUSER AND THIS INSTITUTION IS LOCKED BY SOMEONE ELSE.	   
	    }
	    else{
			this.getUnlockrecord().getParameters().getFs_unlockrecord().setREFERENCE_ID_IN(null);
	    }
		this.getUnlockrecord().getParameters().getFs_unlockrecord().setREFERENCE_TYPE_IN("INSTITUTION");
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
	
	public String getCourseLockedByAnother() {
		return courseLockedByAnother;
	}



	public void setCourseLockedByAnother(String courseLockedByAnother) {
		this.courseLockedByAnother = courseLockedByAnother;
	}




	/**
	 * Action Event Handler for the control with id='cancelInstTermbutton'
	 */
	public String cancelInstTermbutton_action() {
	    if (!"Y".equalsIgnoreCase(this.getCourseLockedByAnother())){
	    	unLockButton_action();
	    }
	    return null;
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


	public caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getchangecreatedby_wsd.GetChangeCreatedBy1 getGetChangeCreatedBy()  {
		if (getChangeCreatedBy == null) {
		    getChangeCreatedBy = (caf.war.STEPS_UI_Authorise_Termdates.wsclient.steps_ui_maintenance.authorisetermdates.wsd.getchangecreatedby_wsd.GetChangeCreatedBy1)resolveExpression("#{GetChangeCreatedBy}");
		}
	
	    resolveDataBinding(GETCHANGECREATEDBY_PROPERTY_BINDINGS, getChangeCreatedBy, "getChangeCreatedBy", false, false);
		return getChangeCreatedBy;
	}

	}

