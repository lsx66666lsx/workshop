package com.mjoys.workshop.core.config.security;

import org.springframework.security.crypto.password.MessageDigestPasswordEncoder;

public class MyPasswordEncoder extends MessageDigestPasswordEncoder {

	public MyPasswordEncoder(String encode) {
		super(encode);
	}

	/**
	 * 比较密码是否正确
	 * @param rawPassword 输入的密码
	 * @param encodedPassword 数据库中的密码
	 * @return
	 */
	@Override
	public boolean matches(CharSequence rawPassword, String encodedPassword) {

		//兼容新旧盐值
		for (String s : rawPassword.toString().split("\\|sp\\|")) {
			if(encodedPassword.contentEquals(s)){
				return true;
			}
		}
		return false;
	}
}
