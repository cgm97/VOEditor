package com.sef.ide.voeditor.vo;

import java.util.ArrayList;
import java.util.List;

/**
 * <pre>
 * 1.개요          : FieldMeta VO
 * 2.처리내용       : paser된 FieldMeta
 * </pre>
 * @ClassName     : FieldMeta
 * @date          : 2024. 10. 28.
 * @author        : ChoiKyuMin
 * @history       :
 * ----------------------------------------------------------------------------
 *   변경일         작성자                     변경내용
 * ----------------------------------------------------------------------------
 * 2024. 10. 28.  ChoiKyuMin               최초작성 
 * ----------------------------------------------------------------------------
 * 
 */
	
public class FieldMeta {
	/**
	 * @ColumnName("필드명")
	 */	
	private String fieldEnc;
	/**
	 * @ColumnName("칼럼명")
	 */
	private String fieldKor;
	/**
	 * @ColumnName("데이터길이")
	 */
	private String fieldLen;
	/**
	 * @ColumnName("필드타입")
	 */
	private String fieldType;
	/**
	 * @ColumnName("참조클래스")
	 */
	private String refClass;
	/**
	 * @ColumnName("소수점길이")
	 */
	private String fieldScale;
	/**
	 * @ColumnName("설명")
	 */
	private String fieldDesc;
	/**
	 * @ColumnName("초기값")
	 */
	private String fieldInitValue;
	/**
	 * @ColumnName("배열여부")
	 */
	private boolean isArray = false;
	
	private boolean isParent = false;
	private List<FieldMeta> children = new ArrayList<>();
	
	public FieldMeta() {}
	
	public FieldMeta(String fieldEnc, String fieldKor, String fieldLen, String fieldType, String refClass,
			String fieldScale, String fieldDesc, String fieldInitValue, boolean isArray, boolean parent, List<FieldMeta> children) {
		super();
		this.fieldEnc = fieldEnc;
		this.fieldKor = fieldKor;
		this.fieldLen = fieldLen;
		this.fieldType = fieldType;
		this.refClass = refClass;
		this.fieldScale = fieldScale;
		this.fieldDesc = fieldDesc;
		this.fieldInitValue = fieldInitValue;
		this.isArray = isArray;
		this.isParent = parent;
		this.children = children;
	}
	/*
	 * Getter and Setter
	 */
	public String getFieldEnc() {
		return fieldEnc;
	}
	public void setFieldEnc(String fieldEnc) {
		this.fieldEnc = fieldEnc;
	}
	public String getFieldKor() {
		return fieldKor;
	}
	public void setFieldKor(String fieldKor) {
		this.fieldKor = fieldKor;
	}
	public String getFieldLen() {
		return fieldLen;
	}
	public void setFieldLen(String fieldLen) {
		this.fieldLen = fieldLen;
	}
	public String getFieldType() {
		return fieldType;
	}
	public void setFieldType(String fieldType) {
		this.fieldType = fieldType;
	}
	public String getRefClass() {
		return refClass;
	}
	public void setRefClass(String refClass) {
		this.refClass = refClass;
	}
	public boolean isArray() {
		return isArray;
	}
	public void setArray(boolean isArray) {
		this.isArray = isArray;
	}
	public String getFieldScale() {
		return fieldScale;
	}
	public void setFieldScale(String fieldScale) {
		this.fieldScale = fieldScale;
	}
	public String getFieldDesc() {
		return fieldDesc;
	}
	public void setFieldDesc(String fieldDesc) {
		this.fieldDesc = fieldDesc;
	}
	public String getFieldInitValue() {
		return fieldInitValue;
	}
	public void setFieldInitValue(String fieldInitValue) {
		this.fieldInitValue = fieldInitValue;
	}

	public boolean isParent() {
		return isParent;
	}

	public void setParent(boolean isParent) {
		this.isParent = isParent;
	}

	public List<FieldMeta> getChildren() {
		return children;
	}

	public void setChildren(List<FieldMeta> children) {
		this.children = children;
	}
	
	public void addChildren(FieldMeta children) {
		this.children.add(children);
	}
	
}
