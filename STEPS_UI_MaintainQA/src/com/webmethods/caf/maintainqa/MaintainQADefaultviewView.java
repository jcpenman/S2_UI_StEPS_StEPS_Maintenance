/**
 * 
 */
package com.webmethods.caf.maintainqa;
import java.util.ArrayList;
import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Paddy
 *
 */

public class MaintainQADefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.maintainqa.MaintainQA maintainQA = null;
	private com.webmethods.caf.maintainqa.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private java.lang.Boolean isValid;
	private java.util.ArrayList<java.lang.String> validationMessages = null;
	private java.lang.Boolean updateSuccess;
	private com.webmethods.caf.maintainqa.QaUser qaUser = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqausers_wsd.GetQAUsers_WSC getQAUsers = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqauser_wsd.GetQAUser_WSC getQAUser = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.setqauser_wsd.SetQAUser_WSC setQAUser = null;
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.validateqauser_wsd.ValidateQAUser_WSC validateQAUser = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider qaUsersProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] QAUSER_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] QAUSERSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{QaUsersProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqausers_wsd.QAUser"},
		{"#{QaUsersProvider.rowVariable}", "QAUser"},
		{"#{QaUsersProvider.array}", "#{MaintainQADefaultviewView.getQAUsers.result.QAUsers}"},
	};
	private static final String[][] VALIDATIONMESSAGES_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CREATECLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{createErrorTag.authCredentials.requiresAuth}", "true"},
		{"#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD"},
		{"#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETQAUSER_PROPERTY_BINDINGS = new String[][] {
		{"#{getQAUser.authCredentials.requiresAuth}", "true"},
		{"#{getQAUser.result.QAUser.no_qa}", "#{MaintainQADefaultviewView.getQAUser.result.QAUser.username}"},
		{"#{getQAUser.autoRefresh}", "false"},
		{"#{getQAUser.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getQAUser.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getQAUser.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.QualityAssurance.WSD:getQAUser_WSD"},
	};
	private static final String[][] GETQAUSERS_PROPERTY_BINDINGS = new String[][] {
		{"#{getQAUsers.authCredentials.requiresAuth}", "true"},
		{"#{getQAUsers.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getQAUsers.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getQAUsers.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.QualityAssurance.WSD:getQAUsers_WSD"},
	};
	private static final String[][] VALIDATEQAUSER_PROPERTY_BINDINGS = new String[][] {
		{"#{validateQAUser.authCredentials.requiresAuth}", "true"},
		{"#{validateQAUser.parameters.validateQAUser.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{validateQAUser.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{validateQAUser.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{validateQAUser.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.QualityAssurance.WSD:validateQAUser_WSD"},
	};
	private static final String[][] SETQAUSER_PROPERTY_BINDINGS = new String[][] {
		{"#{setQAUser.authCredentials.requiresAuth}", "true"},
		{"#{setQAUser.parameters.setQAUser.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{setQAUser.parameters.setQAUser.QAUser.last_updated_by}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{setQAUser.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setQAUser.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setQAUser.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.QualityAssurance.WSD:setQAUser_WSD"},
	};
	private java.lang.String operator;
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.setIsValid(true);
		    this.setUpdateSuccess(false);
		} catch (Exception e) {
			error(e);
			log(e);
		}	
		return null;
	}

	/**
	 * 	getMaintainQA() 
	 * 
	 * @return MaintainQA - object
	 */
	public com.webmethods.caf.maintainqa.MaintainQA getMaintainQA()  {
		if (maintainQA == null) {
		    maintainQA = (com.webmethods.caf.maintainqa.MaintainQA)resolveExpression("#{MaintainQA}");
		}
		return maintainQA;
	}

	/**
	 * getClientSideError() - gets client side error object
	 * 
	 * @return ClientSideError - object
	 */
	public com.webmethods.caf.maintainqa.ClientSideError getClientSideError()  {
		if (clientSideError == null) {
		    clientSideError = (com.webmethods.caf.maintainqa.ClientSideError)resolveExpression("#{ClientSideError}");
		}
	
	    resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	/**
	 * getIsClientSideMessageRequested() - returns true if client side message requested
	 * 
	 * @return isClientSideMessageRequested - Boolean  
	 */
	public java.lang.Boolean getIsClientSideMessageRequested()  {
		
		return isClientSideMessageRequested;
	}

	/**
	 * setIsClientSideMessageRequested()
	 * 
	 * @param isClientSideMessageRequested - Boolean
	 */
	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested)  {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	/**
	 * getQaUser()
	 * 
	 * @return QaUser - object
	 */
	public com.webmethods.caf.maintainqa.QaUser getQaUser()  {
		if (qaUser == null) {
		    qaUser = (com.webmethods.caf.maintainqa.QaUser)resolveExpression("#{QaUser}");
		}
	
	    resolveDataBinding(QAUSER_PROPERTY_BINDINGS, qaUser, "qaUser", false, false);
		return qaUser;
	}

	/**
	 * getIsValid() - Gets the isValid flag
	 * 
	 * @return isValid - Boolean 
	 */
	public java.lang.Boolean getIsValid()  {		
		return isValid;
	}

	/**
	 * setIsValid() - Sets the isValid flag
	 * 
	 * @param isValid - Boolean
	 */
	public void setIsValid(java.lang.Boolean isValid)  {
		this.isValid = isValid;
	}

	/**
	 * getValidationMessages() - Gets any validation messages that may exist
	 * 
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
	 * setValidationMessages() - Sets validation messages
	 * 
	 * @param validationMessages - ArrayList<String> 
	 */
	public void setValidationMessages(java.util.ArrayList<java.lang.String> validationMessages)  {
		this.validationMessages = validationMessages;
	}

	/**
	 * getUpdateSuccess() - Gets the update success flag
	 * 
	 * @return updateSuccess - Boolean
	 */
	public java.lang.Boolean getUpdateSuccess()  {
		
		return updateSuccess;
	}

	/**
	 * setUpdateSuccess() - Sets the update success flag
	 * 
	 * @param updateSuccess - Boolean
	 */
	public void setUpdateSuccess(java.lang.Boolean updateSuccess)  {
		this.updateSuccess = updateSuccess;
	}

	/**
	 * getCreateErrorTag() - Gets the create error tag WSDL 
	 * 
	 * @return CreateErrorTag_WSC - WSDL
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	/**
	 * getGetQAUsers() - Get QA users WSDL
	 * 
	 * @return GetQAUsers_WSC - WSDL
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqausers_wsd.GetQAUsers_WSC getGetQAUsers()  {
		if (getQAUsers == null) {
		    getQAUsers = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqausers_wsd.GetQAUsers_WSC)resolveExpression("#{GetQAUsers}");
		}
	
	    resolveDataBinding(GETQAUSERS_PROPERTY_BINDINGS, getQAUsers, "getQAUsers", false, false);
		return getQAUsers;
	}

	/**
	 * getGetQAUser() - Get QA user WSDL
	 * 
	 * @return GetQAUser_WSC - WSDL
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqauser_wsd.GetQAUser_WSC getGetQAUser()  {
		if (getQAUser == null) {
		    getQAUser = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqauser_wsd.GetQAUser_WSC)resolveExpression("#{GetQAUser}");
		}
	
	    resolveDataBinding(GETQAUSER_PROPERTY_BINDINGS, getQAUser, "getQAUser", false, false);
		return getQAUser;
	}

	/**
	 * getValidateQAUser() - Get validate QA user WSDL
	 * 
	 * @return ValidateQAUser_WSC - WSDL
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.validateqauser_wsd.ValidateQAUser_WSC getValidateQAUser()  {
		if (validateQAUser == null) {
		    validateQAUser = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.validateqauser_wsd.ValidateQAUser_WSC)resolveExpression("#{ValidateQAUser}");
		}
	
	    resolveDataBinding(VALIDATEQAUSER_PROPERTY_BINDINGS, validateQAUser, "validateQAUser", false, false);
		return validateQAUser;
	}

	/**
	 * getSetQAUser() - Get set QA user WSDL
	 * 
	 * @return SetQAUser_WSC - WSDL
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.setqauser_wsd.SetQAUser_WSC getSetQAUser()  {
		if (setQAUser == null) {
		    setQAUser = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.setqauser_wsd.SetQAUser_WSC)resolveExpression("#{SetQAUser}");
		}
	
	    resolveDataBinding(SETQAUSER_PROPERTY_BINDINGS, setQAUser, "setQAUser", false, false);
		return setQAUser;
	}

	/**
	 * getQaUsersProvider() - Get QA user provider
	 * 
	 * @return qaUsersProvider - ListTableContentProvider  
	 */
	public com.webmethods.caf.faces.data.object.ListTableContentProvider getQaUsersProvider()  {
		if (qaUsersProvider == null) {
		    qaUsersProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{QaUsersProvider}");
		}
	
	    resolveDataBinding(QAUSERSPROVIDER_PROPERTY_BINDINGS, qaUsersProvider, "qaUsersProvider", false, false);
		return qaUsersProvider;
	}

	/**
	 * createClientSideError() - Create client side error
	 * 
	 * @return null - String
	 */
	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
	    this.setIsClientSideMessageRequested(true);
		
		return null;
	}

	/**
	 * requestUpdateUserQA() - Request update user QA
	 * 
	 * @return null - String
	 */
	public String requestUpdateUserQA() {
	    this.setUpdateSuccess(false);
		this.updateQAUserBean(this.getQAUserId());
		this.setIsValid(true);
	    this.clearValidationMessages();
	      	
		return null;
	}

	/**
	 * updateUserQA() - Update user QA
	 * 
	 * @return null - String
	 */
	public String updateUserQA() {
	    
		this.updateValidateQAUser();
		this.getValidateQAUser().refresh();			
		
		if(this.getValidateQAUser().getResult().getError_boolean().equalsIgnoreCase("false")){			
			this.setIsValid(this.getValidateQAUser().getResult().isIsValid());	
			if (this.getIsValid()){						
				this.updateSetQAUser();
				this.getSetQAUser().refresh();
				if (this.getSetQAUser().getResult().getError_boolean().equalsIgnoreCase("true")){
					this.setUpdateSuccess(false);
				} else {
					this.setUpdateSuccess(true);
				}
			} else {					
				createValidationMessage();
			}						
		} 
		
		return null;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.getGetQAUsers().refresh();
	}

	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetSharedMessaging();	
	}

	/**
	 * createValidationMessage() - creates a validation message
	 */
	private void createValidationMessage() {
		
		String[] validMessages =  this.getValidateQAUser().getResult().getValidationMessages();
		
		ArrayList<String> arrayMessages = new ArrayList<String>();
		for (int i = 0; i < validMessages.length; i++){
			arrayMessages.add(validMessages[i]);
		}
		
		this.setValidationMessages(arrayMessages);		
	}

	/**
	 * updateValidateQAUser() - update validate QA user 
	 * 
	 * Copy MB (QaUser) to validate service input
	 */
	private void updateValidateQAUser(){
			
		this.getValidateQAUser().getParameters().getValidateQAUser().getQAUser().setLast_updated_by(this.getQaUser().getLast_updated_by());
		this.getValidateQAUser().getParameters().getValidateQAUser().getQAUser().setLast_updated_on(this.getQaUser().getLast_updated_on());
		this.getValidateQAUser().getParameters().getValidateQAUser().getQAUser().setNo_fail_qa(this.getQaUser().getNo_fail_qa());
		this.getValidateQAUser().getParameters().getValidateQAUser().getQAUser().setNo_processed(this.getQaUser().getNo_processed());
		this.getValidateQAUser().getParameters().getValidateQAUser().getQAUser().setNo_qa(this.getQaUser().getNo_qa());
		this.getValidateQAUser().getParameters().getValidateQAUser().getQAUser().setQa_level(this.getQaUser().getQa_level());
		this.getValidateQAUser().getParameters().getValidateQAUser().getQAUser().setQa_type(this.getQaUser().getQa_type());
		this.getValidateQAUser().getParameters().getValidateQAUser().getQAUser().setUsername(this.getQaUser().getUsername());
		this.getValidateQAUser().refresh();
			
	}

	/**
	 * updateSetQAUser() - update set QA user
	 * 
	 * Copy MB (QaUser) to setter input
	 */
	private void updateSetQAUser(){
				
		this.getSetQAUser().getParameters().getSetQAUser().getQAUser().setLast_updated_on(this.getQaUser().getLast_updated_on());
		this.getSetQAUser().getParameters().getSetQAUser().getQAUser().setNo_fail_qa(this.getQaUser().getNo_fail_qa());
		this.getSetQAUser().getParameters().getSetQAUser().getQAUser().setNo_processed(this.getQaUser().getNo_processed());
		this.getSetQAUser().getParameters().getSetQAUser().getQAUser().setNo_qa(this.getQaUser().getNo_qa());
		this.getSetQAUser().getParameters().getSetQAUser().getQAUser().setQa_level(this.getQaUser().getQa_level());
		this.getSetQAUser().getParameters().getSetQAUser().getQAUser().setQa_type(this.getQaUser().getQa_type());
		this.getSetQAUser().getParameters().getSetQAUser().getQAUser().setUsername(this.getQaUser().getUsername());		
		
	}

	/**
	 * getQAUserId() - Get passed QAUsetId from control parameter
	 * 
	 * @return QAUser - String
	 */
	private String getQAUserId(){
		return PortalServlet.getCurrentRequest().getParameter("QAUser");		
	}

	/**
	 * Passed in QAUserID
	 * Invokes and gets info from getQAUser service
	 * Copies output to managed bean QaUser
	 */
	private void updateQAUserBean(String QAUserId){
	
		this.getQaUser().release();
		
		this.getGetQAUser().getParameters().getGetQAUser().setQaUserId(QAUserId);
		this.getGetQAUser().refresh();
				
		this.getQaUser().populateQaUser(this.getGetQAUser().getResult().getQAUser());		
	}

	/**
	 * clearValidationMessages() - clears validation message
	 */
	private void clearValidationMessages(){		
		this.getValidationMessages().clear();
	}

	/**
	 * resetSharedMessaging() - reset shared messaging
	 */
	private void resetSharedMessaging() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
	}

	/**
	 * createMessage() - Create message
	 * 
	 * @param title - String
	 * @param style - String
	 * @param message - String
	 */
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(title);
	    this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(style);
	    this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(message);
	    this.getCreateErrorTag().refresh();
	}

	public java.lang.String getOperator()  {
		
		return operator;
	}

	public void setOperator(java.lang.String operator)  {
		this.operator = operator;
	}
	
}