/**
 * 
 */
package com.webmethods.caf.attpsc_2b;

/**
 * @author Francis Lam
 *
 */

public class Attpsc_2bDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.attpsc_2b.Attpsc_2b attpsc_2b = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.attpsc_2b.Attpsc_2b getAttpsc_2b()  {
		if (attpsc_2b == null) {
		    attpsc_2b = (com.webmethods.caf.attpsc_2b.Attpsc_2b)resolveExpression("#{Attpsc_2b}");
		}
		return attpsc_2b;
	}
	
}