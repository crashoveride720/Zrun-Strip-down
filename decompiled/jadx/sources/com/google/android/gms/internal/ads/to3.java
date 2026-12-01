package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class to3 extends ro3 {

    /* JADX INFO: renamed from: i */
    public static to3 f57119i;

    public to3(Context context) {
        super(context, "paidv2_id", "paidv2_creation_time", "PaidV2LifecycleImpl");
    }

    /* JADX INFO: renamed from: i */
    public static final to3 m56307i(Context context) {
        to3 to3Var;
        synchronized (to3.class) {
            try {
                if (f57119i == null) {
                    f57119i = new to3(context);
                }
                to3Var = f57119i;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return to3Var;
    }

    /* JADX INFO: renamed from: j */
    public final no3 m56308j(long j10, boolean z10) throws IOException {
        synchronized (to3.class) {
            try {
                if (this.f55727g.m53966c()) {
                    return m55178a(null, null, j10, z10);
                }
                return new no3();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m56309k() throws IOException {
        synchronized (to3.class) {
            try {
                if (m55184g(false)) {
                    m55180c(false);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
