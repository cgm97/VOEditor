package com.sef.ide.voeditor.tag;

/**
 * <pre>
 * 1.개요          : JavaDoc Annotation 정의
 * 2.처리내용       : VO Class javaDoc Annotation
 * </pre>
 * @ClassName     : TagName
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
public enum TagName {
	AUTHOR("@author"), DESCRIPTION("@description"), PARAM("@param"), CLASSNAME("@className"), HISTORY("@history"), DATE("@date")
	, COLUMNNAME("@ColumnName"), COLUMNlENGTH("@ColumnLength"), INITVALUE("@InitValue");
	

	private String defaultName;

	private TagName(String defaultName) {
		this.defaultName = defaultName;
	}

	public String getDefaultName() {
		return this.defaultName;
	}
}
