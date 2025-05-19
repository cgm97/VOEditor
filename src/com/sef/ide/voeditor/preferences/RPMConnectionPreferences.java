package com.sef.ide.voeditor.preferences;

import org.eclipse.core.runtime.preferences.AbstractPreferenceInitializer;
import org.eclipse.jface.preference.IPreferenceStore;

import com.sef.ide.voeditor.RPMConnectActivator;

/**
 * <pre>
 * 1.개요          : RPM project 의 Properties
 * 2.처리내용       : Properties 선언
 * </pre>
 * @ClassName     : RPMConnectionPreferences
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
public class RPMConnectionPreferences extends AbstractPreferenceInitializer {

	@Override
	public void initializeDefaultPreferences() {
		IPreferenceStore store = RPMConnectActivator.getDefault().getPreferenceStore();		
		store.setDefault("RPMConnetion_LOC_RPS_URL", "http://localhost:8180/rp");
		store.setDefault("RPMConnetion_DEV_RPS_URL", "http://brps.joynbiz.co.kr/rp");
		store.setDefault("RPMConnetion_GET_MetaColumns_ACTION", "/VOEditorPlugIn/listTableColumns.ap");
		
		store.setDefault("extendVoClassName", "RpmAbstractVo");
		store.setDefault("extendVoClassImport", "com.bnk.rpm.co.RpmAbstractVo");
	}
}
