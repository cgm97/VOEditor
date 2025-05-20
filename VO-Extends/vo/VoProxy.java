package com.sef.core.vo;

public interface VoProxy {
	<T> void setValue(int index, T value);
	<T> T getValue(int index);

	<T> void setValue(String name, T value);
	<T> T getValue(String name);

	public Object[] getValues();
	public void setValues(Object[] values);

	VoMeta getVoMeta();

	/**
	 * used by Batch
	 *
	 * @param obj
	 * @param type
	 * @param charset
	 * @return
	 */
//	boolean isSupportedDataType(RawDataType type, Charset charset);
//	boolean isSupportedDataType(RawDataType type);
	Object getRawData();
}
