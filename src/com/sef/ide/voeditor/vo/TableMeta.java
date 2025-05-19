package com.sef.ide.voeditor.vo;

/**
 * <pre>
 * 1.개요          : TableMeta VO
 * 2.처리내용       : Meta 조회 (Meta Import)
 * </pre>
 * @ClassName     : TableMeta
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
public class TableMeta {
	/**
	 * 테이블명
	 */
	private String tableName;
	/**
	 * 테이블설명
	 */
	private String tableDesc;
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
	 * 체크박스 체크여부
	 */
	private boolean selected;
	
	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public String getTableDesc() {
		return tableDesc;
	}
	public void setTableDesc(String tableDesc) {
		this.tableDesc = tableDesc;
	}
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
	public boolean isSelected() {
		return selected;
	}
	public void setSelected(boolean selected) {
		this.selected = selected;
	}
}
