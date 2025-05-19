package com.sef.ide.voeditor.wizards;

import org.eclipse.core.runtime.IStatus;
import org.eclipse.core.runtime.Status;
import org.eclipse.jdt.core.IJavaElement;
import org.eclipse.jdt.ui.wizards.NewTypeWizardPage;
import org.eclipse.jface.viewers.IStructuredSelection;
import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Text;

import com.sef.ide.voeditor.RPMConnectActivator;
import com.sef.ide.voeditor.messages.Message;
import com.sef.ide.voeditor.tag.EditorGridProp;

/**
 * <pre>
 * 1.개요          : Create VO class Wizard
 * 2.처리내용       : 우클릭 New Other 에 표시되는 VO Class Wizard Page 구성
 * </pre>
 * @ClassName     : NewVoClassWizardPage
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
public class NewVoClassWizardPage extends NewTypeWizardPage {
    public static final String ID = "com.sef.ide.voeditor.wizards.NewVoClassWizard";
//    private static final String EXTENDSVO = RPMConnectActivator.getDefault().getPreferenceStore().getString("extendVoClassImport");
    private Text classDescription;
    private Text classKorName;
    private String templateType;

    public NewVoClassWizardPage() {
        super(true, Message.wizard_title);
        setTitle(Message.wizard_title); 
        setDescription(Message.wizard_description);
    }

    public void init(IStructuredSelection selection) {
        IJavaElement jelem = this.getInitialJavaElement(selection);
        this.initContainerPage(jelem);
        this.initTypePage(jelem);
        this.doStatusUpdate();
    }

    private void doStatusUpdate() {
        IStatus[] status = new IStatus[] {
            this.fContainerStatus,
            this.isEnclosingTypeSelected() ? this.fEnclosingTypeStatus : this.fPackageStatus,
            this.fTypeNameStatus,
            this.fSuperClassStatus,
            this.validateClassName() // ClassName 추가 유효성 검사
        };
        this.updateStatus(status);
    }

    @Override
    protected void handleFieldChanged(String fieldName) {
        super.handleFieldChanged(fieldName);
        this.doStatusUpdate();
    }

    @Override
    public void createControl(Composite parent) {
        this.initializeDialogUnits(parent);
        Composite composite = new Composite(parent, SWT.NONE);
        composite.setFont(parent.getFont());
        int nColumns = 4;
        GridLayout layout = new GridLayout();
        layout.numColumns = nColumns;
        composite.setLayout(layout);

        // Create control elements
        this.createContainerControls(composite, nColumns);
        this.createPackageControls(composite, nColumns);
        this.createSeparator(composite, nColumns);
        this.createTypeNameControls(composite, nColumns);
//        this.createSuperClassControls(composite, nColumns);
//        this.setSuperClass(EXTENDSVO, true);
        this.createSeparator(composite, nColumns);

        // Custom fields
        this.createClassNameKorFields(composite, nColumns);
        this.createClassDescriptionFields(composite, nColumns);

        // Set control
        this.setControl(composite);
    }
    
    private void createClassNameKorFields(Composite parent, int nColumns) {
        Label label = new Label(parent, SWT.NONE);
        label.setText(Message.editor_ko_class_name);

        classKorName = new Text(parent, SWT.BORDER);
        GridData gridData = new GridData(SWT.FILL, SWT.CENTER, true, false);
        gridData.horizontalSpan = nColumns - 2;
        classKorName.setLayoutData(gridData);

        // Empty label for layout
        new Label(parent, SWT.NONE);
    }

    private void createClassDescriptionFields(Composite parent, int nColumns) {
        Label descLabel = new Label(parent, SWT.NONE);
        descLabel.setText(Message.editor_description);

        classDescription = new Text(parent, SWT.BORDER | SWT.MULTI | SWT.WRAP | SWT.V_SCROLL);
        GridData textGridData = new GridData(SWT.FILL, SWT.FILL, true, true);
        textGridData.horizontalSpan = nColumns - 1;
        textGridData.heightHint = 100; // Set a reasonable height for the description text area
        classDescription.setLayoutData(textGridData);
    }

    
    // typeName(ClassName) validation Check 
    private IStatus validateClassName() {
    	String className = this.getTypeName();
    	if (!isValidClassName(className)) { // 필요에 따라 다른 조건 추가
            return new Status(IStatus.ERROR, RPMConnectActivator.PLUGIN_ID, Message.wizard_type_name_vaild);
        }
    	
    	return Status.OK_STATUS;
    }
    
    private boolean isValidClassName(String className) {
        // 유효성 검사 로직 추가 (예: 특정 이름 포함 여부 등)
        return className.matches(".*("+String.join("|", EditorGridProp.META_TYPE.getDefaultArr())+").*"); // 예시: 특정 클래스 이름이 포함되는지 검사
    }
    
    public String getClassKorName() {
        return classKorName.getText();
    }

    public String getClassDescription() {
        return classDescription.getText();
    }

    public String getTemplateType() {
        return this.templateType;
    }

    public void setTemplateType(String templateType) {
        this.templateType = templateType;
    }
}
