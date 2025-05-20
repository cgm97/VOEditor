package com.sef.core.vo;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Arrays;

import javax.xml.bind.annotation.XmlTransient;

import org.springframework.util.ObjectUtils;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sef.core.annotaion.ColumnLength;
import com.sef.core.annotaion.ColumnName;
import com.sef.core.vo.impl.SefVoProxy;

/**
 * <pre>
 * 1.개요         : VO Class 부모객체
 * 2.처리내용     : 모든 DTO Class 객체 상속
 * </pre>
 * @Class Name    : SefAbstractVo.java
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
public class SefAbstractVo implements Externalizable{

//	@ColumnName("그룹회사코드")
//	@ColumnLength(8)
//	private String cmgrpCd;


//    private String rtpenMenuId;
//    private String mskiRlsYn;
//    private String mskiRlsApryn;
//    private String csnfInqEdflYn;
//    private String csnfInqRncd;
//    private String csnfInqRscn;
//    private String csnfDlngDvcd;
	
	
//    private String chnlType;
//    private String callUrl;
//    private String ssoKey;
	
	
	@ColumnName("페이지처리 여부")
	@ColumnLength(1)
	private String pgType;

	@ColumnName("현재 페이지")
	@ColumnLength(1000)
	private String pgCurr;

	@ColumnName("한페이지 크기")
	@ColumnLength(1000)
	private String pgSize;

	@ColumnName("총페이지 크기")
	@ColumnLength(1000)
	private String pagingTotalCnt;

	@ColumnName("행수정여부")
	@ColumnLength(8)
	private String rowState;

	@JsonIgnore // JSON return시에 생성안함
	@ColumnName("VoProxy")
	private VoProxy proxy;

	public SefAbstractVo() {
		this.proxy = new SefVoProxy(this.getClass());
	}

	@SuppressWarnings("unchecked")
	public <T> T getValue(int index) {
		return (T) proxy.getValue(index);
	}

	public <T> void setValue(int index, T value) {
		proxy.setValue(index, value);
	}

	@SuppressWarnings("unchecked")
	public <T> T getValue(String key) {
		return (T) proxy.getValue(key);
	}

	public <T> void setValue(String key, T value) {
		proxy.setValue(key, value);
	}

	@XmlTransient
	public VoProxy getProxy() {
		return this.proxy;
	}

	public void setProxy(VoProxy proxy) {
		this.proxy = proxy;
	}

	/**
	 * <pre>
	 * 자식Class + 부모Class Meta Data String 출력
	 * </pre>
	 * @mathod        : toString
	 * @date          : 2024. 9. 19.
	 * @return
	 */
	public String toString() {
		VoMeta info = this.proxy.getVoMeta();
		StringBuilder sb = new StringBuilder("{");

		int index = 0;
		int fieldCnt = info.getFieldCount();
		for (FieldMeta field : info.getFields()) {
			sb.append(field.getFieldName());
			sb.append("[" + field.getColumnName() + "]");
			sb.append("=").append(ObjectUtils.nullSafeToString((Object)this.proxy.getValue(index++))).append(", ");

			// SefAbstractVo field는 제외함
			if(index == fieldCnt) {
				break;
			}
		}
		sb.delete(sb.length() - 2, sb.length()).append("}");

		return sb.toString();
	}

	private void writeObject(java.io.ObjectOutputStream out) throws IOException {
		writeObjects(out);
	}

	private void writeObjects(ObjectOutput out) throws IOException {
		Object[] values = proxy.getValues();
		for (Object obj : values)
			out.writeObject(obj);
	}

	private void readObject(java.io.ObjectInputStream in) throws IOException, ClassNotFoundException {
		readObjects(in);
	}

	private void readObjects(ObjectInput in) throws IOException, ClassNotFoundException {
		proxy = new SefVoProxy(this.getClass());
		Object[] values = proxy.getValues();
		for (int i = 0; i < values.length; i++)
			values[i] = in.readObject();
	}

	@Override
	public void writeExternal(ObjectOutput out) throws IOException {
		writeObjects(out);
	}

	@Override
	public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
		readObjects(in);
	}

	/**
	 * AbstaractVo의 subclass가 Complex type의 property를 가지는 경우
	 * 해당 객체의 equals() 메소드가 override되지 않았다면
	 * Object.equals()로 비교하기 때문에 equals() 결과가 false로 나올 수 있다.
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == this)
			return true;

		if (obj == null || obj.getClass() != this.getClass())
			return false;

		SefAbstractVo vo2 = (SefAbstractVo) obj;

		Object[] values1 = proxy.getValues();
		Object[] values2 = vo2.getProxy().getValues();

		if (values1 == null || values2 == null)
			return false;

		if (values1.length != values2.length)
			return false;

		int count = values1.length;

		for (int i = 0; i < count; i++) {
			Object obj1 = values1[i];
			Object obj2 = values2[i];

			if (obj1 != null && obj1.getClass().isArray()) {
				if (obj1 != null ? !Arrays.deepEquals((Object[]) obj1, (Object[]) obj2) : obj2 != null)
					return false;
				continue;
			}
			if (obj1 != null ? !obj1.equals(obj2) : obj2 != null)
				return false;
		}

		return true;
	}

	@Override
	public int hashCode() {
		int i = 1;
		Object[] values = getProxy().getValues();

		for (Object obj : values) {
			i = 31 * i + (obj != null ? obj.hashCode() : 0);
		}

		return i;
	}

	/**
	 * @return the pgType
	 */
	public String getPgType() {
		this.pgType = this.getValue(this.getProxy().getVoMeta().getFieldCount());
		return pgType;
	}

	/**
	 * @param pgType the pgType to set
	 */
	public void setPgType(String pgType) {
		this.setValue(this.getProxy().getVoMeta().getFieldCount(), pgType);
		this.pgType = pgType;
	}

	/**
	 * @return the pgCurr
	 */
	public String getPgCurr() {
		this.pgCurr = this.getValue(this.getProxy().getVoMeta().getFieldCount()+1);
		return pgCurr;
	}

	/**
	 * @param pgCurr the pgCurr to set
	 */
	public void setPgCurr(String pgCurr) {
		this.setValue(this.getProxy().getVoMeta().getFieldCount()+1, pgCurr);
		this.pgCurr = pgCurr;
	}

	/**
	 * @return the pgSize
	 */
	public String getPgSize() {
		this.pgSize = this.getValue(this.getProxy().getVoMeta().getFieldCount()+2);
		return pgSize;
	}

	/**
	 * @param pgSize the pgSize to set
	 */
	public void setPgSize(String pgSize) {
		this.setValue(this.getProxy().getVoMeta().getFieldCount()+2, pgSize);
		this.pgSize = pgSize;
	}

	/**
	 * @return the pagingTotalCnt
	 */
	public String getPagingTotalCnt() {
		this.pagingTotalCnt = this.getValue(this.getProxy().getVoMeta().getFieldCount()+3);
		return pagingTotalCnt;
	}

	/**
	 * @param pagingTotalCnt the pagingTotalCnt to set
	 */
	public void setPagingTotalCnt(String pagingTotalCnt) {
		this.setValue(this.getProxy().getVoMeta().getFieldCount()+3, pagingTotalCnt);
		this.pagingTotalCnt = pagingTotalCnt;
	}

	/**
	 * @return the rowState
	 */
	public String getRowState() {
		this.rowState = this.getValue(this.getProxy().getVoMeta().getFieldCount()+4);
		return rowState;
	}

	/**
	 * @param rowState the rowState to set
	 */
	public void setRowState(String rowState) {
		this.setValue(this.getProxy().getVoMeta().getFieldCount()+4, rowState);
		this.rowState = rowState;
	}
}