package com.eetrust.sdms.clientinterface.manager.service.impl;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import com.eetrust.sdms.clientinterface.manager.service.IClientManagerPhoneLoginService;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.apache.log4j.Logger;

/***
 * 管理员的单点登录
 * 
 * @author yut
 *
 */

public class ClientManagerPhoneLoginServiceImpl implements IClientManagerPhoneLoginService {

	private static final Logger log = Logger.getLogger(ClientManagerPhoneLoginServiceImpl.class);

	public String ticket(HttpServletRequest request, HttpServletResponse response) throws RuntimeException {
		log.info("宁夏电信后台短信认证>>>>>>>>>>>>>>>>>>>>>");
		String phone = (String) request.getAttribute("phone");
		log.info("phone>>>>>>>"+phone);
		Random random = new Random();
		StringBuilder sb = new StringBuilder();

		// 循环6次，每次生成一个0-9之间的随机数
		for (int i = 0; i < 6; i++) {
			sb.append(random.nextInt(10));
		}
		// 生成的随机数
		String randomNumber = sb.toString();
	//	String msg="您好，宁夏电信商密文档安全登录验证码为："+randomNumber+"，3分钟内有效！";
	//	log.info("msg>>>>>>>>>>>>>>"+msg);
		JSONObject  json = new JSONObject();
		json.set("Integral1", randomNumber);
		log.info("Integral1>>>>>>>>>>>>>>"+ json);

		String xml="<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:intf=\"http://intf.smpin.tydic.com\" " +
				"xmlns:vo=\"http://vo.intf.smpin.tydic.com\">" +
				"<soapenv:Header/>" +
				"<soapenv:Body>" +
				"<intf:BillInfo>" +
				"<intf:UserVo>" +
				"<vo:userName>"+ConstantV.userName+"</vo:userName>" +
				"<vo:passWord>"+ConstantV.passWord+"</vo:passWord>" +
				"<vo:sysCode>"+ConstantV.sysCode+"</vo:sysCode>" +
				"<vo:productId>1</vo:productId>" +
				"</intf:UserVo>" +
				"<intf:ArrayOfBillReqVo>" +
				"<vo:BillReqVo>" +
				"<vo:channelType>1</vo:channelType>" +
				"<vo:beginDate></vo:beginDate>" +
				"<vo:endDate></vo:endDate>" +
				"<vo:planId></vo:planId>" +
				"<vo:params>"+ json +"</vo:params>" +
				"<vo:pushUrl></vo:pushUrl>" +
				"<vo:createStaff></vo:createStaff>" +
				"<vo:beginHour></vo:beginHour>" +
				"<vo:endHour></vo:endHour>" +
				"<vo:latnId>"+ConstantV.latnId+"</vo:latnId>" +
				"<vo:productType></vo:productType>" +
				"<vo:toTel>"+phone+"</vo:toTel>" +
				"<vo:flowCode>"+ConstantV.sysCode+ System.currentTimeMillis() +"</vo:flowCode>" +
				"<vo:sentContent></vo:sentContent>" +
				"<vo:createDespart></vo:createDespart>" +
				"<vo:businessId>"+ConstantV.businessId+"</vo:businessId>" +
				"<vo:sentType></vo:sentType>" +
				"</vo:BillReqVo>" +
				"</intf:ArrayOfBillReqVo>" +
				"</intf:BillInfo></soapenv:Body></soapenv:Envelope>";

		log.info("xml>>>>>>>>>>>>>>>>>>>>"+xml);
		Map head=new HashMap<>();
		head.put("Content-Type","text/xml");
		String body = HttpUtil.createPost(ConstantV.smsUrl).addHeaders(head).body(xml).execute().body();
		log.info("body>>>>>>>>>>>>>>>>>>>>"+body);
		return randomNumber;
	}

	public String auth(HttpServletRequest request, HttpServletResponse response) throws RuntimeException {
		return "";
	}

}
