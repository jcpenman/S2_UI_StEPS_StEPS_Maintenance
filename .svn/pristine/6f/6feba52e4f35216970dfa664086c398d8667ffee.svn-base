package caf.war.STEPS_UI_Maintain_Institution.maintain_institution;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.portal.framework.impl.PortalServlet;

import caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdetails_wsd.InstTermDetails;
import caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertinsttermchanges_wsd.InstTermChange;

import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;


@ManagedBean(name = "Maintain_InstitutionTermsView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Maintain_Institution/Terms", beanType = BeanType.PAGE)
public class Maintain_InstitutionTermsView  extends   com.webmethods.caf.faces.bean.BasePortletPageBean {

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
	private static final String[][] INSTTERMTRANSACTION_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] NEWINSTTERM_PROPERTY_BINDINGS = new String[][] {
	};	
	private transient caf.war.STEPS_UI_Maintain_Institution.maintain_institution.Maintain_Institution maintain_Institution = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.CurrentInst currentInst = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.InstTermTransaction instTermTransaction = null;
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider instTermDatesProvider = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdates_wsd.NewInstTerm newInstTerm = null;
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstsessionlist_wsd.GetInstSessionList_WSC getInstSessionList = null;
	private static final String[][] GETINSTSESSIONLIST_PROPERTY_BINDINGS = new String[][] {
		{"#{getInstSessionList.authCredentials.authenticationMethod}", "1"},
		{"#{getInstSessionList.authCredentials.requiresAuth}", "true"},
		{"#{getInstSessionList.autoRefresh}", "false"},
		{"#{getInstSessionList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:getInstSessionList_WSD"},
		{"#{getInstSessionList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getInstSessionList.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getInstSessionList.parameters.getInstSessionList.instCode_in}", "#{Maintain_InstitutionTermsView.currentInst.currentInstCode}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider instSessionListProvider = null;
	private static final String[][] INSTSESSIONLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{instSessionListProvider.rowVariable}", "instSessionList"},
		{"#{instSessionListProvider.valueBinding}", "#{instSessionList.value}"},
		{"#{instSessionListProvider.labelBinding}", "#{instSessionList.label}"},
		{"#{instSessionListProvider.array}", "#{Maintain_InstitutionTermsView.getInstSessionList.result.instSessionList}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdetails_wsd.GetInstTermDetails_WSC getInstTermDetails = null;
	private static final String[][] GETINSTTERMDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getInstTermDetails.authCredentials.authenticationMethod}", "1"},
		{"#{getInstTermDetails.authCredentials.requiresAuth}", "true"},
		{"#{getInstTermDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:getInstTermDetails_WSD"},
		{"#{getInstTermDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getInstTermDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};	
	private static final String[][] INSTTERMDATESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{instTermDatesProvider.rowType}", "caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdates_wsd.InstTermDates"},
		{"#{instTermDatesProvider.rowVariable}", "instTermDate"},
		{"#{instTermDatesProvider.rowIdBinding}", "#{instTermDate.termNo}"},
		{"#{instTermDatesProvider.array}", "#{Maintain_InstitutionTermsView.getInstTermDates.result.instTermDates}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getvacantinstsessionyears_wsd.GetVacantInstSessionYears_WSC getVacantInstSessionYears = null;
	private static final String[][] GETVACANTINSTSESSIONYEARS_PROPERTY_BINDINGS = new String[][] {
		{"#{getVacantInstSessionYears.authCredentials.authenticationMethod}", "1"},
		{"#{getVacantInstSessionYears.authCredentials.requiresAuth}", "true"},
		{"#{getVacantInstSessionYears.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getVacantInstSessionYears.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getVacantInstSessionYears.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:getVacantInstSessionYears_WSD"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider vacantInstSessionYearListProvider = null;
	private static final String[][] VACANTINSTSESSIONYEARLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{VacantInstSessionYearListProvider.rowVariable}", "vacantInstSessionYearList"},
		{"#{VacantInstSessionYearListProvider.valueBinding}", "#{vacantInstSessionYearList.value}"},
		{"#{VacantInstSessionYearListProvider.labelBinding}", "#{vacantInstSessionYearList.value}"},
		{"#{VacantInstSessionYearListProvider.array}", "#{Maintain_InstitutionTermsView.getVacantInstSessionYears.result.vacantInstSessionYearList}"},
	};	
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider validationMessagesProvider4 = null;
	private static final String[][] VALIDATIONMESSAGESPROVIDER4_PROPERTY_BINDINGS = new String[][] {
		{"#{ValidationMessagesProvider4.rowType}", "java.lang.String"},
		{"#{ValidationMessagesProvider4.rowVariable}", "validationMessage"},
		{"#{ValidationMessagesProvider4.rowIdBinding}", "#{validationMessage}"},
		{"#{ValidationMessagesProvider4.list}", "#{Maintain_InstitutionTermsView.instTermTransaction.validationMessages}"},
	};
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider warningMessagesProvider = null;
	private static final String[][] WARNINGMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{WarningMessagesProvider.rowType}", "java.lang.String"},
		{"#{WarningMessagesProvider.rowVariable}", "warningMessage"},
		{"#{WarningMessagesProvider.rowIdBinding}", "#{warningMessage}"},
		{"#{WarningMessagesProvider.list}", "#{Maintain_InstitutionTermsView.instTermTransaction.warningMessages}"},
	};
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getWarningMessagesProvider()  {
		if (warningMessagesProvider == null) {
		    warningMessagesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{WarningMessagesProvider}");
		}	
	    resolveDataBinding(WARNINGMESSAGESPROVIDER_PROPERTY_BINDINGS, warningMessagesProvider, "warningMessagesProvider", false, false);
		return warningMessagesProvider;
	}	
	private transient com.webmethods.caf.faces.data.object.SelectableListTableContentProvider newInstTermDatesProvider = null;
	private static final String[][] NEWINSTTERMDATESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{newInstTermDatesProvider.rowType}", "caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.InstTermDates"},
		{"#{newInstTermDatesProvider.rowVariable}", "instTermDate"},
		{"#{newInstTermDatesProvider.rowIdBinding}", "#{instTermDate.termNo}"},
		{"#{newInstTermDatesProvider.array}", "#{Maintain_InstitutionTermsView.newInstTerm.instTermDates}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd.GetStudInstTermsCount_WSC getStudInstTermsCount = null;
	private static final String[][] GETSTUDINSTTERMSCOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudInstTermsCount.authCredentials.authenticationMethod}", "1"},
		{"#{getStudInstTermsCount.authCredentials.requiresAuth}", "true"},
		{"#{getStudInstTermsCount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudInstTermsCount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getStudInstTermsCount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:getStudInstTermsCount_WSD"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertinsttermchanges_wsd.InsertInstTermChanges_WSC insertInstTermChanges = null;
	private static final String[][] INSERTINSTTERMCHANGES_PROPERTY_BINDINGS = new String[][] {
		{"#{insertInstTermChanges.authCredentials.authenticationMethod}", "1"},
		{"#{insertInstTermChanges.authCredentials.requiresAuth}", "true"},
		{"#{insertInstTermChanges.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertInstTermChanges.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{insertInstTermChanges.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:insertInstTermChanges_WSD"},
	};
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider instTermDetailsListProvider = null;
	private static final String[][] INSTTERMDETAILSLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{InstTermDetailsListProvider.rowType}", "caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdetails_wsd.InstTermDetails"},
		{"#{InstTermDetailsListProvider.rowVariable}", "instTermDetailsList"},
		{"#{InstTermDetailsListProvider.array}", "#{Maintain_InstitutionTermsView.getInstTermDetails.result.instTermDetailsList}"},
	};	
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.AddInstTermDates_WSC addInstTermDates = null;	
	private static final String[][] ADDINSTTERMDATES_PROPERTY_BINDINGS = new String[][] {
		{"#{addInstTermDates.authCredentials.authenticationMethod}", "1"},
		{"#{addInstTermDates.authCredentials.requiresAuth}", "true"},
		{"#{addInstTermDates.autoRefresh}", "false"},
		{"#{addInstTermDates.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:addInstTermDates_WSD"},
		{"#{addInstTermDates.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{addInstTermDates.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{addInstTermDates.parameters.addInstTermDates.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd.UpdateInstTermDates_WSC updateInstTermDates = null;
	private static final String[][] UPDATEINSTTERMDATES_PROPERTY_BINDINGS = new String[][] {
		{"#{updateInstTermDates.authCredentials.authenticationMethod}", "1"},
		{"#{updateInstTermDates.authCredentials.requiresAuth}", "true"},
		{"#{updateInstTermDates.autoRefresh}", "false"},
		{"#{updateInstTermDates.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:updateInstTermDates_WSD"},
		{"#{updateInstTermDates.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateInstTermDates.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.deleteinsttermdates_wsd.DeleteInstTermDates_WSC deleteInstTermDates = null;
	private static final String[][] DELETEINSTTERMDATES_PROPERTY_BINDINGS = new String[][] {
		{"#{deleteInstTermDates.authCredentials.authenticationMethod}", "1"},
		{"#{deleteInstTermDates.authCredentials.requiresAuth}", "true"},
		{"#{deleteInstTermDates.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{deleteInstTermDates.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{deleteInstTermDates.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.MaintainInstitution.Inst.WSD:deleteInstTermDates_WSD"},
		{"#{deleteInstTermDates.parameters.deleteInstTermDates.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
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
	
	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdates_wsd.NewInstTerm getNewInstTerm()  {
		if (newInstTerm == null) {
		    newInstTerm = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdates_wsd.NewInstTerm)resolveExpression("#{newInstTerm}");
		}
	
	    resolveDataBinding(NEWINSTTERM_PROPERTY_BINDINGS, newInstTerm, "newInstTerm", false, false);
		return newInstTerm;
	}

	
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getNewInstTermDatesProvider()  {
		if (newInstTermDatesProvider == null) {
		    newInstTermDatesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{newInstTermDatesProvider}");
		}
	
	    resolveDataBinding(NEWINSTTERMDATESPROVIDER_PROPERTY_BINDINGS, newInstTermDatesProvider, "newInstTermDatesProvider", false, false);
		return newInstTermDatesProvider;
	}
		

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getInstTermDatesProvider()  {
		if (instTermDatesProvider == null) {
		    instTermDatesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{InstTermDatesProvider}");
		}
	
	    resolveDataBinding(INSTTERMDATESPROVIDER_PROPERTY_BINDINGS, instTermDatesProvider, "instTermDatesProvider", false, false);
		return instTermDatesProvider;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdetails_wsd.GetInstTermDetails_WSC getGetInstTermDetails()  {
		if (getInstTermDetails == null) {
		    getInstTermDetails = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinsttermdetails_wsd.GetInstTermDetails_WSC)resolveExpression("#{GetInstTermDetails}");
		}
	
	    resolveDataBinding(GETINSTTERMDETAILS_PROPERTY_BINDINGS, getInstTermDetails, "getInstTermDetails", false, false);
		return getInstTermDetails;
	}
	

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getInstTermDetailsListProvider()  {
		if (instTermDetailsListProvider == null) {
		    instTermDetailsListProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{InstTermDetailsListProvider}");
		}
	
	    resolveDataBinding(INSTTERMDETAILSLISTPROVIDER_PROPERTY_BINDINGS, instTermDetailsListProvider, "instTermDetailsListProvider", false, false);
		return instTermDetailsListProvider;
	}
	
	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstsessionlist_wsd.GetInstSessionList_WSC getGetInstSessionList()  {
		if (getInstSessionList == null) {
		    getInstSessionList = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getinstsessionlist_wsd.GetInstSessionList_WSC)resolveExpression("#{GetInstSessionList}");
		}
	
	    resolveDataBinding(GETINSTSESSIONLIST_PROPERTY_BINDINGS, getInstSessionList, "getInstSessionList", false, false);
		return getInstSessionList;
	}
	

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getInstSessionListProvider()  {
		if (instSessionListProvider == null) {
		    instSessionListProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{InstSessionListProvider}");
		}
	
	    resolveDataBinding(INSTSESSIONLISTPROVIDER_PROPERTY_BINDINGS, instSessionListProvider, "instSessionListProvider", false, false);
		return instSessionListProvider;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getvacantinstsessionyears_wsd.GetVacantInstSessionYears_WSC getGetVacantInstSessionYears()  {
		if (getVacantInstSessionYears == null) {
		    getVacantInstSessionYears = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getvacantinstsessionyears_wsd.GetVacantInstSessionYears_WSC)resolveExpression("#{GetVacantInstSessionYears}");
		}
	
	    resolveDataBinding(GETVACANTINSTSESSIONYEARS_PROPERTY_BINDINGS, getVacantInstSessionYears, "getVacantInstSessionYears", false, false);
		return getVacantInstSessionYears;
	}	
	

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getVacantInstSessionYearListProvider()  {
		if (vacantInstSessionYearListProvider == null) {
		    vacantInstSessionYearListProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{VacantInstSessionYearListProvider}");
		}
	
	    resolveDataBinding(VACANTINSTSESSIONYEARLISTPROVIDER_PROPERTY_BINDINGS, vacantInstSessionYearListProvider, "vacantInstSessionYearListProvider", false, false);
		return vacantInstSessionYearListProvider;
	}
	

	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.AddInstTermDates_WSC getAddInstTermDates()  {
		if (addInstTermDates == null) {
		    addInstTermDates = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.AddInstTermDates_WSC)resolveExpression("#{AddInstTermDates}");
		}
	
	    resolveDataBinding(ADDINSTTERMDATES_PROPERTY_BINDINGS, addInstTermDates, "addInstTermDates", false, false);
		return addInstTermDates;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd.UpdateInstTermDates_WSC getUpdateInstTermDates()  {
		if (updateInstTermDates == null) {
		    updateInstTermDates = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd.UpdateInstTermDates_WSC)resolveExpression("#{UpdateInstTermDates}");
		}
	
	    resolveDataBinding(UPDATEINSTTERMDATES_PROPERTY_BINDINGS, updateInstTermDates, "updateInstTermDates", false, false);
		return updateInstTermDates;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.InstTermTransaction getInstTermTransaction()  {
		if (instTermTransaction == null) {
		    instTermTransaction = (caf.war.STEPS_UI_Maintain_Institution.InstTermTransaction)resolveExpression("#{instTermTransaction}");
		}
	
	    resolveDataBinding(INSTTERMTRANSACTION_PROPERTY_BINDINGS, instTermTransaction, "instTermTransaction", false, false);
		return instTermTransaction;
	}
	

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getValidationMessagesProvider4()  {
		if (validationMessagesProvider4 == null) {
		    validationMessagesProvider4 = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ValidationMessagesProvider4}");
		}
	
	    resolveDataBinding(VALIDATIONMESSAGESPROVIDER4_PROPERTY_BINDINGS, validationMessagesProvider4, "validationMessagesProvider4", false, false);
		return validationMessagesProvider4;
	}

	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd.GetStudInstTermsCount_WSC getGetStudInstTermsCount()  {
		if (getStudInstTermsCount == null) {
		    getStudInstTermsCount = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.getstudinsttermscount_wsd.GetStudInstTermsCount_WSC)resolveExpression("#{GetStudInstTermsCount}");
		}
	
	    resolveDataBinding(GETSTUDINSTTERMSCOUNT_PROPERTY_BINDINGS, getStudInstTermsCount, "getStudInstTermsCount", false, false);
		return getStudInstTermsCount;
	}			
	
	
	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertinsttermchanges_wsd.InsertInstTermChanges_WSC getInsertInstTermChanges()  {
		if (insertInstTermChanges == null) {
		    insertInstTermChanges = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.insertinsttermchanges_wsd.InsertInstTermChanges_WSC)resolveExpression("#{InsertInstTermChanges}");
		}
	
	    resolveDataBinding(INSERTINSTTERMCHANGES_PROPERTY_BINDINGS, insertInstTermChanges, "insertInstTermChanges", false, false);
		return insertInstTermChanges;
	}
	

	public caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.deleteinsttermdates_wsd.DeleteInstTermDates_WSC getDeleteInstTermDates()  {
		if (deleteInstTermDates == null) {
		    deleteInstTermDates = (caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.deleteinsttermdates_wsd.DeleteInstTermDates_WSC)resolveExpression("#{DeleteInstTermDates}");
		}
	
	    resolveDataBinding(DELETEINSTTERMDATES_PROPERTY_BINDINGS, deleteInstTermDates, "deleteInstTermDates", false, false);
		return deleteInstTermDates;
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
	
	
	private java.lang.String selectedSessionCode = "";
	private java.lang.String totalDays;
	private java.lang.String studInstTermsCount = "";
	private java.lang.String termNoToBeDeleted = "";
	private java.lang.String isTempInstTerm = "";

	private java.lang.String courseLocked;
	private java.lang.String courseLockMessage;
	private java.lang.String courseLockedByAnother;
	
	private static final String INST_TERM_CHANGE_TYPE_INSERT = "I";
	private static final String INST_TERM_CHANGE_TYPE_UPDATE = "U";	
	private static final String INST_TERM_CHANGE_TYPE_DELETE = "D";
	private static final String INST_TERM_CHANGE_STATUS_NEW = "NEW";
	
	private static final String TRANSACTION_TYPE_INSERT_INST_TERMS = "INSERT_INST_TERMS";
	private static final String TRANSACTION_TYPE_UPDATE_INST_TERMS = "UPDATE_INST_TERMS";
	
	private static boolean debugSwitch = false;

	
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.resetTransaction();
		    this.getGetStudInstTermsCount().getResult().setStudentList("");		    
		    this.setSelectedSessionCode("");		    
			this.getGetInstSessionList().refresh();
			if (this.getGetInstSessionList().getResult().getInstSessionList() == null || this.getGetInstSessionList().getResult().getInstSessionList()[0] == null) {
				// No default terms added for institution
				this.getGetInstTermDetails().getResult().setInstTermDetailsList(null);
				refreshTermDetails();
			}
			else {
				if (this.getSelectedSessionCode().equalsIgnoreCase("")) {
					// Display the first session year by default when entering institution terms
					this.setSelectedSessionCode(this.getGetInstSessionList().getResult().getInstSessionList()[0].getValue());
				}
				// Retrieve the default institution term dates for the selected session		
				refreshTermDetails();
			}	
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
	 * Action Event Handler for the control with id='refreshTermDetails'
	 */
	public String refreshTermDetails() {	
		if (this.getCurrentInst().getCurrentInstCode() == null || this.getCurrentInst().getCurrentInstCode().equalsIgnoreCase("")) {
			this.getGetInstTermDetails().getParameters().getGetInstTermDetails().setInstCode_in("");
			this.getGetInstTermDetails().getParameters().getGetInstTermDetails().setSessionCode_in("");
			this.getGetInstTermDetails().refresh();
		}				
		else {		
			this.getGetInstTermDetails().getParameters().getGetInstTermDetails().setInstCode_in(this.getCurrentInst().getCurrentInstCode());			
			this.getGetInstTermDetails().getParameters().getGetInstTermDetails().setSessionCode_in(this.getSelectedSessionCode());			
			this.getGetInstTermDetails().refresh();
			
			if (this.getGetInstTermDetails().getResult().getInstTermDetailsList()[0] == null) {
				// This means there are no more terms for this session so retrieve the session list again
				this.getGetInstTermDetails().getResult().setInstTermDetailsList(null);
			    this.setSelectedSessionCode("");		    
				this.getGetInstSessionList().refresh();
			}
			else {			
				if (this.getSelectedSessionCode() != null && !this.getSelectedSessionCode().equalsIgnoreCase("")) {
					this.formatTermDetails();
				}
			}
		}		
	    return null;
	}	
	

	private void formatTermDetails() {
		if (this.getGetInstTermDetails().getResult() != null && this.getGetInstTermDetails().getResult().getInstTermDetailsList() != null) {
			this.getGetStudInstTermsCount().getParameters().getGetStudInstTermsCount().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
			this.getGetStudInstTermsCount().getParameters().getGetStudInstTermsCount().setSessionCode_in(this.getSelectedSessionCode());
			this.getGetStudInstTermsCount().refresh();
			this.setStudInstTermsCount(this.getGetStudInstTermsCount().getResult().getStudInstTermsCount());
		}
		int total_days=0;
		try {
			for (int i=0;i<this.getGetInstTermDetails().getResult().getInstTermDetailsList().length;i++) {
				if (this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getTERM_NO() !=null && !(this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getTERM_NO().equalsIgnoreCase(""))) {
					if (!(this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getNEW_DAYS()=="")) {
						total_days=total_days+Integer.parseInt(this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getNEW_DAYS());
					}
				}
			}
			this.setTotalDays(Integer.toString(total_days));
		}
		catch (Exception e) {
			log("Exception in Terms - formatTermDetails: " + e.getMessage());
		}
	}
	
	
	/**
	 * Action Event Handler for the control with id='addNewTermsButton'
	 */
	public String addNewTermsButton_action() {	
		this.populateVacantInstSessionYearList();					
		caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.InstTermDates[] addTermDates=new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.InstTermDates[3];
		for(int i=0;i<3;i++) {
			addTermDates[i]=new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.InstTermDates();
			addTermDates[i].setStartDate("");
			addTermDates[i].setEndDate("");
			addTermDates[i].setTermNo(Integer.toString(i+1));
		}	
		this.getNewInstTerm().setInstTermDates(addTermDates);
		this.getNewInstTerm().setSessionCode("");
		this.getNewInstTermDatesProvider().refresh();
		return null;
	}
	
	
	private void populateVacantInstSessionYearList() {
		String instCode = this.getCurrentInst().getCurrentInstCode();
		this.getGetVacantInstSessionYears().getParameters().getGetVacantInstSessionYearsInput().setInstCode_in(instCode);
		this.getGetVacantInstSessionYears().refresh();
	}

	
	private void insertTermDates() {
		caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.InstTermDates[] tempAddTermDates=new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.InstTermDates[3];
		// If the validation passed, this temp variable will be passed to web service to insert new term dates.(there may be less than 3 term dates)
		for(int i=0; i<this.getNewInstTerm().getInstTermDates().length;i++){
			if(!(Objects.isNull(this.getNewInstTerm().getInstTermDates()[i].getStartDate()))&&!(Objects.isNull(this.getNewInstTerm().getInstTermDates()[i].getEndDate()))){
				tempAddTermDates[i]=new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.addinsttermdates_wsd.InstTermDates();
				tempAddTermDates[i]=this.getNewInstTerm().getInstTermDates()[i];					
				//log("Adding new line to the insert array." + i);
				//log(""+tempAddTermDates[i].getStartDate());
				//log(""+tempAddTermDates[i].getEndDate());
				//log(""+tempAddTermDates[i].getDays());
				//log(""+tempAddTermDates[i].getTermNo());
			}
			else {
				//Remove empty array elements.
				//tempAddTermDates=(InstTermDates[]) ArrayUtils.remove(tempAddTermDates, i);
			}
		}		
		//log(""+tempAddTermDates.length);
		this.getAddInstTermDates().getParameters().getAddInstTermDates().setAddTermdates (tempAddTermDates);
		this.getAddInstTermDates().getParameters().getAddInstTermDates().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
		
		// Invoke the insert web service only if one set of valid term dates entered
		if (!(Objects.isNull(tempAddTermDates[0]))) {
			this.getAddInstTermDates().refresh();
			logDebug("Result of insert - Error_boolean is ***************************"+ this.getAddInstTermDates().getResult().getError_boolean());
		}
		else {
			this.getInstTermTransaction().setIsValid("false");
			this.getInstTermTransaction().getValidationMessages().add("Valid term dates have not been entered. Please Check");
		}			
		// Refresh and format Term Dates
		this.getGetInstSessionList().refresh();
		
		this.getInstTermTransaction().setIsTransactionSuccessful("true");
		//this.getInstTermTransaction().setSuccessMessage("Session code " + this.getNewInstTerm().getSessionCode() + " added successfully.");
		this.getInstTermTransaction().setSuccessMessage("Institution Terms for Session " + this.getNewInstTerm().getSessionCode() + " have successfully been added.");
		logDebug("Session code just added: " + this.getNewInstTerm().getSessionCode());
		this.setSelectedSessionCode(this.getNewInstTerm().getSessionCode());
	}
	
	
	/**
	 * Action Event Handler for the control with id='saveTermDates'
	 */
	public String saveTermDates_action() {
		this.validatePopulateAddTermDates();		
		this.getInstTermTransaction().setTransactionType(TRANSACTION_TYPE_INSERT_INST_TERMS);
		
		if (this.getInstTermTransaction().getIsValid().equalsIgnoreCase("true") && this.getInstTermTransaction().getIsWarnings().equalsIgnoreCase("false")) {
			this.insertTermDates();
		}		
		else if (this.getInstTermTransaction().getIsValid().equalsIgnoreCase("false")) {
			// Refresh validation dialog box
			this.getValidationMessagesProvider4().refresh();			
		}				
		return null;
	}
		
	
	private void validatePopulateAddTermDates() {
		// Declare temporary variables
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat newFormatter = new SimpleDateFormat("dd/MMM/yyyy");
		this.resetTransaction();
		this.getInstTermTransaction().setIsValid("true");
		this.getInstTermTransaction().setIsWarnings("false");
		int total_days = 0;
		
		// Check if a valid session code is entered.
		if(this.getNewInstTerm().getSessionCode().equalsIgnoreCase("")) {
			this.getInstTermTransaction().setIsValid("false");
			this.getInstTermTransaction().getValidationMessages().add("Session Year has not been selected.");
		}
		
		// Ensure that start date has been populated as a minimum for the first term
		if (this.getNewInstTerm().getInstTermDates()[0].getStartDate() == null) {
			this.getInstTermTransaction().setIsValid("false");
			this.getInstTermTransaction().getValidationMessages().add("Valid set of dates have not been entered for Term 1");			
		}
		
		for (int i=0; i<this.getNewInstTerm().getInstTermDates().length;i++) {
			if ((this.getNewInstTerm().getInstTermDates()[i].getStartDate() == null && 
					this.getNewInstTerm().getInstTermDates()[i].getEndDate() != null) ||
					(this.getNewInstTerm().getInstTermDates()[i].getStartDate() != null && 
					this.getNewInstTerm().getInstTermDates()[i].getEndDate() == null)) {
				// This means that EITHER the start date OR end date for a particular term have been added but not BOTH  
				this.getInstTermTransaction().setIsValid("false");
				this.getInstTermTransaction().getValidationMessages().add("Valid set of dates have not been entered for Term " + this.getNewInstTerm().getInstTermDates()[i].getTermNo());
			}
			else if (this.getNewInstTerm().getInstTermDates()[i].getStartDate() == null && 
					this.getNewInstTerm().getInstTermDates()[i].getEndDate() == null) {
				// This means that BOTH the start date and end date are blank so DO NOTHING for this term
				logDebug("Both start and end date for term " + i + " are empty");
			}
			else {	
				try {
					Date startDate = formatter.parse(this.getNewInstTerm().getInstTermDates()[i].getStartDate());
					this.getNewInstTerm().getInstTermDates()[i].setStartDate(newFormatter.format(startDate));
					// log("New Date is *********"+this.getNewInstTerm().getInstTermDates()[i].getStartDate());

					Date endDate = formatter.parse(this.getNewInstTerm().getInstTermDates()[i].getEndDate());
					this.getNewInstTerm().getInstTermDates()[i].setEndDate(newFormatter.format(endDate));
					// log("New Date is *********"+this.getNewInstTerm().getInstTermDates()[i].getEndDate());
			
					// Set other variables
					this.getNewInstTerm().getInstTermDates()[i].setSessionCode(this.getNewInstTerm().getSessionCode());				
										
					// End date is before start date
					Date formattedStartDate = newFormatter.parse(this.getNewInstTerm().getInstTermDates()[i].getStartDate());
					Date formattedEndDate = newFormatter.parse(this.getNewInstTerm().getInstTermDates()[i].getEndDate()); 
					
					if (formattedStartDate.after(formattedEndDate) || formattedStartDate.equals(formattedEndDate)) {
						this.getInstTermTransaction().setIsValid("false");
						this.getInstTermTransaction().getValidationMessages().add("Start Date must be prior to End Date for Term " + this.getNewInstTerm().getInstTermDates()[i].getTermNo() + ".");			
					}
					else if(i>0 && (formattedStartDate.before(newFormatter.parse(this.getNewInstTerm().getInstTermDates()[i-1].getEndDate())) || formattedStartDate.equals(newFormatter.parse(this.getNewInstTerm().getInstTermDates()[i-1].getEndDate())) ) ) {
						this.getInstTermTransaction().setIsValid("false");
						this.getInstTermTransaction().getValidationMessages().add("Start Date for Term " + this.getNewInstTerm().getInstTermDates()[i].getTermNo() + " cannot be prior to End Date of previous term.");
					}					
					// Should not start before 01/08/[current session]
					else if ((i==0) && formattedStartDate.before(formatter.parse("01/08/"+ this.getNewInstTerm().getSessionCode())) ) {
						/*
						this.getInstTermTransaction().setIsValid("false");
						this.getInstTermTransaction().getValidationMessages().add("Warning - First Term has start date before first of August.");
						*/
						this.getInstTermTransaction().setIsWarnings("true");
						this.getInstTermTransaction().getWarningMessages().add("Warning - First Term has start date before first of August.");
						this.getWarningMessagesProvider().refresh();								
						
					}						

					// Calculate total number of days and validate data entered
					//int diffInDays = (int)((formattedEndDate.getTime() - (formattedStartDate.getTime())) / (1000 * 60 * 60 * 24));
					/*----------------------------------days in term defect BST issue-------------------------------*/
					SimpleDateFormat updateDatePatternFormatter = new SimpleDateFormat("yyyy-MM-dd");
					String newFormatStringStartDate = updateDatePatternFormatter.format(formattedStartDate);
					String newFormatStringEndDate = updateDatePatternFormatter.format(formattedEndDate);	
					
					LocalDate start_date = LocalDate.parse(newFormatStringStartDate);
					LocalDate end_date = LocalDate.parse(newFormatStringEndDate);	
					
					int diffInDays = (int)ChronoUnit.DAYS.between(start_date, end_date);
					/*-------------------------------------------------------------------------------------------------*/
					diffInDays = diffInDays + 1; // Number of days is to be inclusive 
				    this.getNewInstTerm().getInstTermDates()[i].setDays(Integer.toString(diffInDays));
				    logDebug("Days calculated for term " + i + "  " + diffInDays);
				    total_days = total_days + diffInDays;
				} catch (ParseException e) {
					e.printStackTrace();
				} catch (Exception e) {
					log("Exception " + i + " --- " + e.getMessage());
				}	
				
			}					
		}	

		// Total term days should be below 366 days
		try {
			if ((!this.getInstTermTransaction().getIsValid().equalsIgnoreCase("false")) && (this.getNewInstTerm().getInstTermDates().length > 0)) {
				Date startDateFirstTerm = newFormatter.parse(this.getNewInstTerm().getInstTermDates()[0].getStartDate());
				//Date endDateLastTerm = newFormatter.parse(this.getNewInstTerm().getInstTermDates()[this.getNewInstTerm().getInstTermDates().length-1].getEndDate());
				Date endDateLastTerm = null;
				for (int j=0; j<this.getNewInstTerm().getInstTermDates().length; j++ ) {
					if (this.getNewInstTerm().getInstTermDates()[j].getEndDate() != null) {
						endDateLastTerm = newFormatter.parse(this.getNewInstTerm().getInstTermDates()[j].getEndDate());
					}
				}				
				long days = TimeUnit.DAYS.convert(endDateLastTerm.getTime() - (startDateFirstTerm).getTime(), TimeUnit.MILLISECONDS);
				Integer idays = (int) days + 1;
				logDebug("Total Term Days: " + idays);
				 
				if (366 < idays ) {
					/*
					this.getInstTermTransaction().setIsValid("false");
					this.getInstTermTransaction().getValidationMessages().add("Warning - Term dates exceed 366 days.");
					*/
					this.getInstTermTransaction().setIsWarnings("true");
					this.getInstTermTransaction().getWarningMessages().add("Warning - Term dates exceed 366 days.");
					this.getWarningMessagesProvider().refresh();						
				}
			}
		} catch (ParseException pe) {		
			log("ParseException in validatePopulateAddTermDates " + pe.getMessage());
		} catch (Exception e) {
			log("Exception " + " --- " + e.getMessage());
		}	
		
		logDebug("Value of isValid "+ this.getInstTermTransaction().getIsValid());
		logDebug("Size of validation list is "+ this.getInstTermTransaction().getValidationMessages().size());				
	}
		

	private void updateInstTermDates() {
		logDebug("updateInstTermDates...");
		// If safe change then apply the update, otherwise the change needs to be recorded in the INST_TERM_CHANGE table so it can be sent for authorisation
		if (this.isSafeChange()) {
			this.populateUpdateTermDetails();
			// Apply the update for this safe change
			this.getUpdateInstTermDates().refresh();
			if (this.getUpdateInstTermDates().getResult().getError_boolean().equalsIgnoreCase("false")) {
				this.getInstTermTransaction().setIsTransactionSuccessful("true");
				//this.getInstTermTransaction().setSuccessMessage("Institution Terms have successfully been updated.");
				this.getInstTermTransaction().setSuccessMessage("Institution Terms for Session " + this.getSelectedSessionCode() + " have successfully been updated.");
			}			
		}
		else {
			if (this.populateInstTermChangeData() > 0) {
				// Insert into INST_TERM_CHANGE
				this.getInsertInstTermChanges().refresh();
				if (this.getInsertInstTermChanges().getResult().getError_boolean().equalsIgnoreCase("false")) {
					this.getInstTermTransaction().setIsTransactionSuccessful("true");
					this.getInstTermTransaction().setSuccessMessage("Institution Term changes have been sent for authorisation.");
				}
				else if (this.getInsertInstTermChanges().getResult().getError_boolean().equalsIgnoreCase("true")) {
					log("Error inserting into INST_TERM_CHANGE - " + this.getInsertInstTermChanges().getResult().getError_text());
				}
			}
			else {
				log("No Institution Terms changes identified");
			}			
		}	
		this.refreshTermDetails();
	}
	
	
	/**
	 * Action Event Handler for the control with id='updateInstTermDatesButton'
	 */
	public String updateInstTermDatesButton_action() {	
		this.validateUpdateTermDetails();		
		this.getInstTermTransaction().setTransactionType(TRANSACTION_TYPE_UPDATE_INST_TERMS);
		if (this.getInstTermTransaction().getIsValid().equalsIgnoreCase("true") && this.getInstTermTransaction().getIsWarnings().equalsIgnoreCase("false")) {	
			this.updateInstTermDates();
		} else {
			// NOT VALID - VALIDATION MESSAGES?
		}
	    return null;
	}
			
	
	/**
	 * Action Event Handler for the control with id='confirmDeleteBtn'
	 */
	public String confirmDeleteBtn_action() {
		logDebug("DELETE CONFIRMED!!!");
	    if (this.isSafeChange() || this.isTempInstTerm.equalsIgnoreCase("true")) { 
	    	// Proceed with delete of term date
	    	logDebug("SAFE CHANGE ... PROCEEDING WITH DELETE");	    	
	    	logDebug("TERM TO BE DELETED: " + termNoToBeDeleted);
	    	logDebug("INST CODE: " + this.getCurrentInst().getCurrentInstCode());
	    	logDebug("SESSION CODE: " + this.selectedSessionCode);
	    	logDebug("DELETING ...........................");
	    	
	    	if (this.getCurrentInst().getCurrentInstCode() != null && !this.getCurrentInst().getCurrentInstCode().equalsIgnoreCase("") &&
	    			this.selectedSessionCode != null && !this.selectedSessionCode.equalsIgnoreCase("") &&
	    			this.termNoToBeDeleted != null && !this.termNoToBeDeleted.equalsIgnoreCase("")) {
	    		this.getInstTermTransaction().setIsValid("true");
		    	this.getDeleteInstTermDates().getParameters().getDeleteInstTermDates().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
		    	this.getDeleteInstTermDates().getParameters().getDeleteInstTermDates().setSessionCode_in(this.selectedSessionCode);
		    	this.getDeleteInstTermDates().getParameters().getDeleteInstTermDates().setTermno_in(termNoToBeDeleted);
		    	this.getDeleteInstTermDates().refresh();	    		
		    	
		    	if (this.getDeleteInstTermDates().getResult().getError_boolean().equalsIgnoreCase("false")) {
		    		logDebug("SUCCESSFUL DELETE!");
					this.getInstTermTransaction().setIsTransactionSuccessful("true");
					this.getInstTermTransaction().setSuccessMessage("Term Number " + termNoToBeDeleted + " successfully deleted.");
		    		this.refreshTermDetails();	    		
		    	}
		    	else {
		    		log("Error deleting term: " + this.getDeleteInstTermDates().getResult().getError_text());
		    	}
	    	} else {
	    		log("Error deleting terms, required fields not set.");
	    	}
	    } else {
	    	// Proceed with adding a record into INST_TERM_CHANGE as delete requires to be authorised
	    	logDebug("UNSAFE CHANGE ... PROCEEDING WITH PUTTING RECORD INTO INST_TERM_CHANGE");
	    	
	    	if (this.populateInstTermDeleteData() > 0) {
	    		// Insert into INST_TERM_CHANGE
				this.getInsertInstTermChanges().refresh();
				if (this.getInsertInstTermChanges().getResult().getError_boolean().equalsIgnoreCase("false")) {
					this.getInstTermTransaction().setIsTransactionSuccessful("true");
					this.getInstTermTransaction().setSuccessMessage("Institution Term changes have been sent for authorisation.");		
					this.refreshTermDetails();
				}
				else if (this.getInsertInstTermChanges().getResult().getError_boolean().equalsIgnoreCase("true")) {
					log("Error inserting into INST_TERM_CHANGE - " + this.getInsertInstTermChanges().getResult().getError_text());
				}
			}
			else {
				log("No Institution Terms changes identified");
			}		
	    }
	    this.termNoToBeDeleted = "";
	    this.isTempInstTerm = "";
	    return null;
	}
	
	
	/**
	 * Action Event Handler for the control with id='deleteRowBtn'
	 */
	public String deleteRowBtn_action() {
		this.termNoToBeDeleted = PortalServlet.getCurrentRequest().getParameter("termNoParam");
		logDebug("TERM TO BE DELETED: " + termNoToBeDeleted);    	
    	this.isTempInstTerm = PortalServlet.getCurrentRequest().getParameter("isTempTerm");
    	logDebug("TERM TO BE DELETED - IS TEMP? " + isTempInstTerm);    	
	    return null;
	}
	
	
	// Checks if any students are using the default terms for the institution for the selected session.
	// If any students are found, this is NOT a safe change 
	private boolean isSafeChange() {
		boolean isSafe = false;
		this.getGetStudInstTermsCount().getParameters().getGetStudInstTermsCount().setInstCode_in(this.getCurrentInst().getCurrentInstCode());
		this.getGetStudInstTermsCount().getParameters().getGetStudInstTermsCount().setSessionCode_in(this.getSelectedSessionCode());
		this.getGetStudInstTermsCount().refresh();
		if (this.getGetStudInstTermsCount().getResult().getError_boolean().equalsIgnoreCase("false") && 
				Integer.parseInt(this.getGetStudInstTermsCount().getResult().getStudInstTermsCount())==0) {
			isSafe = true;
		}
		return isSafe;
	}
	
	
	// This will handle term date updates and added terms
   	// The terms list will be checked to identify which rows have been UPDATED and which rows have been ADDED 
	private int populateInstTermChangeData() {
		ArrayList<InstTermChange> instTermChangesList = new ArrayList();
		this.setUpdatesForTermInstChange(instTermChangesList);
		this.setInsertsForTermInstChange(instTermChangesList);		
		int noOfChanges = instTermChangesList.size();
		if (noOfChanges > 0) {
			InstTermChange[] instTermChanges = new InstTermChange[instTermChangesList.size()];			
			for (int i=0; i<noOfChanges; i++) {
				instTermChanges[i] = instTermChangesList.get(i);
			}			
	 		this.getInsertInstTermChanges().getParameters().setInsertInstTermChanges(instTermChanges);
		}
		return noOfChanges;
	}

	
	// This will handle term date deletes that need to be sent for authorisation (added to INST_TERM_CHANGE)
	private int populateInstTermDeleteData() {
		ArrayList<InstTermChange> instTermChangesList = new ArrayList();
		this.setDeleteForTermInstChange(instTermChangesList);
		int noOfChanges = instTermChangesList.size();
		if (noOfChanges > 0) {
			InstTermChange[] instTermChanges = new InstTermChange[instTermChangesList.size()];			
			for (int i=0; i<noOfChanges; i++) {
				instTermChanges[i] = instTermChangesList.get(i);
			}			
	 		this.getInsertInstTermChanges().getParameters().setInsertInstTermChanges(instTermChanges);
		}
		return noOfChanges;		
	}
	

	private String getUserId() {
		String userId = "";
		if (this.getFacesContext() != null && this.getFacesContext().getExternalContext() != null && this.getFacesContext().getExternalContext().getUserPrincipal() != null
				&& this.getFacesContext().getExternalContext().getUserPrincipal().getName() != null) {
			userId = this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase();
		}
		return userId;
	}
	
	
	private int getDifferenceInDays(String startDateString_ddMMyyyy, String endDateString_ddMMyyyy) throws ParseException {
		SimpleDateFormat convertToDateFormatter = new SimpleDateFormat("dd/MM/yyyy");
		Date formattedStartDate = convertToDateFormatter.parse(startDateString_ddMMyyyy);
		Date formattedEndDate = convertToDateFormatter.parse(endDateString_ddMMyyyy);
		
		SimpleDateFormat updateDatePatternFormatter = new SimpleDateFormat("yyyy-MM-dd");
		String newFormatStringStartDate = updateDatePatternFormatter.format(formattedStartDate);
		String newFormatStringEndDate = updateDatePatternFormatter.format(formattedEndDate);

		LocalDate start_date = LocalDate.parse(newFormatStringStartDate);
		LocalDate end_date = LocalDate.parse(newFormatStringEndDate);		
				
		// Calculate difference in days 
		int diffInDays = (int) ChronoUnit.DAYS.between(start_date, end_date);		
		diffInDays = diffInDays + 1; // Number of days is to be inclusive
		return diffInDays;
	}
	

	// The terms dates lists will be checked to identify which rows have been UPDATED
	private void setUpdatesForTermInstChange(ArrayList<InstTermChange> instTermChangesListUpdates) {
		try {
			int numberOfInstTermsOld = this.getGetInstTermDetails().getResult().getInstTermDetailsListCopy().length; 
			int numberOfInstTermsNew = this.getGetInstTermDetails().getResult().getInstTermDetailsList().length; 
		
			String heiInstCode = this.getCurrentInst().getCurrentHEIInstCode();
			String instCode = this.getCurrentInst().getCurrentInstCode();
			String sessionCode = this.getSelectedSessionCode();
			
			// Loop around the copied term dates list containing originally retrieved values
			// This loop will be the same or less than number of objects in the 'new' list as the 'new' list may contain rows that have been added
			for (int i=0; i<numberOfInstTermsOld; i++) {
				//String tmpOldTermNo, tmpOldStartDate, tmpOldEndDate, tmpNewTermNo, tmpNewStartDate, tmpNewEndDate = "";
				if (this.getGetInstTermDetails().getResult().getInstTermDetailsListCopy()[i] != null) {
					// Set original values that will be compared against the new values
					String tmpOldTermNo = this.getGetInstTermDetails().getResult().getInstTermDetailsListCopy()[i].getTERM_NO();
					String tmpOldStartDate = this.getGetInstTermDetails().getResult().getInstTermDetailsListCopy()[i].getNEW_START_DATE();
					String tmpOldEndDate = this.getGetInstTermDetails().getResult().getInstTermDetailsListCopy()[i].getNEW_END_DATE();
					String tmpOldDays = this.getGetInstTermDetails().getResult().getInstTermDetailsListCopy()[i].getNEW_DAYS();
							
					// Loop around the list of new term date values to find the term date match for further comparison
					for (int j=0; j<numberOfInstTermsNew; j++) {
						if (this.getGetInstTermDetails().getResult().getInstTermDetailsList()[j] != null) {
							String tmpNewTermNo = this.getGetInstTermDetails().getResult().getInstTermDetailsList()[j].getTERM_NO();
							if (tmpOldTermNo.equalsIgnoreCase(tmpNewTermNo)) {
								// Term number has been matched in 'new' list so check if dates are different to determine if update is required
								String tmpNewStartDate = this.getGetInstTermDetails().getResult().getInstTermDetailsList()[j].getNEW_START_DATE();
								String tmpNewEndDate = this.getGetInstTermDetails().getResult().getInstTermDetailsList()[j].getNEW_END_DATE();
								// If either start date or end date is different then an update is required
								if (!tmpOldStartDate.equalsIgnoreCase(tmpNewStartDate) || !tmpOldEndDate.equalsIgnoreCase(tmpNewEndDate)) {
									// The difference in days for the dates entered requires to be calculated									
									String tmpNewDays = Integer.toString(this.getDifferenceInDays(tmpNewStartDate, tmpNewEndDate));									
									String userId = this.getUserId();
								
									InstTermChange instTermChange = new InstTermChange();
									instTermChange.setChangeType(INST_TERM_CHANGE_TYPE_UPDATE);
									instTermChange.setCreatedBy(userId); 
									instTermChange.setCreatedDate(""); // This will be populated by DB procedure using SYSDATE
									instTermChange.setHeiInstCode(heiInstCode);
									instTermChange.setInstCode(instCode);
									instTermChange.setLastModifiedDate(""); // This will be populated by DB procedure using SYSDATE
									instTermChange.setNewDays(tmpNewDays);
									instTermChange.setNewEndDate(tmpNewEndDate);
									instTermChange.setNewStartDate(tmpNewStartDate);
									instTermChange.setOldDays(tmpOldDays);
									instTermChange.setOldEndDate(tmpOldEndDate);
									instTermChange.setOldStartDate(tmpOldStartDate);
									instTermChange.setSessionCode(sessionCode);
									instTermChange.setStatus(INST_TERM_CHANGE_STATUS_NEW);
									instTermChange.setStatusBy(userId);
									instTermChange.setTermNo(tmpOldTermNo);			
									
									instTermChangesListUpdates.add(instTermChange);
								}
							}
						}
					}
				}	
			}			
		} catch (Exception e) {
			log("Exception identifying updates: " + e);
		}
	}
	
	
	// The terms dates lists will be checked to identify which rows have been ADDED
	private void setInsertsForTermInstChange(ArrayList<InstTermChange> instTermChangesListInserts) {
		try {
			int numberOfInstTermsOld = this.getGetInstTermDetails().getResult().getInstTermDetailsListCopy().length; 
			int numberOfInstTermsNew = this.getGetInstTermDetails().getResult().getInstTermDetailsList().length; 
			
			String heiInstCode = this.getCurrentInst().getCurrentHEIInstCode();
			String instCode = this.getCurrentInst().getCurrentInstCode();
			String sessionCode = this.getSelectedSessionCode();
			
			// Loop around the new term dates list; 'new' meaning the list that contains any added/updated values
			// Check whether every term number in the new list appears in the old list.
			// Any term numbers that exist in the new list but not matched in the old list should be identified as Inserts
			for (int i=0; i<numberOfInstTermsNew; i++) {	
				//String tmpOldTermNo, tmpOldStartDate, tmpOldEndDate, tmpNewTermNo, tmpNewStartDate, tmpNewEndDate = "";
				if (this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i] != null) {
					// Set original values that will be compared against the new values
					String tmpNewTermNo = this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getTERM_NO();
					String tmpNewStartDate = this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getNEW_START_DATE();
					String tmpNewEndDate = this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getNEW_END_DATE();
					Boolean isTermNoMatched = false;
					// Loop around the list of new term date values to find the term date match for further comparison
					for (int j=0; j<numberOfInstTermsOld; j++) {
						if (this.getGetInstTermDetails().getResult().getInstTermDetailsListCopy()[j] != null) {
							String tmpOldTermNo = this.getGetInstTermDetails().getResult().getInstTermDetailsListCopy()[j].getTERM_NO();
							if (tmpNewTermNo.equalsIgnoreCase(tmpOldTermNo)) {
								isTermNoMatched = true;
							}	
						}
					}
					// If the term number was not found in the old (original) list, then this is a row that has been added
					if (!isTermNoMatched) {
						// The difference in days for the dates entered requires to be calculated									
						String tmpNewDays = Integer.toString(this.getDifferenceInDays(tmpNewStartDate, tmpNewEndDate));									
						String userId = this.getUserId();
					
						InstTermChange instTermChange = new InstTermChange();
						instTermChange.setChangeType(INST_TERM_CHANGE_TYPE_INSERT);
						instTermChange.setCreatedBy(userId); 
						instTermChange.setCreatedDate(""); // This will be populated by DB procedure using SYSDATE
						instTermChange.setHeiInstCode(heiInstCode);
						instTermChange.setInstCode(instCode);
						instTermChange.setLastModifiedDate(""); // This will be populated by DB procedure using SYSDATE
						instTermChange.setNewDays(tmpNewDays);
						instTermChange.setNewEndDate(tmpNewEndDate);
						instTermChange.setNewStartDate(tmpNewStartDate);
						instTermChange.setOldDays(""); // Only the 'new' values are relevant for an Insert
						instTermChange.setOldEndDate(""); // Only the 'new' values are relevant for an Insert
						instTermChange.setOldStartDate(""); // Only the 'new' values are relevant for an Insert
						instTermChange.setSessionCode(sessionCode);
						instTermChange.setStatus(INST_TERM_CHANGE_STATUS_NEW);
						instTermChange.setStatusBy(userId);
						instTermChange.setTermNo(tmpNewTermNo);
						
						instTermChangesListInserts.add(instTermChange);
					}
				}	
			}			
		} catch (Exception e) {			
			log("Exception identifying inserts: " + e);
		}
	}
		
	
	// This creates an InstTermChange set with details of an institution term record to be deleted  
	private void setDeleteForTermInstChange(ArrayList<InstTermChange> instTermChangesListDeletes) {
		try {
			int numberOfInstTermsOld = this.getGetInstTermDetails().getResult().getInstTermDetailsListCopy().length; 			
			String heiInstCode = this.getCurrentInst().getCurrentHEIInstCode();
			String instCode = this.getCurrentInst().getCurrentInstCode();
			String sessionCode = this.getSelectedSessionCode();
			String termNo = this.termNoToBeDeleted;
			String tmpOldStartDate = "";
			String tmpOldEndDate = "";
			String tmpOldDays = "";
			String tmpNewStartDate = ""; 
			String tmpNewEndDate = "";
			String tmpNewDays = "";
			
			for (int i=0; i<numberOfInstTermsOld; i++) {	
				//String tmpOldTermNo, tmpOldStartDate, tmpOldEndDate, tmpNewTermNo, tmpNewStartDate, tmpNewEndDate = "";
				if (this.getGetInstTermDetails().getResult().getInstTermDetailsListCopy()[i] != null) {
					if (this.getGetInstTermDetails().getResult().getInstTermDetailsListCopy()[i].getTERM_NO().equalsIgnoreCase(termNo)) {
						// TERM RECORD TO BE REMOVED IDENTIFIED ... SET ANY OTHER REQUIRED FIELDS FOR INST_TERM_CHANGE
						tmpNewStartDate = this.getGetInstTermDetails().getResult().getInstTermDetailsListCopy()[i].getNEW_START_DATE();
						tmpNewEndDate = this.getGetInstTermDetails().getResult().getInstTermDetailsListCopy()[i].getNEW_END_DATE();
						tmpNewDays = this.getGetInstTermDetails().getResult().getInstTermDetailsListCopy()[i].getNEW_DAYS();
					}
				}
			}
			
			String userId = this.getUserId();			
			InstTermChange instTermChange = new InstTermChange();
			instTermChange.setChangeType(INST_TERM_CHANGE_TYPE_DELETE);
			instTermChange.setCreatedBy(userId); 
			instTermChange.setCreatedDate(""); // This will be populated by DB procedure using SYSDATE
			instTermChange.setHeiInstCode(heiInstCode);
			instTermChange.setInstCode(instCode);
			instTermChange.setLastModifiedDate(""); // This will be populated by DB procedure using SYSDATE
			instTermChange.setNewDays(tmpNewDays);
			instTermChange.setNewEndDate(tmpNewEndDate);
			instTermChange.setNewStartDate(tmpNewStartDate);
			instTermChange.setOldDays(tmpOldDays);
			instTermChange.setOldEndDate(tmpOldEndDate);
			instTermChange.setOldStartDate(tmpOldStartDate);
			instTermChange.setSessionCode(sessionCode);
			instTermChange.setStatus(INST_TERM_CHANGE_STATUS_NEW);
			instTermChange.setStatusBy(userId);
			instTermChange.setTermNo(termNo);			
			
			instTermChangesListDeletes.add(instTermChange);					
		} catch (Exception e) {
			log("Exception in setDeleteForTermInstChange: " + e);
		}
	}	


	private void validateUpdateTermDetails() {
		this.resetTransaction();
		// Initialise valid flag to true and if any validation checks fail, set to false
		this.getInstTermTransaction().setIsValid("true");
		
		// Initialise warnings flag to false and if any warning checks fail, set to true 
		this.getInstTermTransaction().setIsWarnings("false");
		
		int noOfTerms = this.getGetInstTermDetails().getResult().getInstTermDetailsList().length;	 
		int total_days = 0;
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		
		// The following section validates new data for date overlap 
		for (int i=0; i<noOfTerms; i++) {
			try {	
				InstTermDetails tmpInstTermDetails = this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i];
				
				String tmpTermNo = tmpInstTermDetails.getTERM_NO();
				Date tmpNewStartDate = null;
				Date tmpNewEndDate = null;
				Date tmpPreviousTermNewEndDate = null;
				
				if ((tmpInstTermDetails.getNEW_START_DATE() == null && tmpInstTermDetails.getNEW_END_DATE() != null) ||
					(tmpInstTermDetails.getNEW_START_DATE() != null && tmpInstTermDetails.getNEW_END_DATE() == null) ||
					(tmpInstTermDetails.getNEW_START_DATE() == null && tmpInstTermDetails.getNEW_END_DATE() == null)) {
					this.getInstTermTransaction().setIsValid("false");
					this.getInstTermTransaction().getValidationMessages().add("Valid set of dates have not been entered for Term " + tmpTermNo);					
				}
				else if (tmpInstTermDetails.getTERM_NO() == null || tmpInstTermDetails.getTERM_NO().equalsIgnoreCase("")) {
					this.getInstTermTransaction().setIsValid("false");
					this.getInstTermTransaction().getValidationMessages().add("Valid term number is required");										
				}
				else {
					tmpNewStartDate = formatter.parse(tmpInstTermDetails.getNEW_START_DATE());
					tmpNewEndDate = formatter.parse(tmpInstTermDetails.getNEW_END_DATE());
					
					if (i>0) {
						tmpPreviousTermNewEndDate = formatter.parse(this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i-1].getNEW_END_DATE());
					}
					
					// End date is before start date
					if (tmpNewStartDate.after(tmpNewEndDate) || tmpNewStartDate.equals(tmpNewEndDate)) {
						this.getInstTermTransaction().setIsValid("false");
						this.getInstTermTransaction().getValidationMessages().add("Start Date must be prior to End Date for Term " + tmpTermNo + ".");					
					}
					// Next term starts before previous ends
					else if (i>0 && (tmpNewStartDate.before(tmpPreviousTermNewEndDate) || tmpNewStartDate.equals(tmpPreviousTermNewEndDate))) {
						this.getInstTermTransaction().setIsValid("false");
						this.getInstTermTransaction().getValidationMessages().add("Start Date for Term " + tmpTermNo + " cannot be prior to End Date of previous term.");					
					}				
					// Should not start before 01/08/[current session]
					else if ((tmpTermNo.equalsIgnoreCase("1") || i==0) && tmpNewStartDate.before(formatter.parse("01/08/"+ this.getSelectedSessionCode())) ) {
						/*
						this.getInstTermTransaction().setIsValid("false");
						this.getInstTermTransaction().getValidationMessages().add("Warning - First Term has start date before first of August.");
						*/
						this.getInstTermTransaction().setIsWarnings("true");
						this.getInstTermTransaction().getWarningMessages().add("Warning - First Term has start date before first of August.");
						this.getWarningMessagesProvider().refresh();					
					}	
					else {
						
					    //int diffInDays = (int)((tmpNewEndDate.getTime() - (tmpNewStartDate).getTime())) / (1000 * 60 * 60 * 24);
						/*--------------------term date defect BST-----------------------------*/
						SimpleDateFormat updateDatePatternFormatter = new SimpleDateFormat("yyyy-MM-dd");
						String newFormatStringStartDate = updateDatePatternFormatter.format(tmpNewStartDate);
						String newFormatStringEndDate = updateDatePatternFormatter.format(tmpNewEndDate);		
						
						LocalDate start_date = LocalDate.parse(newFormatStringStartDate);
						LocalDate end_date = LocalDate.parse(newFormatStringEndDate);		
						
						// Calculate difference in days 
						int diffInDays = (int) ChronoUnit.DAYS.between(start_date, end_date);
						/*--------------------term date defect BST-----------------------------*/
					    //log(""+diffInDays);
					    total_days = total_days + diffInDays;
						// This will be refactored into a warning message
					    /*
					    if (total_days > 366) {
					    	this.getInstTermTransaction().setIsValid("false");
							this.getInstTermTransaction().getValidationMessages().add("Total days in term(s) cannot exceed 366.");
							// log("Total days in term(s) cannot exceed 366.");
					    }
					    */
					}							
				}
			}
			catch (Exception e) {
				log("Exception Caught **********************" + e.getMessage());
			}							
		}	

		// Total term days should be below 366 days
		try {
			if (!this.getInstTermTransaction().getIsValid().equalsIgnoreCase("false") && noOfTerms > 0) {
				Date startDateFirstTerm = formatter.parse(this.getGetInstTermDetails().getResult().getInstTermDetailsList()[0].getNEW_START_DATE());
				Date endDateLastTerm = formatter.parse(this.getGetInstTermDetails().getResult().getInstTermDetailsList()[noOfTerms-1].getNEW_END_DATE());	
				
				long days = TimeUnit.DAYS.convert(endDateLastTerm.getTime() - (startDateFirstTerm).getTime(), TimeUnit.MILLISECONDS);
				Integer idays = (int) days + 1;
				
				if (366 < idays ) {
					/*
					this.getInstTermTransaction().setIsValid("false");
					this.getInstTermTransaction().getValidationMessages().add("Warning - Term dates exceed 366 days.");
					*/
					this.getInstTermTransaction().setIsWarnings("true");
					this.getInstTermTransaction().getWarningMessages().add("Warning - Term dates exceed 366 days.");
					this.getWarningMessagesProvider().refresh();						
				}
			}
		} catch (ParseException e) {			
			e.printStackTrace();
		}								
		
		if(this.getInstTermTransaction().getIsValid().equalsIgnoreCase("false")) {
			this.getValidationMessagesProvider4().refresh();
		}				
	}

		
	private void populateUpdateTermDetails() {
		int noOfTerms = this.getGetInstTermDetails().getResult().getInstTermDetailsList().length;
		 
		caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd.InstTermDates[] updateTermDates
		   = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd.InstTermDates[noOfTerms];
		
		// Populates updateTermDates with the updated data from UI
		for (int i=0; i<noOfTerms; i++) {			
			updateTermDates[i] = new caf.war.STEPS_UI_Maintain_Institution.wsclient.steps_ui_student.maintaininstitution.inst.wsd.updateinsttermdates_wsd.InstTermDates();
			
			try{
				String tmpNewStartDate = this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getNEW_START_DATE();
				String tmpNewEndDate = this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getNEW_END_DATE();
				String tmpSessionCode = this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getSESSION_CODE();
				String tmpTermNo = this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getTERM_NO();								
				updateTermDates[i].setStartDate(tmpNewStartDate);
				updateTermDates[i].setEndDate(tmpNewEndDate);
				updateTermDates[i].setSessionCode(tmpSessionCode);
				updateTermDates[i].setTermNo(tmpTermNo);
				String tmpNewDays = Integer.toString(this.getDifferenceInDays(tmpNewStartDate, tmpNewEndDate));									
				updateTermDates[i].setDays(tmpNewDays);
				updateTermDates[i].setUser_in(this.getUserId());			
			}
			catch (Exception e) {
				log("Exception Caught !!!! **********************" + e.getMessage());
			}
		}										
		this.getUpdateInstTermDates().getParameters().getUpdateInstTermDates().setInstTermDates(updateTermDates);
		this.getUpdateInstTermDates().getParameters().getUpdateInstTermDates().setInstcode_in(this.getCurrentInst().getCurrentInstCode());		
	}
	
	
	/**
	 * Action Event Handler for the control with id='initialiseAddInstTermFields'
	 */
	public String resetAddInstTermFields_action() {
		for (int i=0; i<this.getNewInstTerm().getInstTermDates().length;i++) {
			this.getNewInstTerm().getInstTermDates()[i].setDays("");
			this.getNewInstTerm().getInstTermDates()[i].setStartDate("");
			this.getNewInstTerm().getInstTermDates()[i].setEndDate("");			
		}
	    return null;
	}
	

	/**
	 * Action Event Handler for the control with id='addTermDatesBtn'
	 */
	public String addTermDatesBtn_action() {
	    int maxInstTermDates = 0;
	    
	    for (int i=0;i<this.getGetInstTermDetails().getResult().getInstTermDetailsList().length;i++) {
	    	int termNo = Integer.parseInt(this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i].getTERM_NO());
	    	if (maxInstTermDates < termNo) {
	    		maxInstTermDates = termNo;
	    	}
	    }
	    logDebug("Value of maxInstTermDates: " + maxInstTermDates);
	    
	    // Create a temp new element
	    InstTermDetails newInstTermDetails = new InstTermDetails();
	    
	    newInstTermDetails.setIsTemp(true);
	    newInstTermDetails.setTERM_NO(Integer.toString(maxInstTermDates+1));
	    logDebug("Selected session code is : " + this.getSelectedSessionCode());
	    newInstTermDetails.setSESSION_CODE(this.getSelectedSessionCode());
	    
	    InstTermDetails[] tempInstTermDetails = this.getGetInstTermDetails().getResult().getInstTermDetailsList();

	    if (this.getGetInstTermDetails().getResult().getInstTermDetailsList() == null) {
	    	tempInstTermDetails = new InstTermDetails[1];
	    }
	    else {
	    	//log("length is: " + this.getGetSessionDetail().getResult().getSessionDetails().getCrse_year().length);
	    	int tmpArraySize = this.getGetInstTermDetails().getResult().getInstTermDetailsList().length + 1;
	    	tempInstTermDetails = new InstTermDetails[tmpArraySize];
	    }	    
	    
	    for(int i=0;i<tempInstTermDetails.length-1;i++){
	    	tempInstTermDetails[i]=this.getGetInstTermDetails().getResult().getInstTermDetailsList()[i];
	    }

	    logDebug("tempInstTermDetails length: " + tempInstTermDetails.length);	    
	    // Add temp empty crse year element as last element of array
		tempInstTermDetails[tempInstTermDetails.length-1] = newInstTermDetails;
	    
	    // Assign temp array to result set array. and hope it works
	    this.getGetInstTermDetails().getResult().setInstTermDetailsList(tempInstTermDetails);
	    
	    return null;
	}
	
	
	/**
	 * Action Event Handler for the control with id='validationMsgConfirmBtn'
	 */
	public String validationMsgConfirmBtn_action() {
	    this.resetTransaction();
	    return null;
	}


	private void resetTransaction() {
		if (this.getInstTermTransaction() != null) {
			this.getInstTermTransaction().setIsValid(null);
			this.getInstTermTransaction().setIsWarnings(null);	
			this.getInstTermTransaction().setIsTransactionSuccessful(null);
			this.getInstTermTransaction().setSuccessMessage("");
			this.getInstTermTransaction().setTransactionType("");	
			if (this.getInstTermTransaction().getValidationMessages() != null) {
				this.getInstTermTransaction().getValidationMessages().clear();				
			}
			if (this.getInstTermTransaction().getWarningMessages() != null) {
				this.getInstTermTransaction().getWarningMessages().clear();				
			}
		}
	}
	

	/**
	 * Action Event Handler for the control with id='successfulUpdateConfirmBtn'
	 */
	public String successfulUpdateConfirmBtn_action() {
		this.refreshTermDetails();
		this.resetTransaction();
	    return null;
	}

	
	public java.lang.String getSelectedSessionCode()  {
		return selectedSessionCode;
	}

	
	public void setSelectedSessionCode(java.lang.String selectedSessionCode)  {
		this.selectedSessionCode = selectedSessionCode;
	}

	
	public java.lang.String getTotalDays()  {
		return totalDays;
	}

	
	public void setTotalDays(java.lang.String totalDays)  {
		this.totalDays = totalDays;
	}


	public String getStudInstTermsCount()  {
		return studInstTermsCount;
	}


	public void setStudInstTermsCount(String studInstTermsCount)  {
		this.studInstTermsCount = studInstTermsCount;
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


	/**
	 * Action Event Handler for the control with id='cancelSaveTermDatesButton'
	 */
	public String cancelSaveTermDatesButton_action() {
		logDebug("cancelSaveTermDatesButton_action");
	    this.getInstTermTransaction().setIsWarnings("false");
	    return null;
	}

	
	/**
	 * Action Event Handler for the control with id='confirmSaveTermDatesButton'
	 */
	public String updateInstTermDatesOverrideWarnings() {
		logDebug("updateInstTermDatesOverrideWarnings");
		this.updateInstTermDates();
		this.getInstTermTransaction().setIsValid("true");
		this.getInstTermTransaction().setIsWarnings("false");		
	    return null;
	}


	/**
	 * Action Event Handler for the control with id='confirmInsertTermDatesButton'
	 */
	public String insertInstTermDatesOverrideWarnings() {
		logDebug("insertInstTermDatesOverrideWarnings");
		this.validatePopulateAddTermDates();
		this.insertTermDates();
		this.getInstTermTransaction().setIsValid("true");
		this.getInstTermTransaction().setIsWarnings("false");		
	    return null;
	}


	private void logDebug(String debugMsg) {
		if (debugSwitch) {
			log(debugMsg);
		}
	}	
	
}