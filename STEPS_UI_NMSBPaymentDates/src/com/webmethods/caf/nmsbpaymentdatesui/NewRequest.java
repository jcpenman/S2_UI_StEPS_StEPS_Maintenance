package com.webmethods.caf.nmsbpaymentdatesui;

public class NewRequest extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean toggleModal;
	private java.lang.Boolean showValidationMsgs;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setToggleModal(false);
    	this.setShowValidationMsgs(false);       
    }

	public java.lang.Boolean getToggleModal()  {
		
		return toggleModal;
	}
	
	public void setToggleModal(java.lang.Boolean toggleModal)  {
		this.toggleModal = toggleModal;
	};
	
	public java.lang.Boolean getShowValidationMsgs()  {
		
		return showValidationMsgs;
	}

	public void setShowValidationMsgs(java.lang.Boolean showValidationMsgs)  {
		this.showValidationMsgs = showValidationMsgs;
	};
}