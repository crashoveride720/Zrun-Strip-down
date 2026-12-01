package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class z45 {

    /* JADX INFO: renamed from: b */
    public static final z45 f60795b = new z45(new a55());

    /* JADX INFO: renamed from: c */
    public static final z45 f60796c = new z45(new f55());

    /* JADX INFO: renamed from: d */
    public static final z45 f60797d = new z45(new h55());

    /* JADX INFO: renamed from: e */
    public static final z45 f60798e = new z45(new g55());

    /* JADX INFO: renamed from: f */
    public static final z45 f60799f;

    /* JADX INFO: renamed from: g */
    public static final z45 f60800g;

    /* JADX INFO: renamed from: a */
    public final y45 f60801a;

    static {
        new z45(new b55());
        f60799f = new z45(new e55());
        f60800g = new z45(new d55());
    }

    public z45(i55 i55Var) {
        this.f60801a = !ap4.m46402a() ? "The Android Project".equals(System.getProperty("java.vendor")) ? new v45(i55Var, null) : new w45(i55Var, null) : new x45(i55Var, null);
    }

    /* JADX INFO: renamed from: a */
    public static List m58516a(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final Object m58517b(String str) throws GeneralSecurityException {
        return this.f60801a.mo56841h(str);
    }
}
