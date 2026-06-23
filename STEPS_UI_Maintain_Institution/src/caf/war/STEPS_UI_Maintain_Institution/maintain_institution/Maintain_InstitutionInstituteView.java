package caf.war.STEPS_UI_Maintain_Institution.maintain_institution;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.portal.framework.impl.PortalServlet;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;


@ManagedBean(name = "Maintain_InstitutionInstituteView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Maintain_Institution/Institute", beanType = BeanType.PAGE)
public class Maintain_InstitutionInstituteView  extends   com.webmethods.caf.faces.bean.BasePortletPageBean {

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
	private static final String[][] CURRENTINSTDETAILS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] NEWINSTDETAILS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] TRANSACTION_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.maintain_institution.Maintain_Institution maintain_Institution = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.CurrentInst currentInst = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.CurrentInstDetails currentInstDetails = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.Transaction transaction = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.NewInstDetails newInstDetails = null;
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider instTypeProvider = null;
	private static final String[][] INSTTYPEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{instTypeProvider.rowVariable}", "instType"},
		{"#{instTypeProvider.valueBinding}", "#{instType.value}"},
		{"#{instTypeProvider.labelBinding}", "#{instType.label}"},
		{"#{instTypeProvider.array}", "#{Maintain_InstitutionInstituteView.getInstCategoryInfo.result.instType}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstcategoryinfo_wsd.GetInstCategoryInfo_WSC getInstCategoryInfo = null;
	private static final String[][] GETINSTCATEGORYINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getInstCategoryInfo.authCredentials.authenticationMethod}", "1"},
		{"#{getInstCategoryInfo.authCredentials.requiresAuth}", "true"},
		{"#{getInstCategoryInfo.autoRefresh}", "true"},
		{"#{getInstCategoryInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:getInstCategoryInfo_WSD"},
		{"#{getInstCategoryInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getInstCategoryInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstlocationinfo_wsd.GetInstLocationInfo_WSC getInstLocationInfo = null;
	private static final String[][] GETINSTLOCATIONINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getInstLocationInfo.authCredentials.authenticationMethod}", "1"},
		{"#{getInstLocationInfo.authCredentials.requiresAuth}", "true"},
		{"#{getInstLocationInfo.autoRefresh}", "true"},
		{"#{getInstLocationInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:getInstLocationInfo_WSD"},
		{"#{getInstLocationInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getInstLocationInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider instLocationProvider = null;
	private static final String[][] INSTLOCATIONPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{instLocationProvider.rowVariable}", "instLocation"},
		{"#{instLocationProvider.valueBinding}", "#{instLocation.value}"},
		{"#{instLocationProvider.labelBinding}", "#{instLocation.label}"},
		{"#{instLocationProvider.array}", "#{Maintain_InstitutionInstituteView.getInstLocationInfo.result.instLocation}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstdetails_wsd.UpdateInstDetails_WSC updateInstDetails = null;
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider validationMessagesProvider = null;
	private static final String[][] VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ValidationMessagesProvider.rowType}", "java.lang.String"},
		{"#{ValidationMessagesProvider.rowVariable}", "validationMessage"},
		{"#{ValidationMessagesProvider.rowIdBinding}", "#{validationMessage}"},
		{"#{ValidationMessagesProvider.list}", "#{Maintain_InstitutionInstituteView.transaction.validationMessages}"},
	};	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinstitute_wsd.AddInstitute_WSC addInstitute = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.IsPostcodeValid_WSC isPostcodeValid = null;
	private static final String[][] ISPOSTCODEVALID_PROPERTY_BINDINGS = new String[][] {
		{"#{isPostcodeValid.authCredentials.authenticationMethod}", "1"},
		{"#{isPostcodeValid.authCredentials.requiresAuth}", "true"},
		{"#{isPostcodeValid.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{isPostcodeValid.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{isPostcodeValid.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Validation.WSD:isPostcodeValid_WSD"},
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
	private static final String[][] ADDINSTITUTE_PROPERTY_BINDINGS = new String[][] {
		{"#{addInstitute.authCredentials.authenticationMethod}", "1"},
		{"#{addInstitute.authCredentials.requiresAuth}", "true"},
		{"#{addInstitute.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:addInstitute_WSD"},
		{"#{addInstitute.autoRefresh}", "false"},
		{"#{addInstitute.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{addInstitute.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{addInstitute.parameters.addInstitute.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private static final String[][] UPDATEINSTDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{updateInstDetails.authCredentials.authenticationMethod}", "1"},
		{"#{updateInstDetails.authCredentials.requiresAuth}", "true"},
		{"#{updateInstDetails.autoRefresh}", "false"},
		{"#{updateInstDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:updateInstDetails_WSD"},
		{"#{updateInstDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateInstDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateInstDetails.parameters.updateInstDetails.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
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

	
	public caf.war.STEPS_UI_Maintain_Institution.CurrentInstDetails getCurrentInstDetails()  {
		if (currentInstDetails == null) {
		    currentInstDetails = (caf.war.STEPS_UI_Maintain_Institution.CurrentInstDetails)resolveExpression("#{currentInstDetails}");
		}
	
	    resolveDataBinding(CURRENTINSTDETAILS_PROPERTY_BINDINGS, currentInstDetails, "currentInstDetails", false, false);
		return currentInstDetails;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstcategoryinfo_wsd.GetInstCategoryInfo_WSC getGetInstCategoryInfo()  {
		if (getInstCategoryInfo == null) {
		    getInstCategoryInfo = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstcategoryinfo_wsd.GetInstCategoryInfo_WSC)resolveExpression("#{GetInstCategoryInfo}");
		}
	
	    resolveDataBinding(GETINSTCATEGORYINFO_PROPERTY_BINDINGS, getInstCategoryInfo, "getInstCategoryInfo", false, false);
		return getInstCategoryInfo;
	}

	
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getInstTypeProvider()  {
		if (instTypeProvider == null) {
		    instTypeProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{InstTypeProvider}");
		}
	
	    resolveDataBinding(INSTTYPEPROVIDER_PROPERTY_BINDINGS, instTypeProvider, "instTypeProvider", false, false);
		return instTypeProvider;
	}


	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstlocationinfo_wsd.GetInstLocationInfo_WSC getGetInstLocationInfo()  {
		if (getInstLocationInfo == null) {
		    getInstLocationInfo = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstlocationinfo_wsd.GetInstLocationInfo_WSC)resolveExpression("#{GetInstLocationInfo}");
		}
	
	    resolveDataBinding(GETINSTLOCATIONINFO_PROPERTY_BINDINGS, getInstLocationInfo, "getInstLocationInfo", false, false);
		return getInstLocationInfo;
	}


	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getInstLocationProvider()  {
		if (instLocationProvider == null) {
		    instLocationProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{InstLocationProvider}");
		}
	
	    resolveDataBinding(INSTLOCATIONPROVIDER_PROPERTY_BINDINGS, instLocationProvider, "instLocationProvider", false, false);
		return instLocationProvider;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinstitute_wsd.AddInstitute_WSC getAddInstitute()  {
		if (addInstitute == null) {
		    addInstitute = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinstitute_wsd.AddInstitute_WSC)resolveExpression("#{AddInstitute}");
		}
	
	    resolveDataBinding(ADDINSTITUTE_PROPERTY_BINDINGS, addInstitute, "addInstitute", false, false);
		return addInstitute;
	}


	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.IsPostcodeValid_WSC getIsPostcodeValid()  {
		if (isPostcodeValid == null) {
		    isPostcodeValid = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_validation.wsd.ispostcodevalid_wsd.IsPostcodeValid_WSC)resolveExpression("#{IsPostcodeValid}");
		}
	
	    resolveDataBinding(ISPOSTCODEVALID_PROPERTY_BINDINGS, isPostcodeValid, "isPostcodeValid", false, false);
		return isPostcodeValid;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstdetails_wsd.UpdateInstDetails_WSC getUpdateInstDetails()  {
		if (updateInstDetails == null) {
		    updateInstDetails = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinstdetails_wsd.UpdateInstDetails_WSC)resolveExpression("#{UpdateInstDetails}");
		}
	
	    resolveDataBinding(UPDATEINSTDETAILS_PROPERTY_BINDINGS, updateInstDetails, "updateInstDetails", false, false);
		return updateInstDetails;
	}


	public caf.war.STEPS_UI_Maintain_Institution.Transaction getTransaction()  {
		if (transaction == null) {
		    transaction = (caf.war.STEPS_UI_Maintain_Institution.Transaction)resolveExpression("#{Transaction}");
		}
	
	    resolveDataBinding(TRANSACTION_PROPERTY_BINDINGS, transaction, "transaction", false, false);
		return transaction;
	}

	
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getValidationMessagesProvider()  {
		if (validationMessagesProvider == null) {
		    validationMessagesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ValidationMessagesProvider}");
		}
	
	    resolveDataBinding(VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, validationMessagesProvider, "validationMessagesProvider", false, false);
		return validationMessagesProvider;
	}


	public caf.war.STEPS_UI_Maintain_Institution.NewInstDetails getNewInstDetails()  {
		if (newInstDetails == null) {
		    newInstDetails = (caf.war.STEPS_UI_Maintain_Institution.NewInstDetails)resolveExpression("#{newInstDetails}");
		}
	
	    resolveDataBinding(NEWINSTDETAILS_PROPERTY_BINDINGS, newInstDetails, "newInstDetails", false, false);
		return newInstDetails;
	}
	
	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstitutedetails_wsd.GetInstituteDetails_WSC getGetInstituteDetails()  {
		if (getInstituteDetails == null) {
		    getInstituteDetails = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstitutedetails_wsd.GetInstituteDetails_WSC)resolveExpression("#{GetInstituteDetails}");
		}
		
	    resolveDataBinding(GETINSTITUTEDETAILS_PROPERTY_BINDINGS, getInstituteDetails, "getInstituteDetails", false, false);
		return getInstituteDetails;
	}


	public caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.islocked_wsd.IsLocked_WSC getIsLocked()  {
		if (isLocked == null) {
		    isLocked = (caf.war.STEPS_UI_Maintain_Institution.wsclient.saas_utilities.generallock.service.islocked_wsd.IsLocked_WSC)resolveExpression("#{isLocked}");
		}
	
	    resolveDataBinding(ISLOCKED_PROPERTY_BINDINGS, isLocked, "isLocked", false, false);
		return isLocked;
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
		isLocked();
	}
		
	
	/**
	 * Action Event Handler for the control with id='showAddInstitute'
	 */
	public String showAddInstitute_action() {
		this.resetNewInstFields();
	    this.populateAddInstDetails();
	    return null;
	}

	
	private void resetTransaction() {
		if (this.getTransaction() != null) {
			this.getTransaction().setIsValid(null);
			this.getTransaction().setIsTransactionSuccessful(null);
			this.getTransaction().setSuccessMessage("");
			if (this.getTransaction().getValidationMessages() != null) {
				this.getTransaction().getValidationMessages().clear();				
			}
		}
	}	

	
	private void resetNewInstFields(){		
		if (this.getNewInstDetails() != null) {			
			this.getNewInstDetails().setCurrentInstCode("");
			this.getNewInstDetails().setCurrentHEIInstCode("");
			this.getNewInstDetails().setCurrentInstName("");
			this.getNewInstDetails().setPostCode("");
			this.getNewInstDetails().setPropertyID("");
			this.getNewInstDetails().setAddressOne("");
			this.getNewInstDetails().setAddressTwo("");
			this.getNewInstDetails().setAddressThree("");
			this.getNewInstDetails().setAddressFour("");
			this.getNewInstDetails().setTelephone("");
			this.getNewInstDetails().setPaymentMethod("");
			this.getNewInstDetails().setInstType("");
			this.getNewInstDetails().setInstLocation("");
			this.getNewInstDetails().setPams("");
			this.getNewInstDetails().setNonPublicFunded("");
			this.getNewInstDetails().setDsaOnly("");
		}
	}
	

	private void populateAddInstDetails(){
		try{
			this.getAddInstitute().getParameters().getAddInstitute().getInstDetails().setInstCode(this.getNewInstDetails().getCurrentInstCode());
			this.getAddInstitute().getParameters().getAddInstitute().getInstDetails().setHeiInstCode(this.getNewInstDetails().getCurrentHEIInstCode());
			this.getAddInstitute().getParameters().getAddInstitute().getInstDetails().setInstName(this.getNewInstDetails().getCurrentInstName());
			this.getAddInstitute().getParameters().getAddInstitute().getInstDetails().setPostCode(this.getNewInstDetails().getPostCode());
			this.getAddInstitute().getParameters().getAddInstitute().getInstDetails().setPropertyID(this.getNewInstDetails().getPropertyID());
			this.getAddInstitute().getParameters().getAddInstitute().getInstDetails().setAddr_L1(this.getNewInstDetails().getAddressOne());
			this.getAddInstitute().getParameters().getAddInstitute().getInstDetails().setAddr_L2(this.getNewInstDetails().getAddressTwo());
			this.getAddInstitute().getParameters().getAddInstitute().getInstDetails().setAddr_L3(this.getNewInstDetails().getAddressThree());
			this.getAddInstitute().getParameters().getAddInstitute().getInstDetails().setAddr_L4(this.getNewInstDetails().getAddressFour());
			this.getAddInstitute().getParameters().getAddInstitute().getInstDetails().setTele_No(this.getNewInstDetails().getTelephone());
			this.getAddInstitute().getParameters().getAddInstitute().getInstDetails().setInst_Type_Id(this.getNewInstDetails().getInstType());
			this.getAddInstitute().getParameters().getAddInstitute().getInstDetails().setPay_method(this.getNewInstDetails().getPaymentMethod());
			this.getAddInstitute().getParameters().getAddInstitute().getInstDetails().setLocation_Ind(this.getNewInstDetails().getInstLocation());
			this.getAddInstitute().getParameters().getAddInstitute().getInstDetails().setPams(this.getNewInstDetails().getPams().equalsIgnoreCase("true")?"Y":"N");
			this.getAddInstitute().getParameters().getAddInstitute().getInstDetails().setNon_Public_Fund(this.getNewInstDetails().getNonPublicFunded().equalsIgnoreCase("true")?"Y":"N");
			this.getAddInstitute().getParameters().getAddInstitute().getInstDetails().setDSA_Only(this.getNewInstDetails().getDsaOnly().equalsIgnoreCase("true")?"Y":"N");
		} catch(Exception e){
			log("Exception in populateAddInstDetails: " + e.getMessage());
		}
	}	
	
	
	private void populateUpdateInstDetails(){
		try{
			this.getUpdateInstDetails().getParameters().getUpdateInstDetails().getInstDetails().setInstCode(this.getCurrentInst().getCurrentInstCode());
			this.getUpdateInstDetails().getParameters().getUpdateInstDetails().getInstDetails().setHeiInstCode(this.getCurrentInst().getCurrentHEIInstCode());
			this.getUpdateInstDetails().getParameters().getUpdateInstDetails().getInstDetails().setInstName(this.getCurrentInst().getCurrentInstName());
			this.getUpdateInstDetails().getParameters().getUpdateInstDetails().getInstDetails().setPostCode(this.getCurrentInstDetails().getPostCode());
			this.getUpdateInstDetails().getParameters().getUpdateInstDetails().getInstDetails().setPropertyID(this.getCurrentInstDetails().getPropertyID());
			this.getUpdateInstDetails().getParameters().getUpdateInstDetails().getInstDetails().setAddr_L1(this.getCurrentInstDetails().getAddressOne());
			this.getUpdateInstDetails().getParameters().getUpdateInstDetails().getInstDetails().setAddr_L2(this.getCurrentInstDetails().getAddressTwo());
			this.getUpdateInstDetails().getParameters().getUpdateInstDetails().getInstDetails().setAddr_L3(this.getCurrentInstDetails().getAddressThree());
			this.getUpdateInstDetails().getParameters().getUpdateInstDetails().getInstDetails().setAddr_L4(this.getCurrentInstDetails().getAddressFour());
			this.getUpdateInstDetails().getParameters().getUpdateInstDetails().getInstDetails().setTele_No(this.getCurrentInstDetails().getTelephone());
			this.getUpdateInstDetails().getParameters().getUpdateInstDetails().getInstDetails().setInst_Type_Id(this.getCurrentInstDetails().getInstType());
			this.getUpdateInstDetails().getParameters().getUpdateInstDetails().getInstDetails().setPay_method(this.getCurrentInstDetails().getPaymentMethod());
			this.getUpdateInstDetails().getParameters().getUpdateInstDetails().getInstDetails().setLocation_Ind(this.getCurrentInstDetails().getInstLocation());
			this.getUpdateInstDetails().getParameters().getUpdateInstDetails().getInstDetails().setPams(this.getCurrentInstDetails().getPams().equalsIgnoreCase("true")?"Y":"N");
			this.getUpdateInstDetails().getParameters().getUpdateInstDetails().getInstDetails().setNon_Public_Fund(this.getCurrentInstDetails().getNonPublicFunded().equalsIgnoreCase("true")?"Y":"N");
			this.getUpdateInstDetails().getParameters().getUpdateInstDetails().getInstDetails().setDSA_Only(this.getCurrentInstDetails().getDsaOnly().equalsIgnoreCase("true")?"Y":"N");
		} catch(Exception e){
			log("Exception in populateUpdateInstDetails: " + e.getMessage());
		}
	}
	

	private void populateRetrievedInstitutionDetails(){	
		try {
			this.getCurrentInst().setCurrentInstCode(this.getGetInstituteDetails().getResult().getInstDetails().getInstCode());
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
		} catch(Exception e){
			log("Exception in populateRetrievedInstitutionDetails: " + e.getMessage());
		}
	}
	
	
	/**
	 * Action Event Handler for the control with id='saveNewInst'
	 */
	public String saveNewInst_action() {		
	    try{
	    	this.resetTransaction();
		    this.validateAddInstDetails();
		    
	    	if(this.getTransaction().getIsValid().equalsIgnoreCase("true")) {
	    		this.populateAddInstDetails();
	    		this.getAddInstitute().refresh();
	    		
	    		if (this.getAddInstitute().getResult().getError_boolean().equalsIgnoreCase("true")) {
	    			this.getTransaction().setIsTransactionSuccessful("false");
	    			this.getTransaction().getValidationMessages().add("Unexpected Error - Institution has not been saved");
	    			this.getValidationMessagesProvider().refresh();
	    		}
	    		else {
	    			this.getTransaction().setIsTransactionSuccessful("true");
	    			this.getTransaction().setSuccessMessage("Institution " + this.getNewInstDetails().getCurrentInstName() + " has successfully been added.");
	    			this.refreshAddedInstitution();
	    		}
	    	}
	    } catch(Exception e) {
	    	log("Exception in saveNewInst_action: " + e.getMessage());
	    }	    
	    return null;
	}	
	
	
	private void refreshAddedInstitution() {
		this.getGetInstituteDetails().getParameters().getGetInstituteDetails().setInstCode_in(this.getNewInstDetails().getCurrentInstCode());
		this.getGetInstituteDetails().refresh();
		this.populateRetrievedInstitutionDetails();		
	}
	
	
	/**
	 * Action Event Handler for the control with id='InstUpdateButton'
	 */
	public String InstUpdateButton_action() {
	    try{
	    	this.resetTransaction();
	    	this.validateUpdateInstDetails();
	    	
	    	if(this.getTransaction().getIsValid().equalsIgnoreCase("true")){
	    		this.populateUpdateInstDetails();
	    		this.getUpdateInstDetails().refresh();

	    		if (this.getUpdateInstDetails().getResult().getError_boolean().equalsIgnoreCase("true")) {
	    			this.getTransaction().setIsTransactionSuccessful("false");
	    			this.getTransaction().getValidationMessages().add("Unexpected Error - Institution has not been saved");
	    			this.getValidationMessagesProvider().refresh();
	    		}
	    		else {
	    			this.getTransaction().setIsTransactionSuccessful("true");
	    			this.getTransaction().setSuccessMessage("Institution " + this.getCurrentInst().getCurrentInstName() + " has successfully been updated.");
	    		}	    		
	    	}
	    	
	    }catch(Exception e){
	    	log("Exception in InstUpdateButton_action: " + e.getMessage());
	    }
	    return null;
	}		
	
	
	private void validateAddInstDetails(){
		this.getTransaction().getValidationMessages().clear();		
		if(this.getNewInstDetails().getCurrentInstCode().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Institution Code" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getNewInstDetails().getCurrentHEIInstCode().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("HEI Institution Code" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getNewInstDetails().getCurrentInstName().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Institution Name" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getNewInstDetails().getPostCode().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Post Code" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getNewInstDetails().getPropertyID().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Property ID" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getNewInstDetails().getAddressOne().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Address Line 1" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getNewInstDetails().getAddressTwo().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Address Line 2" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getNewInstDetails().getAddressThree().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Address Line 3" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getNewInstDetails().getInstType().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Type" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getNewInstDetails().getPaymentMethod().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Payment Method" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getNewInstDetails().getInstLocation().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Location" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		
		// Validate Postcode Format
		if(!this.getNewInstDetails().getPostCode().equalsIgnoreCase("")){
			String postcode = this.getNewInstDetails().getPostCode();
			this.getIsPostcodeValid().getParameters().getIsPostcodeValid().setPostcode(postcode);
			this.getIsPostcodeValid().refresh();
			if (this.getIsPostcodeValid().getResult().getIsValid().equalsIgnoreCase("false")) {
				this.getTransaction().getValidationMessages().add("Postcode must be a valid format.");
			}
		}
		
		if(this.getTransaction().getValidationMessages().isEmpty()) {
			this.getTransaction().setIsValid("true");
		}
		else {
			this.getTransaction().setIsValid("false");
			this.getValidationMessagesProvider().refresh();
		}
	}	
	

	private void validateUpdateInstDetails(){
		this.getTransaction().getValidationMessages().clear();		
		if(this.getCurrentInst().getCurrentInstCode().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Institution Code" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getCurrentInst().getCurrentHEIInstCode().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("HEI Institution Code" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getCurrentInst().getCurrentInstName().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Institution Name" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getCurrentInstDetails().getPostCode().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Post Code" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getCurrentInstDetails().getPropertyID().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Property ID" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getCurrentInstDetails().getAddressOne().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Address Line 1" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getCurrentInstDetails().getAddressTwo().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Address Line 2" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getCurrentInstDetails().getAddressThree().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Address Line 3" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getCurrentInstDetails().getInstType().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Type" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getCurrentInstDetails().getPaymentMethod().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Payment Method" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		if(this.getCurrentInstDetails().getInstLocation().equalsIgnoreCase("")){this.getTransaction().getValidationMessages().add("Location" + VALIDATION_EMPTY_FIELD_SUFFIX_MSG);}
		
		// Validate Postcode Format
		if(!this.getCurrentInstDetails().getPostCode().equalsIgnoreCase("")){
			String postcode = this.getCurrentInstDetails().getPostCode();
			this.getIsPostcodeValid().getParameters().getIsPostcodeValid().setPostcode(postcode);
			this.getIsPostcodeValid().refresh();
			if (this.getIsPostcodeValid().getResult().getIsValid().equalsIgnoreCase("false")) {
				this.getTransaction().getValidationMessages().add("Postcode must be a valid format.");
			}
		}
		
		if(this.getTransaction().getValidationMessages().isEmpty()) {
			this.getTransaction().setIsValid("true");
		}
		else {
			this.getTransaction().setIsValid("false");
			this.getValidationMessagesProvider().refresh();
		}		
	}


	/**
	 * Action Event Handler for the control with id='successfulUpdateConfirmBtn'
	 */
	public String successfulUpdateConfirmBtn_action() {
		this.resetTransaction();
	    return null;
	}


	/**
	 * Action Event Handler for the control with id='validationMsgConfirmBtn'
	 */
	public String validationMsgConfirmBtn_action() {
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