/**
 * 
 */
package com.webmethods.caf.steps_ui_ed8failedrecord;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang.BooleanUtils;
import org.apache.commons.lang.StringUtils;

import uk.gov.saas.steps.caf.sharedmessaging.ClientSideMessage;
import uk.gov.saas.steps.caf.sharedmessaging.ModalWindowMessageType;

import com.webmethods.caf.Steps_ui_ed8failedrecords1;
import com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8failedrecordsfetchwsd.ED8ProcessedRecordFailed;

/**
 * @author Paddy
 *
 */

public class Steps_ui_ed8failedrecorddefaultviewview  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.steps_ui_ed8failedrecord.Steps_ui_ed8failedrecord steps_ui_ed8failedrecord = null;
	private com.webmethods.caf.Steps_ui_ed8failedrecords1 steps_ui_ed8failedrecords = null;
	private static final String[][] STEPS_UI_ED8FAILEDRECORDS_PROPERTY_BINDINGS = new String[][] {
	};
	private java.util.ArrayList<com.webmethods.caf.Steps_ui_ed8failedrecords1> steps_ui_ed8failedrecords1List = null;
	private static final String[][] STEPS_UI_ED8FAILEDRECORDS1LIST_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider steps_ui_ed8failedrecords1ListProvider = null;
	private static final String[][] STEPS_UI_ED8FAILEDRECORDS1LISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{steps_ui_ed8failedrecords1ListProvider.rowType}", "com.webmethods.caf.Steps_ui_ed8failedrecords1"},
		{"#{steps_ui_ed8failedrecords1ListProvider.rowVariable}", "steps_ui_ed8failedrecords1List"},
		{"#{steps_ui_ed8failedrecords1ListProvider.rowIdBinding}", "#{steps_ui_ed8failedrecords1List.rowId}"},
		{"#{steps_ui_ed8failedrecords1ListProvider.list}", "#{Steps_ui_ed8failedrecorddefaultviewview.steps_ui_ed8failedrecords1List}"},
		{"#{steps_ui_ed8failedrecords1ListProvider.parentIdBinding}", "#{steps_ui_ed8failedrecords1List.parentRowId}"},
	};
	private static final String STUD_REF_NUMBER_FIRST_HALF = "Reference number: ";
	private static final String STUD_FAILED_REASON_FIRST_HALF = "Reason: ";
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8getconfigdatawsd.GetED8_ConfigData1 getED8_ConfigData = null;
	private org.apache.commons.fileupload.FileItem attachFileItem = null;
	private static final String[][] ATTACHFILEITEM_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8failedrecordsfetchwsd.ProcessED8FailedRecordsFrom processED8FailedRecordsFromFile3 = null;
	private static final String INVALID_CSV_FILE_TITLE = "Invalid CSV file.";
	private static final String INVALID_CSV_FILE = "Invalid CSV file. Make sure file exists.";
	
	private static final String UNABLE_TO_UPLOAD_FILE_TITLE = "Unable to upload file.";
	private static final String UNABLE_TO_UPLOAD_FILE = "It was not possible to upload the file to server. Please contact your system administrator";
	
	private static final String NO_RESULTS_FOUND = "The file entered returned no results";
	
	private static final int SINGLE_LIST_ITEM = 1;
	private static final int FIRST_LIST_ITEM = 0;
	private uk.gov.saas.steps.caf.sharedmessaging.ClientSideMessageQueue clientSideMessageQueue = null;
	private static final String[][] CLIENTSIDEMESSAGEQUEUE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] PROCESSED8FAILEDRECORDSFROMFILE3_PROPERTY_BINDINGS = new String[][] {
		{"#{processED8FailedRecordsFromFile3.authCredentials.requiresAuth}", "true"},
		{"#{processED8FailedRecordsFromFile3.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.ED8.WSD:ED8FailedRecordsFetchWSD"},
		{"#{processED8FailedRecordsFromFile3.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{processED8FailedRecordsFromFile3.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETED8_CONFIGDATA_PROPERTY_BINDINGS = new String[][] {
		{"#{getED8_ConfigData.authCredentials.requiresAuth}", "true"},
		{"#{getED8_ConfigData.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Maintenance.ED8.WSD:ED8GetConfigDataWSD"},
		{"#{getED8_ConfigData.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getED8_ConfigData.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	
	/**************************************************************************************************************************
	 * 	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{CreateErrorTag.authCredentials.requiresAuth}", "true"},
	};
	private static final String[][] CREATECLIENTSIDEMESSAGE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] PROPERTY_PROPERTY_BINDINGS = new String[][] {
	};
		private static final String[][] PROCESSED8CSVRECORDS_PROPERTY_BINDINGS = new String[][] {
		{"#{ProcessED8CSVRecords.authCredentials.requiresAuth}", "true"},
	};
		private static final String[][] FETCHED8FAILEDRECORDSACTION_PROPERTY_BINDINGS = new String[][] {
	};
		private static final String[][] FILECHOOSE_PROPERTY_BINDINGS = new String[][] {
	};
	 *******************************************************************************************************************************/
	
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
	/**
	 * get WS object for Steps_ui_ed8failedrecord
	 * stub generated
	 * @return
	 */
	public com.webmethods.caf.steps_ui_ed8failedrecord.Steps_ui_ed8failedrecord getSteps_ui_ed8failedrecord()  {
		if (steps_ui_ed8failedrecord == null) {
		    steps_ui_ed8failedrecord = (com.webmethods.caf.steps_ui_ed8failedrecord.Steps_ui_ed8failedrecord)resolveExpression("#{Steps_ui_ed8failedrecord}");
		}
		return steps_ui_ed8failedrecord;
	}

	public com.webmethods.caf.Steps_ui_ed8failedrecords1 getSteps_ui_ed8failedrecords()  {
		if (steps_ui_ed8failedrecords == null) {
		    steps_ui_ed8failedrecords = (com.webmethods.caf.Steps_ui_ed8failedrecords1)resolveExpression("#{sTEPS_UI_ED8FailedRecords}");
		}
	
	    resolveDataBinding(STEPS_UI_ED8FAILEDRECORDS_PROPERTY_BINDINGS, steps_ui_ed8failedrecords, "steps_ui_ed8failedrecords", false, false);
		return steps_ui_ed8failedrecords;
	}

	public java.util.ArrayList<com.webmethods.caf.Steps_ui_ed8failedrecords1> getSteps_ui_ed8failedrecords1List()  {
		if (steps_ui_ed8failedrecords1List == null) {
			steps_ui_ed8failedrecords1List = new java.util.ArrayList<com.webmethods.caf.Steps_ui_ed8failedrecords1>();
		}
	
	    resolveDataBinding(STEPS_UI_ED8FAILEDRECORDS1LIST_PROPERTY_BINDINGS, steps_ui_ed8failedrecords1List, "steps_ui_ed8failedrecords1List", false, false);
		return steps_ui_ed8failedrecords1List;
	}

	public void setSteps_ui_ed8failedrecords1List(java.util.ArrayList<com.webmethods.caf.Steps_ui_ed8failedrecords1> steps_ui_ed8failedrecords1List)  {
		this.steps_ui_ed8failedrecords1List = steps_ui_ed8failedrecords1List;
	}

	public com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider getSteps_ui_ed8failedrecords1ListProvider()  {
		if (steps_ui_ed8failedrecords1ListProvider == null) {
		    steps_ui_ed8failedrecords1ListProvider = (com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider)resolveExpression("#{Steps_ui_ed8failedrecords1ListProvider}");
		}
	
	    resolveDataBinding(STEPS_UI_ED8FAILEDRECORDS1LISTPROVIDER_PROPERTY_BINDINGS, steps_ui_ed8failedrecords1ListProvider, "steps_ui_ed8failedrecords1ListProvider", false, false);
		return steps_ui_ed8failedrecords1ListProvider;
	}
	/**
	 * In this is where the file selected by case worker gets copied accross,
	 * return list processed 
	 * @return
	 */
	public String fetchED8FailedRecordsAction() {
		//check that file selected exists
		if ( getAttachFileItem() == null ) {
			error( INVALID_CSV_FILE );
			
			getClientSideMessageQueue().add(new ClientSideMessage(ModalWindowMessageType.WARNING, INVALID_CSV_FILE_TITLE, INVALID_CSV_FILE ));
			
		}
		
		uploadFileToRemoteServer();
		
		fetchED8RecordsList();
		
		return null;
	}
	
	/**
	 * get WS object for config data which returns path for copying file
	 * 
	 * @return
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8getconfigdatawsd.GetED8_ConfigData1 getGetED8_ConfigData()  {
		if (getED8_ConfigData == null) {
		    getED8_ConfigData = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8getconfigdatawsd.GetED8_ConfigData1)resolveExpression("#{GetED8_ConfigData}");
		}
	
	    resolveDataBinding(GETED8_CONFIGDATA_PROPERTY_BINDINGS, getED8_ConfigData, "getED8_ConfigData", false, false);
		return getED8_ConfigData;
	}

	/**
	 * file item object used for copying file.
	 * @return
	 */
	public org.apache.commons.fileupload.FileItem getAttachFileItem()  {
		if (attachFileItem == null) {
		}
	
	    resolveDataBinding(ATTACHFILEITEM_PROPERTY_BINDINGS, attachFileItem, "attachFileItem", false, false);
		return attachFileItem;
	}

	public void setAttachFileItem(org.apache.commons.fileupload.FileItem attachFileItem)  {
		this.attachFileItem = attachFileItem;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8failedrecordsfetchwsd.ProcessED8FailedRecordsFrom getProcessED8FailedRecordsFromFile3()  {
		if (processED8FailedRecordsFromFile3 == null) {
		    processED8FailedRecordsFromFile3 = (com.webmethods.caf.is.wsclient.steps_ui_maintenance.ed8.wsd.ed8failedrecordsfetchwsd.ProcessED8FailedRecordsFrom)resolveExpression("#{processED8FailedRecordsFromFile3}");
		}
	
	    resolveDataBinding(PROCESSED8FAILEDRECORDSFROMFILE3_PROPERTY_BINDINGS, processED8FailedRecordsFromFile3, "processED8FailedRecordsFromFile3", false, false);
		return processED8FailedRecordsFromFile3;
	}

	/**
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterRenderResponse()
	 * clear error messages so that they are not cached on browser
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetServiceErrors();
	}

	/**
	 * copy file selected to destination server where it will be used for processing ED8 records
	 *
	 * @return
	 */
	private void uploadFileToRemoteServer() {
		try {
			log("starting copying file accross");
			BufferedInputStream bis = new BufferedInputStream( this.getAttachFileItem().getInputStream() );
			BufferedOutputStream bos = new BufferedOutputStream ( new FileOutputStream( getED8FullServerFilePath() ) );
			
			int b;
			while ((b = bis.read()) != -1) {
				bos.write(b);
			}
			bis.close();
			bos.close();
			log("finished copying file accross");
		} catch (IOException e) {
			getClientSideMessageQueue().add(new ClientSideMessage(ModalWindowMessageType.WARNING, UNABLE_TO_UPLOAD_FILE_TITLE, UNABLE_TO_UPLOAD_FILE ));
			log(e);
			
		}
	}
	/**
	 * 
	 * @return full file path to where the file is going to be copied to
	 */
	private String getED8FullServerFilePath(){
		getGetED8_ConfigData().refresh();
		return getGetED8_ConfigData().getResult().getEd8_server_file_path()+getAttachFileItem().getName();
	}
	
	/**
	 * fetch list of ED8 Failed records from file uploaded and populate 
	 * the list. 
	 * the file uploaded should have been deleted
	 * @precondition  uploadFileToRemoteServer() should be called first
	 * @postcondition ED8Failed record list should be populated.
	 */
	private void fetchED8RecordsList()
	{
		// Clear previous results from list 
		getSteps_ui_ed8failedrecords1List().clear();
		
		getProcessED8FailedRecordsFromFile3().getParameters().getProcessED8FailedRecordsFromFile().setED8FlatFileName( getED8FullServerFilePath() );
		
		// Refresh service - THIS IS NEEDED  FOR DISPLAYING THE LIST
		getProcessED8FailedRecordsFromFile3().refresh();
		
		//check if error returned
		if ( BooleanUtils.toBoolean( getProcessED8FailedRecordsFromFile3().getResult().getError_boolean() ) )
		{	//add error message returned in ws response
			getClientSideMessageQueue().add(new ClientSideMessage(ModalWindowMessageType.WARNING, ClientSideMessage.ERRORS_FOUND_TITLE, StringUtils.defaultString( getProcessED8FailedRecordsFromFile3().getResult().getError_text() ) ) );
			return; //no need to process rest of function
		}
		// Get results from WS and place in an array
		List<ED8ProcessedRecordFailed> eD8ProcessedRecordFailedList =  getED8ProcessedRecordFailedListFromWS();
		if ( eD8ProcessedRecordFailedList.isEmpty() ) 
		{
			getClientSideMessageQueue().add(new ClientSideMessage(ModalWindowMessageType.WARNING, ClientSideMessage.NO_RESULTS_FOUND_TITLE, NO_RESULTS_FOUND));
		}
		
		List<Steps_ui_ed8failedrecords1> steps_ui_ed8failedrecords1List = getSteps_ui_ed8failedrecords1List();
		// Create & initialize row & parent row id's 
		int rowId = 0, parentRowId = 0;
		
		for( ED8ProcessedRecordFailed eD8ProcessedRecordFailed : eD8ProcessedRecordFailedList)
		{
			// add parent object 
			steps_ui_ed8failedrecords1List.add( createParentSteps_ui_ed8failedrecords1(rowId, eD8ProcessedRecordFailed) );
			List<String> recordFailedReasons =  ( eD8ProcessedRecordFailed.getRecordFailedReasons() == null ) ? new ArrayList<String>() : Arrays.asList( eD8ProcessedRecordFailed.getRecordFailedReasons() )  ;
			if ( ! recordFailedReasons.isEmpty() ) {//add children if has failed reasons
				
				// Set parent row id to previous row id. Increment row id
				parentRowId = rowId;
				rowId++;
				int failedReasonIndex=1;
				//populate child tree objects
				for( String recordFailedReason : recordFailedReasons ){
					steps_ui_ed8failedrecords1List.add( createChildSteps_ui_ed8failedrecords1(rowId, parentRowId, failedReasonIndex, recordFailedReason) );
					rowId++;
					failedReasonIndex++;
				}
			}
		}
		
		//refresh provider so that it doesn't keep showing the last result when doing a new search. 
		this.getSteps_ui_ed8failedrecords1ListProvider().refresh();
	}
	
	/**
	 * get the list of Failed ED8Processed Records and if no valid record in list then return an empty list
	 * @hack If there are no Failed ED8Processed Records returned, the WS will still include a record in the list
	 * with an its values set to null.
	 * @return
	 */
	private List<ED8ProcessedRecordFailed> getED8ProcessedRecordFailedListFromWS(){
		List<ED8ProcessedRecordFailed> eD8ProcessedRecordFailedList =  ( getProcessED8FailedRecordsFromFile3().getResult().getED8FailedRecords() == null) ? new ArrayList<ED8ProcessedRecordFailed>() : Arrays.asList( getProcessED8FailedRecordsFromFile3().getResult().getED8FailedRecords() ) ;
		
		if ( eD8ProcessedRecordFailedList.size() == SINGLE_LIST_ITEM ) { //possible single record returned with null values.
			ED8ProcessedRecordFailed eD8ProcessedRecordFailedToCheck = eD8ProcessedRecordFailedList.get( FIRST_LIST_ITEM );
			boolean isValidRecord = eD8ProcessedRecordFailedToCheck.getStudRefId() != null && eD8ProcessedRecordFailedToCheck.getStudSessionId() != null && eD8ProcessedRecordFailedToCheck.getStudCourseYearID() != null;
			if ( !isValidRecord ) {
				eD8ProcessedRecordFailedList = new ArrayList<ED8ProcessedRecordFailed>();
			}
		}
		return eD8ProcessedRecordFailedList;
	}
	
	/**
	 * create parent Ed8fetchfailedrecord8managedbean object that forms part of the tree structure.
	 * @param rowId
	 * @param eD8ProcessedRecordFailed
	 * @return parent Ed8recordtestmanagedbean object 
	 */
	private Steps_ui_ed8failedrecords1 createParentSteps_ui_ed8failedrecords1(int rowId, ED8ProcessedRecordFailed eD8ProcessedRecordFailed){
		Steps_ui_ed8failedrecords1 parentSteps_ui_ed8failedrecords1 = new Steps_ui_ed8failedrecords1();
		parentSteps_ui_ed8failedrecords1.setRowId(String.valueOf(rowId ) );
		parentSteps_ui_ed8failedrecords1.setNodeName( STUD_REF_NUMBER_FIRST_HALF + eD8ProcessedRecordFailed.getStudRefId() );
		parentSteps_ui_ed8failedrecords1.setStudRefId( eD8ProcessedRecordFailed.getStudRefId() );
		parentSteps_ui_ed8failedrecords1.setStudSessionId( eD8ProcessedRecordFailed.getStudSessionId() );
		parentSteps_ui_ed8failedrecords1.setStudCourseYearID( eD8ProcessedRecordFailed.getStudCourseYearID() );
		
		return parentSteps_ui_ed8failedrecords1;
	}

	/**
	 * create a child Ed8recordtestmanagedbean object which is part of the tree structure.
	 * @param rowId
	 * @param parentRowId
	 * @param failedReasonRecordNum
	 * @param recordFailedReason
	 * @return child Ed8recordtestmanagedbean object
	 */
	private Steps_ui_ed8failedrecords1 createChildSteps_ui_ed8failedrecords1(int rowId, int parentRowId,int failedReasonRecordNum, String recordFailedReason){
		Steps_ui_ed8failedrecords1 childSteps_ui_ed8failedrecords1 = new Steps_ui_ed8failedrecords1();
		// Populate child childSteps_ui_ed8failedrecords1
		childSteps_ui_ed8failedrecords1.setRowId( String.valueOf( rowId ) );
		childSteps_ui_ed8failedrecords1.setParentRowId( String.valueOf( parentRowId ) );
		childSteps_ui_ed8failedrecords1.setNodeName( STUD_FAILED_REASON_FIRST_HALF + failedReasonRecordNum );
		childSteps_ui_ed8failedrecords1.setRecordFailedReason( recordFailedReason );
		
		
		return childSteps_ui_ed8failedrecords1;
	}

	

	/**
	 * This method resets the error reporting outputs of the portlets web services
	 */
	private void resetServiceErrors() {
		//clear getGetED8_ConfigData error info
		getGetED8_ConfigData().getResult().setError_boolean( Boolean.FALSE.toString()  );
		getGetED8_ConfigData().getResult().setError_text( StringUtils.EMPTY );
		//clear getProcessED8FailedRecordsFromFile error info 
		getProcessED8FailedRecordsFromFile3().getResult().setError_boolean( Boolean.FALSE.toString() );
		getProcessED8FailedRecordsFromFile3().getResult().setError_text( StringUtils.EMPTY );
	}
	public uk.gov.saas.steps.caf.sharedmessaging.ClientSideMessageQueue getClientSideMessageQueue()  {
		if (clientSideMessageQueue == null) {
			clientSideMessageQueue = new uk.gov.saas.steps.caf.sharedmessaging.ClientSideMessageQueue();
		}
	
	    resolveDataBinding(CLIENTSIDEMESSAGEQUEUE_PROPERTY_BINDINGS, clientSideMessageQueue, "clientSideMessageQueue", false, false);
		return clientSideMessageQueue;
	}


	
}