package com.sef.core.vo;

import java.util.List;
import java.util.Map;

/**
 * <pre>
 * 1.개요         : VO 관리
 * 2.처리내용     : VO Class 의 모든 Field, Method 관리
 * </pre>
 * @Class Name    : VoManager.java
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
public class VoMeta {

	private Class<?> voClass;

	/** dictionary for field names; key(field name), value(field index) */
	private Map<String, Integer> namedMap;

	/** vo 의 field 정보 */
	private List<FieldMeta> fields;

	/** vo 전체 byte 길이 */
	private int length;

	/** 자손의 field 수 누계 */
	private int fieldCount;

	/** SefAbstractVo field 수 누계 */
	private int sefFieldCount;

	private Object[] defaultValues;

	/** vo 전체 setter getter Method Map */
	private Map<String, MethodHolder> methods;

	public VoMeta() {}

	public VoMeta(Class<? extends SefAbstractVo> vo) {}

	public void setDefaultValues(Object[] defaultValues) {
		this.defaultValues = defaultValues;
	}

	public int getFieldCount() {
		return fieldCount;
	}

	public void setFieldCount(int fieldLength) {
		this.fieldCount = fieldLength;
	}

	public int getSefFieldCount() {
		return sefFieldCount;
	}

	public void setSefFieldCount(int fieldLength) {
		this.sefFieldCount = fieldLength;
	}

	public Class<?> getVoClass() {
		return voClass;
	}

	public void setVoClass(Class<?> voClass) {
		this.voClass = voClass;
	}

	public void setNamedMap(Map<String, Integer> namedMap) {
		this.namedMap = namedMap;
	}

	public Map<String, Integer> getNamedMap() {
		return namedMap;
	}

	public void setFields(List<FieldMeta> fields) {
		this.fields = fields;
	}

	public List<FieldMeta> getFields() {
		return fields;
	}

	public void setLength(int length) {
		this.length = length;
	}

	public int getLength() {
		return length;
	}

	public FieldMeta getFieldMeta(String colName) {
		Integer index = namedMap.get(colName);
		if (index == null)
			return null;

		FieldMeta fieldMeta = fields.get(index);
		return fieldMeta;
	}

	public Object[] getInitialValues() {

		int fildCnt = 0;
		if(fields != null) {
			fildCnt = fields.size();
		}

		Object[] initValues = new Object[fildCnt];

		return initValues;
	}

	public Object newInstance() {
		try {
			return voClass.newInstance();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("{");

		for (FieldMeta field : fields) {
			sb.append(field.toString()).append(",");
		}

		sb.deleteCharAt(sb.length() - 1);
		sb.append("}");

		return sb.toString();
	}

	public Map<String, MethodHolder> getMethods() {
		return methods;
	}

	public void setMethods(Map<String, MethodHolder> methods) {
		this.methods = methods;
	}
}


