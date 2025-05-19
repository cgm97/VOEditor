package com.sef.ide.voeditor.providers;

import org.eclipse.jface.viewers.ColumnLabelProvider;
import org.eclipse.jface.viewers.TableViewer;
import org.eclipse.jface.viewers.TableViewerColumn;

import com.sef.ide.voeditor.celleditors.ComboDataCellModifier;
import com.sef.ide.voeditor.celleditors.TypeSelectionCellModifier;
import com.sef.ide.voeditor.tag.EditorGridProp;
import com.sef.ide.voeditor.vo.FieldMeta;

/**
 * <pre>
 * 1.개요          : VO Editor View 헤더 및 Column 정의
 * 2.처리내용       : FieldMeta VO 사용
 * </pre>
 * @ClassName     : FieldMetaColumnLabelProvider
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
public class FieldMetaColumnLabelProvider extends ColumnLabelProvider {

    private TableViewer tableViewer;
    private TableViewerColumn viewerColumn;
    private int index;
    private String[] TYPE_NAME = EditorGridProp.TYPE_NAME.getDefaultArr();
    
    public FieldMetaColumnLabelProvider(int index) {
    	this.index = index;
    }
    
    public FieldMetaColumnLabelProvider(TableViewer tableViewer, TableViewerColumn viewerColumn, int index) {
        this.tableViewer = tableViewer;
        this.viewerColumn = viewerColumn;
        this.index = index;    
        setupColumnWidthAndEditor();
    }
    
    @Override
    public String getText(Object element) {
        FieldMeta rowData = (FieldMeta) element;
        return getFieldValueByIndex(rowData, index);
    }

    private String getFieldValueByIndex(FieldMeta rowData, int index) {
        switch (index) {
            case 0: return rowData.getFieldEnc();   // 영문명 열 데이터
            case 1: return rowData.getFieldKor();   // 한글명 열 데이터
            case 2: return rowData.getFieldType();  // 타입 열 데이터
            case 3: return rowData.getRefClass();   // 참조자료형 열 데이터
            case 4: return String.valueOf(rowData.getFieldLen());   // 데이터길이 열 데이터
            case 5: return String.valueOf(rowData.getFieldScale()); // 소수점길이 열 데이터
            case 6: return rowData.getFieldDesc();  // 설명 열 데이터
            case 7: return rowData.getFieldInitValue(); // 초기값 열 데이터
            default: return "";  // 예외 처리
        }
    }
    
    // 컬럼별 설정 (넓이와 편집 지원)
    private void setupColumnWidthAndEditor() {
        switch (index) {
            case 0: case 1: case 6:
                viewerColumn.getColumn().setWidth(150);
                break;
            case 2:
                viewerColumn.getColumn().setWidth(100);
                viewerColumn.setEditingSupport(new ComboDataCellModifier(tableViewer, TYPE_NAME));
                break;
            case 3:
                viewerColumn.getColumn().setWidth(200);
                viewerColumn.setEditingSupport(new TypeSelectionCellModifier(tableViewer));
                break;
            case 4: case 5:
                viewerColumn.getColumn().setWidth(80);
                break;
            case 7:
                viewerColumn.getColumn().setWidth(100);
                break;
            default:
                break;
        }
        viewerColumn.getColumn().setResizable(true);
        viewerColumn.getColumn().setMoveable(true);
    }
}