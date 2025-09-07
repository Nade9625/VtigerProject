package com.crm.Vtiger.GenericLibrary;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class JavaUtility {
	/**
	 * this method is a generic method used to get the calender details.
	 * @return
	 */
	public String getCalenderDetails() {
		Calendar c = Calendar.getInstance();
		Date d = c.getTime();
		SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-YYYY hh-mm-ss");
		String value = sdf.format(d);
		return value;
	}

}
