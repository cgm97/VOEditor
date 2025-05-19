package com.sef.ide.voeditor.editor.viewer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.jface.viewers.CellEditor;
import org.eclipse.jface.viewers.EditingSupport;
import org.eclipse.jface.viewers.IStructuredSelection;
import org.eclipse.jface.viewers.ITreeSelection;
import org.eclipse.jface.viewers.TextCellEditor;
import org.eclipse.jface.viewers.TreeViewer;
import org.eclipse.jface.viewers.TreeViewerColumn;
import org.eclipse.jface.viewers.ViewerCell;
import org.eclipse.jface.window.Window;
import org.eclipse.swt.SWT;
import org.eclipse.swt.dnd.Clipboard;
import org.eclipse.swt.dnd.DND;
import org.eclipse.swt.dnd.DragSource;
import org.eclipse.swt.dnd.DragSourceAdapter;
import org.eclipse.swt.dnd.DragSourceEvent;
import org.eclipse.swt.dnd.DropTarget;
import org.eclipse.swt.dnd.DropTargetAdapter;
import org.eclipse.swt.dnd.DropTargetEvent;
import org.eclipse.swt.dnd.TextTransfer;
import org.eclipse.swt.dnd.Transfer;
import org.eclipse.swt.events.FocusEvent;
import org.eclipse.swt.events.FocusListener;
import org.eclipse.swt.events.ModifyEvent;
import org.eclipse.swt.events.ModifyListener;
import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Menu;
import org.eclipse.swt.widgets.MenuItem;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Text;
import org.eclipse.swt.widgets.Tree;
import org.eclipse.swt.widgets.TreeColumn;

import com.sef.ide.voeditor.celleditors.tree.RowDataTreeCellModifier;
import com.sef.ide.voeditor.dialog.ImportMetaDialog;
import com.sef.ide.voeditor.editor.ViewerInterface;
import com.sef.ide.voeditor.messages.Message;
import com.sef.ide.voeditor.providers.tree.FieldMetaColumnTreeLabelProvider;
import com.sef.ide.voeditor.providers.tree.FieldMetaTreeContentProvider;
import com.sef.ide.voeditor.tag.EditorGridProp;
import com.sef.ide.voeditor.util.BtnEventUtil;
import com.sef.ide.voeditor.util.StringUtil;
import com.sef.ide.voeditor.vo.ColumnMeta;
import com.sef.ide.voeditor.vo.FieldMeta;
import com.sef.ide.voeditor.vo.FileInfo;

public class CustomTreeViewer implements ViewerInterface {

	private TreeViewer treeViewer;
	private List<FieldMeta> rowDataList = new ArrayList<FieldMeta>();
	private FileInfo fileInfo;
    private BtnEventUtil btnEventUtil;
    private String[] HEADER_NAME = EditorGridProp.HEADER_NAME.getDefaultArr();
    private Shell shell;
    private boolean isDirty = false;
	
    public CustomTreeViewer(Shell shell){
    	this.shell =  shell;
    	
    	btnEventUtil = new BtnEventUtil(shell);
    }
    
