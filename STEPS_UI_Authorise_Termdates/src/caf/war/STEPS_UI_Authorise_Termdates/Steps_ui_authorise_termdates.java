/**
 * 
 */
package caf.war.STEPS_UI_Authorise_Termdates;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ApplicationScoped;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author BSU-dev
 *
 */
@ManagedBean(name = "Steps_ui_authorise_termdates")
@ApplicationScoped
@DTManagedBean(displayName = "STEPS_UI_Authorise_Termdates", beanType = BeanType.APPLICATION)
public class Steps_ui_authorise_termdates extends com.webmethods.caf.faces.bean.BaseApplicationBean 
{
	public Steps_ui_authorise_termdates()
	{
		super();
		setCategoryName( "CafApplication" );
		setSubCategoryName( "STEPS_UI_Authorise_Termdates" );
	}
}