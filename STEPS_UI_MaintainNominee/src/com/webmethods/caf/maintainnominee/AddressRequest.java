package com.webmethods.caf.maintainnominee;

public class AddressRequest extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String newNomineePostCode;
	private java.lang.String newNomineePremises;
	private java.lang.String amendingNomineePostCode;
	private java.lang.String amendingNomineePremises;
	private java.lang.String nomineeId;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }

	/**
	 * @return the nomineeId
	 */
	public java.lang.String getNomineeId() {
		return nomineeId;
	}

	/**
	 * @return the newNomineePostCode
	 */
	public java.lang.String getNewNomineePostCode() {
		return newNomineePostCode;
	}

	/**
	 * @param newNomineePostCode the newNomineePostCode to set
	 */
	public void setNewNomineePostCode(java.lang.String newNomineePostCode) {
		this.newNomineePostCode = newNomineePostCode;
	}

	/**
	 * @return the newNomineePremises
	 */
	public java.lang.String getNewNomineePremises() {
		return newNomineePremises;
	}

	/**
	 * @param newNomineePremises the newNomineePremises to set
	 */
	public void setNewNomineePremises(java.lang.String newNomineePremises) {
		this.newNomineePremises = newNomineePremises;
	}

	public void setNomineeId(java.lang.String nomineeId)  {
		this.nomineeId = nomineeId;
	}

	/**
	 * @return the amendingNomineePostCode
	 */
	public java.lang.String getAmendingNomineePostCode() {
		return amendingNomineePostCode;
	}

	/**
	 * @param amendingNomineePostCode the amendingNomineePostCode to set
	 */
	public void setAmendingNomineePostCode(java.lang.String amendingNomineePostCode) {
		this.amendingNomineePostCode = amendingNomineePostCode;
	}

	/**
	 * @return the amendingNomineePremises
	 */
	public java.lang.String getAmendingNomineePremises() {
		return amendingNomineePremises;
	}

	/**
	 * @param amendingNomineePremises the amendingNomineePremises to set
	 */
	public void setAmendingNomineePremises(java.lang.String amendingNomineePremises) {
		this.amendingNomineePremises = amendingNomineePremises;
	};
}