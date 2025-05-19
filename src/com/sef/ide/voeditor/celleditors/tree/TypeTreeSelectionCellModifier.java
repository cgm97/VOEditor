package com.sef.ide.voeditor.celleditors.tree;

import java.util.ArrayList;

import org.eclipse.jdt.core.IType;
import org.eclipse.jdt.core.JavaModelException;
import org.eclipse.jdt.core.search.SearchEngine;
import org.eclipse.jdt.ui.JavaUI;
import org.eclipse.jface.dialogs.ProgressMonitorDialog;
import org.eclipse.jface.viewers.CellEditor;
import org.eclipse.jface.viewers.DialogCellEditor;
import org.eclipse.jface.viewers.EditingSupport;
import org.eclipse.jface.viewers.TreeViewer;
import org.eclipse.swt.widgets.Control;
import org.eclipse.swt.widgets.List;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.ui.PlatformUI;
import org.eclipse.ui.dialogs.SelectionDialog;

import com.sef.ide.voeditor.messages.Message;
import com.sef.ide.voeditor.util.StringUtil;
import com.sef.ide.voeditor.util.VoUtil;
import com.sef.ide.voeditor.vo.FieldMeta;

/**
 * <pre>
 * 1.개요          : VO Editor RefClass 선택(type) Cell
 * 2.처리내용       : VO Editor SelectType Cell 
 * </pre>
 * @ClassName     : TypeSelectionCellModifier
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
public class TypeTreeSelectionCellModifier extends EditingSupport {

    private final TreeViewer viewer;

    public TypeTreeSelectionCellModifier(TreeViewer viewer) {
        super(viewer);
        this.viewer = viewer;
    }

    @Override
    protected CellEditor getCellEditor(Object element) {
        return new DialogCellEditor(viewer.getTree()) {
            @Override
            protected Object openDialogBox(Control cellEditorWindow) {
            	 // 사용자 정의 다이얼로그 생성
            	Shell shell = PlatformUI.getWorkbench().getDisplay().getActiveShell();

				try {
					SelectionDialog selectionDialog = JavaUI.createTypeDialog(shell, new ProgressMonitorDialog(shell),
							SearchEngine.createWorkspaceScope(), 256, false);
					selectionDialog.setTitle(Message.dialog_type_select_title);
					selectionDialog.setMessage(Message.dialog_type_select_msg);
					selectionDialog.setHelpAvailable(false);
					
					 if (selectionDialog.open() == 1) {
	                    return null; // 입력한 값을 반환
		             }
					 else {
						 Object[] types = selectionDialog.getResult();
						 IType resultType = (IType) types[0];
						 String result = resultType.getFullyQualifiedName();
						 
						 if(StringUtil.matchVoName(result)) {
							 
							 ArrayList<FieldMeta> childList = VoUtil.getFieldMetaList(VoUtil.getCompilationUnit(resultType, result), 1);
							 
							 // element의 FieldMeta에 선택한 값 설정
							 if (element instanceof FieldMeta) {
								 FieldMeta fieldMeta = (FieldMeta) element;
								 fieldMeta.setFieldLen(VoUtil.calculateVoLength(childList));
								 fieldMeta.setChildren(childList);
							 }
						 }
						 else {
							// element의 FieldMeta에 선택한 값 설정
							 if (element instanceof FieldMeta) {
								 FieldMeta fieldMeta = (FieldMeta) element;
								 fieldMeta.setFieldLen("0");
								 fieldMeta.setChildren(new ArrayList<FieldMeta>());
							 }
						 }
			                
						 return result;
					 }
				} catch (JavaModelException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
               
                return null;
            }
        };
    }

    @Override
    protected boolean canEdit(Object element) {
    	FieldMeta rowData = (FieldMeta) element;
    	
    	if (element instanceof FieldMeta) {
            FieldMeta node = (FieldMeta) element;
            
            if(node.isParent()) {
            	return "List".equals(rowData.getFieldType()) || "VO".equals(rowData.getFieldType());
            }
        }
        return false;
    }

    @Override
    protected Object getValue(Object element) {
    	FieldMeta row = (FieldMeta) element;
        return row.getRefClass();
    }

    @Override
    protected void setValue(Object element, Object value) {
        if (value instanceof String) {
        	FieldMeta row = (FieldMeta) element;
        	row.setRefClass((String) value);
        		    	
//            viewer.update(element, null);  // 업데이트하여 변경 사항 반영
        	viewer.refresh(row, true); // 특정 노드(row)만 새로고침하여 자식이 보이도록 설정
        }
    }
}
