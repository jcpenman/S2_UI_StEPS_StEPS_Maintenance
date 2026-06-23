package com.saas.steps.util;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import com.sun.syndication.feed.impl.CloneableBean;


public class report_params extends CloneableBean{
	private static final long serialVersionUID = 1L;

	private Calendar date12;
	
	private Calendar date15;
	
	private Calendar date16;
	private Calendar date20;
	private Calendar date21;
	private Calendar date25;
	private Calendar date26;
	private Calendar date30;
	private Calendar date31;
	private Calendar date35;
	private Calendar date36;
	private Calendar date40;
	private Calendar date41;
	private Calendar date45;
	private Calendar date46;
	private Calendar date50;
	private Calendar date51;
	private Calendar date55;
	private Calendar date56;
	private Calendar date60;
	private Calendar date61;
	private Calendar date65;
	private Calendar date66;
	private Calendar date100;
	private Calendar date101;
	
	public void setDate12(Calendar date12) {
		this.date12 = date12;
	}
	public void setDate15(Calendar date15) {
		this.date15 = date15;
	}
	public void setDate16(Calendar date16) {
		this.date16 = date16;
	}
	public void setDate20(Calendar date20) {
		this.date20 = date20;
	}
	public void setDate21(Calendar date21) {
		this.date21 = date21;
	}
	public void setDate25(Calendar date25) {
		this.date25 = date25;
	}
	public void setDate26(Calendar date26) {
		this.date26 = date26;
	}
	public void setDate30(Calendar date30) {
		this.date30 = date30;
	}
	public void setDate31(Calendar date31) {
		this.date31 = date31;
	}
	public void setDate35(Calendar date35) {
		this.date35 = date35;
	}
	public void setDate36(Calendar date36) {
		this.date36 = date36;
	}
	public void setDate40(Calendar date40) {
		this.date40 = date40;
	}
	public void setDate41(Calendar date41) {
		this.date41 = date41;
	}
	public void setDate45(Calendar date45) {
		this.date45 = date45;
	}
	public void setDate46(Calendar date46) {
		this.date46 = date46;
	}
	public void setDate50(Calendar date50) {
		this.date50 = date50;
	}
	public void setDate51(Calendar date51) {
		this.date51 = date51;
	}
	public void setDate55(Calendar date55) {
		this.date55 = date55;
	}
	public void setDate56(Calendar date56) {
		this.date56 = date56;
	}
	public void setDate60(Calendar date60) {
		this.date60 = date60;
	}
	public void setDate61(Calendar date61) {
		this.date61 = date61;
	}
	public void setDate65(Calendar date65) {
		this.date65 = date65;
	}
	public void setDate66(Calendar date66) {
		this.date66 = date66;
	}
	public void setDate100(Calendar date100) {
		this.date100 = date100;
	}
	public void setDate101(Calendar date101) {
		this.date101 = date101;
	}
	public Calendar getDate12() {
		if (date12==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date12 = Calendar.getInstance();
			df.format(date12.getTime());
			date12.add(Calendar.DATE, -12);
			setDate12(date12);
		}
		return date12;
	}
	public Calendar getDate15() {
		if (date15==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date15 = Calendar.getInstance();
			df.format(date15.getTime());
			date15.add(Calendar.DATE, -15);
			setDate15(date15);
		}
		return date15;
	}
	public Calendar getDate16() {
		if (date16==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date16 = Calendar.getInstance();
			df.format(date16.getTime());
			date16.add(Calendar.DATE, -16);
			setDate16(date16);
		}
		return date16;
	}
	public Calendar getDate20() {
		if (date20==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date20 = Calendar.getInstance();
			df.format(date20.getTime());
			date20.add(Calendar.DATE, -20);
			setDate20(date20);
		}
		return date20;
	}
	public Calendar getDate21() {
		if (date21==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date21 = Calendar.getInstance();
			df.format(date21.getTime());
			date21.add(Calendar.DATE, -21);	
			setDate21(date21);
		}
		return date21;
	}
	public Calendar getDate25() {
		if (date25==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date25 = Calendar.getInstance();
			df.format(date25.getTime());	
			date25.add(Calendar.DATE, -25);
			setDate25(date25);
		}
		return date25;
	}
	public Calendar getDate26() {
		if (date26==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date26 = Calendar.getInstance();
			df.format(date26.getTime());
			date26.add(Calendar.DATE, -26);
			setDate26(date26);
		}
		return date26;
	}
	public Calendar getDate30() {
		if (date30==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date30 = Calendar.getInstance();
			df.format(date30.getTime());	
			date30.add(Calendar.DATE, -30);	
			setDate30(date30);
		}
		return date30;
	}
	public Calendar getDate31() {
		if (date31==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date31 = Calendar.getInstance();
			df.format(date31.getTime());
			date31.add(Calendar.DATE, -31);
			setDate31(date31);
		}
		return date31;
	}
	public Calendar getDate35() {
		if (date35==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date35 = Calendar.getInstance();
			df.format(date35.getTime());	
			date35.add(Calendar.DATE, -35);
			setDate35(date35);
		}
		return date35;
	}
	public Calendar getDate36() {
		if (date36==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date36 = Calendar.getInstance();
			df.format(date36.getTime());
			date36.add(Calendar.DATE, -36);
			setDate36(date36);	
		}
		return date36;
	}
	public Calendar getDate40() {
		if (date40==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date40 = Calendar.getInstance();
			df.format(date40.getTime());	
			date40.add(Calendar.DATE, -40);	
			setDate40(date40);
		}
		return date40;
	}
	public Calendar getDate41() {
		if (date41==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date41 = Calendar.getInstance();
			df.format(date41.getTime());
			date41.add(Calendar.DATE, -41);
			setDate41(date41);	
		}
		return date41;
	}
	public Calendar getDate45() {
		if (date45==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date45 = Calendar.getInstance();
			df.format(date45.getTime());	
			date45.add(Calendar.DATE, -45);	
			setDate45(date45);
		}
		return date45;
	}
	public Calendar getDate46() {
		if (date46==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date46 = Calendar.getInstance();
			df.format(date46.getTime());
			date46.add(Calendar.DATE, -46);
			setDate46(date46);	
		}
		return date46;
	}
	public Calendar getDate50() {
		if (date50==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date50 = Calendar.getInstance();
			df.format(date50.getTime());	
			date50.add(Calendar.DATE, -50);	
			setDate50(date50);
		}
		return date50;
	}
	public Calendar getDate51() {
		if (date51==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date51 = Calendar.getInstance();
			df.format(date51.getTime());
			date51.add(Calendar.DATE, -51);
			setDate51(date51);
		}
		return date51;
	}
	public Calendar getDate55() {
		if (date55==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date55 = Calendar.getInstance();
			df.format(date55.getTime());	
			date55.add(Calendar.DATE, -55);	
			setDate55(date55);
		}
		return date55;
	}
	public Calendar getDate56() {
		if (date56==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date56 = Calendar.getInstance();
			df.format(date56.getTime());	
			date56.add(Calendar.DATE, -56);
			setDate56(date56);
		}
		return date56;
	}
	public Calendar getDate60() {
		if (date60==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date60 = Calendar.getInstance();
			df.format(date60.getTime());	
			date60.add(Calendar.DATE, -60);	
			setDate60(date60);
		}
		return date60;
	}
	public Calendar getDate61() {
		if (date61==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date61 = Calendar.getInstance();
			df.format(date61.getTime());	
			date61.add(Calendar.DATE, -61);	
			setDate61(date61);
		}
		return date61;
	}
	public Calendar getDate65() {
		if (date65==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date65 = Calendar.getInstance();
			df.format(date65.getTime());	
			date65.add(Calendar.DATE, -65);	
			setDate65(date65);
		}
		return date65;
	}
	public Calendar getDate66() {
		if (date66==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date66 = Calendar.getInstance();
			df.format(date66.getTime());	
			date66.add(Calendar.DATE, -66);	
			setDate66(date66);
		}
		return date66;
	}
	public Calendar getDate100() {
		if (date100==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date100 = Calendar.getInstance();
			df.format(date100.getTime());	
			date100.add(Calendar.DATE, -100);	
			setDate100(date100);
		}
		return date100;
	}
	public Calendar getDate101() {
		if (date101==null) {
			SimpleDateFormat df = new SimpleDateFormat ("dd/MM/yyyy");
			Calendar date101 = Calendar.getInstance();
			df.format(date101.getTime());	
			date101.add(Calendar.DATE, -101);	
			setDate101(date101);
		}
		return date101;
	}

}
