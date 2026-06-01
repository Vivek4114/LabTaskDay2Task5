package com.nit.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nit.sbean.HospitalBillingSystem;

public class DisplayHotelBill {
	public static void main(String[] args) {
		FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext(" src/com/nit/config/appconfig.xml");
		HospitalBillingSystem bean = (HospitalBillingSystem) ctx.getBean("hbs");
		System.out.println("Total Bill is : " + bean.generateFinalBill());
	}

}
