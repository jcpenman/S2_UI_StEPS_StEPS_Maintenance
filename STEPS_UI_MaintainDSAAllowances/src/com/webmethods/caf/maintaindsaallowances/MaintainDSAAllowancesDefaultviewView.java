/**
 * 
 */
package com.webmethods.caf.maintaindsaallowances;

import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Paddy
 *
 */

public class MaintainDSAAllowancesDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.maintaindsaallowances.MaintainDSAAllowances maintainDSAAllowances = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider sessionCodesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider schemesProvider = null;
	private com.webmethods.caf.maintaindsaallowances.AllowanceUpdateInfo allowanceUpdateInfo = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider validationMessagesProvider = null;
	private com.webmethods.caf.maintaindsaallowances.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getdsaallowances_wsd.GetDSAAl_WSC getDSAAllowances = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getsatschemes_wsd.GetSATSchemes_WSC getSATSchemes = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getstudratessessions_wsd.SWSC getStudRatesSessions = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.insothlmt_wsd.InsertOtherLimitRecord_WSC insertOtherLimitRecord = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instrvlmt_wsd.InsertTravelLimitRcrd_WSC insertTravelLimitRecord = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.setothermaximums_wsd.SetOthMx_WSC setOtherMaximums = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.settravelmaximum_wsd.SetTrvMx_WSC setTravelMaximum = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valothmax_wsd.ValidateOtherMaximums_WSC validateOtherMaximums = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valtrvmax_wsd.ValidateTravelMaximum_WSC validateTravelMaximum = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instudratesess_wsd.InStRateSess_WSC insertNewStudRateSession = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.issesstobeadded_wsd.IsSession_WSC isSessionToBeAdded = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] SCHEMESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{SchemesProvider.rowVariable}", "scheme"},
		{"#{SchemesProvider.valueBinding}", "#{scheme.value}"},
		{"#{SchemesProvider.labelBinding}", "#{scheme.value}"},
		{"#{SchemesProvider.array}", "#{MaintainDSAAllowancesDefaultviewView.getSATSchemes.result.schemes}"},
	};
	private static final String[][] ALLOWANCEUPDATEINFO_PROPERTY_BINDINGS = new String[][] {
	};

	private static final String[][] VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ValidationMessagesProvider.rowType}", "java.lang.String"},
		{"#{ValidationMessagesProvider.rowVariable}", "validationMessage"},
		{"#{ValidationMessagesProvider.list}", "#{MaintainDSAAllowancesDefaultviewView.allowanceUpdateInfo.validationMessages}"},
	};

	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{createErrorTag.authCredentials.requiresAuth}", "true"},
		{"#{createErrorTag.autoRefresh}", "false"},
		{"#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD"},
		{"#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETDSAALLOWANCES_PROPERTY_BINDINGS = new String[][] {
		{"#{getDSAAllowances.authCredentials.requiresAuth}", "true"},
		{"#{getDSAAllowances.autoRefresh}", "false"},
		{"#{getDSAAllowances.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getDSAAllowances.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDSAAllowances.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.DSAAllowances.WSD:getDSAAllowances_WSD"},
	};
	private static final String[][] GETSATSCHEMES_PROPERTY_BINDINGS = new String[][] {
		{"#{getSATSchemes.authCredentials.requiresAuth}", "true"},
		{"#{getSATSchemes.autoRefresh}", "false"},
		{"#{getSATSchemes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.DSAAllowances.WSD:getSATSchemes_WSD"},
		{"#{getSATSchemes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getSATSchemes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETSTUDRATESSESSIONS_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudRatesSessions.authCredentials.requiresAuth}", "true"},
		{"#{getStudRatesSessions.autoRefresh}", "false"},
		{"#{getStudRatesSessions.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.DSAAllowances.WSD:getStudRatesSessions_WSD"},
		{"#{getStudRatesSessions.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudRatesSessions.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] INSERTOTHERLIMITRECORD_PROPERTY_BINDINGS = new String[][] {
		{"#{insertOtherLimitRecord.authCredentials.requiresAuth}", "true"},
		{"#{insertOtherLimitRecord.autoRefresh}", "false"},
		{"#{insertOtherLimitRecord.parameters.insertOtherLimitRecord.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{insertOtherLimitRecord.parameters.insertOtherLimitRecord.scheme_type_in}", "#{MaintainDSAAllowancesDefaultviewView.getDSAAllowances.parameters.getDSAAllowances.scheme_type_in}"},
		{"#{insertOtherLimitRecord.parameters.insertOtherLimitRecord.session_code_in}", "#{MaintainDSAAllowancesDefaultviewView.getDSAAllowances.parameters.getDSAAllowances.session_code_in}"},
		{"#{insertOtherLimitRecord.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{insertOtherLimitRecord.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertOtherLimitRecord.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.DSAAllowances.WSD:insOthLmt_WSD"},
	};
	private static final String[][] INSERTTRAVELLIMITRECORD_PROPERTY_BINDINGS = new String[][] {
		{"#{insertTravelLimitRecord.authCredentials.requiresAuth}", "true"},
		{"#{insertTravelLimitRecord.autoRefresh}", "false"},
		{"#{insertTravelLimitRecord.parameters.insertTravelLimitRecord.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{insertTravelLimitRecord.parameters.insertTravelLimitRecord.scheme_type_in}", "#{MaintainDSAAllowancesDefaultviewView.getDSAAllowances.parameters.getDSAAllowances.scheme_type_in}"},
		{"#{insertTravelLimitRecord.parameters.insertTravelLimitRecord.session_code_in}", "#{MaintainDSAAllowancesDefaultviewView.getDSAAllowances.parameters.getDSAAllowances.session_code_in}"},
		{"#{insertTravelLimitRecord.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.DSAAllowances.WSD:insTrvLmt_WSD"},
		{"#{insertTravelLimitRecord.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertTravelLimitRecord.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] SETOTHERMAXIMUMS_PROPERTY_BINDINGS = new String[][] {
		{"#{setOtherMaximums.authCredentials.requiresAuth}", "true"},
		{"#{setOtherMaximums.autoRefresh}", "false"},
		{"#{setOtherMaximums.parameters.setOtherMaximums.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{setOtherMaximums.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setOtherMaximums.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setOtherMaximums.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.DSAAllowances.WSD:setOtherMaximums_WSD"},
	};
	private static final String[][] SETTRAVELMAXIMUM_PROPERTY_BINDINGS = new String[][] {
		{"#{setTravelMaximum.authCredentials.requiresAuth}", "true"},
		{"#{setTravelMaximum.autoRefresh}", "false"},
		{"#{setTravelMaximum.parameters.setTravelMaximum.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{setTravelMaximum.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.DSAAllowances.WSD:setTravelMaximum_WSD"},
		{"#{setTravelMaximum.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setTravelMaximum.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] VALIDATEOTHERMAXIMUMS_PROPERTY_BINDINGS = new String[][] {
		{"#{validateOtherMaximums.authCredentials.requiresAuth}", "true"},
		{"#{validateOtherMaximums.autoRefresh}", "false"},
		{"#{validateOtherMaximums.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.DSAAllowances.WSD:valOthMax_WSD"},
	};
	private static final String[][] VALIDATETRAVELMAXIMUM_PROPERTY_BINDINGS = new String[][] {
		{"#{validateTravelMaximum.authCredentials.requiresAuth}", "true"},
		{"#{validateTravelMaximum.autoRefresh}", "false"},
		{"#{validateTravelMaximum.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.DSAAllowances.WSD:valTrvMax_WSD"},
		{"#{validateTravelMaximum.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{validateTravelMaximum.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] INSERTNEWSTUDRATESESSION_PROPERTY_BINDINGS = new String[][] {
		{"#{insertNewStudRateSession.authCredentials.requiresAuth}", "true"},
		{"#{insertNewStudRateSession.parameters.insertNewStudRateSession.user}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{insertNewStudRateSession.autoRefresh}", "false"},
		{"#{insertNewStudRateSession.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.DSAAllowances.WSD:inStudRateSess_WSD"},
		{"#{insertNewStudRateSession.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertNewStudRateSession.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] ISSESSIONTOBEADDED_PROPERTY_BINDINGS = new String[][] {
		{"#{isSessionToBeAdded.authCredentials.requiresAuth}", "true"},
		{"#{isSessionToBeAdded.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.DSAAllowances.WSD:isSessToBeAdded_WSD"},
		{"#{isSessionToBeAdded.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{isSessionToBeAdded.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] SESSIONCODESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{sessionCodesProvider.rowVariable}", "sessions"},
		{"#{sessionCodesProvider.valueBinding}", "#{sessions.value}"},
		{"#{sessionCodesProvider.labelBinding}", "#{sessions.label}"},
		{"#{sessionCodesProvider.array}", "#{MaintainDSAAllowancesDefaultviewView.getStudRatesSessions.result.sessions}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.getAllowanceUpdateInfo().release();
		    
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.maintaindsaallowances.MaintainDSAAllowances getMaintainDSAAllowances()  {
		if (maintainDSAAllowances == null) {
		    maintainDSAAllowances = (com.webmethods.caf.maintaindsaallowances.MaintainDSAAllowances)resolveExpression("#{MaintainDSAAllowances}");
		}
		return maintainDSAAllowances;
	}


	public java.lang.Boolean getIsClientSideMessageRequested()  {
		
		return isClientSideMessageRequested;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested)  {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public com.webmethods.caf.maintaindsaallowances.ClientSideError getClientSideError()  {
		if (clientSideError == null) {
		    clientSideError = (com.webmethods.caf.maintaindsaallowances.ClientSideError)resolveExpression("#{ClientSideError}");
		}
	
	    resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public com.webmethods.caf.maintaindsaallowances.AllowanceUpdateInfo getAllowanceUpdateInfo()  {
		if (allowanceUpdateInfo == null) {
		    allowanceUpdateInfo = (com.webmethods.caf.maintaindsaallowances.AllowanceUpdateInfo)resolveExpression("#{AllowanceUpdateInfo}");
		}
	
	    resolveDataBinding(ALLOWANCEUPDATEINFO_PROPERTY_BINDINGS, allowanceUpdateInfo, "allowanceUpdateInfo", false, false);
		return allowanceUpdateInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getdsaallowances_wsd.GetDSAAl_WSC getGetDSAAllowances()  {
		if (getDSAAllowances == null) {
		    getDSAAllowances = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getdsaallowances_wsd.GetDSAAl_WSC)resolveExpression("#{GetDSAAllowances}");
		}
	
	    resolveDataBinding(GETDSAALLOWANCES_PROPERTY_BINDINGS, getDSAAllowances, "getDSAAllowances", false, false);
		return getDSAAllowances;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getsatschemes_wsd.GetSATSchemes_WSC getGetSATSchemes()  {
		if (getSATSchemes == null) {
		    getSATSchemes = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getsatschemes_wsd.GetSATSchemes_WSC)resolveExpression("#{GetSATSchemes}");
		}
	
	    resolveDataBinding(GETSATSCHEMES_PROPERTY_BINDINGS, getSATSchemes, "getSATSchemes", false, false);
		return getSATSchemes;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getstudratessessions_wsd.SWSC getGetStudRatesSessions()  {
		if (getStudRatesSessions == null) {
		    getStudRatesSessions = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getstudratessessions_wsd.SWSC)resolveExpression("#{GetStudRatesSessions}");
		}
	
	    resolveDataBinding(GETSTUDRATESSESSIONS_PROPERTY_BINDINGS, getStudRatesSessions, "getStudRatesSessions", false, false);
		return getStudRatesSessions;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.insothlmt_wsd.InsertOtherLimitRecord_WSC getInsertOtherLimitRecord()  {
		if (insertOtherLimitRecord == null) {
		    insertOtherLimitRecord = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.insothlmt_wsd.InsertOtherLimitRecord_WSC)resolveExpression("#{InsertOtherLimitRecord}");
		}
	
	    resolveDataBinding(INSERTOTHERLIMITRECORD_PROPERTY_BINDINGS, insertOtherLimitRecord, "insertOtherLimitRecord", false, false);
		return insertOtherLimitRecord;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instrvlmt_wsd.InsertTravelLimitRcrd_WSC getInsertTravelLimitRecord()  {
		if (insertTravelLimitRecord == null) {
		    insertTravelLimitRecord = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instrvlmt_wsd.InsertTravelLimitRcrd_WSC)resolveExpression("#{InsertTravelLimitRecord}");
		}
	
	    resolveDataBinding(INSERTTRAVELLIMITRECORD_PROPERTY_BINDINGS, insertTravelLimitRecord, "insertTravelLimitRecord", false, false);
		return insertTravelLimitRecord;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.setothermaximums_wsd.SetOthMx_WSC getSetOtherMaximums()  {
		if (setOtherMaximums == null) {
		    setOtherMaximums = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.setothermaximums_wsd.SetOthMx_WSC)resolveExpression("#{SetOtherMaximums}");
		}
	
	    resolveDataBinding(SETOTHERMAXIMUMS_PROPERTY_BINDINGS, setOtherMaximums, "setOtherMaximums", false, false);
		return setOtherMaximums;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.settravelmaximum_wsd.SetTrvMx_WSC getSetTravelMaximum()  {
		if (setTravelMaximum == null) {
		    setTravelMaximum = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.settravelmaximum_wsd.SetTrvMx_WSC)resolveExpression("#{SetTravelMaximum}");
		}
	
	    resolveDataBinding(SETTRAVELMAXIMUM_PROPERTY_BINDINGS, setTravelMaximum, "setTravelMaximum", false, false);
		return setTravelMaximum;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valothmax_wsd.ValidateOtherMaximums_WSC getValidateOtherMaximums()  {
		if (validateOtherMaximums == null) {
		    validateOtherMaximums = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valothmax_wsd.ValidateOtherMaximums_WSC)resolveExpression("#{ValidateOtherMaximums}");
		}
	
	    resolveDataBinding(VALIDATEOTHERMAXIMUMS_PROPERTY_BINDINGS, validateOtherMaximums, "validateOtherMaximums", false, false);
		return validateOtherMaximums;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valtrvmax_wsd.ValidateTravelMaximum_WSC getValidateTravelMaximum()  {
		if (validateTravelMaximum == null) {
		    validateTravelMaximum = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valtrvmax_wsd.ValidateTravelMaximum_WSC)resolveExpression("#{ValidateTravelMaximum}");
		}
	
	    resolveDataBinding(VALIDATETRAVELMAXIMUM_PROPERTY_BINDINGS, validateTravelMaximum, "validateTravelMaximum", false, false);
		return validateTravelMaximum;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getSessionCodesProvider()  {
		if (sessionCodesProvider == null) {
		    sessionCodesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{SessionCodesProvider}");
		}
	
	    resolveDataBinding(SESSIONCODESPROVIDER_PROPERTY_BINDINGS, sessionCodesProvider, "sessionCodesProvider", false, false);
		return sessionCodesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getSchemesProvider()  {
		if (schemesProvider == null) {
		    schemesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{SchemesProvider}");
		}
	
	    resolveDataBinding(SCHEMESPROVIDER_PROPERTY_BINDINGS, schemesProvider, "schemesProvider", false, false);
		return schemesProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getValidationMessagesProvider()  {
		if (validationMessagesProvider == null) {
		    validationMessagesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{ValidationMessagesProvider}");
		}
	
	    resolveDataBinding(VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, validationMessagesProvider, "validationMessagesProvider", false, false);
		return validationMessagesProvider;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instudratesess_wsd.InStRateSess_WSC getInsertNewStudRateSession()  {
		if (insertNewStudRateSession == null) {
		    insertNewStudRateSession = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.instudratesess_wsd.InStRateSess_WSC)resolveExpression("#{InsertNewStudRateSession}");
		}
	
	    resolveDataBinding(INSERTNEWSTUDRATESESSION_PROPERTY_BINDINGS, insertNewStudRateSession, "insertNewStudRateSession", false, false);
		return insertNewStudRateSession;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.issesstobeadded_wsd.IsSession_WSC getIsSessionToBeAdded()  {
		if (isSessionToBeAdded == null) {
		    isSessionToBeAdded = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.issesstobeadded_wsd.IsSession_WSC)resolveExpression("#{IsSessionToBeAdded}");
		}
	
	    resolveDataBinding(ISSESSIONTOBEADDED_PROPERTY_BINDINGS, isSessionToBeAdded, "isSessionToBeAdded", false, false);
		return isSessionToBeAdded;
	}

	/**
	 * createClientSideMessage() - creates a client side message
	 * @return null
	 */
	public String createClientSideMessage() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
	    this.setIsClientSideMessageRequested(true);
	    
		return null;
	}

	/**
	 * requestUpdateAllowance() - gets allowance update info
	 * @return null
	 */
	public String requestUpdateAllowance() {
		this.getAllowanceUpdateInfo().release();
		this.resetUpdateServices();
	    String allowanceType = this.getAllowanceType(); 
	    String studRateId = this.getStudRateId();
	    boolean newAllowanceRecord = false;
	    if(studRateId == null || studRateId.equalsIgnoreCase("")) {
	    	newAllowanceRecord = true;
    	}
	    if(allowanceType.equalsIgnoreCase("OTHER")) {
	    	this.requestUpdateOther(newAllowanceRecord);
	    } else {
	    	this.requestUpdateTravel(newAllowanceRecord);
	    }
	    
		return null;
	}

	/**
	 * updateAllowance() - updates allowances 
	 * @return null
	 */
	public String updateAllowance() {
	    this.resetValidationServices();
	    this.getAllowanceUpdateInfo().setUpdateRequestSubmitted(true);
	    if(this.getAllowanceUpdateInfo().getIsOther()) {
	    	this.updateOther();
	    } else {
	    	this.updateTravel();
	    }
	    
		return null;
	}

	/**
	 * resetAllowances() - resets the allowances displayed t0 0.00
	 * @return null
	 */
	public String resetAllowances() {
	    com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.getdsaallowances_wsd.DSAAllowances dsaa = this.getGetDSAAllowances().getResult().getDSAAllowances();
	    dsaa.getOtherMaximums().setDISAB_BASIC_MAX("0.00");
	    dsaa.getOtherMaximums().setDISAB_EQUIP_MAX("0.00");
	    dsaa.getOtherMaximums().setDISAB_NON_MED_MAX("0.00");
	    dsaa.getOtherMaximums().setSTUD_RATE_ID("");
	    
	    dsaa.getTravelMaximum().setDISAB_TRAV_MAX("0.00");
	    dsaa.getTravelMaximum().setSTUD_RATE_ID("");
	    
		return null;
	}
	
	/**
	 * addNextSession() 
	 * Inserts new scheme types to stud_rate table for the new session
	 * @return null
	 */
	public String addNextSession() {
		
	    this.getInsertNewStudRateSession().refresh();
	    this.refreshSupportServices();
		return null;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		if (this.isNotAsyncCall()) {
			this.refreshSupportServices();
		}
		this.getIsSessionToBeAdded().refresh();
	}

	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.getAllowanceUpdateInfo().setUpdateRequestSubmitted(false);
		this.resetServiceErrors();
	}

	/**
	 * requestUpdateOther() - request an update for something? 
	 * @param newAllowanceRecord - boolean 
	 */
	private void requestUpdateOther(boolean newAllowanceRecord) {
		this.getAllowanceUpdateInfo().setIsOther(true);
		if(newAllowanceRecord) {
			this.getInsertOtherLimitRecord().refresh();
			if(this.getInsertOtherLimitRecord().getResult().getError_boolean().equalsIgnoreCase("false")) {
				this.getSetOtherMaximums().getParameters().getSetOtherMaximums().getAmendedOtherMaximum().setSTUD_RATE_ID(this.getInsertOtherLimitRecord().getResult().getStud_rate_id_out());
			}
		} else {
			com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.setothermaximums_wsd.OtherMaximum om = this.getSetOtherMaximums().getParameters().getSetOtherMaximums().getAmendedOtherMaximum();
			om.setDISAB_BASIC_MAX(this.getGetDSAAllowances().getResult().getDSAAllowances().getOtherMaximums().getDISAB_BASIC_MAX());
			om.setDISAB_EQUIP_MAX(this.getGetDSAAllowances().getResult().getDSAAllowances().getOtherMaximums().getDISAB_EQUIP_MAX());
			om.setDISAB_NON_MED_MAX(this.getGetDSAAllowances().getResult().getDSAAllowances().getOtherMaximums().getDISAB_NON_MED_MAX());
			om.setSTUD_RATE_ID(this.getGetDSAAllowances().getResult().getDSAAllowances().getOtherMaximums().getSTUD_RATE_ID());
		}
	}

	/**
	 * requestUpdateTravel() - request an update to travel allowance
	 * @param newAllowanceRecord - boolean
	 */
	private void requestUpdateTravel(boolean newAllowanceRecord) {
		this.getAllowanceUpdateInfo().setIsOther(false);
		if(newAllowanceRecord) {
			this.getInsertTravelLimitRecord().refresh();
			if(this.getInsertTravelLimitRecord().getResult().getError_boolean().equalsIgnoreCase("false")) {
				this.getSetTravelMaximum().getParameters().getSetTravelMaximum().getAmendedTravelMaximum().setSTUD_RATE_ID(this.getInsertTravelLimitRecord().getResult().getStud_rate_id_out());
			}
		} else {
			com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.settravelmaximum_wsd.TravelMaximum tm = this.getSetTravelMaximum().getParameters().getSetTravelMaximum().getAmendedTravelMaximum();
			tm.setDISAB_TRAV_MAX(this.getGetDSAAllowances().getResult().getDSAAllowances().getTravelMaximum().getDISAB_TRAV_MAX());
			tm.setSTUD_RATE_ID(this.getGetDSAAllowances().getResult().getDSAAllowances().getTravelMaximum().getSTUD_RATE_ID());
		}
	}

	/**
	 * updateOther()- update other
	 */
	private void updateOther() {
		com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valothmax_wsd.OtherMaximum om = this.getValidateOtherMaximums().getParameters().getValidateOtherMaximums().getAmendedOtherMaximums();
		com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.setothermaximums_wsd.OtherMaximum newOM = this.getSetOtherMaximums().getParameters().getSetOtherMaximums().getAmendedOtherMaximum();
		om.setDISAB_BASIC_MAX(newOM.getDISAB_BASIC_MAX());
		om.setDISAB_EQUIP_MAX(newOM.getDISAB_EQUIP_MAX());
		om.setDISAB_NON_MED_MAX(newOM.getDISAB_NON_MED_MAX());
		this.getValidateOtherMaximums().refresh();
		if(this.getValidateOtherMaximums().getResult().isIsValid()) {
			this.getAllowanceUpdateInfo().setIsSuccessfulUpdate(true);
			this.getSetOtherMaximums().refresh();
			this.getGetDSAAllowances().refresh();
		} else {
			this.getAllowanceUpdateInfo().setIsSuccessfulUpdate(false);
			String[] validationMessages = this.getValidateOtherMaximums().getResult().getValidationMessages();
			for(int i = 0; i < validationMessages.length; i++) {
				this.getAllowanceUpdateInfo().getValidationMessages().add(validationMessages[i]);
			}
		}
	}

	/**
	 * updateTravel() - update travel
	 */
	private void updateTravel() {
		com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valtrvmax_wsd.TravelMaximum tm = this.getValidateTravelMaximum().getParameters().getValidateTravelMaximum().getAmendedTravelMaximum();
		com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.settravelmaximum_wsd.TravelMaximum newTM = this.getSetTravelMaximum().getParameters().getSetTravelMaximum().getAmendedTravelMaximum();
		tm.setDISAB_TRAV_MAX(newTM.getDISAB_TRAV_MAX());
		this.getValidateTravelMaximum().refresh();
		if(this.getValidateTravelMaximum().getResult().isIsValid()) {
			this.getAllowanceUpdateInfo().setIsSuccessfulUpdate(true);
			this.getSetTravelMaximum().refresh();
			this.getGetDSAAllowances().refresh();
		} else {
			this.getAllowanceUpdateInfo().setIsSuccessfulUpdate(false);
			String[] validationMessages = this.getValidateTravelMaximum().getResult().getValidationMessages();
			for(int i = 0; i < validationMessages.length; i++) {
				this.getAllowanceUpdateInfo().getValidationMessages().add(validationMessages[i]);
			}
		}
	}

	/**
	 * resetUpdateServices() - reset update services
	 */
	private void resetUpdateServices() {
		com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.setothermaximums_wsd.OtherMaximum om = this.getSetOtherMaximums().getParameters().getSetOtherMaximums().getAmendedOtherMaximum();
		com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.settravelmaximum_wsd.TravelMaximum tm = this.getSetTravelMaximum().getParameters().getSetTravelMaximum().getAmendedTravelMaximum();
		
		om.setDISAB_BASIC_MAX("0.00");
		om.setDISAB_EQUIP_MAX("0.00");
		om.setDISAB_NON_MED_MAX("0.00");
		om.setSTUD_RATE_ID("");
		
		tm.setDISAB_TRAV_MAX("0.00");
		tm.setSTUD_RATE_ID("");
	}
	
	/**
	 * resetValidationServices() - reset validation services
	 */
	private void resetValidationServices() {
		com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valothmax_wsd.OtherMaximum om = this.getValidateOtherMaximums().getParameters().getValidateOtherMaximums().getAmendedOtherMaximums(); 
		com.webmethods.caf.is.wsclient.steps_ui_maintenance.dsaallowances.wsd.valtrvmax_wsd.TravelMaximum tm = this.getValidateTravelMaximum().getParameters().getValidateTravelMaximum().getAmendedTravelMaximum();
		
		om.setDISAB_BASIC_MAX("0.00");
		om.setDISAB_EQUIP_MAX("0.00");
		om.setDISAB_NON_MED_MAX("0.00");
		om.setSTUD_RATE_ID("");
		
		tm.setDISAB_TRAV_MAX("0.00");
		tm.setSTUD_RATE_ID("");		
	}

	/**
	 * resetServiceErrors() - resets all service errors
	 */
	private void resetServiceErrors() {
		this.getGetDSAAllowances().getResult().setError_boolean("false");
		this.getGetDSAAllowances().getResult().setError_text("");
		this.getGetSATSchemes().getResult().setError_boolean("false");
		this.getGetSATSchemes().getResult().setError_text("");
		this.getGetStudRatesSessions().getResult().setError_boolean("false");
		this.getGetStudRatesSessions().getResult().setError_text("");
		this.getInsertOtherLimitRecord().getResult().setError_boolean("false");
		this.getInsertOtherLimitRecord().getResult().setError_text("");
		this.getInsertTravelLimitRecord().getResult().setError_boolean("false");
		this.getInsertTravelLimitRecord().getResult().setError_text("");
		this.getSetOtherMaximums().getResult().setError_boolean("false");
		this.getSetOtherMaximums().getResult().setError_text("");
		this.getSetTravelMaximum().getResult().setError_boolean("false");
		this.getSetTravelMaximum().getResult().setError_text("");
		this.getValidateOtherMaximums().getResult().setError_boolean("false");
		this.getValidateOtherMaximums().getResult().setError_text("");
		this.getValidateTravelMaximum().getResult().setError_boolean("false");
		this.getValidateTravelMaximum().getResult().setError_text("");
		this.getInsertNewStudRateSession().getResult().setError_boolean("false");
		this.getInsertNewStudRateSession().getResult().setError_text("");
		this.getInsertNewStudRateSession().getResult().setMessage("");
		
	}

	/**
	 * refreshSupportServices() - refreshes support services
	 */
	private void refreshSupportServices() {
		this.getGetStudRatesSessions().refresh();
		this.getGetSATSchemes().refresh();
		this.getGetDSAAllowances().refresh();
	}

	/**
	 * @return studRateId
	 */
	private String getStudRateId() {
		return PortalServlet.getCurrentRequest().getParameter("studRateId");
	}

	/**
	 * @return allowanceType
	 */
	private String getAllowanceType() {
		return PortalServlet.getCurrentRequest().getParameter("allowanceType");
	}

	/**
	 * @param title
	 * @param style
	 * @param message
	 */
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(title);
	    this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(style);
	    this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(message);
	    this.getCreateErrorTag().refresh();
	}
	
	/**
	 * This utility method returns if the current request is an asynchronous request
	 * @return boolean
	 */
	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}
}