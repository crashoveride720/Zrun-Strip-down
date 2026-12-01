package com.baidu.platform.comapi.p174c;

import com.baidu.mapapi.map.MapLanguage;
import p614rp.C18246q0;

/* JADX INFO: renamed from: com.baidu.platform.comapi.c.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7600b extends C7599a {

    /* JADX INFO: renamed from: a */
    private static volatile C7600b f36684a;

    private C7600b() {
        super("map_language");
    }

    /* JADX INFO: renamed from: c */
    public static C7600b m40629c() {
        if (f36684a != null) {
            return f36684a;
        }
        synchronized (C7600b.class) {
            try {
                if (f36684a != null) {
                    return f36684a;
                }
                f36684a = new C7600b();
                return f36684a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40631a(MapLanguage mapLanguage) {
        if (mapLanguage == null) {
            return;
        }
        writeInt(mapLanguage.ordinal());
    }

    /* JADX INFO: renamed from: b */
    public MapLanguage m40632b() {
        MapLanguage mapLanguage = MapLanguage.CHINESE;
        int i10 = readInt(mapLanguage.ordinal());
        if (mapLanguage.ordinal() == i10) {
            return mapLanguage;
        }
        MapLanguage mapLanguage2 = MapLanguage.ENGLISH;
        if (mapLanguage2.ordinal() == i10) {
            return mapLanguage2;
        }
        C18246q0.m88765a();
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m40630a() {
        remove();
    }
}
