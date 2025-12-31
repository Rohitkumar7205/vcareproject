package com.crm.vcare.Genericlibrary;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

import io.opentelemetry.sdk.metrics.data.Data;

public class Javautility {
	/**
	 * 
	 */
public int generateRandom(){
	Random r=new Random();
	int value =r.nextInt(10);
	return value;
	
	
  }
public String getDateAndTime(String pattern) {
	Calendar cal=Calendar.getInstance();
	Date d=cal.getTime();
	SimpleDateFormat sdf=new SimpleDateFormat(pattern);
	String value =sdf.format(d);
	return value;
	
	
   }
}
