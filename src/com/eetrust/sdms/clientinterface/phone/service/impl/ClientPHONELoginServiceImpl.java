package com.eetrust.sdms.clientinterface.phone.service.impl;

import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.eetrust.sdms.clientinterface.phone.service.IClientPHONELoginService;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Random;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;
/***
 * 西藏电信短信认证实现类
 * 
 * @author yut
 *
 */

public class ClientPHONELoginServiceImpl implements IClientPHONELoginService {
	private static final Logger log = Logger.getLogger(ClientPHONELoginServiceImpl.class);

	private static ResourceBundle rb = ResourceBundle.getBundle("config/auth");
	static String url = rb.getString("smsurl");

	public String ticket(HttpServletRequest request, HttpServletResponse response) throws RuntimeException {
		log.info("西藏电信客户端短信认证>>>>>>>>>>>>>>>>>>>>>");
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
		log.info("随机数："+randomNumber);
		HashMap<String, Object> map = new HashMap<>();
		map.put("username", phone);
		map.put("systemType", "shangmi");
		map.put("smsCode", randomNumber);
		String body = HttpUtil.createPost(url).form(map).execute().body();
		log.info("body->" + body);
		JSONObject jsonObject = JSON.parseObject(body);
		String statusCode = jsonObject.getString("statusCode");
		if ("200".equals(statusCode)){
			log.info("短信发送成功");
			return randomNumber;
		}else{
			String message = jsonObject.getString("message");
			log.info("短信发送失败,"+ message);
			throw new RuntimeException("短信发送失败,"+ message);
		}
	}


	public String auth(HttpServletRequest request, HttpServletResponse response) throws RuntimeException {
		return "";
	}
}
