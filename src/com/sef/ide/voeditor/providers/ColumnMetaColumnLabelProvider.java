package com.sef.ide.voeditor.providers;

import org.eclipse.jface.viewers.CheckboxTableViewer;
import org.eclipse.jface.viewers.ColumnLabelProvider;
import org.eclipse.jface.viewers.TableViewerColumn;

import com.sef.ide.voeditor.tag.DialogGridProp;
import com.sef.ide.voeditor.vo.ColumnMeta;

/**
 * <pre>
 * 1.개요          : VO Editor 의 Meta Dialog View 헤더 및 Column 정의 (우측 : 메타 선택)
 * 2.처리내용       : ColumnMeta VO 사용
 * </pre>
 * @ClassName     : ColumnMetaColumnLabelProvider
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
public class ColumnMetaColumnLabelProvider extends ColumnLabelProvider {

    private TableViewerColumn viewerColumn;
    private int index;
    private String[] META_HEADER_NAME = DialogGridProp.META_HEADER_NAME.getNameArr();
    private int[] META_HEADER_WIDTH = DialogGridProp.META_HEADER_WIDTH.getWidthArr();

    public ColumnMetaColumnLabelProvider(TableViewerColumn viewerColumn, int index) {
        this.viewerColumn = viewerColumn;
        this.index = index;
        setupColumnWidthAndEditor();
    }
    
    @Override
    public String getText(Object element) {
    	ColumnMeta rowData = (ColumnMeta) element;
        return getFieldValueByIndex(rowData, index);
    }

    private String getFieldValueByIndex(ColumnMeta rowData, int index) {

    	switch (index) {
	        case 0: return "";
	        case 1: return rowData.getColumnName();
	        case 2: return rowData.getColumnDesc();
	        case 3: return rowData.getColumnType();
	        case 4: return String.valueOf(rowData.getColumnLength());
	        case 5: return String.valueOf(rowData.getColumnScale());
	//        case 5: return rowData.getColumnPk();
	//        case 6: return rowData.getColumnInitValue();
	//        case 7: return rowData.getColumnDesc();
	        case 6: return rowData.getColumnInitValue();
	        case 7: return rowData.getColumnDesc();
	        default: return null; 
	    }
    }
    
    // 컬럼별 설정 (넓이와 편집 지원)
    private void setupColumnWidthAndEditor() {
    	viewerColumn.getColumn().setText(META_HEADER_NAME[index]);
    	viewerColumn.getColumn().setWidth(META_HEADER_WIDTH[index]);
        viewerColumn.getColumn().setResizable(true);
        viewerColumn.getColumn().setMoveable(true);
    }
}