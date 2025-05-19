package com.sef.ide.voeditor.dialog;

import org.eclipse.jface.dialogs.Dialog;
import org.eclipse.jface.dialogs.IDialogConstants;
import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.List;
import org.eclipse.swt.widgets.Shell;

import com.sef.ide.voeditor.messages.Message;
import com.sef.ide.voeditor.tag.EditorGridProp;

public class PrimitiveTypeSelectionDialog extends Dialog {
	private List typeList;
    private String selectedType;
    private static final String[] PRIMITIVE_TYPES = EditorGridProp.PRIMITIVE_TYPE.getDefaultArr();

    public PrimitiveTypeSelectionDialog(Shell newShell) {
        super(newShell);    
    }
    
    @Override
    protected void configureShell(Shell newShell) {
        super.configureShell(newShell);
        newShell.setText(Message.dialog_primitive_select);
        newShell.setSize(50, 240);  // 창의 크기 설정 (가로: 600, 세로: 400)
    }
    
    @Override
    protected void createButtonsForButtonBar(Composite parent) {
		this.createButton(parent, 1, IDialogConstants.CANCEL_LABEL, false);
	}
    
    @Override
    protected Composite createDialogArea(Composite parent) {
    	Composite container = (Composite) super.createDialogArea(parent);
        container.setLayout(new GridLayout(1, false));

        // Create a List widget
        typeList = new List(container, SWT.BORDER | SWT.SINGLE | SWT.FILL);
        typeList.setSize(100, 240);
        
        // Set items for the List
        typeList.setItems(PRIMITIVE_TYPES);

        // Set GridData to make the List fill the width of the dialog
        GridData gridData = new GridData(SWT.FILL, SWT.FILL, true, true);
        typeList.setLayoutData(gridData);

        // Add double-click listener
        typeList.addListener(SWT.MouseDoubleClick, e -> {
            int selectionIndex = typeList.getSelectionIndex();
            if (selectionIndex >= 0) {
                selectedType = PRIMITIVE_TYPES[selectionIndex];
                okPressed();  // 대화 상자 닫기
            }
        });

        return container;
    }

    public String getSelectedType() {
        return selectedType;
    }

    @Override
    protected void okPressed() {
        int selectionIndex = typeList.getSelectionIndex();
        if (selectionIndex >= 0) {
            selectedType = PRIMITIVE_TYPES[selectionIndex];
        }
        super.okPressed();
    }
}
