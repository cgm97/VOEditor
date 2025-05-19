package com.sef.ide.voeditor;

import org.eclipse.jface.preference.IPreferenceStore;
import org.eclipse.ui.plugin.AbstractUIPlugin;
import org.osgi.framework.BundleContext;

/**
 * <pre>
 * 1.개요          : RPM project 의 Properties plugIn 상속
 * 2.처리내용       : RPMConnectionPreferences 부모상속 객체
 * </pre>
 * @ClassName     : RPMConnectActivator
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
public class RPMConnectActivator extends AbstractUIPlugin {
	
	// 플러그인 ID
    public static final String PLUGIN_ID = "com.sef.ide.voeditor.RPMConnectActivator"; 

    // 싱글톤 인스턴스
    private static RPMConnectActivator plugin;
    
    /**
     * 생성자
     */
    public RPMConnectActivator() {
        plugin = this;
    }

    /**
     * 플러그인이 시작될 때 호출됨
     */
    @Override
    public void start(BundleContext context) throws Exception {
        super.start(context);
    }

    /**
     * 플러그인이 종료될 때 호출됨
     */
    @Override
    public void stop(BundleContext context) throws Exception {
        plugin = null;
        super.stop(context);
    }

    /**
     * Activator 인스턴스를 반환하는 메서드
     */
    public static RPMConnectActivator getDefault() {
        return plugin;
    }

    /**
     * 플러그인의 PreferenceStore를 반환
     */
    @Override
    public IPreferenceStore getPreferenceStore() {
        return super.getPreferenceStore();
    }
}
