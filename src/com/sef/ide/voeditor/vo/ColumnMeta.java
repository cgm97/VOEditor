package com.sef.ide.voeditor.vo;

import java.util.ArrayList;
import java.util.List;

/**
 * <pre>
 * 1.개요          : ColumnMeta VO
 * 2.처리내용       : Meta 선택 (Meta Import)
 * </pre>
 * @ClassName     : ColumnMeta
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
public class ColumnMeta {

	/**
	 * 칼럼명
	 */
	private String columnName;
	/**
	 * 칼럼타입
	 */
	private String columnType;
	/**
	 * 칼럼길이
	 */
	private String columnLength;
	/**
	 * 칼럼소수점길이
	 */
	private String columnScale;
	/**
	 * 칼럼PK
	 */
	private String columnPk;
	/**
	 * 칼럼설명
	 */
	private String columnDesc;
	/**
	 * 칼럼초기값
	 */
	private String columnInitValue;
	/**
	 * 칼럼참조타입
	 */
	private String columnRefClass;
	/**
	 * 체크박스 체크여부
	 */
	private boolean selected;
	private boolean isParent = false;
	private List<FieldMeta> children = new ArrayList<>();
	
	public String getColumnName() {
		return columnName;
	}
	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}
	public String getColumnType() {
		return columnType;
	}
	public void setColumnType(String columnType) {
		this.columnType = columnType;
	}
	public String getColumnLength() {
		return columnLength;
	}
	public void setColumnLength(String columnLength) {
		this.columnLength = columnLength;
	}
	public String getColumnScale() {
		return columnScale;
	}
	public void setColumnScale(String columnScale) {
		this.columnScale = columnScale;
	}
	public String getColumnPk() {
		return columnPk;
	}
	public void setColumnPk(String columnPk) {
		this.columnPk = columnPk;
	}
	public String getColumnDesc() {
		return columnDesc;
	}
	public void setColumnDesc(String columnDesc) {
		this.columnDesc = columnDesc;
	}
	public String getColumnInitValue() {
		return columnInitValue;
	}
	public void setColumnInitValue(String columnInitValue) {
		this.columnInitValue = columnInitValue;
	}
	public String getColumnRefClass() {
		return columnRefClass;
	}
	public void setColumnRefClass(String columnRefClass) {
		this.columnRefClass = columnRefClass;
	}
	public boolean isSelected() {
		return selected;
	}
	public void setSelected(boolean selected) {
		this.selected = selected;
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
