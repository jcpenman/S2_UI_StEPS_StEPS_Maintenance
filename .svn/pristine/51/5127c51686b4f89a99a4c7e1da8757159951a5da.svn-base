/**
 * 
 */
package com.webmethods.caf.attpsc;

import java.util.LinkedHashMap;
import java.util.Map;

import javax.faces.el.ValueBinding;

import com.webmethods.caf.faces.data.ITableContentProvider;
import com.webmethods.caf.faces.data.export.CSVExportProvider;

/**
 * @author Francis Lam
 *
 */

public class AttpscDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.attpsc.Attpsc attpsc = null;
	private String reportSession;
	private String reportSchemeType;
	private String reportCategory;
	private com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd.GetMIRep2 getMIReport2 = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider correspondenceProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider schemeTypesProvider_Attpsc = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider allProvider_attpsc = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS = new String[][] {
		{"#{mis_reportingdefaultviewview.expireWithPageFlow}", "true"},
	};

	private static final String[][] CORRESPONDENCEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{CorrespondenceProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd.Report1"},
		{"#{CorrespondenceProvider.rowVariable}", "correspondence"},
		{"#{CorrespondenceProvider.array}", "#{AttpscDefaultviewView.getMIReport2.result.correspondence}"},
	};
	private static final String[][] SCHEMETYPESPROVIDER_ATTPSC_PROPERTY_BINDINGS = new String[][] {
		{"#{SchemeTypesProvider_Attpsc.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd.Report1"},
		{"#{SchemeTypesProvider_Attpsc.rowVariable}", "schemeType"},
		{"#{SchemeTypesProvider_Attpsc.array}", "#{AttpscDefaultviewView.getMIReport2.result.schemeTypes}"},
	};
	private static final String[][] ALLPROVIDER_ATTPSC_PROPERTY_BINDINGS = new String[][] {
		{"#{AllProvider_attpsc.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd.Report1"},
		{"#{AllProvider_attpsc.rowVariable}", "all"},
		{"#{AllProvider_attpsc.array}", "#{AttpscDefaultviewView.getMIReport2.result.all}"},
	};
	private static final String[][] GETMIREPORT2_PROPERTY_BINDINGS = new String[][] {
		{"#{getMIReport2.authCredentials.requiresAuth}", "true"},
		{"#{getMIReport2.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_UI_Report.WSD:getMIReport2_WSD"},
		{"#{getMIReport2.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getMIReport2.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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

	public String getReportSession() {
		return reportSession;
	}

	public void setReportSession(String reportSession) {
		this.reportSession = reportSession;
	}

	public String getReportSchemeType() {
		return reportSchemeType;
	}

	public void setReportSchemeType(String reportSchemeType) {
		this.reportSchemeType = reportSchemeType;
	}

	public String getReportCategory() {
		return reportCategory;
	}

	public void setReportCategory(String reportCategory) {
		this.reportCategory = reportCategory;
	}

	public com.webmethods.caf.attpsc.Attpsc getAttpsc()  {
		if (attpsc == null) {
		    attpsc = (com.webmethods.caf.attpsc.Attpsc)resolveExpression("#{Attpsc}");
		}
		return attpsc;
	}

	public com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview getMis_reportingdefaultviewview()  {
		if (mis_reportingdefaultviewview == null) {
		    mis_reportingdefaultviewview = (com.webmethods.caf.mis_reporting.Mis_reportingdefaultviewview)resolveExpression("#{Mis_reportingdefaultviewview}");
		}
	
	    resolveDataBinding(MIS_REPORTINGDEFAULTVIEWVIEW_PROPERTY_BINDINGS, mis_reportingdefaultviewview, "mis_reportingdefaultviewview", false, false);
		return mis_reportingdefaultviewview;
	}

	public String generateReportAction() {
	   getGetMIReport2().getParameters().getGetMIReport2().setCategory(getReportCategory());
	   getGetMIReport2().getParameters().getGetMIReport2().setSchemeType(getReportSchemeType());
	   getGetMIReport2().getParameters().getGetMIReport2().setSessionCode(getReportSession());
	   getGetMIReport2().refresh();
	    
	    getMis_reportingdefaultviewview().setShowReportPanel(true);
	    
		 // get display name for selected scheme
			if (getReportSchemeType().equals("ALL")) {
				getMis_reportingdefaultviewview().setTitleSchemeDisplayName("All Scheme Types");
			} else {
				for (int i = 0; i < getMis_reportingdefaultviewview().getGetSchemeList().getResult().getSchemeDD().length; i++) {
					if (getMis_reportingdefaultviewview().getGetSchemeList().getResult().getSchemeDD()[i].getValue().equals(getReportSchemeType())) {
						getMis_reportingdefaultviewview().setTitleSchemeDisplayName(getMis_reportingdefaultviewview().getGetSchemeList().getResult().getSchemeDD()[i].getLabel());
					}
				}
			}
			 // get display name for selected Category
			if (getReportCategory().equals("ALL")) {
				getMis_reportingdefaultviewview().setTitleCategoryDisplayName("All categories");
			} else {
				for (int i = 0; i < getMis_reportingdefaultviewview().getGetCategoriesAllAppendedList().getResult().getAllAppendedCategories().length; i++) {
					if (getMis_reportingdefaultviewview().getGetCategoriesAllAppendedList().getResult().getAllAppendedCategories()[i].getCategoryName().equals(getReportCategory())) {
						getMis_reportingdefaultviewview().setTitleCategoryDisplayName(getMis_reportingdefaultviewview().getGetCategoriesAllAppendedList().getResult().getAllAppendedCategories()[i].getCategoryNameDisplayLabel());
					}
				}
			}
			getMis_reportingdefaultviewview().setReportHeader("Average Time Taken to Process Student Correspondence (Tasks) in [" +getReportSession()+"] processing session for ["+getMis_reportingdefaultviewview().getTitleCategoryDisplayName()+"], ["+getMis_reportingdefaultviewview().getTitleSchemeDisplayName()+"]");
			getMis_reportingdefaultviewview().setShowReportFooter(true);
			getMis_reportingdefaultviewview().setShowReportHeader(true);
	   
	   
	   
		return null;
	}

	

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getCorrespondenceProvider()  {
		if (correspondenceProvider == null) {
		    correspondenceProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{CorrespondenceProvider}");
		}
	
	    resolveDataBinding(CORRESPONDENCEPROVIDER_PROPERTY_BINDINGS, correspondenceProvider, "correspondenceProvider", false, false);
		return correspondenceProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getSchemeTypesProvider_Attpsc()  {
		if (schemeTypesProvider_Attpsc == null) {
		    schemeTypesProvider_Attpsc = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{SchemeTypesProvider_Attpsc}");
		}
	
	    resolveDataBinding(SCHEMETYPESPROVIDER_ATTPSC_PROPERTY_BINDINGS, schemeTypesProvider_Attpsc, "schemeTypesProvider_Attpsc", false, false);
		return schemeTypesProvider_Attpsc;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd.GetMIRep2 getGetMIReport2()  {
		if (getMIReport2 == null) {
		    getMIReport2 = (com.webmethods.caf.is.wsclient.steps_ui_report.wsd.getmireport2_wsd.GetMIRep2)resolveExpression("#{GetMIReport2}");
		}
	
	    resolveDataBinding(GETMIREPORT2_PROPERTY_BINDINGS, getMIReport2, "getMIReport2", false, false);
		return getMIReport2;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getAllProvider_attpsc()  {
		if (allProvider_attpsc == null) {
		    allProvider_attpsc = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{AllProvider_attpsc}");
		}
	
	    resolveDataBinding(ALLPROVIDER_ATTPSC_PROPERTY_BINDINGS, allProvider_attpsc, "allProvider_attpsc", false, false);
		return allProvider_attpsc;
	}
	@SuppressWarnings("deprecation")
	public ITableContentProvider getExportProvider() {
		ITableContentProvider existingProvider = getAllProvider_attpsc();
		 
		Map<String, ValueBinding> keys = new LinkedHashMap<String, ValueBinding>(); 
		keys.put(getGetMIReport2().getResult().getHeader().getStatus(), createValueBinding("#{all.status}")); 
		keys.put(getGetMIReport2().getResult().getHeader().getApr(), createValueBinding("#{all.apr}")); 
		keys.put(getGetMIReport2().getResult().getHeader().getMay(), createValueBinding("#{all.may}")); 
		keys.put(getGetMIReport2().getResult().getHeader().getJun(), createValueBinding("#{all.jun}"));
		keys.put(getGetMIReport2().getResult().getHeader().getQtr1(), createValueBinding("#{all.qtr1}"));
		keys.put(getGetMIReport2().getResult().getHeader().getJul(), createValueBinding("#{all.jul}"));
		keys.put(getGetMIReport2().getResult().getHeader().getAug(), createValueBinding("#{all.aug}"));
		keys.put(getGetMIReport2().getResult().getHeader().getSep(), createValueBinding("#{all.sep}"));
		keys.put(getGetMIReport2().getResult().getHeader().getQtr2(), createValueBinding("#{all.qtr2}"));
		keys.put(getGetMIReport2().getResult().getHeader().getOct(), createValueBinding("#{all.oct}"));
		keys.put(getGetMIReport2().getResult().getHeader().getNov(), createValueBinding("#{all.nov}"));
		keys.put(getGetMIReport2().getResult().getHeader().getDec(), createValueBinding("#{all.dec}"));
		keys.put(getGetMIReport2().getResult().getHeader().getQtr3(), createValueBinding("#{all.qtr3}"));
		keys.put(getGetMIReport2().getResult().getHeader().getJan2(), createValueBinding("#{all.jan2}"));
		keys.put(getGetMIReport2().getResult().getHeader().getFeb2(), createValueBinding("#{all.feb2}"));
		keys.put(getGetMIReport2().getResult().getHeader().getMar2(), createValueBinding("#{all.mar2}"));
		keys.put(getGetMIReport2().getResult().getHeader().getQtr4(), createValueBinding("#{all.qtr4}"));
		keys.put(getGetMIReport2().getResult().getHeader().getApr2(), createValueBinding("#{all.apr2}"));
		keys.put(getGetMIReport2().getResult().getHeader().getMay2(), createValueBinding("#{all.may2}"));
		keys.put(getGetMIReport2().getResult().getHeader().getJun2(), createValueBinding("#{all.jun2}"));
		keys.put(getGetMIReport2().getResult().getHeader().getQtr5(), createValueBinding("#{all.qtr5}"));
		keys.put(getGetMIReport2().getResult().getHeader().getTotal(), createValueBinding("#{all.total}"));
		return new CSVExportProvider(existingProvider, keys, "all"); 
		}
}