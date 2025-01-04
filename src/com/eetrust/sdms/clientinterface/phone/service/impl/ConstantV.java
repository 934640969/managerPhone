package com.eetrust.sdms.clientinterface.phone.service.impl;

import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.Properties;


public class ConstantV {

	public static String smUrl = "";
	public static String businessId = "";
	public static String latnId = "";
	public static String sentType = "";
	public static String userName = "";
	public static String passWord = "";
	static{
		Properties p = new Properties();
		InputStream in;		
		in = ConstantV.class.getClassLoader().getResourceAsStream("/config/ssoLogin.properties");
		try {
			p.load(in);	
			// 获取本应用（业务应用自身）的资源编码（在信任服务资源系统中注册后取得）及身份认证服务地址
			smUrl = p.getProperty("smUrl");
			businessId = p.getProperty("businessId");
			latnId = p.getProperty("latnId");
			sentType = p.getProperty("sentType");
			userName = p.getProperty("userName");
			passWord = p.getProperty("passWord");
			in.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}


}
