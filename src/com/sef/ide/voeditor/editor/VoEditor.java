package com.sef.ide.voeditor.editor;

import java.util.List;
import java.util.Map;

import org.eclipse.core.resources.IFile;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.jdt.core.ICompilationUnit;
import org.eclipse.jdt.core.JavaCore;
import org.eclipse.jdt.core.JavaModelException;
import org.eclipse.jdt.core.dom.Javadoc;
import org.eclipse.jdt.core.dom.TypeDeclaration;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.ui.IEditorInput;
import org.eclipse.ui.IEditorSite;
import org.eclipse.ui.PartInitException;
import org.eclipse.ui.part.EditorPart;
import org.eclipse.ui.part.FileEditorInput;

import com.sef.ide.voeditor.editor.viewer.CustomTableViewer;
import com.sef.ide.voeditor.editor.viewer.CustomTreeViewer;
import com.sef.ide.voeditor.tag.TagName;
import com.sef.ide.voeditor.util.JavaDocUtil;
import com.sef.ide.voeditor.util.VoUtil;
import com.sef.ide.voeditor.vo.FieldMeta;
import com.sef.ide.voeditor.vo.FileInfo;

/**
 * <pre>
 * 1.개요          : VO Editor
 * 2.처리내용       : VO class Meta 파싱하는 에디터
 * </pre>
 * @ClassName     : VO Editor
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
public class VoEditor extends EditorPart {

	public final static String ID = "com.sef.ide.voeditor.editor.VoEditor";

   
    
    private ICompilationUnit icu;
    private List<FieldMeta> rowDataList;
    private FileInfo fileInfo;

    private ViewerInterface viewer;
    
    @Override
    public void doSave(IProgressMonitor monitor) {
        // Save logic
    	
    	viewer.setDirty(isDirty());
        firePropertyChange(PROP_DIRTY);
    }

    @Override
    public void doSaveAs() {
        // Save As logic
    }

    @Override
    public void init(IEditorSite site, IEditorInput input) throws PartInitException {
    	try {
	        setSite(site);
	        setInput(input);
	        
	        // 선택된 JAVA 파일 파싱
	        FileEditorInput fileInput = (FileEditorInput) input;
	        IFile file = fileInput.getFile();
	        icu = JavaCore.createCompilationUnitFrom(file);

			TypeDeclaration td = JavaDocUtil.getTypeDeclaration(icu);

			Javadoc jdoc = td.getJavadoc();

			fileInfo = new FileInfo();
			VoUtil.setFileInfo(file, fileInfo);
			Map<String, String> jdocMap = JavaDocUtil.generateJdocTagsMap(jdoc);
			fileInfo.setAuthor(jdocMap.get(TagName.AUTHOR.getDefaultName()));
			fileInfo.setDescription(jdocMap.get(TagName.DESCRIPTION.getDefaultName()));
			fileInfo.setClassNameKo(jdocMap.get(TagName.CLASSNAME.getDefaultName()));

			setPartName(fileInfo.getClassNameEn());

			rowDataList = VoUtil.getFieldMetaList(icu);					
		} catch (JavaModelException e) {
			e.printStackTrace();
		}
    }

    @Override
    public boolean isDirty() {
        return viewer.isDirty();
    }

    @Override
    public boolean isSaveAsAllowed() {
        return false;
    }

    @Override
    public void createPartControl(Composite parent) {
        // 레이아웃 설정
        parent.setLayout(new GridLayout(1, false));
      
        viewer = chooseViewer();  // 동적으로 Table 또는 Tree 뷰어를 설정
        
        // 기본 데이터 및 편집 설정
        viewer.setFileInfo(fileInfo);
        
        // 테이블 뷰어 설정
        viewer.createViewer(parent);
        viewer.setInput(rowDataList);
    }

    private ViewerInterface chooseViewer() {
        // 조건에 따라 TreeViewer 또는 TableViewer를 선택
        return true ? new CustomTreeViewer(getSite().getShell()) : new CustomTableViewer(getSite().getShell());
    }
    
    @Override
    public void setFocus() {
    	viewer.setFocus();
    }
}
