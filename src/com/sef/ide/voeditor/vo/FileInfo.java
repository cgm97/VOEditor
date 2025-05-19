package com.sef.ide.voeditor.vo;

import com.sef.ide.voeditor.annotation.ColumnName;

/**
 * <pre>
 * 1.개요          : File의 정보 VO
 * 2.처리내용       : 
 * </pre>
 * @ClassName     : FileInfo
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
public class FileInfo {
	@ColumnName("클래스파일명")
	private String classNameEn="";
	@ColumnName("프로그램명")
	private String classNameKo="";
	@ColumnName("패키지명")
	private String packageName="";
	@ColumnName("작성자")
	private String author="";
	@ColumnName("설명")
	private String description="";
	@ColumnName("파일시스템경로")
	private String location="";
	
	public String getClassNameEn() {
		return classNameEn;
	}
	public void setClassNameEn(String classNameEn) {
		this.classNameEn = classNameEn;
	}
	public String getClassNameKo() {
		return classNameKo;
	}
	public void setClassNameKo(String classNameKo) {
		this.classNameKo = classNameKo;
	}
	public String getPackageName() {
		return packageName;
	}
	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
}
