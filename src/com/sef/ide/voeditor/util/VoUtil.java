package com.sef.ide.voeditor.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.eclipse.core.resources.IFile;
import org.eclipse.core.resources.IProject;
import org.eclipse.jdt.core.IAnnotation;
import org.eclipse.jdt.core.ICompilationUnit;
import org.eclipse.jdt.core.IField;
import org.eclipse.jdt.core.IJavaElement;
import org.eclipse.jdt.core.ISourceRange;
import org.eclipse.jdt.core.IType;
import org.eclipse.jdt.core.JavaModelException;
import org.eclipse.jdt.core.Signature;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import com.sef.ide.voeditor.messages.Message;
import com.sef.ide.voeditor.tag.EditorGridProp;
import com.sef.ide.voeditor.vo.ColumnMeta;
import com.sef.ide.voeditor.vo.FieldMeta;
import com.sef.ide.voeditor.vo.FileInfo;
import com.sef.ide.voeditor.vo.TableMeta;

/**
 * <pre>
 * 1.개요          : VoUtil
 * 2.처리내용       : VO 관련 Util
 * </pre>
 * @ClassName     : VoUtil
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
public class VoUtil {

	/**
	 * field의 필드메타 get
	 * @param icu
	 * @return
	 * @throws JavaModelException
	 */
	public static ArrayList<FieldMeta> getFieldMetaList(ICompilationUnit icu) throws JavaModelException{
		return getFieldMetaList(icu,0);
	}
	/**
	 * deepth 처리 0 부모 1 자식
	 * @param icu
	 * @param deepth
	 * @return
	 * @throws JavaModelException
	 */
	public static ArrayList<FieldMeta> getFieldMetaList(ICompilationUnit icu, int deepth) throws JavaModelException {
		
		ArrayList<FieldMeta> result = new ArrayList<>();
		IType type = icu.getAllTypes()[0];
		IField[] fields = type.getFields();
		
		for (int i = 0; i < fields.length; ++i) {
			IField field = fields[i];
            
			String fieldName = field.getElementName();
			String fieldType = Signature.toString(Signature.getTypeErasure(Signature.getElementType(field.getTypeSignature())));		
			
			IAnnotation columnNameAnn = field.getAnnotation("ColumnName");
			IAnnotation columnLengthAnn = field.getAnnotation("ColumnLength");
			IAnnotation inValueAnn = field.getAnnotation("InitValue");
			
			String colName = ""; // ColunmName
			if(columnNameAnn.exists()) {
				colName = (String) columnNameAnn.getMemberValuePairs()[0].getValue();
			}

			String colLen = "0"; // ColunmLength
			String colScale = "0"; // ColunmLength Scale
			if(columnLengthAnn.exists()) {
				colLen = String.valueOf(columnLengthAnn.getMemberValuePairs()[0].getValue());
				if(columnLengthAnn.getMemberValuePairs().length > 1) {
					colScale = String.valueOf(columnLengthAnn.getMemberValuePairs()[1].getValue());					
				}
			}
			
			String initValue = ""; // InitValue
			if(inValueAnn.exists()) {
				initValue = (String) inValueAnn.getMemberValuePairs()[0].getValue();
			}
			// 필드의 Description
            ISourceRange range = field.getJavadocRange();
            String desc = "";
            if (range != null) {
                String source = field.getCompilationUnit().getSource();
                String javadoc = source.substring(range.getOffset(), range.getOffset() + range.getLength());
                desc = javadoc.replaceAll("/\\*\\*|\\*/", "").replaceAll("\\n\\s*\\*\\s*", "\n").trim();
            }
				
			FieldMeta fieldMeta = new FieldMeta();
			fieldMeta.setFieldEnc(fieldName);
			fieldMeta.setFieldKor(colName);
			fieldMeta.setFieldLen(colLen);
			fieldMeta.setFieldScale(colScale);
			fieldMeta.setFieldDesc(desc);
			fieldMeta.setFieldInitValue(initValue);
	    
			String typeStr = getQualifiedName(type, fieldType);			
			
			// 배열 확인
			if(field.getTypeSignature().contains("[")){
				fieldMeta.setArray(true);
				fieldMeta.setFieldType("Array");
				fieldMeta.setRefClass(typeStr.contains(".") ? typeStr.substring(typeStr.lastIndexOf(".")+1) : typeStr);
			}
			
			// 제너릭타입 확인
			else if(Arrays.toString(EditorGridProp.GENERIC_TYPE.getDefaultArr()).contains(typeStr)) {
				
				String refClass = getGenericTypeQN(field,type);
				fieldMeta.setFieldType(EditorGridProp.GENERIC_TYPE.getDefaultArr()[0]);
				fieldMeta.setRefClass(refClass);
				
				if(StringUtil.matchVoName(refClass)) {
					ArrayList<FieldMeta> childList = getFieldMetaList(getCompilationUnit(type, refClass), 1);
					
					fieldMeta.setFieldLen(calculateVoLength(childList));
					fieldMeta.setChildren(childList);		
				}
			}
			
			// VO 객체 타입 확인
			else if(StringUtil.matchVoName(typeStr)) {
			    // typeStr에 "DTO" 또는 "VO"가 포함되어 있을 경우 수행할 작업
			    fieldMeta.setFieldType(EditorGridProp.META_TYPE.getDefaultArr()[0]); // VO
			    fieldMeta.setRefClass(typeStr);
			    
				ArrayList<FieldMeta> childList = getFieldMetaList(getCompilationUnit(type, typeStr), 1);

				fieldMeta.setFieldLen(calculateVoLength(childList));
				fieldMeta.setChildren(childList);	
			}
			else {
				fieldMeta.setFieldType(fieldType);
				fieldMeta.setRefClass("");
			}
			
			if(deepth == 0) {
				fieldMeta.setParent(true);
			}
			result.add(fieldMeta);
		}

		return result;
	}
	
	/**
	 * 선택된 파일 정보 파싱
	 * @param file
	 * @param fileInfo
	 */
	public static void setFileInfo(IFile file, FileInfo fileInfo) {
		String fileName = file.getName();
		
		IProject project = file.getProject();		
		String filePath = file.getFullPath().toString();
		String pkg = filePath.substring(
				filePath.indexOf(project.getFullPath().toString()) + project.getFullPath().toString().length() + 1,
				filePath.indexOf(fileName) - 1);
		
		fileName = fileName.replaceAll("." + file.getFileExtension(), "");
		
        fileInfo.setClassNameEn(fileName);
        fileInfo.setPackageName(pkg.replace("src/", "").replace("main/", "").replace("java/", "").replace('/', '.'));
        fileInfo.setLocation(file.getLocation().removeLastSegments(1).toOSString());
	}
	
	/**
	 * JSON 문자열을 TableMeta List로 변환
	 * @param recvJson
	 * @return
	 * @throws Exception
	 */
	public static List<TableMeta> parseJsonToMeta(String recvJson) throws Exception {
		// JSON 문자열을 JSONArray로 파싱
		JSONParser jsonParser = new JSONParser();
        JSONArray jsonArray = (JSONArray) jsonParser.parse(recvJson);
		
        List<TableMeta> tableMetaList = new ArrayList<>();

        for (Object obj : jsonArray) {
            JSONObject jsonObject = (JSONObject) obj;
            TableMeta tableMeta = new TableMeta();
            tableMeta.setTableName((String) jsonObject.get(Message.tableName));	            
            tableMeta.setTableDesc((String) jsonObject.get(Message.tableComment));
            tableMeta.setColumnName((String) jsonObject.get(Message.colName));
            tableMeta.setColumnDesc((String) jsonObject.get(Message.colComment));
            tableMeta.setColumnType((String) jsonObject.get(Message.dataType));
            tableMeta.setColumnLength(String.valueOf(jsonObject.get(Message.dataLength)));
            tableMeta.setColumnScale(jsonObject.get(Message.dataScale) == null ? "0":String.valueOf(jsonObject.get(Message.dataScale)));
            tableMeta.setColumnPk((String) jsonObject.get(Message.nullAble));	            
            tableMeta.setColumnInitValue((String) jsonObject.get(Message.initValue));
                
            tableMetaList.add(tableMeta);
        }
		return tableMetaList;
    }
	
    /**
     *  Java VO 형태로 변경
     * @param meta
     * @return
     */
    public static ColumnMeta changeVoMetaType(ColumnMeta meta) {	
    	String name = meta.getColumnName();
    	String type = meta.getColumnType();
    	
    	if("CHAR".equals(type) || "VARCHAR2".equals(type)) {
    		type = EditorGridProp.TYPE_NAME.getDefaultArr()[0];
    	}
    	else if("NUMBER".equals(type)) {
    		if(Integer.valueOf(meta.getColumnScale()) > 0) {
    			type = EditorGridProp.TYPE_NAME.getDefaultArr()[3]; // double
    		}
    		else {
    			type = EditorGridProp.TYPE_NAME.getDefaultArr()[1]; // int    			
    		}
    	}
    	meta.setColumnName(StringUtil.changeSnakeToCamel(name));
    	meta.setColumnType(type);
    	meta.setColumnInitValue(StringUtil.replaceMetaStr(meta.getColumnInitValue()));
    	return meta;
    }
	
	/**
	 * Type get
	 * @param type
	 * @param className
	 * @return
	 * @throws JavaModelException
	 */
	private static IType getType(IType type, String className) throws JavaModelException {
		String name = className;
		if (className == null && !type.getFullyQualifiedName().equals(Object.class.getName())) {
			name = Object.class.getName();
		}

		if (name != null) {
			if (type.isBinary()) {
				return type.getJavaProject().findType(name);
			} else {
				String resolvedName = getQualifiedName(type, name);
				return resolvedName == null ? null : type.getJavaProject().findType(resolvedName);
			}
		} else {
			return null;
		}
	}
	
	/**
	 * List 또는 Map 제너릭 타입이 Vo 객체일경우
	 * @param field
	 * @param type
	 * @return
	 */
	private static String getGenericTypeQN(IField field, IType type) {
		String genericTypeQN = "";

		try {
			String[] genericTypenames = Signature.getTypeArguments(field.getTypeSignature());
			if (genericTypenames != null && genericTypenames.length > 0) {
				if (type.isBinary()) {
					return genericTypenames[0].substring(1, genericTypenames[0].length() - 1);
				}

				String genericTypeName = Signature.getSignatureSimpleName(Signature.getSimpleName(genericTypenames[0]));
				IType supportiveType = getType(type, genericTypeName);
				genericTypeQN = supportiveType.getFullyQualifiedName();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return genericTypeQN;
	}
	
	/**
	 * Type Class Package get
	 * @param type
	 * @param fieldType
	 * @return
	 * @throws JavaModelException
	 */
	private static String getQualifiedName(IType type, String fieldType) throws JavaModelException {
		String[][] resolvedNames = type.resolveType(fieldType);

		return resolvedNames != null && resolvedNames.length > 0 && resolvedNames[0][0]!=null
				? resolvedNames[0][0] + "." + resolvedNames[0][1]
				: fieldType;
	}	
	
	/**
	 * ICompilationUnit 가져오기
	 * @param type
	 * @param refClass
	 * @return
	 */
	public static ICompilationUnit getCompilationUnit(IType type, String refClass) {
		try {
			IType retType = getType(type, refClass);
			return retType.getCompilationUnit();
		} catch (JavaModelException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	/**
	 * Child VO List Length
	 * @param list
	 * @return
	 */
	public static String calculateVoLength(List<FieldMeta> list) {
		int totalLengthVo = 0;
		 for(FieldMeta fm : list) {
			 totalLengthVo = totalLengthVo + Integer.valueOf(fm.getFieldLen());
		 }
		 return String.valueOf(totalLengthVo);
	}
}
