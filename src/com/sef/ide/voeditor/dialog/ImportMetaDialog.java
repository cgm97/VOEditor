package com.sef.ide.voeditor.dialog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.eclipse.jface.dialogs.Dialog;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.jface.viewers.ArrayContentProvider;
import org.eclipse.jface.viewers.CheckboxTableViewer;
import org.eclipse.jface.viewers.IStructuredSelection;
import org.eclipse.jface.viewers.TableViewer;
import org.eclipse.jface.viewers.TableViewerColumn;
import org.eclipse.jface.viewers.ViewerCell;
import org.eclipse.swt.SWT;
import org.eclipse.swt.custom.StackLayout;
import org.eclipse.swt.dnd.DND;
import org.eclipse.swt.dnd.DragSource;
import org.eclipse.swt.dnd.DragSourceAdapter;
import org.eclipse.swt.dnd.DragSourceEvent;
import org.eclipse.swt.dnd.DropTarget;
import org.eclipse.swt.dnd.DropTargetAdapter;
import org.eclipse.swt.dnd.DropTargetEvent;
import org.eclipse.swt.dnd.TextTransfer;
import org.eclipse.swt.dnd.Transfer;
import org.eclipse.swt.events.KeyAdapter;
import org.eclipse.swt.events.KeyEvent;
import org.eclipse.swt.events.MouseAdapter;
import org.eclipse.swt.events.MouseEvent;
import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Combo;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Control;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Event;
import org.eclipse.swt.widgets.Group;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Table;
import org.eclipse.swt.widgets.TableColumn;
import org.eclipse.swt.widgets.TableItem;
import org.eclipse.swt.widgets.Text;

import com.sef.ide.voeditor.messages.Message;
import com.sef.ide.voeditor.providers.ColumnMetaColumnLabelProvider;
import com.sef.ide.voeditor.providers.TableMetaColumnLabelProvider;
import com.sef.ide.voeditor.tag.DialogGridProp;
import com.sef.ide.voeditor.util.RPMConnection;
import com.sef.ide.voeditor.util.StringUtil;
import com.sef.ide.voeditor.util.VoUtil;
import com.sef.ide.voeditor.vo.ColumnMeta;
import com.sef.ide.voeditor.vo.FieldMeta;
import com.sef.ide.voeditor.vo.TableMeta;

