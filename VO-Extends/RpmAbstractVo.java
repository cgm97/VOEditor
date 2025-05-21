package com.bnk.rpm.co;

import com.sef.core.annotaion.ColumnLength;
import com.sef.core.annotaion.ColumnName;
import com.sef.core.vo.SefAbstractVo;
import com.sef.core.vo.impl.SefVoProxy;

/**
 * <pre>
 * 1.개요         : RPM전용VO class
 * 2.처리내용     : 업무DTO 상속받는 Class 객체 -> SefAbstractVo 상속 (확장성)
 * 					Table 고정 8종컬럼
 * </pre>
 * @Class Name    : RpmAbstractVo.java
 * @date          : 2024. 9. 26.
 * @author        : OU14230 / ChoiKyuMin
 * @history       :
 * ----------------------------------------------------------------------------
 *   변경일         작성자                     변경내용
 * ----------------------------------------------------------------------------
 * 2024. 9. 26.    OU14230 / ChoiKyuMin       최초작성
 * ----------------------------------------------------------------------------
 *
 */
public class RpmAbstractVo extends SefAbstractVo{

	@ColumnName("그룹회사코드")
	@ColumnLength(8)
	private String cmgrpCd;

	@ColumnName("최초거래점번")
	@ColumnLength(8)
	private String fstTrnsBrno;

	@ColumnName("최초거래자ID")
	@ColumnLength(8)
	private String fstDelrId;

	@ColumnName("최초거래일시")
	@ColumnLength(8)
	private String fstTrnsDtti;

	@ColumnName("최종변경점번")
	@ColumnLength(8)
	private String ltChBrno;

	@ColumnName("최종변경자ID")
	@ColumnLength(8)
	private String ltChprId;

	@ColumnName("최종변경일시")
	@ColumnLength(8)
	private String ltChDtti;

	@ColumnName("삭제여부")
	@ColumnLength(8)
	private String dlYn;

	public RpmAbstractVo() {
		new SefVoProxy(this.getClass());
	}

	/**
	* 그룹회사코드 Getter Method
	*/
	public String getCmgrpCd() {
		this.cmgrpCd = super.getValue(this.getClass().getDeclaredFields().length);
		return cmgrpCd;
	}

	/**
	* 그룹회사코드 Setter Method
	*/
	public void setCmgrpCd(String cmgrpCd) {
		super.setValue(this.getClass().getDeclaredFields().length, cmgrpCd);
		this.cmgrpCd = cmgrpCd;
	}

	/**
	* 최초거래점번 Getter Method
	*/
	public String getFstTrnsBrno() {
		this.fstTrnsBrno = super.getValue(this.getClass().getDeclaredFields().length+1);
		return fstTrnsBrno;
	}

	/**
	* 최초거래점번 Setter Method
	*/
	public void setFstTrnsBrno(String fstTrnsBrno) {
		super.setValue(this.getClass().getDeclaredFields().length+1, fstTrnsBrno);
		this.fstTrnsBrno = fstTrnsBrno;
	}

	/**
	* 최초거래자ID Getter Method
	*/
	public String getFstDelrId() {
		this.fstDelrId = super.getValue(this.getClass().getDeclaredFields().length+2);
		return fstDelrId;
	}

	/**
	* 최초거래자ID Setter Method
	*/
	public void setFstDelrId(String fstDelrId) {
		super.setValue(this.getClass().getDeclaredFields().length+2, fstDelrId);
		this.fstDelrId = fstDelrId;
	}

	/**
	* 최초거래일시 Getter Method
	*/
	public String getFstTrnsDtti() {
		this.fstTrnsDtti = super.getValue(this.getClass().getDeclaredFields().length+3);
		return fstTrnsDtti;
	}

	/**
	* 최초거래일시 Setter Method
	*/
	public void setFstTrnsDtti(String fstTrnsDtti) {
		super.setValue(this.getClass().getDeclaredFields().length+3, fstTrnsDtti);
		this.fstTrnsDtti = fstTrnsDtti;
	}

	/**
	 * 최종변경점번 Getter Method
	 */
	public String getLtChBrno() {
		this.ltChBrno = super.getValue(this.getClass().getDeclaredFields().length+4);
		return ltChBrno;
	}

	/**
	 * 최종변경점번 Setter Method
	 */
	public void setLtChBrno(String ltChBrno) {
		super.setValue(this.getClass().getDeclaredFields().length+4, ltChBrno);
		this.ltChBrno = ltChBrno;
	}

	/**
	 * 최종변경자ID Getter Method
	 */
	public String getLtChprId() {
		this.ltChprId = super.getValue(this.getClass().getDeclaredFields().length+5);
		return ltChprId;
	}

	/**
	 * 최종변경자ID Setter Method
	 */
	public void setLtChprId(String ltChprId) {
		super.setValue(this.getClass().getDeclaredFields().length+5, ltChprId);
		this.ltChprId = ltChprId;
	}

	/**
	 * 최종변경일시 Getter Method
	 */
	public String getLtChDtti() {
		this.ltChDtti = super.getValue(this.getClass().getDeclaredFields().length+6);
		return ltChDtti;
	}

	/**
	 * 최종변경일시 Setter Method
	 */
	public void setLtChDtti(String ltChDtti) {
		super.setValue(this.getClass().getDeclaredFields().length+6, ltChDtti);
		this.ltChDtti = ltChDtti;
	}

	/**
	 * 삭제여부 Getter Method
	 */
	public String getDlYn() {
		this.dlYn = super.getValue(this.getClass().getDeclaredFields().length+7);
		return dlYn;
	}

	/**
	 * 삭제여부 Setter Method
	 */
	public void setDlYn(String dlYn) {
		super.setValue(this.getClass().getDeclaredFields().length+7, dlYn);
		this.dlYn = dlYn;
	}

}
