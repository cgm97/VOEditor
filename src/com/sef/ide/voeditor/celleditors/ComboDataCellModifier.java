package com.sef.ide.voeditor.celleditors;

import java.util.ArrayList;

import org.eclipse.jface.viewers.CellEditor;
import org.eclipse.jface.viewers.ColumnViewer;
import org.eclipse.jface.viewers.ComboBoxCellEditor;
import org.eclipse.jface.viewers.EditingSupport;
import org.eclipse.jface.viewers.TableViewer;
import org.eclipse.jface.viewers.TreeViewer;
import org.eclipse.jface.window.Window;
import org.eclipse.swt.SWT;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.ui.PlatformUI;

import com.sef.ide.voeditor.dialog.PrimitiveTypeSelectionDialog;
import com.sef.ide.voeditor.vo.FieldMeta;

/**
 * <pre>
 * 1.개요          : VO Editor Combo box Cell
 * 2.처리내용       : VO Editor 콤보박스 Cell 
 * </pre>
 * @ClassName     : ComboDataCellModifier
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
public class ComboDataCellModifier extends EditingSupport {
    private ComboBoxCellEditor cellEditor;

    public ComboDataCellModifier(Object viewer, String[] TYPE_NAME) {
        super((ColumnViewer)viewer);
        
        // 7. ComboBox에 표시할 항목 설정
        if(viewer instanceof TreeViewer) {
        	this.cellEditor = new ComboBoxCellEditor(((TreeViewer) viewer).getTree(), TYPE_NAME, SWT.READ_ONLY); 	
        }
        else {
        	this.cellEditor = new ComboBoxCellEditor(((TableViewer) viewer).getTable(), TYPE_NAME, SWT.READ_ONLY);        	
        }
    }

    @Override
    protected CellEditor getCellEditor(Object element) {
        return cellEditor;
    }

    @Override
    protected boolean canEdit(Object element) {
    	
    	if (element instanceof FieldMeta) {
            FieldMeta node = (FieldMeta) element;
            return node.isParent(); // 부모만 수정 가능
        }
        return false;

    }

    @Override
    protected Object getValue(Object element) {
    	FieldMeta rowData = (FieldMeta) element;
        String role = rowData.getFieldType();
        String[] items = cellEditor.getItems();
        for (int i = 0; i < items.length; i++) {

            if (items[i].equals(role)) {
                return i;
            }
        }
        return 0;  // 기본값
    }

    @Override
    protected void setValue(Object element, Object value) {
        if (value instanceof Integer) {
            int index = (Integer) value;
            String[] items = cellEditor.getItems();
            FieldMeta rowData = (FieldMeta) element;
            String role = rowData.getFieldType();
            
            // 기존값과 동일하지않을경우에먼 초기화
            if(!items[index].equals(role)) {
            	rowData.setRefClass("");          
            	rowData.setChildren(new ArrayList<FieldMeta>());
            }
            
            role = items[index];
            rowData.setFieldType(role);
            
            if(role.equals("Array")) {
            	rowData.setArray(true);
            	openPrimitiveTypeSelectionDialog(rowData);
            }
            else {
            	rowData.setArray(false);
            }

            getViewer().refresh(rowData, true); // 특정 노드(row)만 새로고침하여 자식이 보이도록 설정
        }
    }
    
    private void openPrimitiveTypeSelectionDialog(FieldMeta rowData) {
        // Implement your dialog for selecting primitive types
        Shell shell = PlatformUI.getWorkbench().getActiveWorkbenchWindow().getShell();
        PrimitiveTypeSelectionDialog dialog = new PrimitiveTypeSelectionDialog(shell);
        if (dialog.open() == Window.OK) {
            String selectedPrimitiveType = dialog.getSelectedType();
            rowData.setRefClass(selectedPrimitiveType);
            getViewer().update(rowData, null); // Refresh the viewer with the updated value
        }
    }
}
