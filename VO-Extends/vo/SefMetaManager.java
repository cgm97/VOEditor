package com.sef.core.vo;

public interface SefMetaManager {

	/**
	 * Extract Metadata for a VO class.
	 *
	 * @param voClass
	 * @return MetaData
	 */
	public VoMeta getMetadata(Class<?> voClass);

//	public VoMeta getMetadata(Class<?> voClass, int depth, Stack<StackItem> parents);

	/**
	 * Extract Metadata for a VO class by class name
	 *
	 * @param voClassName
	 * @return MetaData
	 */
	public VoMeta getMetadata(String voClassName);

	public void setClassLoader(ClassLoader classLoader);

	public Reflector getReflector(String voClassName);

	public Reflector getReflector(Class<?> cls);

	public boolean isThrowExceptionWhenTheSameFieldnameExist();

}
