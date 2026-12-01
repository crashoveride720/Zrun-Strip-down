package com.google.android.gms.internal.consent_sdk;

import com.baidu.p057b.C3582i;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.xi */
/* JADX INFO: loaded from: classes4.dex */
public final class C10216xi {
    /* JADX INFO: renamed from: a */
    public static Object m59456a(Object obj) {
        if (obj != null) {
            return obj;
        }
        C3582i.m15514a("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static void m59457b(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        C18248r0.m88772a(String.valueOf(cls.getCanonicalName()).concat(" must be set"));
    }
}
