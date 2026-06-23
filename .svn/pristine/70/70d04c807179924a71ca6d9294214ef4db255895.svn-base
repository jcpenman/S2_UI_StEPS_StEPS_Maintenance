package caf.war.STEPS_UI_Maintain_Institution.maintain_institution;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.portal.framework.impl.PortalServlet;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;


@ManagedBean(name = "Maintain_InstitutionBankView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Maintain_Institution/Bank", beanType = BeanType.PAGE)
public class Maintain_InstitutionBankView  extends   com.webmethods.caf.faces.bean.BasePortletPageBean {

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
	private static final String[][] INSTBANKDETAILS_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.maintain_institution.Maintain_Institution maintain_Institution = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.CurrentInst currentInst = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.InstBankDetails instBankDetails = null;	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstbankdetails_wsd.GetInstBankDetails_WSC getInstBankDetails = null;
	private static final String[][] GETINSTBANKDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getInstBankDetails.authCredentials.authenticationMethod}", "1"},
		{"#{getInstBankDetails.authCredentials.requiresAuth}", "true"},
		{"#{getInstBankDetails.autoRefresh}", "true"},
		{"#{getInstBankDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:getInstBankDetails_WSD"},
		{"#{getInstBankDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getInstBankDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getInstBankDetails.parameters.getInstBankDetails.instCode_in}", "#{Maintain_InstitutionBankView.currentInst.currentInstCode}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstbankdetails_wsd.UpdateInstBankDetails_WSC updateInstBankDetails = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.IsPostcodeValid_WSC isPostcodeValid = null;
	private static final String[][] ISPOSTCODEVALID_PROPERTY_BINDINGS = new String[][] {
		{"#{isPostcodeValid.authCredentials.authenticationMethod}", "1"},
		{"#{isPostcodeValid.authCredentials.requiresAuth}", "true"},
		{"#{isPostcodeValid.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{isPostcodeValid.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{isPostcodeValid.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Validation.WSD:isPostcodeValid_WSD"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.BankTransaction bankTransaction = null;
	private static final String[][] BANKTRANSACTION_PROPERTY_BINDINGS = new String[][] {
	};
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider bankValidationMessagesProvider = null;
	private static final String[][] BANKVALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{BankValidationMessagesProvider.rowType}", "java.lang.String"},
		{"#{BankValidationMessagesProvider.rowVariable}", "validationMessage"},
		{"#{BankValidationMessagesProvider.rowIdBinding}", "#{validationMessage}"},
		{"#{BankValidationMessagesProvider.list}", "#{Maintain_InstitutionBankView.bankTransaction.validationMessages}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.isbankdetailsvalid_wsd.IsBankDetailsValid_WSC isBankDetailsValid = null;
	private static final String[][] ISBANKDETAILSVALID_PROPERTY_BINDINGS = new String[][] {
		{"#{isBankDetailsValid.authCredentials.authenticationMethod}", "1"},
		{"#{isBankDetailsValid.authCredentials.requiresAuth}", "true"},
		{"#{isBankDetailsValid.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{isBankDetailsValid.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{isBankDetailsValid.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Validation.WSD:isBankDetailsValid_WSD"},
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
	private static final String[][] UPDATEINSTBANKDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{updateInstBankDetails.authCredentials.authenticationMethod}", "1"},
		{"#{updateInstBankDetails.authCredentials.requiresAuth}", "true"},
		{"#{updateInstBankDetails.autoRefresh}", "false"},
		{"#{updateInstBankDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:updateInstBankDetails_WSD"},
		{"#{updateInstBankDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateInstBankDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateInstBankDetails.parameters.updateInstBankDetails.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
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

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstbankdetails_wsd.GetInstBankDetails_WSC getGetInstBankDetails()  {
		if (getInstBankDetails == null) {
		    getInstBankDetails = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstbankdetails_wsd.GetInstBankDetails_WSC)resolveExpression("#{GetInstBankDetails}");
		}
	
	    resolveDataBinding(GETINSTBANKDETAILS_PROPERTY_BINDINGS, getInstBankDetails, "getInstBankDetails", false, false);
		return getInstBankDetails;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.InstBankDetails getInstBankDetails()  {
		if (instBankDetails == null) {
		    instBankDetails = (caf.war.STEPS_UI_Maintain_Institution.InstBankDetails)resolveExpression("#{instBankDetails}");
		}
	
	    resolveDataBinding(INSTBANKDETAILS_PROPERTY_BINDINGS, instBankDetails, "instBankDetails", false, false);
		return instBankDetails;
	}


	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstbankdetails_wsd.UpdateInstBankDetails_WSC getUpdateInstBankDetails()  {
		if (updateInstBankDetails == null) {
		    updateInstBankDetails = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstbankdetails_wsd.UpdateInstBankDetails_WSC)resolveExpression("#{UpdateInstBankDetails}");
		}
	
	    resolveDataBinding(UPDATEINSTBANKDETAILS_PROPERTY_BINDINGS, updateInstBankDetails, "updateInstBankDetails", false, false);
		return updateInstBankDetails;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.IsPostcodeValid_WSC getIsPostcodeValid()  {
		if (isPostcodeValid == null) {
		    isPostcodeValid = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.IsPostcodeValid_WSC)resolveExpression("#{IsPostcodeValid}");
		}
	
	    resolveDataBinding(ISPOSTCODEVALID_PROPERTY_BINDINGS, isPostcodeValid, "isPostcodeValid", false, false);
		return isPostcodeValid;
	}
	
	
	public caf.war.STEPS_UI_Maintain_Institution.BankTransaction getBankTransaction()  {
		if (bankTransaction == null) {
		    bankTransaction = (caf.war.STEPS_UI_Maintain_Institution.BankTransaction)resolveExpression("#{BankTransaction}");
		}
	
	    resolveDataBinding(BANKTRANSACTION_PROPERTY_BINDINGS, bankTransaction, "bankTransaction", false, false);
		return bankTransaction;
	}


	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getBankValidationMessagesProvider()  {
		if (bankValidationMessagesProvider == null) {
		    bankValidationMessagesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{BankValidationMessagesProvider}");
		}
	
	    resolveDataBinding(BANKVALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, bankValidationMessagesProvider, "bankValidationMessagesProvider", false, false);
		return bankValidationMessagesProvider;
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
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;	
	}

	
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.getGetInstBankDetails().refresh();
		this.populateBankDetails();			
		isLocked();
	}
	
	
	/**
	 * Action Event Handler for the control with id='updateBank'
	 */
	public String updateBank_action() {
	    try{
			this.resetTransaction();	
			this.validateUpdateBankDetails();
			
	    	if(this.getBankTransaction().getIsValid().equalsIgnoreCase("true")) {	    			    		
	    		this.populateUpdateBankDetails();
	    		this.getUpdateInstBankDetails().refresh();
	    		
	    		if (this.getUpdateInstBankDetails().getResult().getError_boolean().equalsIgnoreCase("true")) {
	    			this.getBankTransaction().setIsTransactionSuccessful("false");
	    			this.getBankTransaction().getValidationMessages().add("Unexpected Error - Bank has not been saved");
	    			this.getBankValidationMessagesProvider().refresh();
	    		}
	    		else {
	    			this.getBankTransaction().setIsTransactionSuccessful("true");
	    			this.getGetInstBankDetails().refresh();
	    		}	    		
	    	}
	    } catch(Exception e){
	    	log("Exception in updateBank_action: " + e.getMessage());
	    }	    
	    return null;
	}
	
	
	private void populateBankDetails() {
		this.getInstBankDetails().setBankName(this.getGetInstBankDetails().getResult().getInstBankDetails().getBank_name());
		this.getInstBankDetails().setBankPostCode(this.getGetInstBankDetails().getResult().getInstBankDetails().getPost_code());
		this.getInstBankDetails().setBankHouseId(this.getGetInstBankDetails().getResult().getInstBankDetails().getHouse_name());
		this.getInstBankDetails().setBankAddr1(this.getGetInstBankDetails().getResult().getInstBankDetails().getAddr_L1());
		this.getInstBankDetails().setBankdAddr2(this.getGetInstBankDetails().getResult().getInstBankDetails().getAddr_L2());
		this.getInstBankDetails().setBankAddr3(this.getGetInstBankDetails().getResult().getInstBankDetails().getBank_addr_l3());
		this.getInstBankDetails().setBankAddr4(this.getGetInstBankDetails().getResult().getInstBankDetails().getBank_addr_l4());
		this.getInstBankDetails().setBankdsortcode(this.getGetInstBankDetails().getResult().getInstBankDetails().getBank_sort_code());
		this.getInstBankDetails().setBankdaccount(this.getGetInstBankDetails().getResult().getInstBankDetails().getAccount_no());
	}
	
	
	private void populateUpdateBankDetails() {
	    this.getUpdateInstBankDetails().getParameters().getUpdateInstBankDetails().setBankName_in(this.getInstBankDetails().getBankName());
	    this.getUpdateInstBankDetails().getParameters().getUpdateInstBankDetails().setBankPostcode_in(this.getInstBankDetails().getBankPostCode());
	    this.getUpdateInstBankDetails().getParameters().getUpdateInstBankDetails().setBankHouseName_in(this.getInstBankDetails().getBankHouseId());
	    this.getUpdateInstBankDetails().getParameters().getUpdateInstBankDetails().setBankAddr1_in(this.getInstBankDetails().getBankAddr1());
	    this.getUpdateInstBankDetails().getParameters().getUpdateInstBankDetails().setBankAddr2_in(this.getInstBankDetails().getBankdAddr2());
	    this.getUpdateInstBankDetails().getParameters().getUpdateInstBankDetails().setBankAddr3_in(this.getInstBankDetails().getBankAddr3());
	    this.getUpdateInstBankDetails().getParameters().getUpdateInstBankDetails().setBankAddr4_in(this.getInstBankDetails().getBankAddr4());
	    this.getUpdateInstBankDetails().getParameters().getUpdateInstBankDetails().setBankSortCode_in(this.getInstBankDetails().getBankdsortcode());
	    this.getUpdateInstBankDetails().getParameters().getUpdateInstBankDetails().setBankName_in(this.getInstBankDetails().getBankName());
	    this.getUpdateInstBankDetails().getParameters().getUpdateInstBankDetails().setBankAccNo_in(this.getInstBankDetails().getBankdaccount());
	    this.getUpdateInstBankDetails().getParameters().getUpdateInstBankDetails().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
	}
	
	
	private void resetTransaction() {
		if (this.getBankTransaction() != null) {
			this.getBankTransaction().setIsValid(null);
			this.getBankTransaction().setIsTransactionSuccessful(null);
			if (this.getBankTransaction().getValidationMessages() != null) {
				this.getBankTransaction().getValidationMessages().clear();				
			}
		}
	}		
		
	
	private void validateUpdateBankDetails() {		
		// Validate mandatory fields
		if(this.getInstBankDetails().getBankdsortcode().equalsIgnoreCase("")){this.getBankTransaction().getValidationMessages().add("Sort Code" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getInstBankDetails().getBankdaccount().equalsIgnoreCase("")){this.getBankTransaction().getValidationMessages().add("Account Number" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		
		// Validate Bank Postcode Format
		if(!this.getInstBankDetails().getBankPostCode().equalsIgnoreCase("")){
			if (!isPostcodeValid(this.getInstBankDetails().getBankPostCode())) {
				this.getBankTransaction().getValidationMessages().add("Postcode must be a valid format.");
			}
		}			
		// Validate Bank Account No and Sort Code if either have been entered 
		if(!this.getInstBankDetails().getBankdaccount().equalsIgnoreCase("") || !this.getInstBankDetails().getBankdsortcode().equalsIgnoreCase("")){
			if (!isBankDetailsValid(this.getInstBankDetails().getBankdaccount(), this.getInstBankDetails().getBankdsortcode() )) {
				String bankDetailsValidationMsg = this.getIsBankDetailsValid().getResult().getError_text();
				this.getBankTransaction().getValidationMessages().add(bankDetailsValidationMsg);
			}
		}		
		if(this.getBankTransaction().getValidationMessages().isEmpty()) {
			this.getBankTransaction().setIsValid("true");}
		else {
			this.getBankTransaction().setIsValid("false");			
			this.getBankValidationMessagesProvider().refresh();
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


	/**
	 * Action Event Handler for the control with id='validationMsgConfirmBtn'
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


	private void isLocked() {
		logDebug("isLocked");		
		//log("lockInstCode: "+  PortalServlet.getCurrentRequest().getParameter("lockInstCode"));
		//log("this.getGetCourseDetails().getResult().getCourseDetails().getCRSE_ID()"+this.getCurrentInstitution().getInstCode());
		//log("queryChange: "+  PortalServlet.getCurrentRequest().getParameter("queryChange"));	    	    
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

	    if (lockInstCode != null){
	    	//this.getUnlockrecord().getParameters().getFs_unlockrecord().setREFERENCE_ID_IN(lockInstCode);
	    	//ONLY SEND THE crse_id IF THE USER IS A SUPERUSER AND THIS COURSE IS LOCKED BY SOMEONE ELSE.	    	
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