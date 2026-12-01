package com.baidu.platform.comapi.map;

import android.os.Bundle;
import com.baidu.mapsdkplatform.comapi.map.p086z.C4107a;
import com.baidu.platform.comjni.map.basemap.AppBaseMap;
import com.baidu.platform.comjni.map.basemap.InterfaceC7897a;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C7671p implements InterfaceC7897a {

    /* JADX INFO: renamed from: a */
    static final String f37199a = "com.baidu.platform.comapi.map.p";

    /* JADX INFO: renamed from: b */
    Map<Long, InnerOverlay> f37200b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    AppBaseMap f37201c;

    public C7671p(AppBaseMap appBaseMap) {
        this.f37201c = appBaseMap;
    }

    /* JADX INFO: renamed from: a */
    public void m40915a() {
        if (this.f37201c != null) {
            for (Long l10 : this.f37200b.keySet()) {
                if (l10.longValue() > 0) {
                    this.f37201c.ClearLayer(l10.longValue());
                    this.f37201c.RemoveLayer(l10.longValue());
                }
            }
        }
        this.f37200b.clear();
    }

    @Override // com.baidu.platform.comjni.map.basemap.InterfaceC7897a
    public boolean hasLayer(long j10) {
        return this.f37200b.containsKey(Long.valueOf(j10));
    }

    @Override // com.baidu.platform.comjni.map.basemap.InterfaceC7897a
    public int mapLayerDataReq(Bundle bundle, long j10, int i10) {
        long jCurrentTimeMillis = C7666k.f37197a ? System.currentTimeMillis() : 0L;
        InnerOverlay innerOverlay = this.f37200b.get(Long.valueOf(j10));
        if (innerOverlay != null && (innerOverlay instanceof C4107a)) {
            C4107a c4107a = (C4107a) innerOverlay;
            if (c4107a.m17801c()) {
                bundle.putString("statusupdate", innerOverlay.getData());
                if (!c4107a.m17799b()) {
                    c4107a.m17800c(false);
                }
                return c4107a.getType();
            }
        }
        if (innerOverlay == null) {
            return 0;
        }
        String data = innerOverlay.getData();
        if (this.f37201c.LayersIsShow(j10)) {
            bundle.putString("jsondata", data);
            Bundle param = innerOverlay.getParam();
            if (param != null) {
                bundle.putBundle("param", param);
            }
        } else {
            bundle.putString("jsondata", null);
        }
        if (C7666k.f37197a) {
            C7666k.m40909a(f37199a, "MapLayerDataReq:" + j10 + " tag:" + innerOverlay.getLayerTag() + " [" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms] LayerData:" + data);
        }
        return innerOverlay.getType();
    }

    /* JADX INFO: renamed from: a */
    public void m40917a(Overlay overlay) {
        this.f37200b.remove(Long.valueOf(overlay.mLayerID));
    }

    /* JADX INFO: renamed from: a */
    public void m40916a(InnerOverlay innerOverlay) {
        this.f37200b.put(Long.valueOf(innerOverlay.mLayerID), innerOverlay);
        innerOverlay.SetMapParam(innerOverlay.mLayerID, this.f37201c);
    }
}
