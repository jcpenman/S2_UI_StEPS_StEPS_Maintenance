/**
 * 
 */
package com.webmethods.caf.maintainnominee;
import java.util.*;

import com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.Nominee;
import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Paddy
 *
 */

public class MaintainNomineeDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.maintainnominee.MaintainNominee maintainNominee = null;
	private java.util.ArrayList<java.lang.String> validationMessages = null;
	private com.webmethods.caf.maintainnominee.Nominee nominee = null;
	private com.webmethods.caf.maintainnominee.DynamicScripts dynamicScripts = null;
	private com.webmethods.caf.maintainnominee.AddressRequest addressRequest = null;
	private com.webmethods.caf.maintainnominee.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private java.lang.Boolean showSearchResults;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd.CheckDupNominee_WSC checkDuplicateNominee = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.GetNominee_WSC getNominee = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.InsertNominee_WSC insertNominee = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.searchnominee_wsd.SearchNominee_WSC searchNominee = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.validatenominee_wsd.ValidateNominee_WSC validateNominee = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.setnominee_wsd.SetNominee_WSC setNominee = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnomineemenuinfo_wsd.GetNomineeMenuInfo_WSC getNomineeMenuInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC addressLookupWrapper = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAddress_WSC firstLineAddressWrapper = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider nomineesProvider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider duplicateNomineesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider paymentMethodDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider residentialPremisesProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] VALIDATIONMESSAGES_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] NOMINEE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] DYNAMICSCRIPTS_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] ADDRESSREQUEST_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] NOMINEESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{NomineesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.searchnominee_wsd.NomineeSearchResult"},
		{"#{NomineesProvider.rowVariable}", "nominee"},
		{"#{NomineesProvider.rowIdBinding}", "#{nominee.nominee_id}"},
		{"#{NomineesProvider.array}", "#{MaintainNomineeDefaultviewView.searchNominee.result.nominees}"},
	};
	private static final String[][] DUPLICATENOMINEESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{DuplicateNomineesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd.NomineeSearchResult"},
		{"#{DuplicateNomineesProvider.rowVariable}", "duplicateNominee"},
		{"#{DuplicateNomineesProvider.rowIdBinding}", "#{duplicateNominee.nominee_id}"},
		{"#{DuplicateNomineesProvider.array}", "#{MaintainNomineeDefaultviewView.checkDuplicateNominee.result.duplicateNominees}"},
	};
	private static final String[][] RESIDENTIALPREMISESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ResidentialPremisesProvider.rowVariable}", "residentialPremise"},
		{"#{ResidentialPremisesProvider.valueBinding}", "#{residentialPremise}"},
		{"#{ResidentialPremisesProvider.labelBinding}", "#{residentialPremise}"},
		{"#{ResidentialPremisesProvider.array}", "#{MaintainNomineeDefaultviewView.firstLineAddressWrapper.result.residentialPremises}"},
	};
	private static final String[][] PAYMENTMETHODDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{paymentMethodDDProvider.rowVariable}", "paymentMethodDD"},
		{"#{paymentMethodDDProvider.valueBinding}", "#{paymentMethodDD.value}"},
		{"#{paymentMethodDDProvider.labelBinding}", "#{paymentMethodDD.label}"},
		{"#{paymentMethodDDProvider.array}", "#{MaintainNomineeDefaultviewView.getNomineeMenuInfo.result.paymentMethodDD}"},
	};
	private static final String[][] GETNOMINEEMENUINFO_PROPERTY_BINDINGS = new String[][] {
		{"#{getNomineeMenuInfo.authCredentials.requiresAuth}", "true"},
		{"#{getNomineeMenuInfo.autoRefresh}", "false"},
		{"#{getNomineeMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.Nominee.WSD:getNomineeMenuInfo_WSD"},
		{"#{getNomineeMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getNomineeMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{createErrorTag.authCredentials.requiresAuth}", "true"},
		{"#{createErrorTag.autoRefresh}", "false"},
		{"#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD"},
	};
	private static final String[][] ADDRESSLOOKUPWRAPPER_PROPERTY_BINDINGS = new String[][] {
		{"#{addressLookupWrapper.authCredentials.requiresAuth}", "true"},
		{"#{addressLookupWrapper.autoRefresh}", "false"},
		{"#{addressLookupWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:addressLookupWrapper_WSD"},
		{"#{addressLookupWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{addressLookupWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] FIRSTLINEADDRESSWRAPPER_PROPERTY_BINDINGS = new String[][] {
		{"#{firstLineAddressWrapper.authCredentials.requiresAuth}", "true"},
		{"#{firstLineAddressWrapper.autoRefresh}", "false"},
		{"#{firstLineAddressWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{firstLineAddressWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{firstLineAddressWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:firstLineAddressWrapper_WSD"},
	};
	private static final String[][] CHECKDUPLICATENOMINEE_PROPERTY_BINDINGS = new String[][] {
		{"#{checkDuplicateNominee.authCredentials.requiresAuth}", "true"},
		{"#{checkDuplicateNominee.autoRefresh}", "false"},
		{"#{checkDuplicateNominee.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.Nominee.WSD:checkDuplicateNominee_WSD"},
		{"#{checkDuplicateNominee.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{checkDuplicateNominee.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETNOMINEE_PROPERTY_BINDINGS = new String[][] {
		{"#{getNominee.authCredentials.requiresAuth}", "true"},
		{"#{getNominee.autoRefresh}", "false"},
		{"#{getNominee.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getNominee.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getNominee.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.Nominee.WSD:getNominee_WSD"},
	};
	private static final String[][] SETNOMINEE_PROPERTY_BINDINGS = new String[][] {
		{"#{setNominee.authCredentials.requiresAuth}", "true"},
		{"#{setNominee.autoRefresh}", "false"},
		{"#{setNominee.parameters.setNominee.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{setNominee.parameters.setNominee.nominee_id}", "#{MaintainNomineeDefaultviewView.getNominee.parameters.getNominee.nominee_id_in}"},
		{"#{setNominee.parameters.setNominee.nominee.forename}", "#{MaintainNomineeDefaultviewView.getNominee.result.nominee.forename}"},
		{"#{setNominee.parameters.setNominee.nominee.surname}", "#{MaintainNomineeDefaultviewView.getNominee.result.nominee.surname}"},
		{"#{setNominee.parameters.setNominee.nominee.companyName}", "#{MaintainNomineeDefaultviewView.getNominee.result.nominee.companyName}"},
		{"#{setNominee.parameters.setNominee.nominee.payeeName}", "#{MaintainNomineeDefaultviewView.getNominee.result.nominee.payeeName}"},
		{"#{setNominee.parameters.setNominee.nominee.houseNoName}", "#{MaintainNomineeDefaultviewView.getNominee.result.nominee.houseNoName}"},
		{"#{setNominee.parameters.setNominee.nominee.addr1}", "#{MaintainNomineeDefaultviewView.getNominee.result.nominee.addr1}"},
		{"#{setNominee.parameters.setNominee.nominee.addr2}", "#{MaintainNomineeDefaultviewView.getNominee.result.nominee.addr2}"},
		{"#{setNominee.parameters.setNominee.nominee.addr3}", "#{MaintainNomineeDefaultviewView.getNominee.result.nominee.addr3}"},
		{"#{setNominee.parameters.setNominee.nominee.addr4}", "#{MaintainNomineeDefaultviewView.getNominee.result.nominee.addr4}"},
		{"#{setNominee.parameters.setNominee.nominee.postCode}", "#{MaintainNomineeDefaultviewView.getNominee.result.nominee.postCode}"},
		{"#{setNominee.parameters.setNominee.nominee.teleNo}", "#{MaintainNomineeDefaultviewView.getNominee.result.nominee.teleNo}"},
		{"#{setNominee.parameters.setNominee.nominee.bankAccount}", "#{MaintainNomineeDefaultviewView.getNominee.result.nominee.bankAccount}"},
		{"#{setNominee.parameters.setNominee.nominee.sortCode}", "#{MaintainNomineeDefaultviewView.getNominee.result.nominee.sortCode}"},
		{"#{setNominee.parameters.setNominee.nominee.paymentMethod}", "#{MaintainNomineeDefaultviewView.getNominee.result.nominee.paymentMethod}"},
		{"#{setNominee.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.Nominee.WSD:setNominee_WSD"},
		{"#{setNominee.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setNominee.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] INSERTNOMINEE_PROPERTY_BINDINGS = new String[][] {
		{"#{insertNominee.authCredentials.requiresAuth}", "true"},
		{"#{insertNominee.autoRefresh}", "false"},
		{"#{insertNominee.parameters.insertNominee.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{insertNominee.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{insertNominee.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{insertNominee.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.Nominee.WSD:insertNominee_WSD"},
	};
	private static final String[][] SEARCHNOMINEE_PROPERTY_BINDINGS = new String[][] {
		{"#{searchNominee.authCredentials.requiresAuth}", "true"},
		{"#{searchNominee.autoRefresh}", "false"},
		{"#{searchNominee.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.Nominee.WSD:searchNominee_WSD"},
		{"#{searchNominee.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{searchNominee.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] VALIDATENOMINEE_PROPERTY_BINDINGS = new String[][] {
		{"#{validateNominee.authCredentials.requiresAuth}", "true"},
		{"#{validateNominee.autoRefresh}", "false"},
		{"#{validateNominee.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{validateNominee.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{validateNominee.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.Nominee.WSD:validateNominee_WSD"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.setShowSearchResults(false);
		    this.getGetNomineeMenuInfo().refresh();
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	/**
	 * getMaintainNominee() 
	 * @return com.webmethods.caf.maintainnominee.MaintainNominee
	 */
	public com.webmethods.caf.maintainnominee.MaintainNominee getMaintainNominee()  {
		if (maintainNominee == null) {
		    maintainNominee = (com.webmethods.caf.maintainnominee.MaintainNominee)resolveExpression("#{MaintainNominee}");
		}
		return maintainNominee;
	}

	/**
	 * getClientSideError()
	 * @return com.webmethods.caf.maintainnominee.ClientSideError
	 */
	public com.webmethods.caf.maintainnominee.ClientSideError getClientSideError()  {
		if (clientSideError == null) {
		    clientSideError = (com.webmethods.caf.maintainnominee.ClientSideError)resolveExpression("#{ClientSideError}");
		}
	
	    resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	/**
	 * getAddressRequest()
	 * @return com.webmethods.caf.maintainnominee.AddressRequest
	 */
	public com.webmethods.caf.maintainnominee.AddressRequest getAddressRequest()  {
		if (addressRequest == null) {
		    addressRequest = (com.webmethods.caf.maintainnominee.AddressRequest)resolveExpression("#{AddressRequest}");
		}
	
	    resolveDataBinding(ADDRESSREQUEST_PROPERTY_BINDINGS, addressRequest, "addressRequest", false, false);
		return addressRequest;
	}

	/**
	 * getNominee()
	 * @return com.webmethods.caf.maintainnominee.Nominee
	 */
	public com.webmethods.caf.maintainnominee.Nominee getNominee()  {
		if (nominee == null) {
		    nominee = (com.webmethods.caf.maintainnominee.Nominee)resolveExpression("#{Nominee}");
		}
	
	    resolveDataBinding(NOMINEE_PROPERTY_BINDINGS, nominee, "nominee", false, false);
		return nominee;
	}

	/**
	 * getDynamicScripts()
	 * @return com.webmethods.caf.maintainnominee.DynamicScripts
	 */
	public com.webmethods.caf.maintainnominee.DynamicScripts getDynamicScripts()  {
		if (dynamicScripts == null) {
		    dynamicScripts = (com.webmethods.caf.maintainnominee.DynamicScripts)resolveExpression("#{DynamicScripts}");
		}
	
	    resolveDataBinding(DYNAMICSCRIPTS_PROPERTY_BINDINGS, dynamicScripts, "dynamicScripts", false, false);
		return dynamicScripts;
	}

	/**
	 * getIsClientSideMessageRequested()
	 * 
	 * Returns boolean value for client side message 
	 * @return isClientSideMessageRequested
	 */
	public java.lang.Boolean getIsClientSideMessageRequested()  {
		
		return isClientSideMessageRequested;
	}

	/**
	 * setIsClientSideMessageRequested()
	 * 
	 * Sets boolean variable isClientSideMessageRequested
	 * @param isClientSideMessageRequested - Boolean
	 */
	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested)  {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	/**
	 * getShowSearchResults()
	 * 
	 * Gets the boolean value  for show searched results
	 * @return showSearchResults
	 */
	public java.lang.Boolean getShowSearchResults()  {
		
		return showSearchResults;
	}

	/**
	 * setShowSearchResults()
	 * 
	 * Sets the boolean value showSearchedResults
	 * @param showSearchResults - Boolean
	 */
	public void setShowSearchResults(java.lang.Boolean showSearchResults)  {
		this.showSearchResults = showSearchResults;
	}

	/**
	 * getValidationMessages()
	 * 
	 * Returns any validation messages 
	 * @return validationMessages - ArrayList<String>
	 */
	public java.util.ArrayList<java.lang.String> getValidationMessages()  {
		if (validationMessages == null) {
			validationMessages = new java.util.ArrayList<java.lang.String>();
		}
	
	    resolveDataBinding(VALIDATIONMESSAGES_PROPERTY_BINDINGS, validationMessages, "validationMessages", false, false);
		return validationMessages;
	}

	/**
	 * getGetNomineeMenuInfo()
	 * 
	 * Gets the WS getNomineeMenuInfo
	 * @return com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnomineemenuinfo_wsd.GetNomineeMenuInfo_WSC 
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnomineemenuinfo_wsd.GetNomineeMenuInfo_WSC getGetNomineeMenuInfo()  {
		if (getNomineeMenuInfo == null) {
		    getNomineeMenuInfo = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnomineemenuinfo_wsd.GetNomineeMenuInfo_WSC)resolveExpression("#{GetNomineeMenuInfo}");
		}
	
	    resolveDataBinding(GETNOMINEEMENUINFO_PROPERTY_BINDINGS, getNomineeMenuInfo, "getNomineeMenuInfo", false, false);
		return getNomineeMenuInfo;
	}

	/**
	 * getCreateErrorTag()
	 * 
	 * Gets WS CreateErrorTag
	 * @return com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC 
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	/**
	 * getAddressLookupWrapper()
	 * 
	 * Gets the address lookup wrapper
	 * @return com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC getAddressLookupWrapper()  {
		if (addressLookupWrapper == null) {
		    addressLookupWrapper = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC)resolveExpression("#{AddressLookupWrapper}");
		}
	
	    resolveDataBinding(ADDRESSLOOKUPWRAPPER_PROPERTY_BINDINGS, addressLookupWrapper, "addressLookupWrapper", false, false);
		return addressLookupWrapper;
	}

	/**
	 * getFirstLineAddressWrapper()
	 * 
	 * Gets first line address wrapper
	 * @return com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAddress_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAddress_WSC getFirstLineAddressWrapper()  {
		if (firstLineAddressWrapper == null) {
		    firstLineAddressWrapper = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAddress_WSC)resolveExpression("#{FirstLineAddressWrapper}");
		}
	
	    resolveDataBinding(FIRSTLINEADDRESSWRAPPER_PROPERTY_BINDINGS, firstLineAddressWrapper, "firstLineAddressWrapper", false, false);
		return firstLineAddressWrapper;
	}

	/**
	 * getCheckDuplicateNominee()
	 * 
	 * Get check duplicate nominee 
	 * @return com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd.CheckDupNominee_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd.CheckDupNominee_WSC getCheckDuplicateNominee()  {
		if (checkDuplicateNominee == null) {
		    checkDuplicateNominee = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd.CheckDupNominee_WSC)resolveExpression("#{CheckDuplicateNominee}");
		}
	
	    resolveDataBinding(CHECKDUPLICATENOMINEE_PROPERTY_BINDINGS, checkDuplicateNominee, "checkDuplicateNominee", false, false);
		return checkDuplicateNominee;
	}

	/**
	 * getGetNominee()
	 * 
	 * Gets get nominee WS
	 * @return com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.GetNominee_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.GetNominee_WSC getGetNominee()  {
		if (getNominee == null) {
		    getNominee = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.GetNominee_WSC)resolveExpression("#{GetNominee}");
		}
	
	    resolveDataBinding(GETNOMINEE_PROPERTY_BINDINGS, getNominee, "getNominee", false, false);
		return getNominee;
	}

	/**
	 * getSetNominee()
	 * 
	 * Sets nominee WS parameters 
	 * @return com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.setnominee_wsd.SetNominee_WSC 
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.setnominee_wsd.SetNominee_WSC getSetNominee()  {
		if (setNominee == null) {
		    setNominee = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.setnominee_wsd.SetNominee_WSC)resolveExpression("#{SetNominee}");
		}
	
	    resolveDataBinding(SETNOMINEE_PROPERTY_BINDINGS, setNominee, "setNominee", false, false);
		return setNominee;
	}

	/**
	 * getInsertNominee()
	 * 
	 * Get insert nominee WS
	 * @return com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.InsertNominee_WSC 
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.InsertNominee_WSC getInsertNominee()  {
		if (insertNominee == null) {
		    insertNominee = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.InsertNominee_WSC)resolveExpression("#{InsertNominee}");
		}
	
	    resolveDataBinding(INSERTNOMINEE_PROPERTY_BINDINGS, insertNominee, "insertNominee", false, false);
		return insertNominee;
	}

	/**
	 * getSearchNominee()
	 * 
	 * Gets the search nominee WS 
	 * @return com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.searchnominee_wsd.SearchNominee_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.searchnominee_wsd.SearchNominee_WSC getSearchNominee()  {
		if (searchNominee == null) {
		    searchNominee = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.searchnominee_wsd.SearchNominee_WSC)resolveExpression("#{SearchNominee}");
		}
	
	    resolveDataBinding(SEARCHNOMINEE_PROPERTY_BINDINGS, searchNominee, "searchNominee", false, false);
		return searchNominee;
	}

	/**
	 * getValidateNominee()
	 *
	 * Gets the validate nominee WS
	 * @return com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.validatenominee_wsd.ValidateNominee_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.validatenominee_wsd.ValidateNominee_WSC getValidateNominee()  {
		if (validateNominee == null) {
		    validateNominee = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.validatenominee_wsd.ValidateNominee_WSC)resolveExpression("#{ValidateNominee}");
		}
	
	    resolveDataBinding(VALIDATENOMINEE_PROPERTY_BINDINGS, validateNominee, "validateNominee", false, false);
		return validateNominee;
	}

	/**
	 * createClientSideMessage()
	 * 
	 * Creates a client side error message
	 * @return String
	 */
	public String createClientSideMessage() {
	    this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
	    this.setIsClientSideMessageRequested(true);
	    
		return null;
	}

	/**
	 * searchForNominee()
	 * 
	 * Executes WS getSearchNominee. 
	 * Creates client side message of no nominees are found matching the search criteria
	 */
	public void searchForNominee() {
	    this.getSearchNominee().refresh();
	    if(this.getSearchNominee().getResult().getNominees() != null) {
	    	if (!isSearchEmpty()) {
	    		this.setShowSearchResults(true);
			} else {
				this.setShowSearchResults(false);
				this.createMessage("Maintain Nominee", "prompt", "No Nominees have been found with those search criteria");
			}
	    } else {
	    	this.setShowSearchResults(false);
	    }
	}

	/**
	 * selectSearchedNominee()
	 * 
	 * Selects a nominee from the searched list. Executes WS getGetNominee(). 
	 * Traps any error messages
	 * @return String 
	 */
	public String selectSearchedNominee() {
	    this.getGetNominee().getParameters().getGetNominee().setNominee_id_in(this.getSelectedNomineeId());
	    this.getGetNominee().refresh();
	    if(this.getGetNominee().getResult().getError_boolean().equalsIgnoreCase("false")) {
	    	this.updateNomineeBeanFromGetter();
	    } else {
	    	this.createMessage("maintain Nominee", "error", "There has been a problem running the getNominee service");
	    }
	    
		return null;
	}

	/**
	 * updateNomineeDetails()
	 * 
	 * This method is called when nominee details of an existing nominee are to be updated from the UI
	 */
	public String updateNomineeDetails() {
		this.updateNomineeBeanFromUpdateNominee();
		
		//Check to see if validation is passed
		boolean isValid = validateNomineeDetails(this.getNominee());
		String updateNomineeScript = null;
		if(!isValid) {
			//Show the validation modal dialog when the response is sent back to the client
			updateNomineeScript = "Event.waitUntilLoaded(function(){showValidateNominee();});";
		} else {
			//Find possible duplicates for this nominee and display them when the response is sent back to the
			//client
			this.updateCheckDuplicateNomineeParameters(this.getNominee());
			this.getCheckDuplicateNominee().refresh();
			updateNomineeScript = "Event.waitUntilLoaded(function(){ showUpdateNomineeDuplicates();});";
		}
		this.getDynamicScripts().setUpdateNomineeScript(updateNomineeScript);
		return null;
	}

	/**
	 * confirmUpdateNominee()
	 * 
	 * Confirms the update of a nominees details by execiting WS getSetNominee() & getSearchNominee()
	 * @return String 
	 */
	public String confirmUpdateNominee() {
	    this.getSetNominee().refresh();
	    this.getSearchNominee().refresh();
	    
		return null;
	}

	/**
	 * insertNomineeDetails()
	 * 
	 * This method is called when a new nominee is inserted from the UI 
	 * @return
	 */
	public String insertNomineeDetails() {
		this.updateNomineeBeanFromAddNominee();
		
		//Check to see if validation is passed		
		boolean isValid = validateNomineeDetails(this.getNominee());
		String insertNomineeScript = null;
		if(!isValid) {
			//Show the validation modal dialog when the response is sent back to the client			
			insertNomineeScript = "Event.waitUntilLoaded(function(){showValidateNominee();});";
		} else {
			this.updateCheckDuplicateNomineeParameters(this.getNominee());
			this.getCheckDuplicateNominee().refresh();
			if (this.getCheckDuplicateNominee().getResult().getError_boolean().equalsIgnoreCase("false")) {
				insertNomineeScript = "Event.waitUntilLoaded(function(){ showInsertNomineeDuplicates();});";
				this.updateInsertNomineeParameters(this.getNominee());
			}
		}
		this.getDynamicScripts().setInsertNomineeScript(insertNomineeScript);
		return null;
	}

	/**
	 * confirmInsertNominee()
	 * 
	 * Confirms the insert of a new nominee
	 * Traps any errors
	 * @return String
	 */
	public String confirmInsertNominee() {
	    this.getInsertNominee().refresh();
	    
	    if (this.getInsertNominee().getResult().getError_boolean().equalsIgnoreCase("false")) {
	    	this.resetNewNominee();
			String insertNomineeScriptConfirm = "Event.waitUntilLoaded(function(){showInsertNomineeDuplicatesConfirm();});";
			this.getDynamicScripts().setInsertNomineeScript(insertNomineeScriptConfirm);
		}
		return null;
	}

	/**
	 * fetchPostCodeAddresses()
	 *   
	 * Fetches post code address by executing getFirstLineAddressWrapper()
	 * @return String
	 */
	public String fetchPostCodeAddresses() {
		this.resetFirstLineAddressWrapperService();
		String postCode = null;
		this.getAddressRequest().setNomineeId(getRelevantNomineeIdFromRequest());
	    if(this.getAddressRequest().getNomineeId().equalsIgnoreCase("NEW")) {
	    	postCode = this.getAddressRequest().getNewNomineePostCode();
	    } else {
	    	postCode = this.getAddressRequest().getAmendingNomineePostCode();
	    }

		this.getFirstLineAddressWrapper().getParameters().getFirstLineAddressWrapperInput().setPostCode(postCode);
	    this.getFirstLineAddressWrapper().refresh();
	    
	    return null;
	}

	/**
	 * fetchCompleteAddress()
	 * 
	 * Fetches a complete address by executing WS getAddressLookupWrapper()
	 * @return String
	 */
	public String fetchCompleteAddress() {
		this.resetFirstLineAddressWrapperService();
		if(this.getAddressRequest().getNomineeId().equalsIgnoreCase("NEW")) {
	    	this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPostCode(this.getAddressRequest().getNewNomineePostCode());
		    this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPremise(this.getAddressRequest().getNewNomineePremises());
		    this.getAddressLookupWrapper().refresh();
		    com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.address newAddress = this.getAddressLookupWrapper().getResult().getAddress();
		    com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.Nominee newNominee = this.getInsertNominee().getParameters().getInsertNominee().getNewNominee();
	    	newNominee.setHouseNoName(newAddress.getAddressLine1());
	    	newNominee.setAddr1(newAddress.getAddressLine2());
	    	newNominee.setAddr2(newAddress.getAddressLine3());
	    	newNominee.setAddr3(newAddress.getAddressLine4());
	    	newNominee.setAddr4("");
	    	newNominee.setPostCode(newAddress.getPostCode());
	    } else {
	    	this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPostCode(this.getAddressRequest().getAmendingNomineePostCode());
		    this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPremise(this.getAddressRequest().getAmendingNomineePremises());
		    this.getAddressLookupWrapper().refresh();
		    com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.Nominee amendingNominee = this.getGetNominee().getResult().getNominee();
		    com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.address newAddress = this.getAddressLookupWrapper().getResult().getAddress();
		    amendingNominee.setHouseNoName(newAddress.getAddressLine1());
	    	amendingNominee.setAddr1(newAddress.getAddressLine2());
	    	amendingNominee.setAddr2(newAddress.getAddressLine3());
	    	amendingNominee.setAddr3(newAddress.getAddressLine4());
	    	amendingNominee.setAddr4("");
	    	amendingNominee.setPostCode(newAddress.getPostCode());
	    }

		return null;
	}

	/**
	 * getNomineesProvider()
	 * 
	 * Gets the nominees provider 
	 * @return com.webmethods.caf.faces.data.object.SelectableListTableContentProvider
	 */
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getNomineesProvider()  {
		if (nomineesProvider == null) {
		    nomineesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{NomineesProvider}");
		}
	
	    resolveDataBinding(NOMINEESPROVIDER_PROPERTY_BINDINGS, nomineesProvider, "nomineesProvider", false, false);
		return nomineesProvider;
	}

	/**
	 * getDuplicateNomineesProvider()
	 * 
	 * Gets duplicate nominees provider
	 * @return com.webmethods.caf.faces.data.object.SelectableListTableContentProvider 
	 */
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getDuplicateNomineesProvider()  {
		if (duplicateNomineesProvider == null) {
		    duplicateNomineesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{DuplicateNomineesProvider}");
		}
	
	    resolveDataBinding(DUPLICATENOMINEESPROVIDER_PROPERTY_BINDINGS, duplicateNomineesProvider, "duplicateNomineesProvider", false, false);
		return duplicateNomineesProvider;
	}

	/**
	 * getPaymentMethodDDProvider()
	 * 
	 * Gets the payment method DD provider
	 * @return com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider
	 */
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getPaymentMethodDDProvider()  {
		if (paymentMethodDDProvider == null) {
		    paymentMethodDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{PaymentMethodDDProvider}");
		}
	
	    resolveDataBinding(PAYMENTMETHODDDPROVIDER_PROPERTY_BINDINGS, paymentMethodDDProvider, "paymentMethodDDProvider", false, false);
		return paymentMethodDDProvider;
	}

	/**
	 * getResidentialPremisesProvider()
	 * 
	 * Gets the residential premises provider
	 * @return com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider
	 */
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getResidentialPremisesProvider()  {
		if (residentialPremisesProvider == null) {
		    residentialPremisesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ResidentialPremisesProvider}");
		}
	
	    resolveDataBinding(RESIDENTIALPREMISESPROVIDER_PROPERTY_BINDINGS, residentialPremisesProvider, "residentialPremisesProvider", false, false);
		return residentialPremisesProvider;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterRenderResponse()
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
		if (isSearchEmpty()) {
			this.setShowSearchResults(false);
		}
		this.getDynamicScripts().release();
	}

	/**
	 * resetNewNominee()
	 * 
	 * Resets new nominee details
	 */
	private void resetNewNominee() {
		this.getInsertNominee().getParameters().getInsertNominee().getNewNominee().setAddr1("");
		this.getInsertNominee().getParameters().getInsertNominee().getNewNominee().setAddr2("");
		this.getInsertNominee().getParameters().getInsertNominee().getNewNominee().setAddr3("");
		this.getInsertNominee().getParameters().getInsertNominee().getNewNominee().setAddr4("");
		this.getInsertNominee().getParameters().getInsertNominee().getNewNominee().setBankAccount("");
		this.getInsertNominee().getParameters().getInsertNominee().getNewNominee().setCompanyName("");
		this.getInsertNominee().getParameters().getInsertNominee().getNewNominee().setForename("");
		this.getInsertNominee().getParameters().getInsertNominee().getNewNominee().setHouseNoName("");
		this.getInsertNominee().getParameters().getInsertNominee().getNewNominee().setPayeeName("");
		this.getInsertNominee().getParameters().getInsertNominee().getNewNominee().setPaymentMethod("");
		this.getInsertNominee().getParameters().getInsertNominee().getNewNominee().setPostCode("");
		this.getInsertNominee().getParameters().getInsertNominee().getNewNominee().setSortCode("");
		this.getInsertNominee().getParameters().getInsertNominee().getNewNominee().setSurname("");
		this.getInsertNominee().getParameters().getInsertNominee().getNewNominee().setTeleNo("");
	}

	/**
	 * Checks if search is empty  
	 * @return Boolean
	 */
	private boolean isSearchEmpty() {
		boolean isEmpty = true;
		if(this.getSearchNominee().getResult().getNominees() != null && this.getSearchNominee().getResult().getNominees().length>0) {
			if(this.getSearchNominee().getResult().getNominees()[0]!=null && this.getSearchNominee().getResult().getNominees()[0].getNominee_id() != null) {
				isEmpty = false;
			}
		}
		return isEmpty;
	}

	/**
	 * validateNomineeDetails()
	 * 
	 * Validates nominee details
	 * @param nominee - com.webmethods.caf.maintainnominee.Nominee
	 * @return Boolean
	 */
	private boolean validateNomineeDetails(com.webmethods.caf.maintainnominee.Nominee nominee)
	{
		//Clear all existing validation messages 
		ArrayList<String> validationArray = this.getValidationMessages();
		validationArray.clear();
		boolean isValid = true;
		this.updateValidateNomineeParameters(nominee);
		this.getValidateNominee().refresh();
		if(this.getValidateNominee().getResult().getError_boolean().equalsIgnoreCase("false")) {
			isValid = this.getValidateNominee().getResult().isIsValid();
			for(String validationMessage : this.getValidateNominee().getResult().getValidationErrors()) {
				validationArray.add(validationMessage);
			}
		}
	
		return isValid;
	
	}

	/**
	 * updateNomineeBeanFromGetter()
	 * 
	 * Sets the nominee bean to the values from the WS get nominee
	 */
	private void updateNomineeBeanFromGetter() {
		com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.getnominee_wsd.Nominee amendingNominee = this.getGetNominee().getResult().getNominee();
		this.getNominee().setForename(amendingNominee.getForename());
		this.getNominee().setSurname(amendingNominee.getSurname());
		this.getNominee().setCompanyName(amendingNominee.getCompanyName());
		this.getNominee().setHouseNoName(amendingNominee.getHouseNoName());
		this.getNominee().setAddrL1(amendingNominee.getAddr1());
		this.getNominee().setAddrL2(amendingNominee.getAddr2());
		this.getNominee().setAddrL3(amendingNominee.getAddr3());
		this.getNominee().setAddrL4(amendingNominee.getAddr4());
		this.getNominee().setPostCode(amendingNominee.getPostCode());
		this.getNominee().setTelephoneNumber(amendingNominee.getTeleNo());
		this.getNominee().setSortCode(amendingNominee.getSortCode());
		this.getNominee().setAccountNumber(amendingNominee.getBankAccount());
		this.getNominee().setPaymentMethod(amendingNominee.getPaymentMethod());
	}

	/**
	 * updateValidateNomineeParameters()
	 * 
	 * Validates the update nominee parameters
	 * @param nominee - updateValidateNomineeParameters(com.webmethods.caf.maintainnominee.Nominee
	 */
	private void updateValidateNomineeParameters(com.webmethods.caf.maintainnominee.Nominee nominee) {
		com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.validatenominee_wsd.Nominee validatorNominee = this.getValidateNominee().getParameters().getValidateNominee().getNominee();
		validatorNominee.setForename(nominee.getForename());
		validatorNominee.setSurname(nominee.getSurname());
		validatorNominee.setCompanyName(nominee.getCompanyName());
		validatorNominee.setPayeeName("");
		validatorNominee.setHouseNoName(nominee.getHouseNoName());
		validatorNominee.setAddr1(nominee.getAddrL1());
		validatorNominee.setAddr2(nominee.getAddrL2());
		validatorNominee.setAddr3(nominee.getAddrL3());
		validatorNominee.setAddr4(nominee.getAddrL4());
		validatorNominee.setPostCode(nominee.getPostCode());
		validatorNominee.setTeleNo("");
		validatorNominee.setPaymentMethod(nominee.getPaymentMethod());
		validatorNominee.setBankAccount(nominee.getAccountNumber());
		validatorNominee.setSortCode(nominee.getSortCode());
	}

	/**
	 * updateCheckDuplicateNomineeParameters()
	 * 
	 * Checks for duplicates with an updated nominee
	 */
	private void updateCheckDuplicateNomineeParameters(com.webmethods.caf.maintainnominee.Nominee nominee) {
		com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.checkduplicatenominee_wsd.checkDuplicateNominee checkDuplicateNominee = this.getCheckDuplicateNominee().getParameters().getCheckDuplicateNominee();
		checkDuplicateNominee.setNomineeID(nominee.getNomineeID());
		checkDuplicateNominee.setAddr1(nominee.getAddrL1());
		checkDuplicateNominee.setHouseNameNo(nominee.getHouseNoName());
		checkDuplicateNominee.setPostcode(nominee.getPostCode());
		checkDuplicateNominee.setSortCode(nominee.getSortCode());
		checkDuplicateNominee.setAccountNo(nominee.getAccountNumber());
	}

	/**
	 * updateInsertNomineeParameters()
	 * 
	 * Updates new nominee bean with values from updated nominee
	 */
	private void updateInsertNomineeParameters(com.webmethods.caf.maintainnominee.Nominee nominee) {
		com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.Nominee newNominee = this.getInsertNominee().getParameters().getInsertNominee().getNewNominee();
		newNominee.setForename(nominee.getForename());
		newNominee.setSurname(nominee.getSurname());
		newNominee.setCompanyName(nominee.getCompanyName());
		newNominee.setPayeeName(this.generatePayeeName(nominee));
		newNominee.setHouseNoName(nominee.getHouseNoName());
		newNominee.setAddr1(nominee.getAddrL1());
		newNominee.setAddr2(nominee.getAddrL2());
		newNominee.setAddr3(nominee.getAddrL3());
		newNominee.setAddr4(nominee.getAddrL4());
		newNominee.setPostCode(nominee.getPostCode());
		newNominee.setTeleNo(nominee.getTelephoneNumber());
		newNominee.setPaymentMethod(nominee.getPaymentMethod());
		newNominee.setBankAccount(nominee.getAccountNumber());
		newNominee.setSortCode(nominee.getSortCode());
	}

	/**
	 * updateNomineeBeanFromAddNominee()
	 * 
	 * Updates nominee bean from insertNominee WS
	 */
	private void updateNomineeBeanFromAddNominee()
	{
		com.webmethods.caf.is.wsclient.steps_ui_maintenance.nominee.wsd.insertnominee_wsd.Nominee newNominee = this.getInsertNominee().getParameters().getInsertNominee().getNewNominee();
		this.getNominee().release();
		this.getNominee().setNomineeID("");
		this.getNominee().setForename(newNominee.getForename());
		this.getNominee().setSurname(newNominee.getSurname());
		this.getNominee().setHouseNoName(newNominee.getHouseNoName());
		this.getNominee().setCompanyName(newNominee.getCompanyName());
		this.getNominee().setAddrL1(newNominee.getAddr1());
		this.getNominee().setAddrL2(newNominee.getAddr2());
		this.getNominee().setAddrL3(newNominee.getAddr3());
		this.getNominee().setAddrL4(newNominee.getAddr4());
		this.getNominee().setPostCode(newNominee.getPostCode());
		this.getNominee().setTelephoneNumber(newNominee.getTeleNo());
		this.getNominee().setAccountNumber(newNominee.getBankAccount());
		this.getNominee().setSortCode(newNominee.getSortCode());
		this.getNominee().setPaymentMethod(newNominee.getPaymentMethod());
	}

	/**
	 * updateNomineeBeanFromUpdateNominee()
	 * 
	 * Updates nominee bean from getNominee WS
	 */
	private void updateNomineeBeanFromUpdateNominee() {
				
		Nominee updateNominee = this.getGetNominee().getResult().getNominee();
		
		this.getNominee().release();
		this.getNominee().setNomineeID(this.getGetNominee().getParameters().getGetNominee().getNominee_id_in());
		this.getNominee().setForename(updateNominee.getForename());
		this.getNominee().setSurname(updateNominee.getSurname());
		this.getNominee().setHouseNoName(updateNominee.getHouseNoName());
		this.getNominee().setCompanyName(updateNominee.getCompanyName());
		this.getNominee().setAddrL1(updateNominee.getAddr1());
		this.getNominee().setAddrL2(updateNominee.getAddr2());
		this.getNominee().setAddrL3(updateNominee.getAddr3());
		this.getNominee().setAddrL4(updateNominee.getAddr4());
		this.getNominee().setPostCode(updateNominee.getPostCode());
		this.getNominee().setTelephoneNumber(updateNominee.getTeleNo());
		this.getNominee().setAccountNumber(updateNominee.getBankAccount());
		this.getNominee().setSortCode(updateNominee.getSortCode());
		this.getNominee().setPaymentMethod(updateNominee.getPaymentMethod());		
		
	} 
	/**
	 * resetFirstLineAddressWrapperService()
	 * 
	 * Initialises first line address wrapper
	 */
	private void resetFirstLineAddressWrapperService() {
		this.getFirstLineAddressWrapper().getParameters().getFirstLineAddressWrapperInput().setPostCode("");
		this.getFirstLineAddressWrapper().getResult().setResidentialPremises(new String[] {});
	}

	/**
	 * generatePayeeName()
	 * 
	 * Generates the payee name
	 * @return String - payee name
	 */
	private String generatePayeeName(com.webmethods.caf.maintainnominee.Nominee nominee) {
		String payeeName = "";
		if(nominee.getCompanyName() != null && nominee.getCompanyName().length()!=0) {
			payeeName = nominee.getCompanyName();
		} else {
			payeeName = nominee.getForename() + " " + nominee.getSurname();
		}
		return payeeName;
	}

	/**
	 * getRelevantNomineeIdFromRequest()
	 * 
	 * Returns the selected nominee ID
	 * @return String - nominee id
	 */
	private String getRelevantNomineeIdFromRequest() {
		 return PortalServlet.getCurrentRequest().getParameter("nomineeId");
	}

	/**
	 * Creates an error message
	 * 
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
	 * getSelectedNomineeId()
	 * 
	 * Returns the selected nominee ID
	 * @return String - nominee id
	 */
	private String getSelectedNomineeId() {
		return PortalServlet.getCurrentRequest().getParameter("nominee_id");
	}


}