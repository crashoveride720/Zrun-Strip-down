package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class uo3 {

    /* JADX INFO: renamed from: b */
    public static uo3 f58028b;

    /* JADX INFO: renamed from: a */
    public final qo3 f58029a;

    public uo3(Context context) {
        this.f58029a = qo3.m54760a(context);
        oo3.m53964a(context);
    }

    /* JADX INFO: renamed from: a */
    public static final uo3 m56660a(Context context) {
        uo3 uo3Var;
        synchronized (uo3.class) {
            try {
                if (f58028b == null) {
                    f58028b = new uo3(context);
                }
                uo3Var = f58028b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return uo3Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m56661b(no3 no3Var) throws IOException {
        synchronized (uo3.class) {
            qo3 qo3Var = this.f58029a;
            qo3Var.m54765f("vendor_scoped_gpid_v2_id");
            qo3Var.m54765f("vendor_scoped_gpid_v2_creation_time");
        }
    }
}
