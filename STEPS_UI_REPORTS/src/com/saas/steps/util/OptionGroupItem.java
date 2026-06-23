package com.saas.steps.util;

public class OptionGroupItem {
		private int num;
		private String value;
		private String displayName;
		
		public OptionGroupItem() {
		}
		
		public int getNum() {
			return num;
		}
		public void setNum(int num) {
			this.num = num;
		}
		
		public OptionGroupItem(int num, String value, String displayName) {
			this.num = num;
			this.value = value;
			this.displayName = displayName;
		}
		public String getValue() {
			return value;
		}
		public void setValue(String value) {
			this.value = value;
		}
		public String getDisplayName() {
			return displayName;
		}
		public void setDisplayName(String displayName) {
			this.displayName = displayName;
		}
	}