    public void createViewer(Composite parent) {
//        treeViewer = new TreeViewer(parent, SWT.BORDER | SWT.FULL_SELECTION);
//        treeViewer.getTree().setHeaderVisible(true);
//        treeViewer.getTree().setLinesVisible(true);
        
   	 	// 1. 상단 설명 구간
        Composite topSection = new Composite(parent, SWT.BORDER);
        topSection.setLayout(new GridLayout(4, false));
        topSection.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));

        Label descriptionLabel = new Label(topSection, SWT.NONE);
        descriptionLabel.setText(Message.editor_class_name);
        Text clsName = new Text(topSection, SWT.BORDER);
        clsName.setText(StringUtil.nvl(fileInfo.getClassNameEn()));
        clsName.setEnabled(false);
        clsName.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));

        Label descriptionLabe2 = new Label(topSection, SWT.NONE);
        descriptionLabe2.setText(Message.editor_ko_class_name);
        Text clsKorName = new Text(topSection, SWT.BORDER);
        clsKorName.setText(StringUtil.nvl(fileInfo.getClassNameKo()));
        clsKorName.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));
        clsKorName.addModifyListener(new ModifyListener() {
            @Override
            public void modifyText(ModifyEvent e) {
                String newText = clsKorName.getText();
                fileInfo.setClassNameKo(newText);
            }
        });

        Label descriptionLabe3 = new Label(topSection, SWT.NONE);
        descriptionLabe3.setText(Message.editor_pakage_name);
        Text packageName = new Text(topSection, SWT.BORDER);
        packageName.setText(StringUtil.nvl(fileInfo.getPackageName()));
        packageName.setEnabled(false);
        packageName.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));

        Label descriptionLabe4 = new Label(topSection, SWT.NONE);
        descriptionLabe4.setText(Message.editor_author);
        Text author = new Text(topSection, SWT.BORDER);
        author.setText(StringUtil.nvl(fileInfo.getAuthor()));
        author.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));
        author.addModifyListener(new ModifyListener() {
            @Override
            public void modifyText(ModifyEvent e) {
                String newText = author.getText();
                fileInfo.setAuthor(newText);
            }
        });

        Label descriptionLabe5 = new Label(topSection, SWT.NONE);
        descriptionLabe5.setText(Message.editor_description);
        Text description = new Text(topSection, SWT.MULTI | SWT.BORDER | SWT.V_SCROLL | SWT.H_SCROLL);
        description.setText(StringUtil.nvl(fileInfo.getDescription()));
        GridData gridData = new GridData(SWT.FILL, SWT.CENTER, true, false);
        gridData.horizontalSpan = 3;
        gridData.heightHint = 100;
        description.setLayoutData(gridData);
        description.addModifyListener(new ModifyListener() {
            @Override
            public void modifyText(ModifyEvent e) {
                String newText = description.getText();
                fileInfo.setDescription(newText);
            }
        });

        // 2. 중간 버튼 구간
        Composite middleSection = new Composite(parent, SWT.BORDER);
        middleSection.setLayout(new GridLayout(4, false));  // 3개의 버튼을 수평으로 배치
        middleSection.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));

        // VO class Genernate
        Button saveBtn = new Button(middleSection, SWT.PUSH);
        saveBtn.setText(Message.editor_btn_save);
        saveBtn.addListener(SWT.Selection, e -> {
        	try {
				btnEventUtil.genernateFile(rowDataList, fileInfo);
			} catch (Exception e1) {
				MessageDialog.openInformation(
						shell,
						Message.editor_btn_save_err,
						e1.toString());
			}
        });

        // Clear
        Button clearBtn = new Button(middleSection, SWT.PUSH);
        clearBtn.setText(Message.editor_btn_clear);
        clearBtn.addListener(SWT.Selection, e -> {
        	try {
				btnEventUtil.clear(treeViewer, rowDataList);
			} catch (Exception e1) {
				MessageDialog.openInformation(
						shell,
						Message.editor_btn_clear_err,
						e1.toString());
			}
        });

        // Meta Import
        Button importDbBtn = new Button(middleSection, SWT.PUSH);
        importDbBtn.setText(Message.editor_btn_Meta);
        importDbBtn.addListener(SWT.Selection, e -> {
        	ImportMetaDialog importDBDialog = new ImportMetaDialog(parent.getShell(), rowDataList);
        	
        	if(importDBDialog.open() == Window.OK) {
        		List<ColumnMeta> selectedData = importDBDialog.getResultData();
        		
        		btnEventUtil.setMetaData(treeViewer,rowDataList ,selectedData);
        	}

        });

        // Export Excel
        Button excelDownBtn = new Button(middleSection, SWT.PUSH);
        excelDownBtn.setText(Message.editor_btn_Excel);
        excelDownBtn.addListener(SWT.Selection, e -> {	
        	btnEventUtil.makeExcel(fileInfo.getClassNameEn(), rowDataList);
        });
        
        // 3. 하단 그리드 테이블 구간
        Composite bottomSection = new Composite(parent, SWT.BORDER);
        bottomSection.setLayout(new GridLayout(1, false));
        bottomSection.setLayoutData( new GridData(SWT.FILL, SWT.FILL, true, true)); // 하단을 남은 공간 모두 채우기
        
        // 테이블 뷰어 생성
        treeViewer = new TreeViewer(bottomSection, SWT.MULTI | SWT.BORDER | SWT.FULL_SELECTION | SWT.H_SCROLL | SWT.V_SCROLL);
        Tree table = treeViewer.getTree();
        table.setHeaderVisible(true);
        table.setLinesVisible(true);

        GridData tableSize = new GridData(SWT.FILL, SWT.FILL, true, true);
        tableSize.widthHint = 400;
        tableSize.heightHint = 400; // 높이 고정
        table.setLayoutData(tableSize);

        // 열 생성
        for(int i=0; i<HEADER_NAME.length; i++) {
        	createTableViewerColumn(HEADER_NAME[i], 100, i);
        }

        // ContentProvider와 LabelProvider 설정
        treeViewer.setContentProvider(new FieldMetaTreeContentProvider());
        
        // 셀 에디터 설정
        CellEditor[] cellEditors = new CellEditor[HEADER_NAME.length];
        for(int i=0; i<HEADER_NAME.length; i++) {
        	TextCellEditor textCellEditor = new TextCellEditor(treeViewer.getTree());
        	
        	cellEditors[i] = textCellEditor;
        }

        treeViewer.setCellEditors(cellEditors);

        // 편집 가능한 컬럼 설정
        treeViewer.setColumnProperties(HEADER_NAME);
        treeViewer.setCellModifier(new RowDataTreeCellModifier(treeViewer));

        
        // 우클릭 메뉴 생성
        Menu menu = new Menu(treeViewer.getTree());
        treeViewer.getTree().setMenu(menu);

        // "Add Row" 메뉴 아이템 추가
        MenuItem addRowItem = new MenuItem(menu, SWT.PUSH);
        addRowItem.setText(Message.btn_add);
        addRowItem.addListener(SWT.Selection, e -> {
            // 새로운 행 추가
            ITreeSelection selection = treeViewer.getStructuredSelection();
            int index = -1;

            if (!selection.isEmpty()) {
            	FieldMeta selectedModel = (FieldMeta) selection.getFirstElement();
                index = rowDataList.indexOf(selectedModel);  // 선택된 행의 인덱스 가져오기
            }

            // 선택된 행 바로 아래에 새 행 삽입
            if (index != -1) {
            	addNewRow(index);
            } else {
                // 선택된 행이 없을 경우, 맨 끝에 새 행 추가
            	addNewRow();
            }
            treeViewer.refresh();  // 테이블 갱신
        });

        // "Delete Row" 메뉴 아이템 추가
        MenuItem deleteRowItem = new MenuItem(menu, SWT.PUSH);
        deleteRowItem.setText(Message.btn_delete);
        deleteRowItem.addListener(SWT.Selection, e -> {
        	
            // 선택된 행 삭제
        	ITreeSelection selection = treeViewer.getStructuredSelection();
            Iterator<?> iterator = selection.iterator();
            if (!selection.isEmpty()) {
            	// 선택된 항목 삭제
                while (iterator.hasNext()) {
                    Object selectedItem = iterator.next();
                    rowDataList.remove(selectedItem); // 데이터 리스트에서 항목 삭제
                }
            	endNewRow();
            }
        });

        // 드래그 지원 추가
        // Drag Source 설정
        DragSource dragSource = new DragSource(treeViewer.getTree(), DND.DROP_MOVE);
        dragSource.setTransfer(new Transfer[] { TextTransfer.getInstance() });

        dragSource.addDragListener(new DragSourceAdapter() {
            @Override
            public void dragSetData(DragSourceEvent event) {
                IStructuredSelection selection = treeViewer.getStructuredSelection();
                FieldMeta selectedItem = (FieldMeta) selection.getFirstElement();
                event.data = selectedItem.getFieldEnc();
            }
        });

        // Drop Target 설정
        DropTarget dropTarget = new DropTarget(treeViewer.getTree(), DND.DROP_MOVE);
        dropTarget.setTransfer(new Transfer[] { TextTransfer.getInstance() });

        dropTarget.addDropListener(new DropTargetAdapter() {
            @Override
            public void drop(DropTargetEvent event) {
                if (event.data == null) {
                    event.detail = DND.DROP_NONE;
                    return;
                }

                String droppedItem = (String) event.data;
                Point point = treeViewer.getTree().toControl(new Point(event.x, event.y));
                ViewerCell cell = treeViewer.getCell(point);
                if (cell != null) {
                	FieldMeta targetPerson = (FieldMeta) cell.getElement();
                	FieldMeta draggedPerson = rowDataList.stream()
                            .filter(data -> data.getFieldEnc().equals(droppedItem))
                            .findFirst().orElse(null);

                    if (draggedPerson != null && targetPerson != null) {
                        int draggedIndex = rowDataList.indexOf(draggedPerson);
                        int targetIndex = rowDataList.indexOf(targetPerson);

                        if (draggedIndex != targetIndex) {
                            // 드래그한 아이템과 타겟 아이템 위치 변경
                            Collections.swap(rowDataList, draggedIndex, targetIndex);
                            treeViewer.refresh();  // 테이블 업데이트
                        }
                    }
                }
            }
        });
        
        // 붙여넣기 기능을 추가할 키보드 이벤트 리스너
        parent.getShell().getDisplay().addFilter(SWT.KeyDown, event -> {
            if ((event.stateMask & SWT.CTRL) != 0 && event.keyCode == 'v') {
                // Ctrl + V가 눌렸을 때, 붙여넣기 작업 수행
                handlePasteAction();
            }
        });
    }

    private void createTableViewerColumn(String title, int width, int index) {
        TreeViewerColumn viewerColumn = new TreeViewerColumn(treeViewer, SWT.NONE);
        TreeColumn column = viewerColumn.getColumn();
        column.setText(title);
        column.setWidth(width);
        column.setResizable(true);
        column.setMoveable(true);

        viewerColumn.setLabelProvider(new FieldMetaColumnTreeLabelProvider(treeViewer, viewerColumn, index));
    }
    
    public void setInput(Object input) {
    	rowDataList = (List<FieldMeta>)input;
        treeViewer.setInput(input);
    }

    @Override
	public void setFileInfo(FileInfo fileInfo) {
		this.fileInfo = fileInfo;
	}
    
    public void refresh() {
        treeViewer.refresh();
    }

    @Override
    public void setEditingSupport(EditingSupport editingSupport) {
        for (TreeColumn column : treeViewer.getTree().getColumns()) {
            TreeViewerColumn viewerColumn = new TreeViewerColumn(treeViewer, column);
            viewerColumn.setEditingSupport(editingSupport);
        }
    }
    
    @Override
	public void setFocus() {
    	treeViewer.getTree().setFocus();
	}
    
    @Override
	public boolean isDirty() {
		// TODO Auto-generated method stub
		return isDirty;
	}

	@Override
	public void setDirty(boolean type) {
		isDirty = type;
	}
	
	private void addNewRow() {
        rowDataList.add(new FieldMeta("","","0","String","","0","","",false, true, new ArrayList<FieldMeta>()));  // 빈 행 추가
        endNewRow();
    }

    private void addNewRow(int index) {
        rowDataList.add(index+1, new FieldMeta("","","0","String","","0","","",false, true, new ArrayList<FieldMeta>()));  // 빈 행 추가
        endNewRow();
    }

    private void endNewRow() {
    	 treeViewer.refresh();
    }
    
    /**
     * 붙여넣기 handler
     */
    private void handlePasteAction() {
    	// Display를 통해 Clipboard 객체를 생성
        Clipboard clipboard = new Clipboard(shell.getDisplay());
        
        try {
            // 클립보드에서 텍스트 데이터를 가져옴
            String clipboardText = (String) clipboard.getContents(TextTransfer.getInstance());
            
            if (clipboardText != null && !clipboardText.isEmpty()) {
                // 엑셀 데이터는 탭('\t')으로 열이 구분되고 줄바꿈('\n')으로 행이 구분됨
                String[] rows = clipboardText.split("\n");
                
                for (String row : rows) {
                    String[] columns = row.split("\t");
                    
                    // 컬럼 수가 맞는지 체크하고, 맞으면 FieldMeta 객체로 변환하여 리스트에 추가
                    if (columns.length >= HEADER_NAME.length) {
                        FieldMeta newRow = new FieldMeta();
                        newRow.setFieldEnc(columns[0]);             // 필드 영문명       
                        newRow.setFieldKor(columns[1]);             // 필드 한글명       
                        newRow.setFieldType(columns[2]);            // 필드 타입        
                        newRow.setRefClass(columns[3]);			  	// 참조자료형            
                        newRow.setFieldLen(columns[4]);             // 데이터길이        
                        newRow.setFieldScale(columns[5]);           // 소수점길이    
                        newRow.setFieldDesc(columns[6]);            // 설명
                        newRow.setFieldInitValue(columns[7]);       // 초기값   
                        newRow.setParent(true);
                        rowDataList.add(newRow);                      
                    }
                }

                // 테이블 갱신
                treeViewer.refresh();
//                setDirty(true);  // 변경 플래그 설정
            }
        } finally {
            // Clipboard 객체를 반드시 해제해야 함
            clipboard.dispose();
        }
    }
}
