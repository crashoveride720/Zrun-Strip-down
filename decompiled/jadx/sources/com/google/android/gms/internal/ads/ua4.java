package com.google.android.gms.internal.ads;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ua4 {
    /* JADX INFO: renamed from: a */
    public static boolean m56454a(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static String m56455b(Map map) {
        int size = map.size();
        g84.m49658b(size, MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE);
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }
}
