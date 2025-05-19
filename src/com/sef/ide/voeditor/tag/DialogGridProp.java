package com.sef.ide.voeditor.tag;

/**
 * <pre>
 * 1.개요          : VO Editor 의 Meta Dialog View 헤더 및 Column 정의
 * 2.처리내용       : 
 * </pre>
 * @ClassName     : DialogGridProp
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
public enum DialogGridProp {
	
	COMMBOBOX_SEARCH_PANEL(new String[] {"LOCAL","DEV"}),
	COMMBOBOX_TYPE_PANEL(new String[] {"TABLE","COLUMN"}),
	
	TABLE_HEADER_NAME(new String[]{"","테이블명","테이블설명","칼럼ID","칼럼명"}),
	TABLE_HEADER_WIDTH(new int[]{30,130,130,130,120}),
	COLUMN_HEADER_NAME(new String[]{"","칼럼ID","칼럼명","타입","데이터길이"}),
	COLUMN_HEADER_WIDTH(new int[]{30,130,130,130,120}),
	
	META_HEADER_NAME(new String[]{"","영문명","한글명","타입","데이터길이","소수점길이","초기값"}),
	META_HEADER_WIDTH(new int[]{30,150,150,70,70,70,100});
	
	// 각 enum 요소에 연결될 문자열 배열 필드
    private final String[] strArr;
    private final int[] intArr;
    
	private DialogGridProp(String[] defaultName) {
		this.strArr = defaultName;
		this.intArr = null;
	}

	private DialogGridProp(int[] defaultName) {
		this.strArr = null;
		this.intArr = defaultName;
	}
	
	public String[] getNameArr() {
		return this.strArr;
	}
	public int[] getWidthArr() {
		return this.intArr;
	}
}
