package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class p40 {

    /* JADX INFO: renamed from: a */
    public final Map f54204a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final r40 f54205b;

    public p40(r40 r40Var) {
        this.f54205b = r40Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m54104a(String str, o40 o40Var) {
        this.f54204a.put(str, o40Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m54105b(String str, String str2, long j10) {
        Map map = this.f54204a;
        o40 o40Var = (o40) map.get(str2);
        String[] strArr = {str};
        if (o40Var != null) {
            this.f54205b.m54946b(o40Var, j10, strArr);
        }
        map.put(str, new o40(j10, null, null));
    }

    /* JADX INFO: renamed from: c */
    public final r40 m54106c() {
        return this.f54205b;
    }
}
