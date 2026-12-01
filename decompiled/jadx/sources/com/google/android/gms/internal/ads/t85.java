package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class t85 {

    /* JADX INFO: renamed from: b */
    public static volatile t85 f56896b;

    /* JADX INFO: renamed from: c */
    public static final t85 f56897c = new t85(true);

    /* JADX INFO: renamed from: a */
    public final Map f56898a;

    public t85() {
        this.f56898a = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m56046a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static t85 m56047b() {
        int i10 = o75.f53717a;
        return f56897c;
    }

    /* JADX INFO: renamed from: c */
    public static t85 m56048c() {
        t85 t85Var = f56896b;
        if (t85Var != null) {
            return t85Var;
        }
        synchronized (t85.class) {
            try {
                t85 t85Var2 = f56896b;
                if (t85Var2 != null) {
                    return t85Var2;
                }
                int i10 = o75.f53717a;
                t85 t85VarM46888b = b95.m46888b(t85.class);
                f56896b = t85VarM46888b;
                return t85VarM46888b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final j95 m56049d(ra5 ra5Var, int i10) {
        return (j95) this.f56898a.get(new s85(ra5Var, i10));
    }

    public t85(boolean z10) {
        this.f56898a = Collections.EMPTY_MAP;
    }
}
