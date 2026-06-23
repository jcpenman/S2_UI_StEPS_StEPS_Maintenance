/**
 * 
 */
package com.webmethods.caf.misreports;
import com.webmethods.caf.mis_reporting.*;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;

import javax.portlet.PortletRequest;

import com.saas.steps.util.*;
/**
 * @author Francis Lam
 *
 */

public class MisReportsDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean implements Serializable{

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview mis_reportingdefaultviewview = null;
	private com.webmethods.caf.misreports.MisReports misReports = null;
	private OptionGroupItem[] reportContent;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider reportContentProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] REPORTCONTENTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ReportContentProvider.rowType}", "com.saas.steps.util.OptionGroupItem"},
		{"#{ReportContentProvider.rowVariable}", "reportContent"},
		{"#{ReportContentProvider.rowIdBinding}", "#{reportContent.num}"},
		{"#{ReportContentProvider.array}", "#{MisReportsDefaultviewView.reportContent}"},
	};
	private static final String[][] MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{mis_reportingdefaultviewview.expireWithPageFlow}", "true"},
	};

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

	public OptionGroupItem[] getReportContent() {
		if (reportContent==null) {
			reportContent = new OptionGroupItem[10];
			reportContent[0] = new OptionGroupItem(1,"/Mis_reporting/oapsla.view","Outstanding Applications Passed Service Level Agreement");
			reportContent[1] = new OptionGroupItem(2,"/Mis_reporting/ocpsla.view","Outstanding Correspondence Passed Service Level Agreement");
			reportContent[2] = new OptionGroupItem(3,"/Mis_reporting/attpssa.view","Average Time Taken to Process Student Support Applications");
			reportContent[3] = new OptionGroupItem(4,"/Mis_reporting/attpsc.view","Average Time Taken to Process Student Correspondence (Tasks)");
			reportContent[4] = new OptionGroupItem(5,"/Mis_reporting/attpsc2b.view","Average Time Taken to Process Student Correspondence");
			reportContent[5] = new OptionGroupItem(6,"/Mis_reporting/tapqc.view","Tasks awaiting processing or QA checks");
			reportContent[6] = new OptionGroupItem(7,"/Mis_reporting/ttpact.view","Time taken to Process Application and Correspondence tasks");
			reportContent[7] = new OptionGroupItem(8,"/Mis_reporting/nottsa.view","Number of outstanding Tasks by Type, Status and Age");
			reportContent[8] = new OptionGroupItem(9,"/Mis_reporting/amsla.view","Applications Missing Service Level Agreement");
			reportContent[9] = new OptionGroupItem(10,"/Mis_reporting/cmsla.view","Correspondence Missing Service Level Agreement");
			//reportContent[10] = new OptionGroupItem(11,"/Mis_reporting/pocStudAct.view","Student funding history");
		}
		return reportContent;
	}

	public void setReportContent(OptionGroupItem[] reportContent) {
		this.reportContent = reportContent;
	}

	public com.webmethods.caf.misreports.MisReports getMisReports()  {
		if (misReports == null) {
		    misReports = (com.webmethods.caf.misreports.MisReports)resolveExpression("#{MisReports}");
		}
		return misReports;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getReportContentProvider()  {
		if (reportContentProvider == null) {
		    reportContentProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider)resolveExpression("#{ReportContentProvider}");
		}
	
	    resolveDataBinding(REPORTCONTENTPROVIDER_PROPERTY_BINDINGS, reportContentProvider, "reportContentProvider", false, false);
		return reportContentProvider;
	}

	public String goToAction() {
		String val = ((PortletRequest) getFacesContext().getExternalContext().getRequest()).getParameter("stringValue");
		getMis_reportingdefaultviewview().setCurrentView(val);
		getMis_reportingdefaultviewview().setShowReportFooterBack(true);
	    
		return null;
	}

	public com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview getMis_reportingdefaultviewview()  {
		if (mis_reportingdefaultviewview == null) {
		    mis_reportingdefaultviewview = (com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview)resolveExpression("#{Mis_reportingdefaultviewview}");
		}
	
	    resolveDataBinding(MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS, mis_reportingdefaultviewview, "mis_reportingdefaultviewview", false, false);
		return mis_reportingdefaultviewview;
	}
}