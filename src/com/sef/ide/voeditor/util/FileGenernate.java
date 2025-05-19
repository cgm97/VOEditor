package com.sef.ide.voeditor.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.Velocity;
import org.eclipse.core.resources.IContainer;
import org.eclipse.core.resources.IFile;
import org.eclipse.core.resources.IResource;
import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.CoreException;
import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.Path;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Shell;

import com.sef.ide.voeditor.RPMConnectActivator;
import com.sef.ide.voeditor.messages.Message;
import com.sef.ide.voeditor.tag.EditorGridProp;
import com.sef.ide.voeditor.tag.TagName;
import com.sef.ide.voeditor.vo.FieldMeta;
import com.sef.ide.voeditor.vo.FileInfo;

/**
 * <pre>
 * 1.개요          : VOEditor VO class Create
 * 2.처리내용       : 입력된 Meta 정보 기반으로 VO class 생성
 * </pre>
 * @ClassName     : FileGenernate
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
public class FileGenernate {
	private String SEMICLONE = ";";
	private String NEWLINE = "\n";
	private String TAB = "	";
	private String SQUAREBRACKETS_OPEN = "[";
	private String SQUAREBRACKETS_CLOSE = "]";

	private String CURLYBRACKETS_OPEN = "{";
	private String CURLYBRACKETS_CLOSE = "}";

	private String ROUNDBRACKETS_OPEN = "(";
	private String ROUNDBRACKETS_CLOSE = ")";

	private String LT = "<";
	private String GT = ">";

	private String extendVoClass = RPMConnectActivator.getDefault().getPreferenceStore().getString("extendVoClassName");
	private String ImportVoClass = RPMConnectActivator.getDefault().getPreferenceStore().getString("extendVoClassImport");
	private String GETTER = "Getter";
	private String SETTER = "Setter";

	private IProgressMonitor monitor;

	public FileGenernate(IProgressMonitor monitor) {
		this.monitor = monitor;
	}

	/**
	 * 파일 쓰기 Template
	 * @param fieldList
	 * @param fileInfo
	 * @return
	 * @throws Exception
	 */
	public boolean genernateFile(List<FieldMeta> fieldList, FileInfo fileInfo) throws Exception {
		
//		System.out.println("Template path: " + getClass().getResource("/templates/VoClassTemplate.vm"));
		
		Properties props = new Properties();
		props.setProperty(Velocity.FILE_RESOURCE_LOADER_PATH, "C:\\Users\\JnB\\eclipse-workspace\\com.sef.ide.voeditor\\templates");
		Velocity.init(props);
        
        // 템플릿 로드
        Template template = Velocity.getTemplate("VoClassTemplate.vm");

        // 데이터 준비
        VelocityContext context = new VelocityContext();
        context.put("packageName", packageStr(fileInfo));
        context.put("importName", importStr(fieldList));
        context.put("classDesc", getJavaDocDesc(fileInfo));
        context.put("className", fileInfo.getClassNameEn());
        context.put("extendsClass", extendVoClass);
        context.put("fields", fieldList);
        context.put("methods", methodStr(fieldList));
        
        // 템플릿 적용
        try (FileWriter writer = new FileWriter(fileInfo.getLocation()+File.separator+fileInfo.getClassNameEn()+".java")) {
        	
            template.merge(context, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    
		
		return true;
	}
	/**
	 * 파일 쓰기 (Code)
	 * @param clsFile
	 * @param fieldList
	 * @param fileInfo
	 * @param shell
	 * @return
	 * @throws Exception
	 */
	public boolean genernateFile(File clsFile, List<FieldMeta> fieldList, FileInfo fileInfo, Shell shell) throws Exception {
		
		if(fieldList == null) {
			fieldList = new ArrayList<FieldMeta>();
		}

		List<String> backupContent = new ArrayList<>();  // 기존 파일 내용을 백업할 리스트
	    BufferedWriter writer = null;
	    boolean isSuccess = false;

		// 기존 파일 내용 백업
	    try (BufferedReader reader = new BufferedReader(new FileReader(clsFile))) {
	        String line;
	        while ((line = reader.readLine()) != null) {
	            backupContent.add(line);  // 파일의 각 줄을 백업 리스트에 추가
	        }
	    } catch (IOException e) {
	        e.printStackTrace();
	    }

	    // 새로 파일 쓰기
		try {
			writer = new BufferedWriter(new FileWriter(clsFile.getPath()));

			this.monitor.worked(10); // 10% 진행
			writer.write(packageStr(fileInfo));
			writer.newLine();
			writer.newLine();

			this.monitor.worked(10); // 10% 진행
			writer.write(importStr(fieldList));
			writer.newLine();
			writer.newLine();

			this.monitor.worked(10); // 10% 진행
			writer.write(getJavaDocDesc(fileInfo));
			writer.newLine();
			writer.write(classStrTop(fileInfo));
			writer.newLine();
			writer.newLine();

			writer.write(fieldStr(fieldList));
			writer.write(methodStr(fieldList));

			this.monitor.worked(10); // 10% 진행
			writer.write(classStrBottom(fileInfo));
			writer.flush();

			isSuccess = true;
//			if(shell != null) {
//				// UI 스레드에서 MessageDialog 호출
//		        Display.getDefault().asyncExec(() -> {
//		            if (shell != null) {
//		            	MessageDialog.openInformation(
//						shell,
//						Message.editor_btn_save_suc,
//						"VO Class File 생성 완료되었습니다.");
//		            }
//		        });
//			}

			// 파일이 저장된 후 Eclipse 리소스 새로고침
	        refreshPackageFolder(clsFile);
		} catch (Exception e) {
			if(shell != null) {
				Display.getDefault().asyncExec(() -> {
		            if (shell != null) {
		            	MessageDialog.openInformation(
						shell,
						Message.editor_btn_save_err,
						e.getMessage());
		            }
		        });
			}

			// 예외 발생 시 기존 파일 내용 복원
	        try (BufferedWriter backupWriter = new BufferedWriter(new FileWriter(clsFile))) {
	            for (String line : backupContent) {
	                backupWriter.write(line);
	                backupWriter.newLine();
	            }
	            backupWriter.flush();
	        } catch (IOException backupException) {
	            backupException.printStackTrace();
	        }
		}
		finally {
			if(writer != null) {
				try {
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
			}
		}

		return isSuccess;
	}

	private String packageStr(FileInfo fileInfo) {
		return "package "+fileInfo.getPackageName()+SEMICLONE;
	}

	private String importStr(List<FieldMeta> fieldList) {
		StringBuffer sb = new StringBuffer();
		
		String primitiveType = Arrays.toString(EditorGridProp.PRIMITIVE_TYPE.getDefaultArr());
		
		for(FieldMeta fm: fieldList) {
			if(primitiveType.contains(fm.getFieldType())) {
				continue;
			}
			if("List".equals(fm.getFieldType())) {
				if(!sb.toString().contains("java.util.List")) {
					sb.append("import "+"java.util.List"+SEMICLONE+NEWLINE);
				}
			}
			if("BigDecimal".equals(fm.getFieldType())) {
				if(!sb.toString().contains("java.math.BigDecimal")) {
					sb.append("import "+"java.math.BigDecimal"+SEMICLONE+NEWLINE);
				}
			}
			if("Date".equals(fm.getFieldType())) {
				if(!sb.toString().contains("java.util.Date")) {
					sb.append("import "+"java.util.Date"+SEMICLONE+NEWLINE);
				}
			}
			
			// 기본 타입이 아닌 경우, 참조 클래스 import 추가
		    if (!StringUtil.isEmpty(fm.getRefClass()) && !isPrimitiveType(fm.getRefClass())) {
		        if (!sb.toString().contains(fm.getRefClass())) {
		            sb.append("import " + fm.getRefClass() + SEMICLONE + NEWLINE);
		        }
		    }
		}

		if(fieldList != null) {
			sb.append("import "+ImportVoClass+SEMICLONE+NEWLINE);
			sb.append("import com.sef.core.annotaion.ColumnLength"+SEMICLONE+NEWLINE);
			sb.append("import com.sef.core.annotaion.ColumnName"+SEMICLONE+NEWLINE);
			sb.append("import com.sef.core.annotaion.InitValue"+SEMICLONE);
		}

		return sb.toString();
	}

	// 클래스 상단 (시작)
	private String classStrTop(FileInfo fileInfo) {
		return "public class "+fileInfo.getClassNameEn()+" extends "+extendVoClass+" "+CURLYBRACKETS_OPEN;
	}

	// 클래스 하단 (끝)
	private String classStrBottom(FileInfo fileInfo) {
		return CURLYBRACKETS_CLOSE;
	}

	// 필드
	private String fieldStr(List<FieldMeta> fieldList) throws InterruptedException {
		StringBuffer sb = new StringBuffer();
		for(FieldMeta fm: fieldList) {

			// 설명
			if(!StringUtil.isEmpty(fm.getFieldDesc())) {
				sb.append(TAB+"/**"+NEWLINE);
				sb.append(TAB+"* "+fm.getFieldDesc()+NEWLINE);
				sb.append(TAB+"*/"+NEWLINE);
			}
			// 한글명
			sb.append(TAB+TagName.COLUMNNAME.getDefaultName()+ROUNDBRACKETS_OPEN+'"'+fm.getFieldKor()+'"'+ROUNDBRACKETS_CLOSE);
			sb.append(NEWLINE);
			// 데이터길이
			if(!"0".equals(fm.getFieldScale())) { // 소수점있을겨우 value=0, scale=0 형식
				sb.append(TAB+TagName.COLUMNlENGTH.getDefaultName()+ROUNDBRACKETS_OPEN+"value="+fm.getFieldLen()+", scale="+fm.getFieldScale()+ROUNDBRACKETS_CLOSE);
				sb.append(NEWLINE);
			}else {
				sb.append(TAB+TagName.COLUMNlENGTH.getDefaultName()+ROUNDBRACKETS_OPEN+fm.getFieldLen()+ROUNDBRACKETS_CLOSE);
				sb.append(NEWLINE);
			}
			// 초기값
			if(!StringUtil.isEmpty(fm.getFieldInitValue())) {
				sb.append(TAB+TagName.INITVALUE.getDefaultName()+ROUNDBRACKETS_OPEN+'"'+fm.getFieldInitValue()+'"'+ROUNDBRACKETS_CLOSE);
				sb.append(NEWLINE);
			}
			// 필드
			sb.append(TAB+"private "+getRefType(fm)+" "+fm.getFieldEnc()+SEMICLONE);
			sb.append(NEWLINE);
			sb.append(NEWLINE);

			 monitor.worked(30 / fieldList.size()); // 데이터 행 추가 시 진행 상황 갱신
			 Thread.sleep(100);
		}
		return sb.toString();
	}

	// 메소드 생성
	private String methodStr(List<FieldMeta> fieldList) throws InterruptedException {
		StringBuffer sb = new StringBuffer();
		for(int i=0; i<fieldList.size(); i++) {
			FieldMeta fm = fieldList.get(i);
			sb.append(description(fm.getFieldKor(), GETTER));
			sb.append(NEWLINE);
			sb.append(getterMethod(fm, i));
			sb.append(NEWLINE);
			sb.append(NEWLINE);
			sb.append(description(fm.getFieldKor(), SETTER));
			sb.append(NEWLINE);
			sb.append(setterMethod(fm, i));
			sb.append(NEWLINE);
			sb.append(NEWLINE);

			monitor.worked(30 / fieldList.size()); // 데이터 행 추가 시 진행 상황 갱신
			Thread.sleep(50);
		}
		return sb.toString();
	}

	// 메소드 설명(주석)
	private String description(String fieldName, String type) {
		StringBuffer sb = new StringBuffer();
		sb.append(TAB+"/**").append(NEWLINE);
		sb.append(TAB+"* ").append(fieldName + " " + type + " Method").append(NEWLINE);
//		sb.append(TAB+"* ").append(NEWLINE);
//		sb.append(TAB+"* @return "+ fieldName).append(NEWLINE);
		sb.append(TAB+"*/");

		return sb.toString();
	}

	/**
	 *  get메소드
	 * @param field
	 * @param index
	 * @return
	 */
	private String getterMethod(FieldMeta field, int index) {
		StringBuffer sb = new StringBuffer();

	    // 필드명과 타입 가져오기
	    String fieldName = field.getFieldEnc();
	    String methodPrefix;

	    // boolean 타입일 경우 'is'로, 그렇지 않으면 'get'으로 시작
	    if (field.getFieldType().equalsIgnoreCase("boolean")) {
	        methodPrefix = fieldName.startsWith("is") ? fieldName : "is" + StringUtil.changeFirstCharacterCase(fieldName, true);
	    } else {
	        methodPrefix = "get" + StringUtil.changeFirstCharacterCase(fieldName, true);
	    }

	    // 메서드 작성
	    sb.append(TAB + "public " + getRefType(field) + " " + methodPrefix)
	            .append(ROUNDBRACKETS_OPEN + ROUNDBRACKETS_CLOSE).append(" " + CURLYBRACKETS_OPEN)
	            .append(NEWLINE);
	    sb.append(TAB + TAB + "this." + fieldName + " = super.getValue" + ROUNDBRACKETS_OPEN + index + ROUNDBRACKETS_CLOSE)
	            .append(SEMICLONE)
	            .append(NEWLINE);
	    sb.append(TAB + TAB + "return " + fieldName + SEMICLONE)
	            .append(NEWLINE);
	    sb.append(TAB + CURLYBRACKETS_CLOSE);
	    return sb.toString();
	}

	/**
	 * set메소드
	 * @param field
	 * @param index
	 * @return
	 */
	private String setterMethod(FieldMeta field, int index) {
	    StringBuffer sb = new StringBuffer();

	    // Boolean 타입의 경우 set prefix 사용하여 메서드명 구성
	    String fieldName = field.getFieldEnc();
	    String methodName = "set" + (fieldName.startsWith("is") && field.getFieldType().equalsIgnoreCase("boolean")
	                                ? StringUtil.changeFirstCharacterCase(fieldName.substring(2), true)
	                                : StringUtil.changeFirstCharacterCase(fieldName, true));

	    sb.append(TAB + "public void " + methodName)
	            .append(ROUNDBRACKETS_OPEN + getRefType(field) + " " + fieldName + ROUNDBRACKETS_CLOSE)
	            .append(" " + CURLYBRACKETS_OPEN)
	            .append(NEWLINE);
	    sb.append(TAB + TAB + "super.setValue" + ROUNDBRACKETS_OPEN + index + ", " + fieldName + ROUNDBRACKETS_CLOSE + SEMICLONE)
	            .append(NEWLINE);
	    sb.append(TAB + TAB + "this." + fieldName + " = " + fieldName + SEMICLONE)
	            .append(NEWLINE);
	    sb.append(TAB + CURLYBRACKETS_CLOSE);
	    return sb.toString();
	}

	/**
	 *  Field type FullName 파싱
	 *  String int ... List<?> String[] ... 같은 Type 결과 도출
	 * @param FieldMeta
	 * @return Field type
	 */
	private String getRefType(FieldMeta field) {
		StringBuffer sb = new StringBuffer();

		String rsfType = field.getRefClass().substring(field.getRefClass().lastIndexOf(".")+1);
		if(field.isArray()) { 
			sb.append(rsfType+SQUAREBRACKETS_OPEN+SQUAREBRACKETS_CLOSE);
		}
		else if(Arrays.toString(EditorGridProp.GENERIC_TYPE.getDefaultArr()).contains(field.getFieldType())) {
			sb.append(field.getFieldType()+LT+ rsfType +GT);
		}
		else if(Arrays.toString(EditorGridProp.META_TYPE.getDefaultArr()).contains(field.getFieldType())){
			sb.append(rsfType);
		}
		else {
			sb.append(field.getFieldType());
		}

		return sb.toString();
	}

	private String getJavaDocDesc(FileInfo fileInfo) {
		StringBuffer sb = new StringBuffer();

		sb.append("/**"+NEWLINE);
		if(!StringUtil.isEmpty(fileInfo.getDescription())) {
			String[] descArr = fileInfo.getDescription().split("\n");
			for(String descStr : descArr) {
				sb.append(" * "+descStr+NEWLINE);
			}
		}
		else {
			sb.append(" * "+NEWLINE);
		}
		sb.append(" * "+TagName.CLASSNAME.getDefaultName()+TAB).append(fileInfo.getClassNameKo()+NEWLINE);
		sb.append(" * "+TagName.DATE.getDefaultName()+TAB+TAB).append(StringUtil.getCurrentDateString("yyyy. MM. dd.")+NEWLINE);
		sb.append(" * "+TagName.AUTHOR.getDefaultName()+TAB+TAB).append(fileInfo.getAuthor()+NEWLINE);
		sb.append(" * "+TagName.HISTORY.getDefaultName()+NEWLINE);
		sb.append(" * ----------------------------------------------------------------------------"+NEWLINE);
		sb.append(" * "+StringUtil.padRight("변경일", 18)+StringUtil.padRight("작성자", 20)+StringUtil.padRight("변경내용", 1)+NEWLINE);
		sb.append(" * ----------------------------------------------------------------------------"+NEWLINE);
		sb.append(" * "+StringUtil.padRight(StringUtil.getCurrentDateString("yyyy. MM. dd."), 20)+
						StringUtil.padRight(fileInfo.getAuthor(), 20)+StringUtil.padRight("최초작성", 1)+NEWLINE);
		sb.append(" * ----------------------------------------------------------------------------"+NEWLINE);
		sb.append(" *"+NEWLINE);
		sb.append(" */");

		return sb.toString();
	}

	/**
	 *  패키지 폴더 새로고침 메서드
	 * @param clsFile
	 */
	private void refreshPackageFolder(File clsFile) {
	    try {
	        IFile ifile = ResourcesPlugin.getWorkspace().getRoot().getFileForLocation(new Path(clsFile.getAbsolutePath()));

	        if (ifile != null) {
	            IContainer container = ifile.getParent();
	            container.refreshLocal(IResource.DEPTH_INFINITE, null);
	        }
	    } catch (CoreException e) {
	        e.printStackTrace();
	    }
	}
	
	
	/**
	 * 기본 타입 리스트와 비교해 참조 클래스가 기본 타입인지 확인하는 헬퍼 메서드
	 * @param refClass
	 * @return
	 */	
	private boolean isPrimitiveType(String refClass) {
	    for (String type : EditorGridProp.PRIMITIVE_TYPE.getDefaultArr()) {
	        if (refClass.contains(type)) {
	            return true;
	        }
	    }
	    return false;
	}
}
