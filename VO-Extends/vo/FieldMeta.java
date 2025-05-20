package com.sef.core.vo;

/**
 * <pre>
 * 1.개요         : VO Class 의 Field Meta 관리
 * 2.처리내용     : 필드명, 칼럼명, 칼럼길이
 * </pre>
 * @Class Name    : FieldMeta.java
 * @date          : 2024. 9. 10.
 * @author        : OU14230 / ChoiKyuMin
 * @history       :
 * ----------------------------------------------------------------------------
 *   변경일         작성자                     변경내용
 * ----------------------------------------------------------------------------
 * 2024. 9. 10.    OU14230 / ChoiKyuMin       최초작성
 * ----------------------------------------------------------------------------
 *
 */
public class FieldMeta {

	/** 필드명 */
	private String fieldName;

	/** 칼럼명 */
	private String columnName;

	/** 칼럼길이 */
	private int columnLength = -1;

	/** 칼럼초기값 */
	private String initValue;

	/** 필드의 Class */
	private Class<?> fieldClass;

	/** 필드타입 */
	private Class<?> fieldType;

	/** 필드타입 배열여부 */
	private boolean isArray = false;

	/** 필드타입 Collection여부 */
	private boolean isCollection = false;

	public <T> T newInstance() {
		try {
			return (T) fieldClass.newInstance();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	/**
	 * @return the fieldName
	 */
	public String getFieldName() {
		return fieldName;
	}

	/**
	 * @param fieldName the fieldName to set
	 */
	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	/**
	 * @return the columnName
	 */
	public String getColumnName() {
		return columnName;
	}

	/**
	 * @param columnName the columnName to set
	 */
	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}

	/**
	 * @return the columnLength
	 */
	public int getColumnLength() {
		return columnLength;
	}

	/**
	 * @param columnLength the columnLength to set
	 */
	public void setColumnLength(int columnLength) {
		this.columnLength = columnLength;
	}

	/**
	 * @return the initValue
	 */
	public String getInitValue() {
		return initValue;
	}

	/**
	 * @param initValue the initValue to set
	 */
	public void setInitValue(String initValue) {
		this.initValue = initValue;
	}

	/**
	 * @return the fieldClass
	 */
	public Class<?> getFieldClass() {
		return fieldClass;
	}

	/**
	 * @param fieldClass the fieldClass to set
	 */
	public void setFieldClass(Class<?> fieldClass) {
		this.fieldClass = fieldClass;
	}

	/**
	 * @return the fieldType
	 */
	public Class<?> getFieldType() {
		return fieldType;
	}

	/**
	 * @param fieldType the fieldType to set
	 */
	public void setFieldType(Class<?> fieldType) {
		this.fieldType = fieldType;
	}

	/**
	 * @return the isArray
	 */
	public boolean isArray() {
		return isArray;
	}

	/**
	 * @param isArray the isArray to set
	 */
	public void setArray(boolean isArray) {
		this.isArray = isArray;
	}

	/**
	 * @return the isCollection
	 */
	public boolean isCollection() {
		return isCollection;
	}

	/**
	 * @param isCollection the isCollection to set
	 */
	public void setCollection(boolean isCollection) {
		this.isCollection = isCollection;
	}



}
