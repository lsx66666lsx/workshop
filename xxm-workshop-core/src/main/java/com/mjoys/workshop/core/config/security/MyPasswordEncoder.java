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

	public static void main(String[] args) {
		String a= "e09aee5d6628d90265f714537281e8eb0a95c338";
//		System.out.println(StringUtil.getSHA1(String.format("%s%s", Constants.SECRET_KEY , "888888")));
//		System.out.println(StringUtil.getSHA1(String.format("%s%s", Constants.SECRET_KEY , "Xxm@135246")));
	}
}
