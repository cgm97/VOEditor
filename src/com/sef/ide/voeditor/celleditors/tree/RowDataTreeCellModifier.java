package com.sef.ide.voeditor.celleditors.tree;

import org.eclipse.jface.viewers.ICellModifier;
import org.eclipse.jface.viewers.TreeViewer;
import org.eclipse.swt.widgets.Item;

import com.sef.ide.voeditor.tag.EditorGridProp;
import com.sef.ide.voeditor.util.StringUtil;
import com.sef.ide.voeditor.vo.FieldMeta;

/**
 * <pre>
 * 1.개요          : VO Editor inputBox Cell
 * 2.처리내용       : VO Editor 입력박스 Cell 
 * </pre>
 * @ClassName     : RowDataCellModifier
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
public class RowDataTreeCellModifier implements ICellModifier {
	private final TreeViewer viewer;

    public RowDataTreeCellModifier(TreeViewer viewer) {
        this.viewer = viewer;
    }

    @Override
    public boolean canModify(Object element, String property) {
    	if (element instanceof FieldMeta) {
            FieldMeta node = (FieldMeta) element;
            
            // 자식이 있으면 데이터길이는 자식들의 길이 자동계산 - 수정불가
            if(EditorGridProp.HEADER_NAME.getDefaultArr()[4].equals(property)) {
            	if(node.getChildren().size() > 0) {
            		return false;
            	}
            }
            return node.isParent(); // 부모만 수정 가능
        }
        return false;
    }
    
//    HEADER_NAME(new String[]{"영문명","한글명","타입","참조자료형","데이터길이","소수점길이","설명","초기값"}),
    @Override
    public Object getValue(Object element, String property) {
    	FieldMeta row = (FieldMeta) element;

        if (EditorGridProp.HEADER_NAME.getDefaultArr()[0].equals(property)) {
            return row.getFieldEnc();
        } else if (EditorGridProp.HEADER_NAME.getDefaultArr()[1].equals(property)) {
            return row.getFieldKor();
        } else if(EditorGridProp.HEADER_NAME.getDefaultArr()[4].equals(property)) {
        	return row.getFieldLen();
        } else if(EditorGridProp.HEADER_NAME.getDefaultArr()[5].equals(property)) {
        	return row.getFieldScale();
        } else if(EditorGridProp.HEADER_NAME.getDefaultArr()[6].equals(property)) {
        	return row.getFieldDesc();
        } else if(EditorGridProp.HEADER_NAME.getDefaultArr()[7].equals(property)) {
        	return row.getFieldInitValue();
        } 
        return null;
    }

    @Override
    public void modify(Object element, String property, Object value) {
        Item item = (Item) element;
        FieldMeta row = (FieldMeta) item.getData();

        if (EditorGridProp.HEADER_NAME.getDefaultArr()[0].equals(property)) { // 영문
            row.setFieldEnc((String)value);
        } else if (EditorGridProp.HEADER_NAME.getDefaultArr()[1].equals(property)) { // 한글
            row.setFieldKor((String)value);
        } else if(EditorGridProp.HEADER_NAME.getDefaultArr()[4].equals(property)) { // 데이터길이
        	if (value instanceof String && ((String) value).matches("\\d*")) { // 숫자만 포함하는지 확인
        		row.setFieldLen(StringUtil.formatToNumericString((String) value));        		
        	}
        } else if(EditorGridProp.HEADER_NAME.getDefaultArr()[5].equals(property)) { // 소수점길이
        	if (value instanceof String && ((String) value).matches("\\d*")) { // 숫자만 포함하는지 확인        		
        		row.setFieldScale(StringUtil.formatToNumericString((String) value));  
        	}
        } else if(EditorGridProp.HEADER_NAME.getDefaultArr()[6].equals(property)) { // 설명
        	row.setFieldDesc((String) value);
        } else if(EditorGridProp.HEADER_NAME.getDefaultArr()[7].equals(property)) { // 초기값
        	row.setFieldInitValue((String) value);
        } 
        viewer.refresh(row, true); // 특정 노드(row)만 새로고침하여 자식이 보이도록 설정
    }

}
