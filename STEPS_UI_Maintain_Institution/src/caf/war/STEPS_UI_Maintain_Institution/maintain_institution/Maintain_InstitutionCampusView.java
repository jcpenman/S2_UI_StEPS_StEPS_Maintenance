package caf.war.STEPS_UI_Maintain_Institution.maintain_institution;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.portal.framework.impl.PortalServlet;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "Maintain_InstitutionCampusView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Maintain_Institution/Campus", beanType = BeanType.PAGE)
public class Maintain_InstitutionCampusView  extends   com.webmethods.caf.faces.bean.BasePortletPageBean {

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
	private static final String[][] CURRENTINST_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CURRENTCAMPUSDETAILS_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.AddCampusDetails addCampusDetails = null;
	private static final String[][] ADDCAMPUSDETAILS_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.CampusTransation campusTransation = null;
	private static final String[][] CAMPUSTRANSATION_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.maintain_institution.Maintain_Institution maintain_Institution = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.CurrentInst currentInst = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.CurrentCampusDetails currentCampusDetails = null;
	private java.lang.String currentCampus = null;	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.GetCampusInfo2_WSC getCampusInfo2 = null;
	private static final String[][] GETCAMPUSINFO2_PROPERTY_BINDINGS = new String[][] {
		{"#{getCampusInfo2.authCredentials.authenticationMethod}", "1"},
		{"#{getCampusInfo2.authCredentials.requiresAuth}", "true"},
		{"#{getCampusInfo2.autoRefresh}", "false"},
		{"#{getCampusInfo2.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:getCampusInfo_WSD"},
		{"#{getCampusInfo2.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCampusInfo2.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getCampusInfo2.parameters.getCampusInfo.instCode_in}", "#{Maintain_InstitutionCampusView.currentInst.currentInstCode}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider campusInfoProvider2 = null;
	private static final String[][] CAMPUSINFOPROVIDER2_PROPERTY_BINDINGS = new String[][] {
		{"#{campusInfoProvider2.rowVariable}", "campusInfo"},
		{"#{campusInfoProvider2.valueBinding}", "#{campusInfo.value}"},
		{"#{campusInfoProvider2.labelBinding}", "#{campusInfo.label}"},
		{"#{campusInfoProvider2.array}", "#{Maintain_InstitutionCampusView.getCampusInfo2.result.campusInfo}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updatecampus_wsd.UpdateCampus_WSC updateCampus = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusdetail_wsd.GetCampusDetail_WSC getCampusDetail = null;
	private static final String[][] GETCAMPUSDETAIL_PROPERTY_BINDINGS = new String[][] {
		{"#{getCampusDetail.authCredentials.authenticationMethod}", "1"},
		{"#{getCampusDetail.authCredentials.requiresAuth}", "true"},
		{"#{getCampusDetail.autoRefresh}", "false"},
		{"#{getCampusDetail.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:getCampusDetail_WSD"},
		{"#{getCampusDetail.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCampusDetail.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertcampus_wsd.InsertCampus_WSC insertCampus = null;
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider validationMessagesProvider3 = null;
	private static final String[][] VALIDATIONMESSAGESPROVIDER3_PROPERTY_BINDINGS = new String[][] {
		{"#{ValidationMessagesProvider3.rowType}", "java.lang.String"},
		{"#{ValidationMessagesProvider3.rowVariable}", "validationMessage"},
		{"#{ValidationMessagesProvider3.rowIdBinding}", "#{validationMessage}"},
		{"#{ValidationMessagesProvider3.list}", "#{Maintain_InstitutionCampusView.campusTransation.validationMessages}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.IsPostcodeValid_WSC isPostcodeValid = null;
	private static final String[][] ISPOSTCODEVALID_PROPERTY_BINDINGS = new String[][] {
		{"#{isPostcodeValid.authCredentials.authenticationMethod}", "1"},
		{"#{isPostcodeValid.authCredentials.requiresAuth}", "true"},
		{"#{isPostcodeValid.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{isPostcodeValid.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{isPostcodeValid.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Validation.WSD:isPostcodeValid_WSD"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.isbankdetailsvalid_wsd.IsBankDetailsValid_WSC isBankDetailsValid = null;
	private static final String[][] ISBANKDETAILSVALID_PROPERTY_BINDINGS = new String[][] {
		{"#{isBankDetailsValid.authCredentials.authenticationMethod}", "1"},
		{"#{isBankDetailsValid.authCredentials.requiresAuth}", "true"},
		{"#{isBankDetailsValid.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{isBankDetailsValid.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{isBankDetailsValid.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Validation.WSD:isBankDetailsValid_WSD"},
	};
	private static final String[][] INSERTCAMPUS_PROPERTY_BINDINGS = new String[][] {
		{"#{insertCampus.authCredentials.authenticationMethod}", "1"},
		{"#{insertCampus.authCredentials.requiresAuth}", "true"},
		{"#{insertCampus.autoRefresh}", "false"},
		{"#{insertCampus.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:insertCampus_WSD"},
		{"#{insertCampus.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertCampus.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{insertCampus.parameters.insertCampus.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private static final String[][] UPDATECAMPUS_PROPERTY_BINDINGS = new String[][] {
		{"#{updateCampus.authCredentials.authenticationMethod}", "1"},
		{"#{updateCampus.authCredentials.requiresAuth}", "true"},
		{"#{updateCampus.autoRefresh}", "false"},
		{"#{updateCampus.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:updateCampus_WSD"},
		{"#{updateCampus.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateCampus.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateCampus.parameters.updateCampus.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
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

	
	public caf.war.STEPS_UI_Maintain_Institution.maintain_institution.Maintain_Institution getMaintain_Institution()  {
		if (maintain_Institution == null) {
		    maintain_Institution = (caf.war.STEPS_UI_Maintain_Institution.maintain_institution.Maintain_Institution)resolveExpression("#{Maintain_Institution}");
		}
		return maintain_Institution;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.CurrentInst getCurrentInst()  {
		if (currentInst == null) {
		    currentInst = (caf.war.STEPS_UI_Maintain_Institution.CurrentInst)resolveExpression("#{currentInst}");
		}
	
	    resolveDataBinding(CURRENTINST_PROPERTY_BINDINGS, currentInst, "currentInst", false, false);
		return currentInst;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.GetCampusInfo2_WSC getGetCampusInfo2()  {
		if (getCampusInfo2 == null) {
		    getCampusInfo2 = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusinfo_wsd.GetCampusInfo2_WSC)resolveExpression("#{GetCampusInfo2}");
		}
	
	    resolveDataBinding(GETCAMPUSINFO2_PROPERTY_BINDINGS, getCampusInfo2, "getCampusInfo2", false, false);
		return getCampusInfo2;
	}

	
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCampusInfoProvider2()  {
		if (campusInfoProvider2 == null) {
		    campusInfoProvider2 = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{CampusInfoProvider2}");
		}
	
	    resolveDataBinding(CAMPUSINFOPROVIDER2_PROPERTY_BINDINGS, campusInfoProvider2, "campusInfoProvider2", false, false);
		return campusInfoProvider2;
	}


	public caf.war.STEPS_UI_Maintain_Institution.CurrentCampusDetails getCurrentCampusDetails()  {
		if (currentCampusDetails == null) {
		    currentCampusDetails = (caf.war.STEPS_UI_Maintain_Institution.CurrentCampusDetails)resolveExpression("#{currentCampusDetails}");
		}
	
	    resolveDataBinding(CURRENTCAMPUSDETAILS_PROPERTY_BINDINGS, currentCampusDetails, "currentCampusDetails", false, false);
		return currentCampusDetails;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updatecampus_wsd.UpdateCampus_WSC getUpdateCampus()  {
		if (updateCampus == null) {
		    updateCampus = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updatecampus_wsd.UpdateCampus_WSC)resolveExpression("#{UpdateCampus}");
		}
	
	    resolveDataBinding(UPDATECAMPUS_PROPERTY_BINDINGS, updateCampus, "updateCampus", false, false);
		return updateCampus;
	}
	
	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusdetail_wsd.GetCampusDetail_WSC getGetCampusDetail()  {
		if (getCampusDetail == null) {
		    getCampusDetail = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getcampusdetail_wsd.GetCampusDetail_WSC)resolveExpression("#{GetCampusDetail}");
		}

	    resolveDataBinding(GETCAMPUSDETAIL_PROPERTY_BINDINGS, getCampusDetail, "getCampusDetail", false, false);
		return getCampusDetail;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertcampus_wsd.InsertCampus_WSC getInsertCampus()  {
		if (insertCampus == null) {
		    insertCampus = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertcampus_wsd.InsertCampus_WSC)resolveExpression("#{InsertCampus}");
		}

	    resolveDataBinding(INSERTCAMPUS_PROPERTY_BINDINGS, insertCampus, "insertCampus", false, false);
		return insertCampus;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.AddCampusDetails getAddCampusDetails()  {
		if (addCampusDetails == null) {
		    addCampusDetails = (caf.war.STEPS_UI_Maintain_Institution.AddCampusDetails)resolveExpression("#{addCampusDetails}");
		}
	
	    resolveDataBinding(ADDCAMPUSDETAILS_PROPERTY_BINDINGS, addCampusDetails, "addCampusDetails", false, false);
		return addCampusDetails;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.CampusTransation getCampusTransation()  {
		if (campusTransation == null) {
		    campusTransation = (caf.war.STEPS_UI_Maintain_Institution.CampusTransation)resolveExpression("#{campusTransation}");
		}
	
	    resolveDataBinding(CAMPUSTRANSATION_PROPERTY_BINDINGS, campusTransation, "campusTransation", false, false);
		return campusTransation;
	}

	
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getValidationMessagesProvider3()  {
		if (validationMessagesProvider3 == null) {
		    validationMessagesProvider3 = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ValidationMessagesProvider3}");
		}
	
	    resolveDataBinding(VALIDATIONMESSAGESPROVIDER3_PROPERTY_BINDINGS, validationMessagesProvider3, "validationMessagesProvider3", false, false);
		return validationMessagesProvider3;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.IsPostcodeValid_WSC getIsPostcodeValid()  {
		if (isPostcodeValid == null) {
		    isPostcodeValid = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.IsPostcodeValid_WSC)resolveExpression("#{IsPostcodeValid}");
		}
	
	    resolveDataBinding(ISPOSTCODEVALID_PROPERTY_BINDINGS, isPostcodeValid, "isPostcodeValid", false, false);
		return isPostcodeValid;
	}
	

	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.isbankdetailsvalid_wsd.IsBankDetailsValid_WSC getIsBankDetailsValid()  {
		if (isBankDetailsValid == null) {
		    isBankDetailsValid = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.isbankdetailsvalid_wsd.IsBankDetailsValid_WSC)resolveExpression("#{IsBankDetailsValid}");
		}
	
	    resolveDataBinding(ISBANKDETAILSVALID_PROPERTY_BINDINGS, isBankDetailsValid, "isBankDetailsValid", false, false);
		return isBankDetailsValid;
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


	private java.lang.String courseLocked;
	private java.lang.String courseLockMessage;
	private java.lang.String courseLockedByAnother;
	
	private static final String VALIDATION_EMPTY_FIELD_SUFFIX_MSG = " cannot be empty.";	
	private static boolean debugSwitch = false;
	
	
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.resetTransaction();
		    this.setCurrentCampus("");    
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
		this.getGetCampusInfo2().refresh();
		if(this.getCurrentCampus().equalsIgnoreCase("")){
			this.setCampusDetails();
		}		
		isLocked();
	}
	
	
	public void setCampusDetails(){	
		try{
			if((this.getGetCampusInfo2().getResult().getCampusInfo()[0] != null) &&
					(this.getGetCampusInfo2().getResult().getCampusInfo()[0].getValue()!=null) && 
					!(this.getGetCampusInfo2().getResult().getCampusInfo()[0].getValue().equalsIgnoreCase(""))){
				this.setCurrentCampus(this.getGetCampusInfo2().getResult().getCampusInfo()[0].getValue());
				//log("The Current value is *****************" + this.getGetCampusInfo2().getResult().getCampusInfo()[0].getValue());
				//log("The Current label is *****************" + this.getGetCampusInfo2().getResult().getCampusInfo()[0].getLabel());
				this.getGetCampusDetail().getParameters().getGetCampusDetails().setCampusCode_in(this.getCurrentCampus());
			}
			else {
				// No campus found, reset campus details
				this.getGetCampusDetail().getParameters().getGetCampusDetails().setCampusCode_in("");
			}
			this.getGetCampusDetail().refresh();
			this.populateCurrentCampusDetails();
		} catch(Exception e) {
			log("Exception in setCampusDetails: " + e.getMessage());
		}
	}
	
	
	public void populateCurrentCampusDetails(){
		this.getCurrentCampusDetails().setName(this.getGetCampusDetail().getResult().getCampusDetails().getName());
		this.getCurrentCampusDetails().setCampusCode(this.getGetCampusDetail().getResult().getCampusDetails().getCampus_code());
		this.getCurrentCampusDetails().setPostCode(this.getGetCampusDetail().getResult().getCampusDetails().getPostcode());
		this.getCurrentCampusDetails().setHouseNoName(this.getGetCampusDetail().getResult().getCampusDetails().getHouse_no_name());
		this.getCurrentCampusDetails().setAddr1(this.getGetCampusDetail().getResult().getCampusDetails().getAddr_l1());
		this.getCurrentCampusDetails().setAddr2(this.getGetCampusDetail().getResult().getCampusDetails().getAddr_l2());
		this.getCurrentCampusDetails().setAddr3(this.getGetCampusDetail().getResult().getCampusDetails().getAddr_l3());
		this.getCurrentCampusDetails().setAddr4(this.getGetCampusDetail().getResult().getCampusDetails().getAddr_l4());
		this.getCurrentCampusDetails().setPayMethod(this.getGetCampusDetail().getResult().getCampusDetails().getPayment_method());
		this.getCurrentCampusDetails().setBankName(this.getGetCampusDetail().getResult().getCampusDetails().getBank_name());
		this.getCurrentCampusDetails().setBankPostCode(this.getGetCampusDetail().getResult().getCampusDetails().getBank_post_code());
		this.getCurrentCampusDetails().setBankHouseId(this.getGetCampusDetail().getResult().getCampusDetails().getBank_house_no_name());
		this.getCurrentCampusDetails().setBankAddr1(this.getGetCampusDetail().getResult().getCampusDetails().getBank_addr_l1());
		this.getCurrentCampusDetails().setBankdAddr2(this.getGetCampusDetail().getResult().getCampusDetails().getBank_addr_l2());
		this.getCurrentCampusDetails().setBankAddr3(this.getGetCampusDetail().getResult().getCampusDetails().getBank_addr_l3());
		this.getCurrentCampusDetails().setBankAddr4(this.getGetCampusDetail().getResult().getCampusDetails().getBank_addr_l4());
		this.getCurrentCampusDetails().setBankdsortcode(this.getGetCampusDetail().getResult().getCampusDetails().getBank_sort_code());
		this.getCurrentCampusDetails().setBankdaccount(this.getGetCampusDetail().getResult().getCampusDetails().getAccount_no());
	}
	

	/**
	 * Action Event Handler for the control with id='showAddCampus'
	 */
	public String showAddCampus_action() {
		this.resetTransaction();
	    this.resetAddCampusDetails();
	    return null;
	}
		
	
	private void resetTransaction() {
		if (this.getCampusTransation() != null) {
			this.getCampusTransation().setIsValid(null);
			this.getCampusTransation().setIsTransactionSuccessful(null);
			this.getCampusTransation().setSuccessMessage("");
			if (this.getCampusTransation().getValidationMessages() != null) {
				this.getCampusTransation().getValidationMessages().clear();				
			}
		}
	}		
	
	
	public void resetAddCampusDetails(){
		this.getAddCampusDetails().setName("");
		this.getAddCampusDetails().setCampusCode("");
		this.getAddCampusDetails().setPostCode("");
		this.getAddCampusDetails().setHouseNoName("");
		this.getAddCampusDetails().setAddr1("");
		this.getAddCampusDetails().setAddr2("");
		this.getAddCampusDetails().setAddr3("");
		this.getAddCampusDetails().setAddr4("");
		this.getAddCampusDetails().setPayMethod("B");
		this.getAddCampusDetails().setBankName("");
		this.getAddCampusDetails().setBankPostCode("");
		this.getAddCampusDetails().setBankHouseId("");
		this.getAddCampusDetails().setBankAddr1("");
		this.getAddCampusDetails().setBankdAddr2("");
		this.getAddCampusDetails().setBankAddr3("");
		this.getAddCampusDetails().setBankAddr4("");
		this.getAddCampusDetails().setBankdsortcode("");
		this.getAddCampusDetails().setBankdaccount("");
	}
	

	/**
	 * Action Event Handler for the control with id='addCampusButton'
	 */
	public String addCampusButton_action() {
	    try{
	    	this.resetTransaction();		
		    this.validateAddCampusDetails();	    
		    if(this.getCampusTransation().getIsValid().equalsIgnoreCase("true")){
		    	this.populateAddCampusDetails();
		    	this.getInsertCampus().refresh();
		
	    		if (this.getInsertCampus().getResult().getError_boolean().equalsIgnoreCase("true")) {
	    			this.getCampusTransation().setIsTransactionSuccessful("false");
	    			this.getCampusTransation().getValidationMessages().add("Unexpected Error - Campus has not been saved");
	    			this.getValidationMessagesProvider3().refresh();
	    		}
	    		else {
	    			this.getCampusTransation().setIsTransactionSuccessful("true");
	    			this.getCampusTransation().setSuccessMessage("Campus " + this.getAddCampusDetails().getName() + " has successfully been added.");	    			
	    			this.getGetCampusInfo2().refresh();
	    		}
		    }
	    } catch(Exception e) {
	    	log("Exception in addCampusButton_action: " + e.getMessage());
	    }			    
	    return null;
	}	

	
	public void validateAddCampusDetails() {	
		if(this.getAddCampusDetails().getCampusCode().equalsIgnoreCase("")){this.getCampusTransation().getValidationMessages().add("Campus Code" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getAddCampusDetails().getName().equalsIgnoreCase("")){this.getCampusTransation().getValidationMessages().add("Campus Name" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}		
		// Validate Campus Postcode Format
		if(!this.getAddCampusDetails().getPostCode().equalsIgnoreCase("")){
			if (!isPostcodeValid(this.getAddCampusDetails().getPostCode())) {
				this.getCampusTransation().getValidationMessages().add("Postcode for Campus must be a valid format.");
			}
		}
		// Validate Bank Postcode Format
		if(!this.getAddCampusDetails().getBankPostCode().equalsIgnoreCase("")){
			if (!isPostcodeValid(this.getAddCampusDetails().getBankPostCode())) {
				this.getCampusTransation().getValidationMessages().add("Postcode for Bank must be a valid format.");
			}			
		}			
		// Validate Bank Account No and Sort Code if either have been entered 
		if(!this.getAddCampusDetails().getBankdaccount().equalsIgnoreCase("") || !this.getAddCampusDetails().getBankdsortcode().equalsIgnoreCase("")){
			if (!isBankDetailsValid(this.getAddCampusDetails().getBankdaccount(), this.getAddCampusDetails().getBankdsortcode() )) {
				String bankDetailsValidationMsg = this.getIsBankDetailsValid().getResult().getError_text();
				this.getCampusTransation().getValidationMessages().add(bankDetailsValidationMsg);
			}
		}			
		if(this.getCampusTransation().getValidationMessages().isEmpty()) {
			this.getCampusTransation().setIsValid("true");}
		else {
			this.getCampusTransation().setIsValid("false");
			logDebug("Size of validation message list is " + this.getCampusTransation().getValidationMessages().size());
			this.getValidationMessagesProvider3().refresh();
		}
	}
		
	
	public void validateUpdateCampusDetails() {	
		if(this.getCurrentCampusDetails().getCampusCode().equalsIgnoreCase("")){this.getCampusTransation().getValidationMessages().add("Campus Code" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getCurrentCampusDetails().getName().equalsIgnoreCase("")){this.getCampusTransation().getValidationMessages().add("Campus Name" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		// Validate Campus Postcode Format
		if(!this.getCurrentCampusDetails().getPostCode().equalsIgnoreCase("")){
			if (!isPostcodeValid(this.getCurrentCampusDetails().getPostCode())) {
				this.getCampusTransation().getValidationMessages().add("Postcode for Campus must be a valid format.");
			}
		}
		// Validate Bank Postcode Format
		if(!this.getCurrentCampusDetails().getBankPostCode().equalsIgnoreCase("")){
			if (!isPostcodeValid(this.getCurrentCampusDetails().getBankPostCode())) {
				this.getCampusTransation().getValidationMessages().add("Postcode for Bank must be a valid format.");
			}			
		}	
		// Validate Bank Account No and Sort Code if either have been entered 
		if(!this.getCurrentCampusDetails().getBankdaccount().equalsIgnoreCase("") || !this.getCurrentCampusDetails().getBankdsortcode().equalsIgnoreCase("")){
			if (!isBankDetailsValid(this.getCurrentCampusDetails().getBankdaccount(), this.getCurrentCampusDetails().getBankdsortcode() )) {
				String bankDetailsValidationMsg = this.getIsBankDetailsValid().getResult().getError_text();
				this.getCampusTransation().getValidationMessages().add(bankDetailsValidationMsg);
			}
		}				
		if(this.getCampusTransation().getValidationMessages().isEmpty()) {
			this.getCampusTransation().setIsValid("true");}
		else {
			this.getCampusTransation().setIsValid("false");
			//log("Size of validation message list is " + this.getCampusTransation().getValidationMessages().size());
			this.getValidationMessagesProvider3().refresh();
		}
	}
	
	
	private boolean isBankDetailsValid(String accountNo, String sortCode) {
		boolean isValid = false;
		if (accountNo != null || sortCode != null) {
			this.getIsBankDetailsValid().getParameters().getIsBankDetailsValid().setAccountNo_in(accountNo);
			this.getIsBankDetailsValid().getParameters().getIsBankDetailsValid().setSortCode_in(sortCode);
			this.getIsBankDetailsValid().refresh();
			if (this.getIsBankDetailsValid().getResult().getIsValid().equalsIgnoreCase("true")) {
				isValid = true;
			}
		}
		return isValid;
	}
	
	
	private boolean isPostcodeValid(String postcode) {
		boolean isValid = false;
		if (postcode != null) {
			this.getIsPostcodeValid().getParameters().getIsPostcodeValid().setPostcode(postcode);
			this.getIsPostcodeValid().refresh();
			if (this.getIsPostcodeValid().getResult().getIsValid().equalsIgnoreCase("true")) {
				isValid = true;
			}
		}
		return isValid;
	}
	
	
	public void populateAddCampusDetails(){
		//log(this.getCurrentInst().getCurrentInstCode());
		//log(this.getAddCampusDetails().getName());
		//log(this.getAddCampusDetails().getCampusCode());
		this.getInsertCampus().getParameters().getInsertCampus().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
		this.getInsertCampus().getParameters().getInsertCampus().setCampusName_in(this.getAddCampusDetails().getName());
		this.getInsertCampus().getParameters().getInsertCampus().setCampusCode_in(this.getAddCampusDetails().getCampusCode());
		this.getInsertCampus().getParameters().getInsertCampus().setPost_code_in(this.getAddCampusDetails().getPostCode());
		this.getInsertCampus().getParameters().getInsertCampus().setHouse_no_in(this.getAddCampusDetails().getHouseNoName());
		this.getInsertCampus().getParameters().getInsertCampus().setAddress_l1_in(this.getAddCampusDetails().getAddr1());
		this.getInsertCampus().getParameters().getInsertCampus().setAddress_l2_in(this.getAddCampusDetails().getAddr2());
		this.getInsertCampus().getParameters().getInsertCampus().setAddress_l3_in(this.getAddCampusDetails().getAddr3());
		this.getInsertCampus().getParameters().getInsertCampus().setAddress_l4_in(this.getAddCampusDetails().getAddr4());
		this.getInsertCampus().getParameters().getInsertCampus().setPay_method_in(this.getAddCampusDetails().getPayMethod());
		this.getInsertCampus().getParameters().getInsertCampus().setBankName_in(this.getAddCampusDetails().getBankName());
		this.getInsertCampus().getParameters().getInsertCampus().setBankPostcode_in(this.getAddCampusDetails().getBankPostCode());
		this.getInsertCampus().getParameters().getInsertCampus().setBankHouseName_in(this.getAddCampusDetails().getBankPostCode());
		this.getInsertCampus().getParameters().getInsertCampus().setBankHouseName_in(this.getAddCampusDetails().getBankHouseId());
		this.getInsertCampus().getParameters().getInsertCampus().setBankAddr1_in(this.getAddCampusDetails().getBankAddr1());
		this.getInsertCampus().getParameters().getInsertCampus().setBankAddr2_in(this.getAddCampusDetails().getBankdAddr2());
		this.getInsertCampus().getParameters().getInsertCampus().setBankAddr3_in(this.getAddCampusDetails().getBankAddr3());
		this.getInsertCampus().getParameters().getInsertCampus().setBankAddr4_in(this.getAddCampusDetails().getBankAddr4());
		this.getInsertCampus().getParameters().getInsertCampus().setBankSortCode_in(this.getAddCampusDetails().getBankdsortcode());
		this.getInsertCampus().getParameters().getInsertCampus().setBankAccNo_in(this.getAddCampusDetails().getBankdaccount());
	}

	
	/**
	 * Action Event Handler for the control with id='updateCampus'
	 */
	public String updateCampus_action() {
		//log("New campus code is ***************" + this.getCurrentCampus());
		this.getGetCampusDetail().getParameters().getGetCampusDetails().setCampusCode_in(this.getCurrentCampus());
		this.getGetCampusDetail().refresh();
		this.populateCurrentCampusDetails();
	    return null;
	}


	/**
	 * Action Event Handler for the control with id='updateCampusButton'
	 */
	public String updateCampusButton_action() {
		this.resetTransaction();
	    this.validateUpdateCampusDetails();	    
	    if(this.getCampusTransation().getIsValid().equalsIgnoreCase("true")){		
		    this.populateUpdateCampusDetails();
		    try{
			    this.getUpdateCampus().refresh();
				this.getGetCampusDetail().refresh();
	    		if (this.getGetCampusDetail().getResult().getError_boolean().equalsIgnoreCase("true")) {
	    			this.getCampusTransation().setIsTransactionSuccessful("false");
	    			this.getCampusTransation().getValidationMessages().add("Unexpected Error - Campus has not been saved");
	    			this.getValidationMessagesProvider3().refresh();
	    		}
	    		else {
	    			this.getCampusTransation().setIsTransactionSuccessful("true");
	    			this.getCampusTransation().setSuccessMessage("Campus " + this.getCurrentCampusDetails().getName() + " has successfully been updated.");	    				    			
	    		}	    		
		    }
		    catch(Exception e){
		    	log("Exception in updateCampusButton_action: " + e.getMessage());
		    }
		    this.populateCurrentCampusDetails();
	    }
		return null;
	}
	
	
	public void populateUpdateCampusDetails(){
		this.getUpdateCampus().getParameters().getUpdateCampus().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
		this.getUpdateCampus().getParameters().getUpdateCampus().setCampusCode_in(this.getCurrentCampusDetails().getCampusCode());
		this.getUpdateCampus().getParameters().getUpdateCampus().setCampusName_in(this.getCurrentCampusDetails().getName());
		this.getUpdateCampus().getParameters().getUpdateCampus().setPost_code_in(this.getCurrentCampusDetails().getPostCode());
		this.getUpdateCampus().getParameters().getUpdateCampus().setHouse_no_in(this.getCurrentCampusDetails().getHouseNoName());
		this.getUpdateCampus().getParameters().getUpdateCampus().setAddress_l1_in(this.getCurrentCampusDetails().getAddr1());
		this.getUpdateCampus().getParameters().getUpdateCampus().setAddress_l2_in(this.getCurrentCampusDetails().getAddr2());
		this.getUpdateCampus().getParameters().getUpdateCampus().setAddress_l3_in(this.getCurrentCampusDetails().getAddr3());
		this.getUpdateCampus().getParameters().getUpdateCampus().setAddress_l4_in(this.getCurrentCampusDetails().getAddr4());
		this.getUpdateCampus().getParameters().getUpdateCampus().setPay_method_in(this.getCurrentCampusDetails().getPayMethod());
		this.getUpdateCampus().getParameters().getUpdateCampus().setBankName_in(this.getCurrentCampusDetails().getBankName());
		this.getUpdateCampus().getParameters().getUpdateCampus().setBankPostcode_in(this.getCurrentCampusDetails().getBankPostCode());
		this.getUpdateCampus().getParameters().getUpdateCampus().setBankHouseName_in(this.getCurrentCampusDetails().getBankHouseId());
		this.getUpdateCampus().getParameters().getUpdateCampus().setBankAddr1_in(this.getCurrentCampusDetails().getBankAddr1());
		this.getUpdateCampus().getParameters().getUpdateCampus().setBankAddr2_in(this.getCurrentCampusDetails().getBankdAddr2());
		this.getUpdateCampus().getParameters().getUpdateCampus().setBankAddr3_in(this.getCurrentCampusDetails().getBankAddr3());
		this.getUpdateCampus().getParameters().getUpdateCampus().setBankAddr4_in(this.getCurrentCampusDetails().getBankAddr4());
		this.getUpdateCampus().getParameters().getUpdateCampus().setBankSortCode_in(this.getCurrentCampusDetails().getBankdsortcode());
		this.getUpdateCampus().getParameters().getUpdateCampus().setBankAccNo_in(this.getCurrentCampusDetails().getBankdaccount());		
	}		
	
	
	/**
	 * Action Event Handler for the control with id='button1'
	 */
	public String validationMsgConfirmBtn_action() {
	    this.resetTransaction();
	    return null;
	}


	/**
	 * Action Event Handler for the control with id='successfulUpdateConfirmBtn'
	 */
	public String successfulUpdateConfirmBtn_action() {
		this.resetTransaction();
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

	
	public java.lang.String getCurrentCampus()  {
		return currentCampus;
	}

	
	public void setCurrentCampus(java.lang.String currentCampus)  {
		this.currentCampus = currentCampus;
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
	 * Action Event Handler for the control with id='lockButton'
	 */
	public String lockButton_action() {
		logDebug("lockButton_action");		
	    String lockInstCode = PortalServlet.getCurrentRequest().getParameter("lockInstCode");	    
	    if (lockInstCode == null && 
	    	this.getCurrentInst() != null && 
	    	this.getCurrentInst().getCurrentInstCode() != null){
	    	lockInstCode = this.getCurrentInst().getCurrentInstCode();
	    }
	    if (lockInstCode != null){
	    	this.getLockRecord().getParameters().getFs_lockrecord().setREFERENCE_ID_IN(lockInstCode);
			this.getLockRecord().getParameters().getFs_lockrecord().setREFERENCE_TYPE_IN("INSTITUTION");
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


	/**
	 * Action Event Handler for the control with id='unLockButton'
	 */
	public String unLockButton_action() {
		String lockInstCode = PortalServlet.getCurrentRequest().getParameter("lockInstCode");
	    if (lockInstCode == null && 
	        this.getCurrentInst() != null && 
	    	this.getCurrentInst().getCurrentInstCode() != null) {
	    	lockInstCode = this.getCurrentInst().getCurrentInstCode();
	    }
	    if (this.getCourseLockedByAnother().equalsIgnoreCase("Y")) {
	    	//ONLY SEND THE crse_id IF THE USER IS A SUPERUSER AND THIS COURSE IS LOCKED BY SOMEONE ELSE.	    	
			this.getUnlockRecord().getParameters().getFs_unlockrecord().setREFERENCE_ID_IN(lockInstCode);
	    }
	    else {
	    	this.getUnlockRecord().getParameters().getFs_unlockrecord().setREFERENCE_ID_IN(null);
	    }
	    
		this.getUnlockRecord().getParameters().getFs_unlockrecord().setREFERENCE_TYPE_IN("INSTITUTION");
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
	
	
	private void logDebug(String debugMsg) {
		if (debugSwitch) {
			log(debugMsg);
		}
	}	
	
}