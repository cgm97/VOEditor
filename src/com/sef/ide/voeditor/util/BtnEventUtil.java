package com.sef.ide.voeditor.util;

import java.io.File;
import java.util.List;

import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.jface.viewers.TableViewer;
import org.eclipse.jface.viewers.TreeViewer;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Shell;

import com.sef.ide.voeditor.GenerationRunner;
import com.sef.ide.voeditor.messages.Message;
import com.sef.ide.voeditor.vo.ColumnMeta;
import com.sef.ide.voeditor.vo.FieldMeta;
import com.sef.ide.voeditor.vo.FileInfo;

/**
 * <pre>
 * 1.개요          : VOEditor PlugIn의 Button Util
 * 2.처리내용       : Button 기능들을 모아놓음
 * </pre>
 * @ClassName     : BtnEventUtil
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
public class BtnEventUtil {

	private Shell shell;

	public BtnEventUtil() {
		this.shell = null;
	}
	
	public BtnEventUtil(Shell shell) {
		this.shell = shell;
	}
	
	/**
	 *  VO File Save
	 * @param fieldList
	 * @param fileInfo
	 * @return
	 * @throws Exception
	 */
	public boolean genernateFile(List<FieldMeta> fieldList, FileInfo fileInfo) throws Exception{
		for(FieldMeta fm : fieldList) {
			String fieldName = fm.getFieldEnc();

			if(!StringUtil.isValidFieldName(fieldName)){
				MessageDialog.openInformation(
						shell,
						Message.editor_btn_save_err,
						"["+fieldName+"] Field Naming 규칙에 올바르지 않습니다.");
				return false;
			}
			
			if(StringUtil.isEmpty(fm.getFieldKor())){
				MessageDialog.openInformation(
						shell,
						Message.editor_btn_save_err,
						"["+fieldName+"] 한글명을 입력해주세요.");
				return false;
			}
			if(StringUtil.isEmpty(fm.getFieldLen())){
				MessageDialog.openInformation(
						shell,
						Message.editor_btn_save_err,
						"["+fieldName+"] 데이터길이를 입력해주세요.");
				return false;
			}
			if(!StringUtil.isNumeric(fm.getFieldLen())){
				MessageDialog.openInformation(
						shell,
						Message.editor_btn_save_err,
						"["+fieldName+"] 데이터길이는 숫자만 입력해주세요.");
				return false;
			}		
			if(StringUtil.isEmpty(fm.getFieldScale())){
				MessageDialog.openInformation(
						shell,
						Message.editor_btn_save_err,
						"["+fieldName+"] 소수점길이를 입력해주세요.");
				return false;
			}
			if(!StringUtil.isNumeric(fm.getFieldScale())){
				MessageDialog.openInformation(
						shell,
						Message.editor_btn_save_err,
						"["+fieldName+"] 소수점길이는 숫자만 입력해주세요.");
				return false;
			}
			if(StringUtil.isEmpty(fm.getFieldType())){
				MessageDialog.openInformation(
						shell,
						Message.editor_btn_save_err,
						"["+fieldName+"] 타입을 선택해주세요.");
				return false;
			}

			if("List".equals(fm.getFieldType()) || fm.isArray() || "VO".equals(fm.getFieldType())) {
				if(StringUtil.isEmpty(fm.getRefClass())) {
					MessageDialog.openInformation(
							shell,
							Message.editor_btn_save_err,
							"["+fieldName+"] VO, List 또는 Array 타입은 참조자료형 필수 값 입니다.");
					return false;
				}
			}
		}

		File clsFile = new File(fileInfo.getLocation()+File.separator+fileInfo.getClassNameEn()+".java");

		if(clsFile.exists()) {

	        // 저장 시 확인 대화상자 띄우기
	        Display.getDefault().asyncExec(() -> {
	            boolean confirmed = MessageDialog.openConfirm(shell, "VO File Save Message",
	            		clsFile.getPath()+"\n"+"이미 존재하는 Class입니다. 덮어씌우시겠습니까?");
	            if (confirmed) {
	            	try {
	            		GenerationRunner.generateFileWithProgress(clsFile, fieldList, fileInfo, shell);
					} catch (Exception e) {
						e.printStackTrace();
					}
	            }
	        });
		}
		else {
			GenerationRunner.generateFileWithProgress(clsFile, fieldList, fileInfo, shell);
		}

		return true;
	}

	/**
	 * import 된 meta Editor화면에 세팅
	 * @param tableViewer
	 * @param rowDataList
	 * @param metaList
	 */
	public void setMetaData(TableViewer tableViewer, List<FieldMeta> rowDataList, List<ColumnMeta> metaList) {
		clear(tableViewer, rowDataList);
		
		setValue(rowDataList, metaList);
		
		tableViewer.setInput(rowDataList);
	}	
	public void setMetaData(TreeViewer tableViewer, List<FieldMeta> rowDataList, List<ColumnMeta> metaList) {
		clear(tableViewer, rowDataList);
		
		setValue(rowDataList, metaList);
		
		tableViewer.setInput(rowDataList);
	}	
	private void setValue(List<FieldMeta> rowDataList, List<ColumnMeta> metaList) {
			for(ColumnMeta cm : metaList) {
			
			FieldMeta fm = new FieldMeta();
			fm.setFieldEnc(cm.getColumnName());
			fm.setFieldKor(cm.getColumnDesc());
			fm.setFieldLen(cm.getColumnLength());
			fm.setFieldType(cm.getColumnType());
			fm.setFieldScale(cm.getColumnScale());
			fm.setFieldInitValue(cm.getColumnInitValue());
			fm.setRefClass(cm.getColumnRefClass());
			fm.setChildren(cm.getChildren());
			fm.setParent(cm.isParent());
			rowDataList.add(fm);
		}	
	}
	
	/**
	 * 초기화
	 * @param tableViewer
	 * @param fieldList
	 */
	public void clear(TableViewer tableViewer, List<FieldMeta> fieldList) {
		fieldList.clear();
		tableViewer.setInput(fieldList);  // 데이터를 지움
	}
	public void clear(TreeViewer tableViewer, List<FieldMeta> fieldList) {
		fieldList.clear();
		tableViewer.setInput(fieldList);  // 데이터를 지움
	}
	/**
	 * Excel 생성
	 * @param className
	 * @param metaList
	 */
	public void makeExcel(String className, List<FieldMeta> metaList) {
		try {
			GenerationRunner.generateExcelWithProgress(className, metaList);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
