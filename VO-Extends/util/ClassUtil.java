package com.sef.core.util;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.sef.core.vo.MethodHolder;
import com.sef.core.vo.SefAbstractVo;

/**
 * <pre>
 * 1.개요         : VO Class Util
 * 2.처리내용     : Reflaction Class 함수 정의
 * </pre>
 * @Class Name    : ClassUtil.java
 * @date          : 2024. 9. 11.
 * @author        : OU14230 / ChoiKyuMin
 * @history       :
 * ----------------------------------------------------------------------------
 *   변경일         작성자                     변경내용
 * ----------------------------------------------------------------------------
 * 2024. 9. 11.    OU14230 / ChoiKyuMin       최초작성
 * ----------------------------------------------------------------------------
 *
 */
public class ClassUtil {

	/**
	 * <pre>
	 * Class Fields List 반환
	 * </pre>
	 * @mathod        : getAllFields
	 * @date          : 2024. 9. 11.
	 * @author        : OU14230 / ChoiKyuMin
	 * @param cls
	 * @return
	 */
	public static List<Field> getAllFields(Class<?> cls) {
		List<Field> fieldList = new ArrayList<Field>();

		Field[] fieldArrary = cls.getDeclaredFields();

		fieldList.addAll(Arrays.asList(fieldArrary));

		Class<?> superclass = cls.getSuperclass();
		if (superclass != null) {
			if (superclass == java.lang.Object.class || superclass == SefAbstractVo.class)
				return fieldList;

			List<Field> superFields = getAllFields(cls.getSuperclass());
			if (superFields != null)
				fieldList.addAll(superFields);
		}

		return fieldList;
	}

	/**
	 * Field의 Getter와 Setter 메소드를 가지고 있는 MethodHolder를 리턴. Field의 Getter나
	 * Setter가 존재하지 않는 경우 null을 리턴.
	 *
	 * @param field
	 * @param methodName
	 * @return MethodHolder including getter/setter method
	 * @throws NoSuchMethodException
	 */
	public static MethodHolder getMethodHolder(Field field) {
		String methodName = getAccessorName(field.getName());

		try {
			return getMethodHolder(field, methodName);
		} catch (NoSuchMethodException e) {
			methodName = changeFirstCharacterCase(field.getName(), true);
			try {
				return getMethodHolder(field, methodName);
			} catch (NoSuchMethodException e2) {
				return null;
			}
		}
	}

	/**
	 * Field의 Getter와 Setter 메소드를 가지고 있는 MethodHolder를 리턴. Field의 Getter나
	 * Setter가 존재하지 않는 경우 null을 리턴.
	 *
	 * @param field
	 * @param methodName
	 * @return
	 * @throws NoSuchMethodException
	 */
	private static MethodHolder getMethodHolder(Field field, String methodName) throws NoSuchMethodException {
		Method getter = null;

		try {
			getter = field.getDeclaringClass().getDeclaredMethod("get" + methodName, null);
		} catch (NoSuchMethodException e) {
			if (field.getType() == boolean.class)
				getter = field.getDeclaringClass().getDeclaredMethod("is" + methodName, null);
			else
				throw e;
		}

		Method setter = field.getDeclaringClass().getDeclaredMethod("set" + methodName, field.getType());

		if (getter != null && setter != null)
			return new MethodHolder(setter, getter);
		return null;
	}

	/**
	 * <pre>
	 * 메소드명Get
	 * </pre>
	 * @mathod        : getAccessorName
	 * @date          : 2024. 9. 19.
	 * @author        : OU14230 / ChoiKyuMin
	 * @param fieldName
	 * @return
	 */
	public static String getAccessorName(String fieldName) {
		char[] nameChar = fieldName.toCharArray();

		if (nameChar.length > 0
				&& Character.isLowerCase(nameChar[0])
				&& (nameChar.length == 1 || !Character.isUpperCase(nameChar[1]))) {
			fieldName = changeFirstCharacterCase(fieldName, true);
		}
		return fieldName;
	}

	/**
	 * <pre>
	 * 첫자 대/소 문자변경 true/false
	 * </pre>
	 * @mathod        : changeFirstCharacterCase
	 * @date          : 2024. 9. 19.
	 * @author        : OU14230 / ChoiKyuMin
	 * @param str
	 * @param capitalize
	 * @return
	 */
	public static String changeFirstCharacterCase(String str, boolean capitalize) {
		if (str == null || str.length() == 0)
			return str;
		StringBuilder sb = new StringBuilder(str.length());
		if (capitalize)
			sb.append(Character.toUpperCase(str.charAt(0)));
		else
			sb.append(Character.toLowerCase(str.charAt(0)));

		sb.append(str.substring(1));

		return sb.toString();
	}
}
