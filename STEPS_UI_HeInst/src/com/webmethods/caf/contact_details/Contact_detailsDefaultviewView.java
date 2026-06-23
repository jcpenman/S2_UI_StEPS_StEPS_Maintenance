/**
 * 
 */
package com.webmethods.caf.contact_details;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.portlet.PortletRequest;

/**
 * @author John
 *
 */

public class Contact_detailsDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private java.lang.Boolean isClientSideMessageRequested;
	private java.lang.Boolean displaySelectList;
	private java.lang.Boolean feeReportCheckBox;
	private java.lang.Boolean statusReportCheckBox;
	private java.lang.String numOfMatches;
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.InstContactEmails emailContDetails = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.updateInstContactEmail().getInstContactEmails();
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.getinstcondets_wsd.InstContactDetails currentDetails = new com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.getinstcondets_wsd.InstContactDetails();
	private com.webmethods.caf.contact_details.Contact_details contact_details = null;
	private com.webmethods.caf.contact_details.ClientSideError clientSideError = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.getinstcondets_wsd.GetInstContactDets_WSC getInstContactDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactdetailswsd.UICD updateInstContactDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.addinstcontactemailwsd.AddItConEml_WSC addInstContactEmail = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.UpInC_WSC updateInstContactEmail = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.deleteinstcontactemail.DelInContEm_WSC deleteInstContactEmail = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider instContactDetailsProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] INSTCONTACTDETAILSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{InstContactDetailsProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.getinstcondets_wsd.InstContactDetails"},
		{"#{InstContactDetailsProvider.rowVariable}", "instContactDetail"},
		{"#{InstContactDetailsProvider.rowIdBinding}", "#{instContactDetail.INST_CODE}"},
		{"#{InstContactDetailsProvider.array}", "#{Contact_detailsDefaultviewView.getInstContactDetails.result.instContactDetails}"},
	};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider contactEmailsProvider = null;
	private static final String[][] CONTACTEMAILSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ContactEmailsProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.getinstcondets_wsd.InstContactEmails"},
		{"#{ContactEmailsProvider.rowVariable}", "contactEmail"},
		{"#{ContactEmailsProvider.rowIdBinding}", "#{contactEmail.INST_CODE_ID}"},
		{"#{ContactEmailsProvider.array}", "#{Contact_detailsDefaultviewView.currentDetails.contactEmails}"},
	};
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{createErrorTag.authCredentials.requiresAuth}", "true"},
		{"#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD"},
		{"#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETINSTCONTACTDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getInstContactDetails.authCredentials.requiresAuth}", "true"},
		{"#{getInstContactDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getInstContactDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getInstContactDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.HEIContactDetails.WSD:getInstConDets_WSD"},
	};
	private static final String[][] UPDATEINSTCONTACTDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{updateInstContactDetails.authCredentials.requiresAuth}", "true"},
		{"#{updateInstContactDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.HEIContactDetails.WSD:updateInstContactDetailsWSD"},
		{"#{updateInstContactDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateInstContactDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] UPDATEINSTCONTACTEMAIL_PROPERTY_BINDINGS = new String[][] {
		{"#{updateInstContactEmail.authCredentials.requiresAuth}", "true"},
		{"#{updateInstContactEmail.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.HEIContactDetails.WSD:updateInstContactEmailWSD"},
		{"#{updateInstContactEmail.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{updateInstContactEmail.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] DELETEINSTCONTACTEMAIL_PROPERTY_BINDINGS = new String[][] {
		{"#{deleteInstContactEmail.authCredentials.requiresAuth}", "true"},
		{"#{deleteInstContactEmail.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.HEIContactDetails.WSD:deleteInstContactEmail"},
		{"#{deleteInstContactEmail.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{deleteInstContactEmail.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private static final String[][] ADDINSTCONTACTEMAIL_PROPERTY_BINDINGS = new String[][] {
		{"#{addInstContactEmail.authCredentials.requiresAuth}", "true"},
		{"#{addInstContactEmail.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.HEIContactDetails.WSD:addInstContactEmailWSD"},
		{"#{addInstContactEmail.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{addInstContactEmail.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);		    
		    this.setDisplaySelectList(false);
		    
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	/**
	 * getContact_details() - gets contact details
	 * 
	 * @return contact_details - Contact_details object
	 */
	public com.webmethods.caf.contact_details.Contact_details getContact_details()  {
		if (contact_details == null) {
		    contact_details = (com.webmethods.caf.contact_details.Contact_details)resolveExpression("#{Contact_details}");
		}
		return contact_details;
	}	

	/**
	 * getClientSideError() - get client side error
	 * 
	 * @return clientSideError - ClientSideError object
	 */
	public com.webmethods.caf.contact_details.ClientSideError getClientSideError()  {
		if (clientSideError == null) {
		    clientSideError = (com.webmethods.caf.contact_details.ClientSideError)resolveExpression("#{ClientSideError}");
		}
	
	    resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	/**
	 * getIsClientSideMessageRequested() - get is client side message requested
	 * 
	 * @return isClientSideMessageRequested - Boolean 
	 */
	public java.lang.Boolean getIsClientSideMessageRequested()  {
		
		return isClientSideMessageRequested;
	}

	/**
	 * setIsClientSideMessageRequested() - set is client side message requested
	 * 
	 * @param isClientSideMessageRequested - Boolean
	 */
	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested)  {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	/**
	 * getDisplaySelectList() - get displaySelectList Boolean value 
	 * 
	 * @return displaySelectList - Boolean
	 */
	public java.lang.Boolean getDisplaySelectList()  {
		
		return displaySelectList;
	}

	/**
	 * setDisplaySelectList() - set Boolean value displaySelectList
	 * 
	 * @param displaySelectList - Boolean
	 */
	public void setDisplaySelectList(java.lang.Boolean displaySelectList)  {
		this.displaySelectList = displaySelectList;
	}

	/**
	 * getFeeReportCheckBox() - get Boolean value feeReportCheckBox
	 * 
	 * @return feeReportCheckBox - Boolean
	 */
	public java.lang.Boolean getFeeReportCheckBox()  {
		
		return feeReportCheckBox;
	}

	/**
	 * setFeeReportCheckBox() - set fee report check box
	 * 
	 * @param feeReportCheckBox - Boolean
	 */
	public void setFeeReportCheckBox(java.lang.Boolean feeReportCheckBox)  {
		this.feeReportCheckBox = feeReportCheckBox;
	}

	/**
	 * getStatusReportCheckBox() - get status report chexck box
	 * 
	 * @return statusReportCheckBox - Boolean
	 */
	public java.lang.Boolean getStatusReportCheckBox()  {
		
		return statusReportCheckBox;
	}

	/**
	 * setStatusReportCheckBox() - set statusReportCheckBox Boolean value 
	 * 
	 * @param statusReportCheckBox - Boolean
	 */
	public void setStatusReportCheckBox(java.lang.Boolean statusReportCheckBox)  {
		this.statusReportCheckBox = statusReportCheckBox;
	}

	/**
	 * getNumOfMatches() - get numOfMatches string number
	 * 
	 * @return numOfMatches _ String
	 */
	public java.lang.String getNumOfMatches()  {
		
		return numOfMatches;
	}

	/**
	 * setNumOfMatches() - set numOfMatches as a String number
	 * 
	 * @param numOfMatches
	 */
	public void setNumOfMatches(java.lang.String numOfMatches)  {
		this.numOfMatches = numOfMatches;
	}

	/**
	 * getEmailContDetails() - get emailContDetails object
	 * 
	 * @return emailContDetails - InstContactEmails
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.InstContactEmails getEmailContDetails() {
		return emailContDetails;
	}

	/**
	 * setEmailContDetails() - set emailContDetails to new InstContactEmails object 
	 * 
	 * @param emailContDetails - InstContactEmails object
	 */
	public void setEmailContDetails(
			com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.InstContactEmails emailContDetails) {
		this.emailContDetails = emailContDetails;
	}		
	
	/**
	 * getCurrentDetails() - get currentDetails object
	 * 
	 * @return currentDetails - InstContactDetails
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.getinstcondets_wsd.InstContactDetails getCurrentDetails() {
		return currentDetails;
	}		
	
	/**
	 * setCurrentDetails() - sets currentDetails to a new InstContactDetails object
	 * 
	 * @param currentDetails - InstContactDetails object
	 */
	public void setCurrentDetails(
			com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.getinstcondets_wsd.InstContactDetails currentDetails) {
										
		//change Y/N flag to true/false
		for (com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.getinstcondets_wsd.InstContactEmails a : currentDetails.getContactEmails()) {
			if (a.getFEE_REPORT() != null ) {

				if (!a.getFEE_REPORT().equals(null) && a.getFEE_REPORT().equals("Y")) {
					a.setFEE_REPORT("true");
				} else {
					a.setFEE_REPORT("false");
				}
				
				if ( !a.getSTATUS_REPORT().equals(null) && a.getSTATUS_REPORT().equals("Y")) {
					a.setSTATUS_REPORT("true");
				} else {
					a.setSTATUS_REPORT("false");
				}											
			}
		}		
		this.currentDetails = currentDetails;
	}	
	
	/**
	 * getCreateErrorTag() - gets create error tag WS
	 * 
	 * @return createErrorTag - CreateErrorTag_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	/**
	 * getGetInstContactDetails() - gets GetInstContactDets_WSC
	 * 
	 * @return getInstContactDetails - GetInstContactDets_WSC  
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.getinstcondets_wsd.GetInstContactDets_WSC getGetInstContactDetails()  {
		if (getInstContactDetails == null) {
		    getInstContactDetails = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.getinstcondets_wsd.GetInstContactDets_WSC)resolveExpression("#{GetInstContactDetails}");
		}
	
	    resolveDataBinding(GETINSTCONTACTDETAILS_PROPERTY_BINDINGS, getInstContactDetails, "getInstContactDetails", false, false);
		return getInstContactDetails;
	}

	/**
	 * getUpdateInstContactDetails() - get updateInstContactDetails object
	 * 
	 * @return updateInstContactDetails - UICD
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactdetailswsd.UICD getUpdateInstContactDetails()  {
		if (updateInstContactDetails == null) {
		    updateInstContactDetails = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactdetailswsd.UICD)resolveExpression("#{UpdateInstContactDetails}");
		}
	
	    resolveDataBinding(UPDATEINSTCONTACTDETAILS_PROPERTY_BINDINGS, updateInstContactDetails, "updateInstContactDetails", false, false);
		return updateInstContactDetails;
	}

	/**
	 * getUpdateInstContactEmail() - get updateInstContactEmail WS object
	 * 
	 * @return updateInstContactEmail - UpInC_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.UpInC_WSC getUpdateInstContactEmail()  {
		if (updateInstContactEmail == null) {
		    updateInstContactEmail = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.updateinstcontactemailwsd.UpInC_WSC)resolveExpression("#{UpdateInstContactEmail}");
		}
	
	    resolveDataBinding(UPDATEINSTCONTACTEMAIL_PROPERTY_BINDINGS, updateInstContactEmail, "updateInstContactEmail", false, false);
		return updateInstContactEmail;
	}

	/**
	 * getDeleteInstContactEmail() - get deleteInstContactEmail WS object
	 * 
	 * @return deleteInstContactEmail - DelInContEm_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.deleteinstcontactemail.DelInContEm_WSC getDeleteInstContactEmail()  {
		if (deleteInstContactEmail == null) {
		    deleteInstContactEmail = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.deleteinstcontactemail.DelInContEm_WSC)resolveExpression("#{DeleteInstContactEmail}");
		}
	
	    resolveDataBinding(DELETEINSTCONTACTEMAIL_PROPERTY_BINDINGS, deleteInstContactEmail, "deleteInstContactEmail", false, false);
		return deleteInstContactEmail;
	}

	/**
	 * getAddInstContactEmail() - get addInstContactEmail WS object
	 * 
	 * @return addInstContactEmail - AddItConEml_WSC
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.addinstcontactemailwsd.AddItConEml_WSC getAddInstContactEmail()  {
		if (addInstContactEmail == null) {
		    addInstContactEmail = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.addinstcontactemailwsd.AddItConEml_WSC)resolveExpression("#{AddInstContactEmail}");
		}
	
	    resolveDataBinding(ADDINSTCONTACTEMAIL_PROPERTY_BINDINGS, addInstContactEmail, "addInstContactEmail", false, false);
		return addInstContactEmail;
	}

	/**
	 * getInstContactDetailsProvider() - get instContactDetailsProvider 	
	 * 
	 * @return instContactDetailsProvider - SelectableListTableContentProvider
	 */
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getInstContactDetailsProvider()  {
		if (instContactDetailsProvider == null) {
		    instContactDetailsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{InstContactDetailsProvider}");
		}
	
	    resolveDataBinding(INSTCONTACTDETAILSPROVIDER_PROPERTY_BINDINGS, instContactDetailsProvider, "instContactDetailsProvider", false, false);
		return instContactDetailsProvider;
	}

	/**
	 * createClientSideError() - creates a client side error message
	 * 
	 * @return null - String
	 */
	public String createClientSideError() {
	    this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
	    this.setIsClientSideMessageRequested(true);
		return null;
	}

	/**
	 * hCheckFeeReportAction() - action for check fee report action
	 * 
	 * @return null - String
	 */
	public String hCheckFeeReportAction() {
		 for (int i = 0; i < getCurrentDetails().getContactEmails().length; i++) {
				if (getCurrentDetails().getContactEmails()[i].getINST_CODE_ID().equals(getContactEmailsProvider().getRowId())) {
					if (getCurrentDetails().getContactEmails()[i].getFEE_REPORT().equals("Y")) {
						getCurrentDetails().getContactEmails()[i].setFEE_REPORT("N");
					}else {
						getCurrentDetails().getContactEmails()[i].setFEE_REPORT("Y");
					}
				}
			}
	    
		return null;
	}

	/**
	 * hCheckStatusReportAction() - check status report action
	 * 
	 * @return null - String
	 */
	public String hCheckStatusReportAction() {
		 for (int i = 0; i < getCurrentDetails().getContactEmails().length; i++) {
				if (getCurrentDetails().getContactEmails()[i].getINST_CODE_ID().equals(getContactEmailsProvider().getRowId())) {
					if (getCurrentDetails().getContactEmails()[i].getSTATUS_REPORT().equals("Y")) {
						getCurrentDetails().getContactEmails()[i].setSTATUS_REPORT("N");
					}else {
						getCurrentDetails().getContactEmails()[i].setSTATUS_REPORT("Y");
					}
				}
			}
	    
		return null;
	}

	/**
	 * findAction() - find action
	 * 
	 * @return null - String
	 */
	public String findAction() {
		
		getGetInstContactDetails().getParameters().getGetInstContactDetails().setFindAction(true);
	    getGetInstContactDetails().refresh();
	    
    	// Updated logic for Defect 055 (Ranj Benning - 12/05/2014)
    	// Even if no rows are found by the database query, the length check on the list is not returning '0' as would be expected.
    	// An additional check is therefore carried out on the first object in the list to ensure the mandatory field 'INST_CODE' is not null.
	    com.webmethods.caf.is.wsclient.steps_ui_maintenance.heicontactdetails.wsd.getinstcondets_wsd.getInstContactDetailsResponse instContactDetailsResponse = getGetInstContactDetails().getResult();
	    
	    if (instContactDetailsResponse != null &&
	    		instContactDetailsResponse.getInstContactDetails()!=null && 
	    		instContactDetailsResponse.getInstContactDetails().length>0) {
	    	if (instContactDetailsResponse.getInstContactDetails()[0].getINST_CODE() != null) {
	    		setNumOfMatches(instContactDetailsResponse.getInstContactDetails().length + " " + "POSSIBLE MATCHES");
	    	}
		    else {
		    	setNumOfMatches("NO MATCHES FOUND");
		    }  	
	    }
	    else {
	    	setNumOfMatches("NO MATCHES FOUND");
	    }
		return null;
	}

	/**
	 * updateAction() - update action
	 * 
	 * @return null - String
	 */
	public String updateAction() {
		
	    getUpdateInstContactDetails().getParameters().getUpdateInstContactDetails().getInstContactDetails().setINST_CODE(getCurrentDetails().getINST_CODE());
	    getUpdateInstContactDetails().getParameters().getUpdateInstContactDetails().getInstContactDetails().setINST_NAME(getCurrentDetails().getINST_NAME());
	    getUpdateInstContactDetails().getParameters().getUpdateInstContactDetails().getInstContactDetails().setLOCATION_IND(getCurrentDetails().getLOCATION_IND());
	    getUpdateInstContactDetails().getParameters().getUpdateInstContactDetails().getInstContactDetails().setFINANCE_CONTACT_EMAIL(getCurrentDetails().getFINANCE_CONTACT_EMAIL());
	    getUpdateInstContactDetails().getParameters().getUpdateInstContactDetails().getInstContactDetails().setFINANCE_CONTACT_NAME(getCurrentDetails().getFINANCE_CONTACT_NAME());
	    getUpdateInstContactDetails().getParameters().getUpdateInstContactDetails().getInstContactDetails().setFINANCE_CONTACT_POSITION(getCurrentDetails().getFINANCE_CONTACT_POSITION());
	    getUpdateInstContactDetails().getParameters().getUpdateInstContactDetails().getInstContactDetails().setFINANCE_CONTACT_TEL_NO(getCurrentDetails().getFINANCE_CONTACT_TEL_NO());
	    getUpdateInstContactDetails().getParameters().getUpdateInstContactDetails().getInstContactDetails().setLAST_UPDATED_BY(getFacesContext().getExternalContext().getUserPrincipal().getName());
	    getUpdateInstContactDetails().getParameters().getUpdateInstContactDetails().getInstContactDetails().setREG_CONTACT_EMAIL(getCurrentDetails().getREG_CONTACT_EMAIL());
	    getUpdateInstContactDetails().getParameters().getUpdateInstContactDetails().getInstContactDetails().setREG_CONTACT_NAME(getCurrentDetails().getREG_CONTACT_NAME());
	    getUpdateInstContactDetails().getParameters().getUpdateInstContactDetails().getInstContactDetails().setREG_CONTACT_POSITION(getCurrentDetails().getREG_CONTACT_POSITION());
	    getUpdateInstContactDetails().getParameters().getUpdateInstContactDetails().getInstContactDetails().setREG_CONTACT_TEL_NO(getCurrentDetails().getREG_CONTACT_TEL_NO());
//	    if (getCurrentDetails().getSECUREZIP_PASSWORD().length()!= 14) {// CR-288 EJW this is now included in the regex validation
//	    	this.createMessage("Maintain HEI Contact Details", "error", "Securezip password must be 14 characters");
//	    	return OUTCOME_ERROR;
//		} else {
//			getUpdateInstContactDetails().getParameters().getUpdateInstContactDetails().getInstContactDetails().setSECUREZIP_PASSWORD(getCurrentDetails().getSECUREZIP_PASSWORD());	    
//		    getUpdateInstContactDetails().refresh();
//		}
	    getUpdateInstContactDetails().getParameters().getUpdateInstContactDetails().getInstContactDetails().setSECUREZIP_PASSWORD(getCurrentDetails().getSECUREZIP_PASSWORD());
	    getUpdateInstContactDetails().refresh();
	    
	    getGetInstContactDetails().getParameters().getGetInstContactDetails().setInst_code(getCurrentDetails().getINST_CODE());
		getGetInstContactDetails().getParameters().getGetInstContactDetails().setInst_name(getCurrentDetails().getINST_NAME());
		getGetInstContactDetails().getParameters().getGetInstContactDetails().setFindAction(false);
		getGetInstContactDetails().refresh();
		setCurrentDetails(getGetInstContactDetails().getResult().getInstContactDetails()[0]);
	    
		return null;
	}

	/**
	 * updateEmailAction() - update email action
	 * 
	 * @return null - String
	 */
	public String updateEmailAction() {
		for (int i = 0; i < getCurrentDetails().getContactEmails().length; i++) {
			 
			if (getCurrentDetails().getContactEmails()[i].getINST_CODE_ID().equals(getContactEmailsProvider().getRowId())) {
				getUpdateInstContactEmail().getParameters().getUpdateInstContactEmail().getInstContactEmails().setEMAIL_ADDRESS(getCurrentDetails().getContactEmails()[i].getEMAIL_ADDRESS());
				
				if (getCurrentDetails().getContactEmails()[i].getSTATUS_REPORT().equals("true")) {
					getUpdateInstContactEmail().getParameters().getUpdateInstContactEmail().getInstContactEmails().setSTATUS_REPORT("Y");
				} else {
					getUpdateInstContactEmail().getParameters().getUpdateInstContactEmail().getInstContactEmails().setSTATUS_REPORT("N");
				}
				if (getCurrentDetails().getContactEmails()[i].getFEE_REPORT().equals("true")) {
					getUpdateInstContactEmail().getParameters().getUpdateInstContactEmail().getInstContactEmails().setFEE_REPORT("Y");
				} else {
					getUpdateInstContactEmail().getParameters().getUpdateInstContactEmail().getInstContactEmails().setFEE_REPORT("N");
				}
								
				getUpdateInstContactEmail().getParameters().getUpdateInstContactEmail().getInstContactEmails().setINST_CODE(getCurrentDetails().getContactEmails()[i].getINST_CODE());
				getUpdateInstContactEmail().getParameters().getUpdateInstContactEmail().getInstContactEmails().setINST_CODE_ID(getCurrentDetails().getContactEmails()[i].getINST_CODE_ID());
				getUpdateInstContactEmail().getParameters().getUpdateInstContactEmail().getInstContactEmails().setLAST_UPDATED_BY(getFacesContext().getExternalContext().getUserPrincipal().getName());
				getUpdateInstContactEmail().refresh();
			}
		}
	
		return null;
		
	}

	/**
	 * selectAction() - select action
	 * 
	 * @return null - String
	 */
	public String selectAction() {
		String code = ((PortletRequest) getFacesContext().getExternalContext().getRequest()).getParameter("inst_code");
		for (int i = 0; i < getGetInstContactDetails().getResult().getInstContactDetails().length; i++) {
	
			if (getGetInstContactDetails().getResult().getInstContactDetails()[i].getINST_CODE().equals(code)) {
				setCurrentDetails(getGetInstContactDetails().getResult().getInstContactDetails()[i]);				
			}			
		}
	
		setDisplaySelectList(true);	    
		return null;
	}

	/**
	 * addAction() - add action
	 * 
	 * @return null - String
	 */
	public String addAction() {
		if (getAddInstContactEmail().getParameters().getAddInstContactEmail().getInstContactEmails().getFEE_REPORT().equals("true")) {
			getAddInstContactEmail().getParameters().getAddInstContactEmail().getInstContactEmails().setFEE_REPORT("Y");
		} else {
			getAddInstContactEmail().getParameters().getAddInstContactEmail().getInstContactEmails().setFEE_REPORT("N");
		}
		if (getAddInstContactEmail().getParameters().getAddInstContactEmail().getInstContactEmails().getSTATUS_REPORT().equals("true")) {
			getAddInstContactEmail().getParameters().getAddInstContactEmail().getInstContactEmails().setSTATUS_REPORT("Y");
		} else {
			getAddInstContactEmail().getParameters().getAddInstContactEmail().getInstContactEmails().setSTATUS_REPORT("N");
		}
		
		if (getAddInstContactEmail().getParameters().getAddInstContactEmail().getInstContactEmails().getEMAIL_ADDRESS()== null || getAddInstContactEmail().getParameters().getAddInstContactEmail().getInstContactEmails().getEMAIL_ADDRESS().length() == 0) {
			this.createMessage("Maintain HEI Contact Details", "error","Please enter an email address");
	    } else {
	    	String email = getAddInstContactEmail().getParameters().getAddInstContactEmail().getInstContactEmails().getEMAIL_ADDRESS().toLowerCase();
	    	Pattern p = Pattern.compile(".+@.+\\.[a-z]+"); 

	    	Matcher m = p.matcher(email);
	    	boolean matchFound = m.matches();
	    	if(matchFound){
	    		}else{
	    			this.createMessage("Maintain HEI Contact Details", "error","Invalid email address");
	    		}
	    }
		
		
		getAddInstContactEmail().getParameters().getAddInstContactEmail().getInstContactEmails().setINST_CODE(getCurrentDetails().getINST_CODE());
		getAddInstContactEmail().getParameters().getAddInstContactEmail().getInstContactEmails().setLAST_UPDATED_BY(getFacesContext().getExternalContext().getUserPrincipal().getName());
		getAddInstContactEmail().refresh();
		
		//show changes
		getGetInstContactDetails().getParameters().getGetInstContactDetails().setInst_code(getCurrentDetails().getINST_CODE());
		getGetInstContactDetails().getParameters().getGetInstContactDetails().setInst_name(getCurrentDetails().getINST_NAME());
		getGetInstContactDetails().getParameters().getGetInstContactDetails().setFindAction(false);
		getGetInstContactDetails().refresh();
		setCurrentDetails(getGetInstContactDetails().getResult().getInstContactDetails()[0]);
//		//reset parameters to null
		getAddInstContactEmail().getParameters().getAddInstContactEmail().getInstContactEmails().setEMAIL_ADDRESS(null);

		return null;
	}

	/**
	 * removeAction() - remove action
	 * 
	 * @return null - String
	 */
	public String removeAction() {
		String code = ((PortletRequest) getFacesContext().getExternalContext().getRequest()).getParameter("instCode");
		String ID = ((PortletRequest) getFacesContext().getExternalContext().getRequest()).getParameter("codeID");
		
		getDeleteInstContactEmail().getParameters().getDeleteInstContactEmail().getInstContactEmails().setINST_CODE(code);
		getDeleteInstContactEmail().getParameters().getDeleteInstContactEmail().getInstContactEmails().setINST_CODE_ID(ID);
		
	    
		return null;
	}

	/**
	 * deleteAction() - delete action
	 * 
	 * @return null - String
	 */
	public String deleteAction() {
		getDeleteInstContactEmail().refresh();
		//show changes
		getGetInstContactDetails().getParameters().getGetInstContactDetails().setInst_code(getCurrentDetails().getINST_CODE());
		getGetInstContactDetails().getParameters().getGetInstContactDetails().setInst_name(getCurrentDetails().getINST_NAME());
		getGetInstContactDetails().getParameters().getGetInstContactDetails().setFindAction(false);
		getGetInstContactDetails().refresh();
		setCurrentDetails(getGetInstContactDetails().getResult().getInstContactDetails()[0]);
	
	    
		return null;
	}

	/**
	 * cancelAction() - cancel action
	 * 
	 * @return null - String
	 */
	public String cancelAction() {
		  setDisplaySelectList(false);
		  setNumOfMatches(null);
		  getGetInstContactDetails().getParameters().getGetInstContactDetails().setInst_code(null);
		  getGetInstContactDetails().getParameters().getGetInstContactDetails().setInst_name(null); 
		  return null;
	}

	
	/**
	 * getContactEmailsProvider() - gets contact emails provider
	 * 
	 * @return contactEmailsProvider - SelectableListTableContentProvider
	 */
	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getContactEmailsProvider()  {
		if (contactEmailsProvider == null) {
		    contactEmailsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ContactEmailsProvider}");
		}
	
	    resolveDataBinding(CONTACTEMAILSPROVIDER_PROPERTY_BINDINGS, contactEmailsProvider, "contactEmailsProvider", false, false);
		return contactEmailsProvider;
	}

	@Override
	protected void beforeRenderResponse() {
		
		super.beforeRenderResponse();
	}


	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
		resetServiceErrors();
	}

	/**
	 * resetServiceErrors() - resets service errors
	 */
	private void resetServiceErrors() {
		this.getGetInstContactDetails().getResult().setError_boolean("false");
		this.getGetInstContactDetails().getResult().setError_text("");
		this.getUpdateInstContactDetails().getResult().setError_boolean("false");
		this.getUpdateInstContactDetails().getResult().setError_text("");
		this.getDeleteInstContactEmail().getResult().setError_boolean("false");
		this.getDeleteInstContactEmail().getResult().setError_text("");
		this.getUpdateInstContactEmail().getResult().setError_boolean("false");
		this.getUpdateInstContactEmail().getResult().setError_text("");
		this.getAddInstContactEmail().getResult().setError_boolean("false");
		this.getAddInstContactEmail().getResult().setError_text("");
		this.setIsClientSideMessageRequested(false);
	}
	
	/**
	 * This method invokes the CreateErrorTag service with the passed parameters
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
		
	
}