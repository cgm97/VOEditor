package com.sef.ide.voeditor.util;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.jdt.core.ICompilationUnit;
import org.eclipse.jdt.core.dom.ASTParser;
import org.eclipse.jdt.core.dom.CompilationUnit;
import org.eclipse.jdt.core.dom.FieldDeclaration;
import org.eclipse.jdt.core.dom.Javadoc;
import org.eclipse.jdt.core.dom.MethodDeclaration;
import org.eclipse.jdt.core.dom.TagElement;
import org.eclipse.jdt.core.dom.TypeDeclaration;

import com.sef.ide.voeditor.tag.TagName;

/**
 * <pre>
 * 1.개요          : JavaDoc Util
 * 2.처리내용       : 선택된 파일 JavaDoc parser
 * </pre>
 * @ClassName     : JavaDocUtil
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
public class JavaDocUtil {
	
	public static TypeDeclaration getTypeDeclaration(ICompilationUnit icu) {
		ASTParser parser = ASTParser.newParser(3);
		parser.setResolveBindings(true);
		parser.setSource(icu);
		CompilationUnit cu = (CompilationUnit) parser.createAST((IProgressMonitor) null);
		List typelist = cu.types();
		if (typelist.size() == 0) {
			return null;
		} else {
			TypeDeclaration td = (TypeDeclaration) typelist.get(0);
			return td;
		}
	}
	
	/**
	 * 파일 JavaDoc getField
	 * @param icu
	 * @return
	 */
	public static FieldDeclaration[] getFields(ICompilationUnit icu) {		
		return getTypeDeclaration(icu).getFields();
	}
	
	/**
	 * 파일 JavaDoc getMethods
	 * @param icu
	 * @return
	 */
	public static MethodDeclaration[] getMethods(ICompilationUnit icu) {		
		return getTypeDeclaration(icu).getMethods();
	}
	
	/**
	 * 어노테이션 Key Value parse
	 * @param jdoc
	 * @return
	 */
	public static Map<String, String> generateJdocTagsMap(Javadoc jdoc) {
		Map<String, String> jdocTags = new HashMap<String, String>();
		if (jdoc != null) {
			List taglist = jdoc.tags();

			for (int j = 0; j < taglist.size(); ++j) {
				TagElement tag = (TagElement) taglist.get(j);
				String tagname = tag.getTagName();
				String tagvalue = "";
				if (tagname == null) {
					tagname = TagName.DESCRIPTION.getDefaultName();
				} 
//				else {
//					tagname = TagUtil.getDefaultTagName(tagname);
//				}

				if (!tagname.equals(TagName.PARAM.getDefaultName())) {
					List fraglist = tag.fragments();
					for (int k = 0; k < fraglist.size(); ++k) {
						if (k == fraglist.size() - 1) {
							tagvalue = tagvalue.concat(fraglist.get(k).toString().trim());
						} else {
							tagvalue = tagvalue.concat(fraglist.get(k).toString().trim().concat("\r\n"));
						}
					}

					if (tagname.startsWith("@")) {
						jdocTags.put(tagname, tagvalue.replace(":", ""));
					}
				}
			}
		}

		return jdocTags;
	}	
}
