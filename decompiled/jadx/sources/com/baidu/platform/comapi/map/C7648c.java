package com.baidu.platform.comapi.map;

import com.baidu.platform.comjni.map.basemap.AppBaseMap;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7648c extends InnerOverlay {
    public C7648c(AppBaseMap appBaseMap) {
        super(20, appBaseMap);
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public boolean getDefaultShowStatus() {
        return true;
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public String getLayerTag() {
        return "compass";
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public void setData(String str) {
        super.setData(str);
    }
}
