package com.sef.core.util;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.sef.core.vo.FieldMeta;
import com.sef.core.vo.Reflector;
import com.sef.core.vo.SefMetaContext;
import com.sef.core.vo.VoMeta;

/**
 * <pre>
 * 1.개요         : VO 관련 Util 정의
 * 2.처리내용     : VO Util 정의된 Class
 * </pre>
 * @Class Name    : voUtil.java
 * @date          : 2024. 10. 2.
 * @author        : OU14230 / ChoiKyuMin
 * @history       :
 * ----------------------------------------------------------------------------
 *   변경일         작성자                     변경내용
 * ----------------------------------------------------------------------------
 * 2024. 10. 2.    OU14230 / ChoiKyuMin       최초작성
 * ----------------------------------------------------------------------------
 *
 */
public class VoUtil {

	/**
	 * <pre>
	 * VO 객체를 Map으로 변환.
	 * </pre>
	 * @mathod        : toMap
	 * @date          : 2024. 10. 2.
	 * @author        : OU14230 / ChoiKyuMin
	 * @param vo
	 * @return
	 */
	public static Map<String, Object> toMap(Object vo) {
		Map<String, Object> map = new HashMap<String, Object>();

		VoMeta meta = SefMetaContext.getMetaManager().getMetadata(vo.getClass());
		Reflector reflector = SefMetaContext.getMetaManager().getReflector(vo.getClass());

		List<FieldMeta> fields = meta.getFields();

		for(int i=0; i<fields.size(); i++) {

			FieldMeta field = fields.get(i);

			try {
				Object data = reflector.getValue(vo, field.getFieldName());

				map.put(field.getFieldName(), data);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}

		return map;
	}

	/**
	 * <pre>
	 * Map으로부터 VO객체를 생성.
	 * </pre>
	 * @mathod        : fromMap
	 * @date          : 2024. 10. 2.
	 * @author        : OU14230 / ChoiKyuMin
	 * @param <T>
	 * @param sourceMap VO객체로 생성될 Map 객체. Map 안에 포함된 데이터는 일반 Primitive타입의 데이터와 List, Map 타입등이 있음.
	 * @param voClass	생성될 VO Class.
	 * @return
	 */
//	public static Object fromMap(Map<String, Object> map, Class<?> voClass) {
//		return fromMap(map, voClass.getName());
//	}
//
//	public static Object fromMap(Map<String, Object> map, String voClassName) {
//		VoMeta info = SefMetaContext.getMetaManager().getMetadata(voClassName);
//
//		Object obj = info.newInstance();
//		fromMap(map, obj);
//
//		return obj;
//	}
	/**
	 * <pre>
	 * Map으로부터 VO객체를 생성.
	 * </pre>
	 * @mathod        : fromMap
	 * @date          : 2024. 10. 4.
	 * @author        : OU14230 / ChoiKyuMin
	 * @param sourceMap VO객체로 생성될 Map 객체. Map 안에 포함된 데이터는 일반 Primitive타입의 데이터와 List, Map 타입등이 있음.
	 * @param obj		생성될 VO Class.
	 * @throws Exception
	 */
	public static void fromMap(Map<String, Object> sourceMap, Object obj) {
		VoMeta info = SefMetaContext.getMetaManager().getMetadata(obj.getClass());
		Reflector reflector = SefMetaContext.getMetaManager().getReflector(obj.getClass());

		List<FieldMeta> fields = info.getFields();

		for (int i = 0; i < fields.size(); i++) {
			FieldMeta field = fields.get(i);

			Object data = sourceMap.get(field.getFieldName());
			if (data == null) {
				continue;
			}

			reflector.setValue(obj, field.getFieldName(), data);
		}
// VO안에 List<VO> 가 있을 경우 해결방안?
	}

	/**
	 * <pre> Vo Class 복사
	 *	1) source(소스 Vo)의 모든 매핑을 dest(타겟 맵)으로 복사한다.
	 *	2) source(소스 vo)이 null인 경우에는 그대로 반환한다.
	 *	3) dest(타겟 vo)이 null인 경우에는 오류발생
	 * </pre>
	 * @mathod        : copyVo
	 * @date          : 2024. 10. 4.
	 * @author        : OU14230 / ChoiKyuMin
	 */
	public static void copy(Object source, Object target) {
		copy(source, target, true);
	}
	private static void copy(Object source, Object target, boolean typeCheck) {
		if (source == null) {
			return;
		}
		if (target == null) {
			throw new NullPointerException();
		}
/*
		VoMeta sourceVoMeta = SefMetaContext.getMetaManager().getMetadata(source.getClass());
		VoMeta targetVoMeta = SefMetaContext.getMetaManager().getMetadata(target.getClass());

		Reflector sourcReflector = SefMetaContext.getMetaManager().getReflector(source.getClass());
		Reflector targetReflector = SefMetaContext.getMetaManager().getReflector(target.getClass());

		Map<String, Integer> sourceNamedMap = sourceVoMeta.getNamedMap();
		Map<String, Integer> targetNamedMap = targetVoMeta.getNamedMap();

		for (Entry<String, Integer> entry : targetNamedMap.entrySet()) {
			String fieldName = entry.getKey();

			Integer targetIndex = entry.getValue();
			Integer sourceIndex = sourceNamedMap.get(fieldName);

			// 서로 같은 필드명이 있는지 확인
			if (sourceIndex != null) {
				FieldMeta sourceField = sourceVoMeta.getFields().get(sourceIndex);
				FieldMeta targetField = targetVoMeta.getFields().get(targetIndex);

				// typeCheck가 true인 경우 데이터 타입이 서로 다르면 해당 field는 copy하지 않고 pass
				if (typeCheck && (sourceField.getFieldType() != targetField.getFieldType()))
					continue;

				Object sourceValue = sourcReflector.getValue(source, sourceIndex);

				if (sourceValue == null) {
					targetReflector.setValue(target, targetIndex, null);
				} else {
					if (sourceField.isCollection()) {
						// "simple" property인지 확인
						if (BeanUtils.isSimpleProperty(sourceField.getFieldClass())) {
							@SuppressWarnings("unchecked")
							List<Object> sourceList = (List<Object>) sourceValue;
							List<Object> targetList = new ArrayList<Object>(sourceList);
							targetReflector.setValue(target, targetIndex, targetList);
						} else {
							VoMeta childVoMeta = sourceField.getVoMeta();
							@SuppressWarnings("unchecked")
							List<Object> sourceList = (List<Object>) sourceValue;
							List<Object> targetList = new ArrayList<Object>();

							for (Object childVo : sourceList) {
								Object newVo = childVoMeta.newInstance();
								VoUtil.copy(childVo, newVo);
								targetList.add(newVo);
							}
							targetReflector.setValue(target, targetIndex, targetList);
						}
					} else if (sourceField.isArray()) {
						// "simple" property인지 확인
						if (BeanUtils.isSimpleProperty(sourceField.getFieldClass())) {
							Object[] sourceArray = (Object[]) sourceValue;
							Object newArray = Array.newInstance(sourceField.getFieldClass(), sourceArray.length);

							System.arraycopy(sourceArray, 0, (Object[]) newArray, 0, sourceArray.length);

							targetReflector.setValue(target, targetIndex, newArray);
						} else {
							VoMeta childVoMeta = sourceField.getVoMeta();

							Object[] sourceArray = (Object[]) sourceValue;
							Object[] newArray = (Object[]) Array.newInstance(sourceField.getFieldClass(),
									sourceArray.length);

							for (int i = 0; i < sourceArray.length; i++) {
								Object newVo = childVoMeta.newInstance();
								VoUtil.copy(sourceArray[i], newVo);
								newArray[i] = newVo;
							}

							targetReflector.setValue(target, targetIndex, newArray);
						}
					} else if (BeanUtils.isSimpleValueType(sourceField.getFieldType())) {
						// case of simple type
//						if (sourceField.getFieldType().equals(String.class)) {
//							targetReflector.setValue(target, targetIndex, targetField.fromString((String) sourceValue));
//						} else {
//							targetReflector.setValue(target, targetIndex, sourceValue);
//						}
						targetReflector.setValue(target, targetIndex, sourceValue);
					} else {
						// case of complex type (custom vo)
						Object newVo = sourceField.newInstance();
						VoUtil.copy(sourceValue, newVo);
						targetReflector.setValue(target, targetIndex, newVo);
					}
				}
			}
		}
 */

		Reflector sourceReflector = SefMetaContext.getMetaManager().getReflector(source.getClass());
		Reflector targetReflector = SefMetaContext.getMetaManager().getReflector(target.getClass());

		VoMeta sourceMeta = SefMetaContext.getMetaManager().getMetadata(source.getClass());
//		VoMeta targetMeta = SefMetaContext.getMetaManager().getMetadata(target.getClass());

		for(int i=0; i < sourceMeta.getFields().size(); i++) {
			FieldMeta fm = sourceMeta.getFields().get(i);

			Object sourceValue = sourceReflector.getValue(source, fm.getFieldName());

			// sourceValue null이면 Pass
			if(sourceValue == null) {
				continue;
			}

			// 메소드가 없어서 오류 발생시 Pass
			try {
				targetReflector.setValue(target, fm.getFieldName(), sourceValue);
			} catch (Exception e) {
				continue;
			}
		}

	}
}
