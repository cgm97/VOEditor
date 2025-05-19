package com.sef.ide.voeditor.wizards;

import java.io.File;

import org.eclipse.core.resources.IFile;
import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IPath;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.jdt.core.ICompilationUnit;
import org.eclipse.jdt.core.IJavaElement;
import org.eclipse.jdt.core.IPackageFragment;
import org.eclipse.jdt.core.IPackageFragmentRoot;
import org.eclipse.jdt.core.JavaModelException;
import org.eclipse.jdt.internal.ui.JavaPlugin;
import org.eclipse.jdt.internal.ui.JavaPluginImages;
import org.eclipse.jdt.internal.ui.wizards.NewElementWizard;
import org.eclipse.jface.wizard.IWizardPage;
import org.eclipse.ui.IWorkbenchPage;
import org.eclipse.ui.PlatformUI;
import org.eclipse.ui.part.FileEditorInput;

import com.sef.ide.voeditor.GenerationRunner;
import com.sef.ide.voeditor.editor.VoEditor;
import com.sef.ide.voeditor.messages.Message;
import com.sef.ide.voeditor.vo.FileInfo;

/**
 * <pre>
 * 1.개요          : Create VO class Wizard
 * 2.처리내용       : 우클릭 New Other 에 표시되는 VO Class Wizard
 * </pre>
 * @ClassName     : NewVoClassWizard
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
@SuppressWarnings("restriction")
public class NewVoClassWizard extends NewElementWizard {
    public static final String ID = "com.sef.ide.voeditor.wizards.NewVoClassWizard";
    private NewVoClassWizardPage newVoClassWizardPage;

    public NewVoClassWizard(NewVoClassWizardPage page, boolean openEditorOnFinish) {
        setDefaultPageImageDescriptor(JavaPluginImages.DESC_WIZBAN_NEWCLASS);
        setDialogSettings(JavaPlugin.getDefault().getDialogSettings());
        setWindowTitle(Message.wizard_title);
        this.newVoClassWizardPage = page;
    }

    public NewVoClassWizard() {
        this(null, true);
    }

    @Override
    public IWizardPage getStartingPage() {
        return this.getPages()[0];
    }

    @Override
    public void addPages() {
        super.addPages();
        if (this.newVoClassWizardPage == null) {
            this.newVoClassWizardPage = new NewVoClassWizardPage();
            this.newVoClassWizardPage.init(getSelection());
        }
        addPage(this.newVoClassWizardPage);
    }

    @Override
    protected boolean canRunForked() {
        return !this.newVoClassWizardPage.isEnclosingTypeSelected();
    }

    @Override
    protected void finishPage(IProgressMonitor monitor) throws InterruptedException, CoreException {
        this.newVoClassWizardPage.createType(monitor);
    }

    @Override
    public boolean performFinish() {
        IPackageFragmentRoot packageFragmentRoot = newVoClassWizardPage.getPackageFragmentRoot();
        String packageName = newVoClassWizardPage.getPackageText();
        String className = newVoClassWizardPage.getTypeName();
//        String superClassName = newVoClassWizardPage.getSuperClass();

//        if ("java.lang.Object".equals(superClassName)) {
//            superClassName = ""; // 기본 상위 클래스는 공백으로 설정
//        }

        String classDescription = newVoClassWizardPage.getClassDescription();
        String classKorName = newVoClassWizardPage.getClassKorName();

        FileInfo fileInfo = new FileInfo();
        fileInfo.setClassNameEn(className);
        fileInfo.setClassNameKo(classKorName);
        fileInfo.setAuthor(System.getProperty("user.name"));
        fileInfo.setPackageName(packageName);
        fileInfo.setDescription(classDescription);

        IPackageFragment packageFragment = null;

        // 패키지 존재 여부 확인, 없으면 생성
        try {
            packageFragment = createOrGetPackageFragment(packageFragmentRoot, packageName);
        } catch (JavaModelException e) {
            e.printStackTrace();
            return false;
        }

        try {
            // Java 파일 생성
            ICompilationUnit compilationUnit = packageFragment.createCompilationUnit(className + ".java", "", true, null);

            // IResource 객체로부터 파일 가져오기
            IFile file = (IFile) compilationUnit.getResource();

            // 파일의 경로 가져오기
            IPath location = file.getLocation();
            fileInfo.setLocation(location.toOSString());

            // 파일 쓰기 (Class 내용)
            GenerationRunner.generateFileWithProgress(new File(fileInfo.getLocation()), null, fileInfo, null);

            // VoEditor 열기
            file.refreshLocal(IFile.DEPTH_ZERO, null);
            IWorkbenchPage page = PlatformUI.getWorkbench().getActiveWorkbenchWindow().getActivePage();
            page.openEditor(new FileEditorInput(file), VoEditor.ID);

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }

        return true;
    }

    private IPackageFragment createOrGetPackageFragment(IPackageFragmentRoot packageFragmentRoot, String packageName) throws JavaModelException {
        IPackageFragment packageFragment;

        // 패키지 존재 여부 확인, 없으면 생성
        if (!packageFragmentRoot.getPackageFragment(packageName).exists()) {
            packageFragment = packageFragmentRoot.createPackageFragment(packageName, true, null);
        } else {
            packageFragment = packageFragmentRoot.getPackageFragment(packageName);
        }

        return packageFragment;
    }

    @Override
    public IJavaElement getCreatedElement() {
        return this.newVoClassWizardPage.getCreatedType();
    }
}
