package com.sef.core.vo.impl;

import com.sef.core.vo.SefAbstractVo;
import com.sef.core.vo.SefMetaContext;
import com.sef.core.vo.VoMeta;
import com.sef.core.vo.VoProxy;

public class SefVoProxy implements VoProxy {

	Object[] values;

	private VoMeta meta;

	public SefVoProxy() {}

	public SefVoProxy(Class<? extends SefAbstractVo> vo) {
		this.meta = SefMetaContext.getMetaManager().getMetadata(vo);
		this.values = meta.getInitialValues();
	}

	@Override
	public <T> void setValue(int index, T value) {
		this.values[index] = value;
	}

	@SuppressWarnings("unchecked")
	@Override
	public <T> T getValue(int index) {
		return (T) this.values[index];
	}

	@Override
	public <T> void setValue(String name, T value) {
		this.values[this.meta.getNamedMap().get(name)] = value;
	}

	@SuppressWarnings("unchecked")
	@Override
	public <T> T getValue(String name) {
		return (T) this.values[this.meta.getNamedMap().get(name)];
	}

	@Override
	public Object[] getValues() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void setValues(Object[] values) {
		// TODO Auto-generated method stub

	}

	@Override
	public VoMeta getVoMeta() {
		return meta;
	}

	@Override
	public Object getRawData() {
		// TODO Auto-generated method stub
		return null;
	}

}
