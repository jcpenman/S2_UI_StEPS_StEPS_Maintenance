/**
 * 
 */
package com.webmethods.caf.maintainqa;

import com.webmethods.caf.is.wsclient.steps_ui_maintenance.qualityassurance.wsd.getqauser_wsd.QAUser;

/**
 * @author John Wynne
 * @date 21st February 2012
 *
 */
public class QaUser extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String username;
	private String qa_type;
	private String qa_level;
	private String no_processed;
	private String no_qa;
	private String no_fail_qa;
	private String last_updated_by;
	private String last_updated_on;
	
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getQa_type() {
		return qa_type;
	}

	public void setQa_type(String qa_type) {
		this.qa_type = qa_type;
	}

	public String getQa_level() {
		return qa_level;
	}

	public void setQa_level(String qa_level) {
		this.qa_level = qa_level;
	}

	public String getNo_processed() {
		return no_processed;
	}

	public void setNo_processed(String no_processed) {
		this.no_processed = no_processed;
	}

	public String getNo_qa() {
		return no_qa;
	}

	public void setNo_qa(String no_qa) {
		this.no_qa = no_qa;
	}

	public String getNo_fail_qa() {
		return no_fail_qa;
	}

	public void setNo_fail_qa(String no_fail_qa) {
		this.no_fail_qa = no_fail_qa;
	}

	public String getLast_updated_by() {
		return last_updated_by;
	}

	public void setLast_updated_by(String last_updated_by) {
		this.last_updated_by = last_updated_by;
	}

	public String getLast_updated_on() {
		return last_updated_on;
	}

	public void setLast_updated_on(String last_updated_on) {
		this.last_updated_on = last_updated_on;
	}
	
	public void populateQaUser(QAUser user){
		this.setLast_updated_by(user.getLast_updated_by());
		this.setLast_updated_on(user.getLast_updated_on());
		this.setNo_fail_qa(user.getNo_fail_qa());
		this.setNo_processed(user.getNo_processed());
		this.setNo_qa(user.getNo_qa());
		this.setQa_level(user.getQa_level());
		this.setQa_type(user.getQa_type());
		this.setUsername(user.getUsername());
	}

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setUsername("");
    	this.setLast_updated_by("");
    	this.setLast_updated_on("");
    	this.setNo_fail_qa("");
    	this.setNo_processed("");
    	this.setNo_qa("");
    	this.setQa_level("");
    	this.setQa_type("");
    };
}