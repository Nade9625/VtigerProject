package com.crm.Vtiger.testscripts;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DemoTest {
public static void main(String[] args) {
	Calendar c = Calendar.getInstance();
	Date d = c.getTime();
	System.out.println(d);
	SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-yyyy hh-mm-ss");
	String data = sdf.format(d);
	System.out.println(data);
}
}
