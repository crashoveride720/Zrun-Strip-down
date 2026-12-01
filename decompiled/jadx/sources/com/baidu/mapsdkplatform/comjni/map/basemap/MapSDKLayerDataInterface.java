package com.baidu.mapsdkplatform.comjni.map.basemap;

import android.os.Bundle;
import com.baidu.platform.comjni.map.basemap.InterfaceC7897a;

/* JADX INFO: loaded from: classes2.dex */
public interface MapSDKLayerDataInterface extends InterfaceC7897a {
    @Override // com.baidu.platform.comjni.map.basemap.InterfaceC7897a
    boolean hasLayer(long j10);

    @Override // com.baidu.platform.comjni.map.basemap.InterfaceC7897a
    int mapLayerDataReq(Bundle bundle, long j10, int i10);
}
