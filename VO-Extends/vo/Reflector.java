package com.sef.core.vo;

public interface Reflector {
	<T> void setValue(Object obj, int index, T value);
	<T> T getValue(Object obj, int index);
	<T> void setValue(Object obj, String name, T value);
	<T> T getValue(Object obj, String name);
	Object[] getValues(Object obj);
	void setValues(Object obj, Object[] values);
	/**
	 * used by Batch
	 *
	 * @param obj
	 * @param type
	 * @param charset
	 * @return
	 */
//	boolean isSupportedDataType(Object obj, RawDataType type, Charset charset);
	Object getRawData(Object obj);
}
