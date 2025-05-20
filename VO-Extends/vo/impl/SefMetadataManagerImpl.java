package com.sef.core.vo.impl;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.sef.core.annotaion.ColumnLength;
import com.sef.core.annotaion.ColumnName;
import com.sef.core.annotaion.InitValue;
import com.sef.core.util.ClassUtil;
import com.sef.core.vo.FieldMeta;
import com.sef.core.vo.MethodHolder;
import com.sef.core.vo.Reflector;
import com.sef.core.vo.SefAbstractVo;
import com.sef.core.vo.SefMetaManager;
import com.sef.core.vo.VoMeta;

/**
 * <pre>
 * 1.개요         : MetaData 관리 SvcImpl
 * 2.처리내용     : MetaData DI
 * </pre>
 * @Class Name    : SefMetadataManagerImpl.java
 * @date          : 2024. 9. 19.
 * @author        : OU14230 / ChoiKyuMin
 * @history       :
 * ----------------------------------------------------------------------------
 *   변경일         작성자                     변경내용
 * ----------------------------------------------------------------------------
 * 2024. 9. 19.    OU14230 / ChoiKyuMin       최초작성
 * ----------------------------------------------------------------------------
 *
 */
public class SefMetadataManagerImpl implements SefMetaManager{

	protected ClassLoader classLoader = Thread.currentThread().getContextClassLoader();

	private static SefMetaManager sefMetaManager;
	private Map<Class<?>, Reflector> pojoReflectors = new ConcurrentHashMap<Class<?>, Reflector>();

	protected SefMetadataManagerImpl() {
	}

	public static SefMetaManager getInstance() {
		if (sefMetaManager == null)
			sefMetaManager = new SefMetadataManagerImpl();

		return sefMetaManager;
	}

	/**
	 * <pre>
	 * VO Class MetaData 조회
	 * </pre>
	 * @mathod        : getMetadata
	 * @date          : 2024. 9. 11.
	 * @param voClass
	 * @return
	 */
	@Override
	public VoMeta getMetadata(Class<?> voClass) {

		VoMeta voMeta = new VoMeta();

		Map<String, Integer> namedMap = new HashMap<String, Integer>();
		Map<String, MethodHolder> methods = new HashMap<String, MethodHolder>();

		// 상속 DTO Class 필드
		List<Field> fields = ClassUtil.getAllFields(voClass);
		voMeta.setFieldCount(fields.size());

		// SefAbstractVo Class 필드
		List<Field> sefAbVofields = ClassUtil.getAllFields(SefAbstractVo.class);
		voMeta.setSefFieldCount(sefAbVofields.size());

		// 두개 필드 병합
		fields.addAll(sefAbVofields);

		List<FieldMeta> fieldMetas = new ArrayList<FieldMeta>();

		int namedMapIdx = 0;
		for(Field field : fields) {

			// @ColumName Value 값 Get
			ColumnName colName = field.getAnnotation(ColumnName.class);
			// @ColumnLength Value 값 Get
			ColumnLength colLen = field.getAnnotation(ColumnLength.class);
			// @InitValue Value 값 Get
			InitValue initValue = field.getAnnotation(InitValue.class);

			FieldMeta fieldMeta = new FieldMeta();
			fieldMeta.setFieldName(field.getName());
			if(colName != null) {
				fieldMeta.setColumnName(colName.value());
			}
			if(colLen != null) {
				fieldMeta.setColumnLength(colLen.value());
			}
			if(initValue != null) {
				fieldMeta.setInitValue(initValue.value());
			}

			fieldMeta.setFieldType(field.getType());

			// 배열 여부
			if(field.getType().isArray()) {
				fieldMeta.setArray(true);
			}

			// Collection 여부
	        if (Collection.class.isAssignableFrom(field.getType())) {
	        	fieldMeta.setCollection(true);
	        }
			fieldMetas.add(fieldMeta);

			MethodHolder methodHolder = ClassUtil.getMethodHolder(field);
			methods.put(field.getName(), methodHolder);
			namedMap.put(field.getName(), namedMapIdx++);
		}

		voMeta.setFields(fieldMetas);
		voMeta.setMethods(methods);
		voMeta.setNamedMap(namedMap);

		return voMeta;
	}

	@Override
	public VoMeta getMetadata(String voClassName) {
		Class<?> voClass = null;
		try {
			voClass = classLoader.loadClass(voClassName);
		} catch (ClassNotFoundException e) {
			throw new IllegalArgumentException(voClassName + " does not exist", e);
		}

		return getMetadata(voClass);
	}

	@Override
	public void setClassLoader(ClassLoader classLoader) {
		this.classLoader = classLoader;
	}

	@Override
	public Reflector getReflector(String voClassName) {
		try {
			Class<?> cls = classLoader.loadClass(voClassName);
//			Class<?> cls = Class.forName(voClassName);
			return getReflector(cls);
		} catch (ClassNotFoundException e) {
			throw new IllegalArgumentException(voClassName + " does not exist", e);
		}
	}

	@Override
	public Reflector getReflector(Class<?> cls) {
		Reflector reflector = pojoReflectors.get(cls);

		if (reflector == null) {
			VoMeta metadata = getMetadata(cls);
			reflector = new PojoReflector(metadata);
			pojoReflectors.put(cls, reflector);
		}
		return reflector;
	}

	@Override
	public boolean isThrowExceptionWhenTheSameFieldnameExist() {
		// TODO Auto-generated method stub
		return false;
	}
}
