package com.sef.ide.voeditor.tag;

/**
 * <pre>
 * 1.개요          : VO Editor View 헤더 및 Column 정의
 * 2.처리내용       : 
 * </pre>
 * @ClassName     : EditorGridProp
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
public enum EditorGridProp {
	TYPE_NAME  (new String[]{"String","int","BigDecimal","double","long","boolean","Date","VO","List","Array"}),
	HEADER_NAME(new String[]{"영문명","한글명","타입","참조자료형","데이터길이","소수점길이","설명","초기값"}),
	GENERIC_TYPE(new String[]{"List","java.util.List","ArrayList","java.util.ArrayList"}),
	META_TYPE(new String[]{"VO","DTO"}),
	PRIMITIVE_TYPE(new String[] {"byte","String","int","long","float","double","char","boolean"});
	
	// 각 enum 요소에 연결될 문자열 배열 필드
    private final String[] values;

	private EditorGridProp(String[] defaultName) {
		this.values = defaultName;
	}

	public String[] getDefaultArr() {
		return this.values;
	}
}
