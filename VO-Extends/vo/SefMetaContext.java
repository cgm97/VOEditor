package com.sef.core.vo;

import com.sef.core.vo.impl.SefMetadataManagerImpl;

public class SefMetaContext {

	private static SefMetaManager metaManager = SefMetadataManagerImpl.getInstance();

	public void setMetaManager(SefMetaManager metaManager) {
		SefMetaContext.metaManager = metaManager;
	}

	public static SefMetaManager getMetaManager() {
		return metaManager;
	}

}
