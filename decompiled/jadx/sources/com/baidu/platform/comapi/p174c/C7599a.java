package com.baidu.platform.comapi.p174c;

import com.baidu.platform.comapi.cache.p175sp.AbsStoreClient;
import com.baidu.platform.comapi.cache.p175sp.SpStorageConfig;

/* JADX INFO: renamed from: com.baidu.platform.comapi.c.a */
/* JADX INFO: loaded from: classes3.dex */
class C7599a extends AbsStoreClient {
    public C7599a(String str) {
        super(new SpStorageConfig.Builder().setStorageName("map_config_record").setCacheModel(true).build(), str);
    }
}
