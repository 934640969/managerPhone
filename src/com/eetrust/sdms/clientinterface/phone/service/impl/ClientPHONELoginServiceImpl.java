package com.eetrust.sdms.clientinterface.phone.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.eetrust.sdms.clientinterface.phone.service.IClientPHONELoginService;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.Random;
import org.apache.log4j.Logger;
/***
 * 管理员的单点登录
 * 
 * @author yut
 *
 */

public class ClientPHONELoginServiceImpl implements IClientPHONELoginService {
	private static final Logger log = Logger.getLogger(ClientPHONELoginServiceImpl.class);

	public String ticket(HttpServletRequest request, HttpServletResponse response) throws RuntimeException {
		log.info("外置jar认证>>>>>>>>>>>>>>>>>>>>>");
		String phone = (String) request.getAttribute("loginName");
		log.info("phone>>>>>>>"+phone);
		Random random = new Random();
		StringBuilder sb = new StringBuilder();

		// 循环6次，每次生成一个0-9之间的随机数
		for (int i = 0; i < 6; i++) {
			sb.append(random.nextInt(10));
		}
		// 生成的随机数
		String randomNumber = sb.toString();
		String msg="【甘肃电信商密安全系统】您的验证码："+randomNumber+"（有效期为3分钟），发送参考时间为"+ DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss") +"。如非本人操作，请忽略本短信!";
		log.info("msg>>>>>>>>>>>>>>"+msg);
		JSONObject jsonObject = new JSONObject();
		JSONObject USER = new JSONObject();
		USER.put("userName", ConstantV.userName);
		USER.put("passWord", ConstantV.passWord);
		JSONArray BODY = new JSONArray();
		JSONObject body = new JSONObject();
		body.put("beginDate","");
		body.put("businessId",ConstantV.businessId);
		body.put("crtDate","");
		body.put("endDate","");
		body.put("flowCode",ConstantV.businessId+"_"+DateUtil.format(new Date(), "yyyyMMddHHmmss"));
		body.put("latnId",ConstantV.latnId);
		JSONObject params = new JSONObject();
		params.put("username",phone);
		params.put("code",randomNumber);
		body.put("params",params);
		body.put("sentContent","");
		body.put("toTel",phone);
		BODY.add(body);
		JSONObject SSO = new JSONObject();
		SSO.put("USER", USER);
		SSO.put("BODY", BODY);
		SSO.put("SC","setBillInfo");
		JSONObject SvcCont = new JSONObject();
		SvcCont.put("SSO",SSO);
		jsonObject.put("SvcCont", SvcCont);
		log.info("json->"+jsonObject.toJSONString());
		String post = HttpUtil.post(ConstantV.smUrl, jsonObject.toJSONString());
		log.info("post->"+post);
		JSONObject jsonObject2 = JSONObject.parseObject(post);
		String state = jsonObject2.getString("state");
		if ("000".equals(state)){
			return randomNumber;
		}else{
			throw new RuntimeException("短信发送失败");
		}
	}

	public String auth(HttpServletRequest request, HttpServletResponse response) throws RuntimeException {
		return "";
	}

}