/**
 * <pre>
 * 1.개요          : VO Editor 의 Meta Dialog View
 * 2.처리내용       : DB에서 Meta 정보 조회 및 선택하는 View
 * </pre>
 * @ClassName     : ImportMetaDialog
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
public class ImportMetaDialog extends Dialog {

	private List<TableMeta> metaDataList = new ArrayList<TableMeta>();
	private List<ColumnMeta> selectDataList = new ArrayList<ColumnMeta>();    
    private CheckboxTableViewer leftTableViewerTb; // TABLE 검색시
    private CheckboxTableViewer leftTableViewerCol; // COLUMN 검색시
    private CheckboxTableViewer leftTableViewer;
    private CheckboxTableViewer rightTableViewer;
    private boolean leftAllChecked = false; // 전체 선택 여부 상태를 저장하는 변수   
    private boolean rightAllChecked = false; // 전체 선택 여부 상태를 저장하는 변수
    
    public ImportMetaDialog(Shell parentShell, List<FieldMeta> rowDataList) {
    	super(parentShell);
    	
    	// Editor 에서 Dialog 로 데이터 이동
		for(FieldMeta fm : rowDataList) {
					
			ColumnMeta cm = new ColumnMeta();
			
			cm.setColumnName(fm.getFieldEnc());
			cm.setColumnDesc(fm.getFieldKor());
			cm.setColumnType(fm.getFieldType());
			cm.setColumnLength(fm.getFieldLen());
			cm.setColumnScale(fm.getFieldScale());
			cm.setColumnInitValue(fm.getFieldInitValue());
			cm.setSelected(false);
			cm.setColumnPk("");
			cm.setColumnRefClass(fm.getRefClass());
			cm.setChildren(fm.getChildren());
			cm.setParent(fm.isParent());
			selectDataList.add(cm);
		}	       
    }

    @Override
    protected void configureShell(Shell newShell) {
        super.configureShell(newShell);
        newShell.setText(Message.dialog_meta);
        newShell.setSize(1300, 500);  // 창의 크기 설정 (가로: 600, 세로: 400)

        newShell.setLayout(new GridLayout(1, false));
    }
    
    @Override
    protected void createButtonsForButtonBar(Composite parent) {
//		this.createButton(parent, 0, IDialogConstants.OK_LABEL, false);		
//		this.createButton(parent, 1, IDialogConstants.CANCEL_LABEL, false);
	}
    
    @Override
    protected int getShellStyle() {
        return super.getShellStyle() | SWT.RESIZE | SWT.MAX | SWT.MIN | SWT.DIALOG_TRIM;
    }
    
    @Override
    protected Control createDialogArea(Composite parent) {

    	// 좌우 나누기
    	GridLayout shellLayout = new GridLayout(2, false);
    	shellLayout.numColumns = 2;
    	parent.setLayout(shellLayout);
        
    	// Meta 검색부
    	Group searchGroup = new Group(parent, SWT.NONE);
    	searchGroup.setText(Message.dialog_meta_search); // 그룹 이름 설정
    	GridLayout searchLayout = new GridLayout(2, false); // 2열 설정
    	searchLayout.verticalSpacing = 2;
    	searchLayout.marginWidth = 5; // 여백 설정
    	searchLayout.marginHeight = 5;
    	searchGroup.setLayout(searchLayout);
    	searchGroup.setLayoutData(new GridData(SWT.FILL, SWT.FILL, false, true)); // Group이 전체 너비를 차지하도록 설정
    	this.creaTableSearchPanel(searchGroup);

    	// Meta 선택부
    	Group fieldGroup = new Group(parent, SWT.NONE);
    	fieldGroup.setText(Message.dialog_meta_select); // 그룹 이름 설정
    	GridLayout fieldLayout = new GridLayout(2, false); // 2열 설정
    	fieldLayout.verticalSpacing = 2;
    	fieldLayout.marginWidth = 5; // 여백 설정
    	fieldLayout.marginHeight = 5;
    	fieldGroup.setLayout(fieldLayout);
    	fieldGroup.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true)); // Group이 전체 너비와 높이를 차지하도록 설정
    	this.creaTableColumnPanel(fieldGroup);
           
		return parent;
    }

    /**
     * 테이블(메타) 조회 패널 좌측
     * @param parent
     */
    private void creaTableSearchPanel(Composite parent) {

        GridLayout gridLayout = new GridLayout(6, false);
        parent.setLayout(gridLayout);
        
        // 좌측 컴포넌트: 입력 박스와 버튼 배치
        Label label = new Label(parent, SWT.NONE);
        label.setText(Message.dialog_meta_table_name);
        label.setLayoutData(new GridData(SWT.LEFT, SWT.CENTER, false, false));

        GridData textGridData = new GridData();
        textGridData.widthHint = 200;
        Text searchText = new Text(parent, SWT.BORDER | SWT.SINGLE);
        searchText.setText("");
        searchText.setLayoutData(textGridData);

        GridData comboGridDataType = new GridData(SWT.FILL, SWT.CENTER, true, false);
        Combo comboBoxType = new Combo(parent, SWT.READ_ONLY);
        comboBoxType.setItems(DialogGridProp.COMMBOBOX_TYPE_PANEL.getNameArr()); // 콤보박스 항목 설정
        comboBoxType.select(0); // 기본 선택값 설정
        comboBoxType.setLayoutData(comboGridDataType);

        GridData comboGridDataSever = new GridData(SWT.FILL, SWT.CENTER, true, false);
        Combo comboBoxServer = new Combo(parent, SWT.READ_ONLY);
        comboBoxServer.setItems(DialogGridProp.COMMBOBOX_SEARCH_PANEL.getNameArr()); // 콤보박스 항목 설정
        comboBoxServer.select(0); // 기본 선택값 설정
        comboBoxServer.setLayoutData(comboGridDataSever);

        // Search 버튼
        GridData searchGridData = new GridData(SWT.FILL);
        searchGridData.widthHint = 70;
        Button searchButton = new Button(parent, SWT.PUSH);
        searchButton.setText(Message.btn_search);
        searchButton.setLayoutData(searchGridData);
        searchButton.addSelectionListener(new SelectionAdapter() {
            public void widgetSelected(SelectionEvent e) {
                if (StringUtil.isEmpty(searchText.getText())) {
                    MessageDialog.openInformation(getShell(), Message.dialog_meta_search_err, "테이블명을 입력해주세요.");
                    return;
                }

                String retMetaJson = "";
                try {
                    retMetaJson = RPMConnection.selectMetaURL(searchText.getText(), comboBoxType.getSelectionIndex(), comboBoxServer.getSelectionIndex());
                    metaDataList.clear();
                    metaDataList = VoUtil.parseJsonToMeta(retMetaJson);
                    leftTableViewer.setInput(metaDataList);  // 데이터를 지움
                    leftTableViewer.refresh();
                } catch (Exception e1) {
                    MessageDialog.openInformation(getShell(), Message.dialog_meta_search_err, retMetaJson);
                }
            }
        });

        // 엔터키 이벤트 추가
        searchText.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.keyCode == SWT.CR || e.keyCode == SWT.KEYPAD_CR) {
                    // 엔터키가 눌렸을 때 searchButton의 클릭 동작을 실행
                    searchButton.notifyListeners(SWT.Selection, new Event());
                }
            }
        });

        // 추가 버튼
        GridData addGridData = new GridData(SWT.FILL);
        searchGridData.widthHint = 70;
        addGridData.widthHint = 70;
        Button addButton = new Button(parent, SWT.PUSH);
        addButton.setText(Message.btn_add);
        addButton.setLayoutData(addGridData);
        addButton.addSelectionListener(new SelectionAdapter() {
            public void widgetSelected(SelectionEvent e) {
                Object[] checkedElements = leftTableViewer.getCheckedElements();
                for (Object element : checkedElements) {
                    if (element instanceof TableMeta) {
                        TableMeta tableMeta = (TableMeta) element;

                        // 중복 여부 확인 (ColumnName을 기준으로 검사)
                        boolean isDuplicate = false;
                        for (ColumnMeta existingMeta : selectDataList) {
                            if (existingMeta.getColumnName().equals(StringUtil.changeSnakeToCamel(tableMeta.getColumnName()))) {
                                isDuplicate = true;
                                break;
                            }
                        }

                        // 중복이 없을 경우에만 추가
                        if (!isDuplicate) {
                            ColumnMeta cm = new ColumnMeta();
                            cm.setColumnName(tableMeta.getColumnName());
                            cm.setColumnType(tableMeta.getColumnType());
                            cm.setColumnLength(tableMeta.getColumnLength());
                            cm.setColumnScale(tableMeta.getColumnScale());
                            cm.setColumnPk(tableMeta.getColumnPk());
                            cm.setColumnInitValue(tableMeta.getColumnInitValue());
                            cm.setColumnDesc(tableMeta.getColumnDesc());
                            cm.setColumnRefClass("");
                            cm.setParent(true);
                            // Vo Meta 형식으로 변환
                            VoUtil.changeVoMetaType(cm);
                            selectDataList.add(cm);
                        }
                    }
                }
                // Add 버튼 클릭 시 체크 표시 일괄 제거
                for (TableMeta rowData : metaDataList) {
                    leftAllChecked = false;
                    rowData.setSelected(leftAllChecked);
                    leftTableViewer.setChecked(rowData, leftAllChecked); // TableViewer에서 체크 상태 변경
                }
                // 테이블 리프레시
                leftTableViewer.refresh();
                rightTableViewer.refresh();
            }
        });

        // 테이블 뷰어 컨테이너 생성 및 StackLayout 적용
        Composite tableContainer = new Composite(parent, SWT.NONE);
        tableContainer.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true, 6, 1));
        StackLayout stackLayout = new StackLayout();
        tableContainer.setLayout(stackLayout);

        // TableViewer 배치
        leftTableViewerTb = CheckboxTableViewer.newCheckList(tableContainer, SWT.BORDER | SWT.FULL_SELECTION);
        leftTableViewerTb = setTableView(leftTableViewerTb, true);
        leftTableViewerCol = CheckboxTableViewer.newCheckList(tableContainer, SWT.BORDER | SWT.FULL_SELECTION);
        leftTableViewerCol = setTableView(leftTableViewerCol, false);

        // 초기 테이블 설정
        leftTableViewer = leftTableViewerTb;
        stackLayout.topControl = leftTableViewer.getTable();
        tableContainer.layout();

        // ComboBox 이벤트 리스너 추가
        comboBoxType.addSelectionListener(new SelectionAdapter() {
            @Override
            public void widgetSelected(SelectionEvent e) {
                int selectionIndex = comboBoxType.getSelectionIndex();

                // 선택된 항목에 따라 StackLayout의 topControl 설정
                if (selectionIndex == 0) { // 예: "Table" 선택
                	leftTableViewer = leftTableViewerTb;
                    stackLayout.topControl = leftTableViewer.getTable();
                    List<TableMeta> metaDataList = new ArrayList<TableMeta>();
                    leftTableViewer.setInput(metaDataList);
                } else { // "Column" 선택
                	leftTableViewer = leftTableViewerCol;
                    stackLayout.topControl = leftTableViewer.getTable();
                    List<TableMeta> metaDataList = new ArrayList<TableMeta>();
                    leftTableViewer.setInput(metaDataList);
                }

                // 레이아웃 업데이트
                tableContainer.layout();
            }
        });
    }
    
    private CheckboxTableViewer setTableView(CheckboxTableViewer leftTableViewer, boolean type) {
		Table table = leftTableViewer.getTable();
		table.setHeaderVisible(true);
		table.setLinesVisible(true);
        
		// TableViewer 컬럼 생성
		if(type) {
			for(int i=0; i < DialogGridProp.TABLE_HEADER_NAME.getNameArr().length; i++) {
				createTableColumns(leftTableViewer, i,type);			
			}			
		}
		else {
			for(int i=0; i < DialogGridProp.COLUMN_HEADER_NAME.getNameArr().length; i++) {
				createTableColumns(leftTableViewer, i,type);			
			}	
		}
		
		// TableViewer가 창 크기에 맞게 확장되도록 설정
		GridData tableGridData = new GridData(SWT.FILL, SWT.FILL, true, true);
		tableGridData.horizontalSpan = 6;

		table.setLayoutData(tableGridData);
		
		// 행클릭시 체크처리
		leftTableViewer.getTable().addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseUp(MouseEvent e) {
		        // 클릭한 위치에서 셀 정보 가져오기
		        Point point = new Point(e.x, e.y);
		        ViewerCell cell = leftTableViewer.getCell(point);

		        if (cell != null) {
		            // 클릭한 셀이 속한 행 데이터 가져오기
		            TableMeta selectedRow = (TableMeta) cell.getElement();

		            // 현재 체크 상태 반전
		            boolean newCheckedState = !selectedRow.isSelected();
		            selectedRow.setSelected(newCheckedState);

		            // 테이블 항목의 체크 상태도 업데이트
		            TableItem item = (TableItem) cell.getItem();
		            item.setChecked(newCheckedState);

		            // 테이블 뷰어 새로고침
		            leftTableViewer.refresh();
		        }
		    }
		});
		
		// ContentProvider와 LabelProvider 설정
		leftTableViewer.setContentProvider(ArrayContentProvider.getInstance());
		leftTableViewer.setInput(metaDataList);    	
    	return leftTableViewer;
    	
    }
    /**
     *  칼럼 선택 패널 (우측)
     * @param parent
     */
    private void creaTableColumnPanel(Composite parent) {
		
    	GridLayout gridLayout = new GridLayout(4, false);
    	parent.setLayout(gridLayout);
    	
		// Delete 버튼
		GridData deleteGridData = new GridData(SWT.LEFT, SWT.CENTER, false, false);
		deleteGridData.horizontalSpan = 2;
		deleteGridData.widthHint = 70;
		Button deleteButton = new Button(parent, SWT.PUSH);
		deleteButton.setText(Message.btn_delete);
		deleteButton.setLayoutData(deleteGridData);
		deleteButton.addSelectionListener(new SelectionAdapter() {
			public void widgetSelected(SelectionEvent e) {			
				Object[] checkedElements = rightTableViewer.getCheckedElements();

				// 체크된 항목들을 selectDataList에서 제거
		        for (Object element : checkedElements) {
		            if (element instanceof ColumnMeta) {
		                ColumnMeta columnMeta = (ColumnMeta) element;

		                // selectDataList에서 해당 항목 제거
		                selectDataList.removeIf(existingMeta -> 
		                    existingMeta.getColumnName().equals(columnMeta.getColumnName()));
		            }
		        }        		
		        // 테이블 리프레시
				leftTableViewer.refresh();
		        rightTableViewer.refresh();
			}
		});		
		// Save 버튼
		GridData saveGridData1 = new GridData(SWT.RIGHT, SWT.CENTER, false, false);
		saveGridData1.horizontalSpan = 2;
		saveGridData1.widthHint = 70;
		Button searchButton1 = new Button(parent, SWT.PUSH);
		searchButton1.setText("Save");
		searchButton1.setLayoutData(saveGridData1);
		searchButton1.addSelectionListener(new SelectionAdapter() {
			public void widgetSelected(SelectionEvent e) {
				
				// 저장 시 확인 대화상자 띄우기
		        Display.getDefault().asyncExec(() -> {
		            boolean confirmed = MessageDialog.openConfirm(getShell(), Message.dialog_meta_save,
		            		"선택된 Meta로 저장하시겠습니까?");
		            if (confirmed) {
		            	close();
		            }
		        });
			}
		});					
		// TableViewer 배치
		rightTableViewer = CheckboxTableViewer.newCheckList(parent, SWT.BORDER | SWT.FULL_SELECTION | SWT.H_SCROLL | SWT.V_SCROLL);
		Table table = rightTableViewer.getTable();
		table.setHeaderVisible(true);
		table.setLinesVisible(true);
		
		// TableViewer가 창 크기에 맞게 확장되도록 설정
		GridData tableGridData = new GridData(SWT.FILL, SWT.FILL, true, true);
		tableGridData.horizontalSpan = 4;
		table.setLayoutData(tableGridData);
		
		// TableViewer 컬럼 생성
		for(int i=0; i < DialogGridProp.META_HEADER_NAME.getNameArr().length; i++) {
			createMetaColumns(rightTableViewer, i);			
		}

		// 행클릭시 체크처리
		rightTableViewer.getTable().addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseUp(MouseEvent e) {
		        // 클릭한 위치에서 셀 정보 가져오기
		        Point point = new Point(e.x, e.y);
		        ViewerCell cell = rightTableViewer.getCell(point);

		        if (cell != null) {
		            // 클릭한 셀이 속한 행 데이터 가져오기
		            ColumnMeta selectedRow = (ColumnMeta) cell.getElement();

		            // 현재 체크 상태 반전
		            boolean newCheckedState = !selectedRow.isSelected();
		            selectedRow.setSelected(newCheckedState);

		            // 테이블 항목의 체크 상태도 업데이트
		            TableItem item = (TableItem) cell.getItem();
		            item.setChecked(newCheckedState);

		            // 테이블 뷰어 새로고침
		            rightTableViewer.refresh();
		        }
		    }
		});
				
		// ContentProvider와 LabelProvider 설정
		rightTableViewer.setContentProvider(ArrayContentProvider.getInstance());
		rightTableViewer.setInput(selectDataList);
		
		// 드래그앤드롭 기능
        addDragAndDropSupport(rightTableViewer, selectDataList);
	}

    /**
     *  테이블 컬럼을 생성하는 메서드(좌측)
     * @param checkboxTableViewer
     * @param title
     * @param width
     * @param index
     */
    private void createTableColumns(CheckboxTableViewer checkboxTableViewer, int index, boolean type) {
        TableViewerColumn viewerColumn = new TableViewerColumn(checkboxTableViewer, SWT.CHECK);
        TableColumn column = viewerColumn.getColumn();
        
        if(index == 0) {
        	// 첫 번째 열을 체크박스 열로 설정
            // 체크박스 헤더 클릭 이벤트 추가
        	column.addSelectionListener(new SelectionAdapter() {
                @Override
                public void widgetSelected(SelectionEvent e) {
                	leftAllChecked = !leftAllChecked; // 전체 선택 여부 반전
    	    		
    	    		// 모든 항목의 체크 상태를 변경
    	    		for (TableMeta rowData : metaDataList) {
    	    			rowData.setSelected(leftAllChecked);
    	    			leftTableViewer.setChecked(rowData, leftAllChecked); // TableViewer에서 체크 상태 변경
    	    		}            		
                    // TableViewer를 갱신
    	    		leftTableViewer.refresh();
                }
            });        	
        }

        // 각 컬럼에 대한 LabelProvider 설정    
        viewerColumn.setLabelProvider(new TableMetaColumnLabelProvider(viewerColumn, index, type));
    }
    /**
     * 테이블 컬럼을 생성하는 메서드(우측)
     * @param checkboxTableViewer
     * @param title
     * @param width
     * @param index
     */
    private void createMetaColumns(CheckboxTableViewer checkboxTableViewer, int index) {
    	TableViewerColumn viewerColumn = new TableViewerColumn(checkboxTableViewer, SWT.CHECK);
        TableColumn column = viewerColumn.getColumn();
        
        if(index == 0) {
        	// 첫 번째 열을 체크박스 열로 설정
            // 체크박스 헤더 클릭 이벤트 추가
        	column.addSelectionListener(new SelectionAdapter() {
                @Override
                public void widgetSelected(SelectionEvent e) {
                	rightAllChecked = !rightAllChecked; // 전체 선택 여부 반전
    	    		
    	    		// 모든 항목의 체크 상태를 변경
    	    		for (ColumnMeta rowData : selectDataList) {
    	    			rowData.setSelected(rightAllChecked);
    	    			rightTableViewer.setChecked(rowData, rightAllChecked); // TableViewer에서 체크 상태 변경
    	    		}            		
                    // TableViewer를 갱신
    	    		rightTableViewer.refresh();
                }
            });        	
        } 
        
        // 각 컬럼에 대한 LabelProvider 설정
        viewerColumn.setLabelProvider(new ColumnMetaColumnLabelProvider(viewerColumn, index));
    }
    
    // 드래그 앤 드롭 기능 추가
    private static void addDragAndDropSupport(TableViewer viewer, List<ColumnMeta> data) {
        // Drag Source 설정
        DragSource dragSource = new DragSource(viewer.getTable(), DND.DROP_MOVE);
        dragSource.setTransfer(new Transfer[] { TextTransfer.getInstance() });

        dragSource.addDragListener(new DragSourceAdapter() {
            @Override
            public void dragSetData(DragSourceEvent event) {
                IStructuredSelection selection = viewer.getStructuredSelection();
                ColumnMeta selectedItem = (ColumnMeta) selection.getFirstElement();
                event.data = selectedItem.getColumnName();
            }
        });

        // Drop Target 설정
        DropTarget dropTarget = new DropTarget(viewer.getTable(), DND.DROP_MOVE);
        dropTarget.setTransfer(new Transfer[] { TextTransfer.getInstance() });

        dropTarget.addDropListener(new DropTargetAdapter() {
            @Override
            public void drop(DropTargetEvent event) {
                if (event.data == null) {
                    event.detail = DND.DROP_NONE;
                    return;
                }

                String droppedItem = (String) event.data;
                Point point = viewer.getTable().toControl(new Point(event.x, event.y));
                ViewerCell cell = viewer.getCell(point);
                if (cell != null) {
                	ColumnMeta targetPerson = (ColumnMeta) cell.getElement();
                	ColumnMeta draggedPerson = data.stream()
                            .filter(data -> data.getColumnName().equals(droppedItem))
                            .findFirst().orElse(null);

                    if (draggedPerson != null && targetPerson != null) {
                        int draggedIndex = data.indexOf(draggedPerson);
                        int targetIndex = data.indexOf(targetPerson);

                        if (draggedIndex != targetIndex) {
                            // 드래그한 아이템과 타겟 아이템 위치 변경
                            Collections.swap(data, draggedIndex, targetIndex);
                            viewer.refresh();  // 테이블 업데이트
                        }
                    }
                }
            }
        });
    }
    /**
     * 추가한 META 반환 -> VoEditor 화면
     * @return
     */
    public List<ColumnMeta> getResultData() {
        return selectDataList;
    }
}
