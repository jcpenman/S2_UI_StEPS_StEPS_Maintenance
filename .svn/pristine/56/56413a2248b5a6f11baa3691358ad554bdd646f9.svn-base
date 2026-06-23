/**
 * 
 */
package com.webmethods.caf.nmsbpaymentdatesui;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.httpclient.util.DateUtil;

import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Ranj Benning
 *
 */

public class Nmsbpaymentdatesuidefaultviewview  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private transient com.webmethods.caf.nmsbpaymentdatesui.Nmsbpaymentdatesui nmsbpaymentdatesui = null;
	
	private transient com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.getnmsbpaymentdates_wsd.GetDates_WSC getDates = null;
	private transient com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.addnmsbpaymentdate_wsd.AddDate_WSC addDate = null;
	private transient com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.updatenmsbpaymentdate_wsd.UpdateDate_WSC updateDate = null;
	private transient com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.deletenmsbpaymentdate_wsd.DeleteDate_WSC deleteDate = null;
	private transient com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.validatenmsbpaymentdate_wsd.ValidateDate_WSC validateDate = null;
	private transient com.webmethods.caf.nmsbpaymentdatesui.NewRequest newRequest = null;
	private static final String[][] NEWREQUEST_PROPERTY_BINDINGS = new String[][] {
	};
	
	private static final java.lang.Integer ROWS_PER_PAGE = 12;
	private static final String TRANSACTION_TYPE_ADD = "Add";
	private static final String TRANSACTION_TYPE_UPDATE = "Update";
	
	//private java.lang.Integer numberOfPaymentDates = 0;
	private java.lang.Integer firstPaymentDateIndex = 0;
	private java.lang.Integer rowsPerPage = ROWS_PER_PAGE;
	private java.lang.String transactionType = "";	
	private java.util.Date paymentDate = new Date();
	private java.lang.String selectedDate;
	private java.lang.String employeeName;
	private java.lang.String paymentDateStr;
	private java.lang.String selectedPaymentDateId;
	private static final String[][] GETDATES_PROPERTY_BINDINGS = new String[][] {
		{"#{getDates.authCredentials.requiresAuth}", "true"},
		{"#{getDates.autoRefresh}", "true"},
		{"#{getDates.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_NMSBPaymentDates.WSD:getNMSBPaymentDates_WSD"},
		{"#{getDates.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDates.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] ADDDATE_PROPERTY_BINDINGS = new String[][] {
		{"#{addDate.authCredentials.requiresAuth}", "true"},
		{"#{addDate.parameters.addNMSBPaymentDateFlow.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{addDate.parameters.addNMSBPaymentDateFlow.payment_date_in}", "#{Nmsbpaymentdatesuidefaultviewview.paymentDateStr}"},
		{"#{addDate.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_NMSBPaymentDates.WSD:addNMSBPaymentDate_WSD"},
		{"#{addDate.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{addDate.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] UPDATEDATE_PROPERTY_BINDINGS = new String[][] {
		{"#{updateDate.authCredentials.requiresAuth}", "true"},
		{"#{updateDate.parameters.addNMSBPaymentDateFlow.employee_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{updateDate.parameters.addNMSBPaymentDateFlow.payment_date_in}", "#{Nmsbpaymentdatesuidefaultviewview.paymentDateStr}"},
		{"#{updateDate.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_NMSBPaymentDates.WSD:updateNMSBPaymentDate_WSD"},
		{"#{updateDate.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{updateDate.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] DELETEDATE_PROPERTY_BINDINGS = new String[][] {
		{"#{deleteDate.authCredentials.requiresAuth}", "true"},
		{"#{deleteDate.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_NMSBPaymentDates.WSD:deleteNMSBPaymentDate_WSD"},
		{"#{deleteDate.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{deleteDate.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] VALIDATEDATE_PROPERTY_BINDINGS = new String[][] {
		{"#{validateDate.authCredentials.requiresAuth}", "true"},
		{"#{validateDate.parameters.validateNMSBPaymentDate.payment_date}", "#{Nmsbpaymentdatesuidefaultviewview.paymentDateStr}"},
		{"#{validateDate.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_NMSBPaymentDates.WSD:validateNMSBPaymentDate_WSD"},
		{"#{validateDate.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{validateDate.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    
		    String noOfPaymentDatesStr = getGetDates().getResult().getNumberOfPaymentDates();
		    Integer noOfPaymentDatesInt = 0;		    
		    if (noOfPaymentDatesStr != null) {
		    	noOfPaymentDatesInt = Integer.parseInt(noOfPaymentDatesStr);
		    }
		    if (noOfPaymentDatesInt > 0 && noOfPaymentDatesInt > ROWS_PER_PAGE) {
		    	Integer noOfPages = noOfPaymentDatesInt/ROWS_PER_PAGE;
		    	firstPaymentDateIndex = noOfPages * ROWS_PER_PAGE;
		    	// if no modulus then minus one from noOfPages so that you don't land on a page with no dates on it
		    	if ( noOfPaymentDatesInt%ROWS_PER_PAGE == 0 ) {
		    		// index will be used as a marker for displaying table at particular entry  
		    		firstPaymentDateIndex = (noOfPages-1) * ROWS_PER_PAGE;
		    	}
		    }	
		} catch (Exception e) {
			error(e);
			log(e);
		}	
		return null;
	}

	public com.webmethods.caf.nmsbpaymentdatesui.Nmsbpaymentdatesui getNmsbpaymentdatesui()  {
		if (nmsbpaymentdatesui == null) {
		    nmsbpaymentdatesui = (com.webmethods.caf.nmsbpaymentdatesui.Nmsbpaymentdatesui)resolveExpression("#{Nmsbpaymentdatesui}");
		}
		return nmsbpaymentdatesui;
	}

	public com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.getnmsbpaymentdates_wsd.GetDates_WSC getGetDates()  {
		if (getDates == null) {
		    getDates = (com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.getnmsbpaymentdates_wsd.GetDates_WSC)resolveExpression("#{GetDates}");
		}
	
	    resolveDataBinding(GETDATES_PROPERTY_BINDINGS, getDates, "getDates", false, false);
		return getDates;
	}

	public com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.addnmsbpaymentdate_wsd.AddDate_WSC getAddDate()  {
		if (addDate == null) {
		    addDate = (com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.addnmsbpaymentdate_wsd.AddDate_WSC)resolveExpression("#{AddDate}");
		}
	
	    resolveDataBinding(ADDDATE_PROPERTY_BINDINGS, addDate, "addDate", false, false);
		return addDate;
	}

	public com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.updatenmsbpaymentdate_wsd.UpdateDate_WSC getUpdateDate()  {
		if (updateDate == null) {
		    updateDate = (com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.updatenmsbpaymentdate_wsd.UpdateDate_WSC)resolveExpression("#{UpdateDate}");
		}
	
	    resolveDataBinding(UPDATEDATE_PROPERTY_BINDINGS, updateDate, "updateDate", false, false);
		return updateDate;
	}

	public com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.deletenmsbpaymentdate_wsd.DeleteDate_WSC getDeleteDate()  {
		if (deleteDate == null) {
		    deleteDate = (com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.deletenmsbpaymentdate_wsd.DeleteDate_WSC)resolveExpression("#{DeleteDate}");
		}
	
	    resolveDataBinding(DELETEDATE_PROPERTY_BINDINGS, deleteDate, "deleteDate", false, false);
		return deleteDate;
	}

	public com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.validatenmsbpaymentdate_wsd.ValidateDate_WSC getValidateDate()  {
		if (validateDate == null) {
		    validateDate = (com.webmethods.caf.wsclient.steps_ui_nmsbpaymentdates.wsd.validatenmsbpaymentdate_wsd.ValidateDate_WSC)resolveExpression("#{ValidateDate}");
		}
	
	    resolveDataBinding(VALIDATEDATE_PROPERTY_BINDINGS, validateDate, "validateDate", false, false);
		return validateDate;
	}

	public com.webmethods.caf.nmsbpaymentdatesui.NewRequest getNewRequest()  {
		if (newRequest == null) {
		    newRequest = (com.webmethods.caf.nmsbpaymentdatesui.NewRequest)resolveExpression("#{NewRequest}");
		}
	
	    resolveDataBinding(NEWREQUEST_PROPERTY_BINDINGS, newRequest, "newRequest", false, false);
		return newRequest;
	}

	public void setNewRequest(com.webmethods.caf.nmsbpaymentdatesui.NewRequest newRequest)  {
		this.newRequest = newRequest;
	}

	public java.lang.Integer getFirstPaymentDateIndex()  {
		
		return firstPaymentDateIndex;
	}

	public java.lang.Integer getRowsPerPage()  {
		
		return rowsPerPage;
	}

	public java.lang.String getTransactionType()  {
		
		return transactionType;
	}

	public java.util.Date getPaymentDate()  {
		
		return paymentDate;
	}
	
	public void setPaymentDate(java.util.Date paymentDate)  {
		this.paymentDate = paymentDate;
	}	

	public java.lang.String getSelectedDate()  {
		
		return selectedDate;
	}

	public void setSelectedDate(java.lang.String selectedDate)  {
		this.selectedDate = selectedDate;
	}	
	
	public java.lang.String getEmployeeName()  {
		
		return employeeName;
	}

	public java.lang.String getPaymentDateStr()  {
		
		return paymentDateStr;
	}

	/**
	 * Get passed payment date id from control parameter
	 */
	private String getSelectedPaymentDateId(){
		return PortalServlet.getCurrentRequest().getParameter("PaymentDateId");		
	}	

	public void setPaymentDateStr(java.lang.String paymentDateStr)  {
		this.paymentDateStr = paymentDateStr;
	}

	public void setSelectedPaymentDateId(java.lang.String selectedPaymentDateId)  {
		this.selectedPaymentDateId = selectedPaymentDateId;
	}
	
	/**
	 * Get passed payment date id from control parameter
	 */
	private String getSelectedDateVal(){
		return PortalServlet.getCurrentRequest().getParameter("PaymentDate");		
	}	
	
	/**
	 * This method clears the validation messages list and adds new validation messages from the validation service to the list.
	 */
	private void collectValidationMessages() {
		String[] validationMessages = this.getValidateDate().getResult().getValidationMessages();
		for (int i = 0; i < validationMessages.length; i++){
			//log("***DEBUG*** Validation Messages are: " + validationMessages[i]);
		}
	}	
	
	private void validateAndPerformTransaction() {
		//log("Method: validateAndPerformTransaction");
		if (paymentDate != null) {
			//log("***DEBUG*** Payment Date is not null so will attempt to format the date: " + paymentDate);
			paymentDateStr = DateUtil.formatDate(this.paymentDate, "dd/MM/yyyy");
		}
		else {
			//log("***DEBUG*** Payment Date is NULL, so will set paymentDateStr to empty string");
			paymentDateStr = "";
		}
		//log("***DEBUG*** Value of paymentDateStr is: " + this.paymentDateStr);
		
		this.getValidateDate().refresh();
		Boolean isDateValid = this.getValidateDate().getResult().isIsValid();
		//log("***DEBUG*** Payment Date validation check returned: " + isDateValid);
				
		if (isDateValid) {
			// Check if transaction is for Add or Update
			if (this.transactionType.equals(TRANSACTION_TYPE_ADD)){
				//log("***DEBUG*** Add Payment Date");
				this.getAddDate().refresh();
			}			
			else if (this.transactionType.equals(TRANSACTION_TYPE_UPDATE)){
				//log("***DEBUG*** Update Payment Date");
				//log("***DEBUG*** Selected Payment Date ID is: " + this.selectedPaymentDateId);
				this.getUpdateDate().getParameters().getAddNMSBPaymentDateFlow().setNmsb_payment_date_id_in(this.selectedPaymentDateId);
				//this.getUpdateDate().getParameters().getAddNMSBPaymentDateFlow().setEmployee_in("NMSB Team Leader");
				this.getUpdateDate().refresh();
			}
			this.getGetDates().refresh();
			this.getNewRequest().setToggleModal(true);
			this.getNewRequest().setShowValidationMsgs(false);			
		}
		else {
			//log("***DEBUG*** Validation check failed, display messages");
			this.collectValidationMessages();
			this.getNewRequest().setToggleModal(false);
			this.getNewRequest().setShowValidationMsgs(true);
		}		
	}	
		
	
	public String displayAddDateDialog() {
		//log("Method: displayAddDateDialog");		
		this.transactionType = TRANSACTION_TYPE_ADD;
		//log("***DEBUG*** Value of transaction type is: " + this.transactionType );
		this.paymentDate = new Date();
		return null;
	}

	/**
	 * Action Event Handler for the control with id='updateButton'
	 */
	public String displayUpdateDateDialog() {
		//log("Method: displayUpdateDateDialog");		
		this.transactionType = TRANSACTION_TYPE_UPDATE;
		//log("***DEBUG*** Value of transaction type is: " + this.transactionType );
		
		this.newRequest.release();
		//log("***DEBUG*** The selected Payment Date ID is: " + getSelectedPaymentDateId());	
		this.selectedPaymentDateId = this.getSelectedPaymentDateId();
		//log("***DEBUG*** The selected Payment Date is: " + getSelectedDateVal());
		this.selectedDate = this.getSelectedDateVal();

		String tmpDateString = this.selectedDate;
		DateFormat format = new SimpleDateFormat("dd/MM/yyyy");
		Date tmpDate = new Date();
		try {
			tmpDate = format.parse(tmpDateString);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		this.setPaymentDate(tmpDate);
		//log("***DEBUG*** Payment Date has been set to: " + tmpDate.toString());
		return null;
	}
	
	/**
	 * Action Event Handler for the control with id='deleteButton'
	 */
	public String displayConfirmDeleteDialog() {
		//log("Method: displayConfirmDeleteDialog");	
		this.newRequest.release();
		//log("***DEBUG*** The Payment Date ID is: " + getSelectedPaymentDateId());		
		this.selectedPaymentDateId = this.getSelectedPaymentDateId();
		//log("***DEBUG*** The Selected Date is: " + getSelectedDateVal());
		this.selectedDate = this.getSelectedDateVal();
	    return null;
	}
		
	/**
	 * Action Event Handler for the control with id='cancelAddUpdateButton'
	 */
	public String cancelAddUpdateButton() {
		this.getNewRequest().release();
		//log("Method: cancelAddUpdateButton");
		this.paymentDate = null;	    
	    return null;
	}

	/**
	 * Action Event Handler for the control with id='addUpdateDateButton'
	 */
	public String addUpdateDateButton() {
		//log("Method: addUpdateDateButton");
		this.employeeName = "NMSB Team Leader";
		
		if (this.paymentDate != null) {
			//log("***DEBUG*** Payment Date is set to: " + this.paymentDate.toString());
		}
		else {
			//log("***DEBUG*** Payment Date is NULL");
		}		
		validateAndPerformTransaction();		
	    return null;
	}

	/**
	 * Action Event Handler for the control with id='deletePaymentDateButton'
	 */
	public String deletePaymentDateButton() {
		//log("Method: deletePaymentDateButton");
		this.getDeleteDate().getParameters().getAddNMSBPaymentDateFlow().setNmsb_payment_date_id_in(this.selectedPaymentDateId);
		this.getDeleteDate().refresh();
		this.getGetDates().refresh();
	    return null;
	}	
}