package com.crm.Vtiger.GenericLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Filelibrary {
	
	public String  readDataFromproperty(String key) throws IOException {
		FileInputStream fis=new FileInputStream(ipathconstants.filepath);
		Properties p=new Properties();
		p.load(fis);
		String data = p.getProperty(key);
		return data;
	}

}
