package com.sef.core.vo;

import java.lang.reflect.Method;

public class MethodHolder {

	private Method setter;
	private Method getter;

	public MethodHolder(Method setter, Method getter) {
		this.setter = setter;
		this.getter = getter;
	}

	public Method getSetter() {
		return setter;
	}

	public Method getGetter() {
		return getter;
	}
}
