package com.baidu.platform.comapi.wnplatform.p223p;

import com.baidu.mapapi.map.BaiduMap;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p197i.C7756c;
import com.baidu.platform.comapi.walknavi.p197i.EnumC7755b;
import com.baidu.platform.comapi.wnplatform.walkmap.C7878c;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.e */
/* JADX INFO: loaded from: classes3.dex */
public class C7854e {
    /* JADX INFO: renamed from: a */
    public static void m42312a(String str, String str2, boolean z10) {
        BaiduMap map;
        C7878c c7878cM41117s = C7699b.m41013m().m41117s();
        if (c7878cM41117s != null && c7878cM41117s.m42441e() != null && (map = c7878cM41117s.m42441e().getMap()) != null) {
            map.switchBaseIndoorMapFloor(str, str2);
        }
        if (z10) {
            C7699b.m41013m().m41116r().m41922a(str2, str);
            C7756c.m41501a(EnumC7755b.GUIDING_TO_SEGMENTBROWSE);
            C7699b.m41013m().m41110k().run("强诱导转到分段");
            C7699b.m41013m().m41116r().m41975u();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42313a(boolean z10) {
        BaiduMap map;
        C7878c c7878cM41117s = C7699b.m41013m().m41117s();
        if (c7878cM41117s == null || c7878cM41117s.m42441e() == null || (map = c7878cM41117s.m42441e().getMap()) == null) {
            return;
        }
        map.setIndoorEnable(z10);
    }
}
