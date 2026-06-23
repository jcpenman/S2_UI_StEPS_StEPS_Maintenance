/**
 * 
 */
package caf.war.STEPS_UI_Maintain_Institution;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ApplicationScoped;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author BSU_User
 *
 */
@ManagedBean(name = "Steps_ui_maintain_institution")
@ApplicationScoped
@DTManagedBean(displayName = "STEPS_UI_Maintain_Institution", beanType = BeanType.APPLICATION)
public class Steps_ui_maintain_institution extends com.webmethods.caf.faces.bean.BaseApplicationBean 
{
	private transient caf.war.STEPS_UI_Maintain_Institution.CurrentInst currentInst = null;
	private static final String[][] CURRENTINST_PROPERTY_BINDINGS = new String[][] {
	};
	public Steps_ui_maintain_institution()
	{
		super();
		setCategoryName( "CafApplication" );
		setSubCategoryName( "STEPS_UI_Maintain_Institution" );
	}

	public caf.war.STEPS_UI_Maintain_Institution.CurrentInst getCurrentInst()  {
		if (currentInst == null) {
		    currentInst = (caf.war.STEPS_UI_Maintain_Institution.CurrentInst)resolveExpression("#{currentInst}");
		}
	
	    resolveDataBinding(CURRENTINST_PROPERTY_BINDINGS, currentInst, "currentInst", false, false);
		return currentInst;
	}
}