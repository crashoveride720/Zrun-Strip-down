package com.baidu.platform.comjni.map.basemap;

import android.os.Bundle;
import com.baidu.mapsdkplatform.comjni.map.basemap.MapSDKLayerDataInterface;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class BaseMapCallback {

    /* JADX INFO: renamed from: a */
    private static final ConcurrentHashMap<Long, InterfaceC7897a> f38350a = new ConcurrentHashMap<>(2);

    /* JADX INFO: renamed from: b */
    private static final ConcurrentHashMap<Long, MapSDKLayerDataInterface> f38351b = new ConcurrentHashMap<>(2);

    public static void release(long j10) {
        f38350a.remove(Long.valueOf(j10));
        f38351b.remove(Long.valueOf(j10));
    }

    public static int reqLayerData(Bundle bundle, long j10, int i10) {
        ConcurrentHashMap<Long, InterfaceC7897a> concurrentHashMap = f38350a;
        if (concurrentHashMap.isEmpty()) {
            return 0;
        }
        Iterator<Map.Entry<Long, InterfaceC7897a>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC7897a value = it.next().getValue();
            if (value != null && value.hasLayer(j10)) {
                return value.mapLayerDataReq(bundle, j10, i10);
            }
        }
        Iterator<Map.Entry<Long, MapSDKLayerDataInterface>> it2 = f38351b.entrySet().iterator();
        while (it2.hasNext()) {
            MapSDKLayerDataInterface value2 = it2.next().getValue();
            if (value2 != null && value2.hasLayer(j10)) {
                return value2.mapLayerDataReq(bundle, j10, i10);
            }
        }
        return 0;
    }

    public static boolean setMapCallback(long j10, InterfaceC7897a interfaceC7897a) {
        if (interfaceC7897a == null || j10 == 0) {
            return false;
        }
        f38350a.put(Long.valueOf(j10), interfaceC7897a);
        return true;
    }

    public static boolean setMapSDKCallback(long j10, MapSDKLayerDataInterface mapSDKLayerDataInterface) {
        if (mapSDKLayerDataInterface == null || j10 == 0) {
            return false;
        }
        f38351b.put(Long.valueOf(j10), mapSDKLayerDataInterface);
        return true;
    }
}
