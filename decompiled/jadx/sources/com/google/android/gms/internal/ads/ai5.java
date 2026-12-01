package com.google.android.gms.internal.ads;

import com.baidu.p057b.C3582i;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class ai5 {
    /* JADX INFO: renamed from: a */
    public static Object m46272a(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        C3582i.m15514a(str);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static Object m46273b(Object obj) {
        if (obj != null) {
            return obj;
        }
        C3582i.m15514a("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static void m46274c(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        C18248r0.m88772a(String.valueOf(cls.getCanonicalName()).concat(" must be set"));
    }
}
