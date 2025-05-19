package com.sef.ide.voeditor.providers;

import org.eclipse.jface.viewers.CheckboxTableViewer;
import org.eclipse.jface.viewers.ColumnLabelProvider;
import org.eclipse.jface.viewers.TableViewerColumn;

import com.sef.ide.voeditor.tag.DialogGridProp;
import com.sef.ide.voeditor.vo.TableMeta;

/**
 * <pre>
 * 1.개요          : VO Editor 의 Meta Dialog View 헤더 및 Column 정의 (좌측 : 메타 조회)
 * 2.처리내용       : TableMeta VO 사용
 * </pre>
 * @ClassName     : TableMetaColumnLabelProvider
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
public class TableMetaColumnLabelProvider extends ColumnLabelProvider {

    private TableViewerColumn viewerColumn;
    private int index;
    private String[] TABLE_HEADER_NAME = DialogGridProp.TABLE_HEADER_NAME.getNameArr();
    private int[] TABLE_HEADER_WIDTH = DialogGridProp.TABLE_HEADER_WIDTH.getWidthArr();
    private String[] COLUMN_HEADER_NAME = DialogGridProp.COLUMN_HEADER_NAME.getNameArr();
    private int[] COLUMN_HEADERWIDTHE = DialogGridProp.COLUMN_HEADER_WIDTH.getWidthArr();
    
    private boolean type;
    
    public TableMetaColumnLabelProvider(TableViewerColumn viewerColumn, int index, boolean type) {
        this.viewerColumn = viewerColumn;
        this.index = index;
        this.type = type;
        setupColumnWidthAndEditor();
    }
    
    @Override
    public String getText(Object element) {
    	TableMeta rowData = (TableMeta) element;
        return getFieldValueByIndex(rowData, index);
    }

    private String getFieldValueByIndex(TableMeta rowData, int index) {
    	if(type) { // TABLE 검색시
    		switch (index) {
    		case 0: return "";
    		case 1: return rowData.getTableName();
    		case 2: return rowData.getTableDesc();
    		case 3: return rowData.getColumnName();
    		case 4: return rowData.getColumnDesc();
    		default: return null;
    		}    		
    	}
    	else {	// COLUMN 검색시
    		switch (index) {
    		case 0: return "";
    		case 1: return rowData.getColumnName();
    		case 2: return rowData.getColumnDesc();
    		case 3: return rowData.getColumnType();
    		case 4: return rowData.getColumnLength();
    		default: return null;
    		}
    	}
    }
    
    // 컬럼별 설정 (넓이와 편집 지원)
    private void setupColumnWidthAndEditor() {
    	if(type) { // TABLE 검색시
    		viewerColumn.getColumn().setText(TABLE_HEADER_NAME[index]);
    		viewerColumn.getColumn().setWidth(TABLE_HEADER_WIDTH[index]);
    		viewerColumn.getColumn().setResizable(true);
    		viewerColumn.getColumn().setMoveable(true);    		
    	}
    	else { // COLUMN 검색시
    		viewerColumn.getColumn().setText(COLUMN_HEADER_NAME[index]);
        	viewerColumn.getColumn().setWidth(COLUMN_HEADERWIDTHE[index]);
            viewerColumn.getColumn().setResizable(true);
            viewerColumn.getColumn().setMoveable(true);
    	}
    }
}