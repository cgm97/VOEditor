package com.sef.ide.voeditor.editor;

import org.eclipse.jface.viewers.EditingSupport;
import org.eclipse.swt.widgets.Composite;

import com.sef.ide.voeditor.vo.FileInfo;

public interface ViewerInterface {
    void createViewer(Composite parent);
    void setInput(Object input);
    void setFileInfo(FileInfo fileInfo);
    void refresh();
    void setEditingSupport(EditingSupport editingSupport);
    void setFocus();
    boolean isDirty();
    void setDirty(boolean type);
}
