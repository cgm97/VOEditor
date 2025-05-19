package com.sef.ide.voeditor.providers.tree;

import java.util.List;

import org.eclipse.jface.viewers.ITreeContentProvider;
import org.eclipse.jface.viewers.Viewer;

import com.sef.ide.voeditor.vo.FieldMeta;

public class FieldMetaTreeContentProvider implements ITreeContentProvider {

	private static final int MAX_DEPTH = 10; // 1Depth까지만 표시
	
    @Override
    public Object[] getElements(Object inputElement) {
    	try {
            if (inputElement instanceof List<?>) {
                return ((List<?>) inputElement).toArray();
            }
        } catch (Exception e) {
            e.printStackTrace(); // 디버깅용 로그 출력
        }
        return new Object[0];
    }

    @Override
    public Object[] getChildren(Object parentElement) {
        if (parentElement instanceof FieldMeta) {
            FieldMeta fieldMeta = (FieldMeta) parentElement;
//            int depth = getNodeDepth(fieldMeta);
//            if (depth < MAX_DEPTH) {
                return fieldMeta.getChildren().toArray();
//            }
        }
        return new Object[0];
    }

    @Override
    public Object getParent(Object element) {

        return null;
    }

    @Override
    public boolean hasChildren(Object element) {
        if (element instanceof FieldMeta) {
            FieldMeta fieldMeta = (FieldMeta) element;
//            int depth = getNodeDepth(fieldMeta);
            return !fieldMeta.getChildren().isEmpty();
        }
        return false;
    }
    
//    // 노드의 깊이를 계산하는 메서드
//    private int getNodeDepth(FieldMeta node) {
//        int depth = 0;
//        FieldMeta current = node;
//        while (current.isParent()) {
//            depth++;
//        }
//        return depth;
//    }
    
    @Override
    public void dispose() {}

    @Override
    public void inputChanged(Viewer viewer, Object oldInput, Object newInput) {}
}