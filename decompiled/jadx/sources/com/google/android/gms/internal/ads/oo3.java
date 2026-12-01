package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class oo3 {

    /* JADX INFO: renamed from: b */
    public static oo3 f54000b;

    /* JADX INFO: renamed from: a */
    public final qo3 f54001a;

    public oo3(Context context) {
        this.f54001a = qo3.m54760a(context);
    }

    /* JADX INFO: renamed from: a */
    public static final oo3 m53964a(Context context) {
        oo3 oo3Var;
        synchronized (oo3.class) {
            try {
                if (f54000b == null) {
                    f54000b = new oo3(context);
                }
                oo3Var = f54000b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return oo3Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m53965b(boolean z10) throws IOException {
        synchronized (oo3.class) {
            try {
                qo3 qo3Var = this.f54001a;
                qo3Var.m54761b("paidv2_publisher_option", Boolean.valueOf(z10));
                if (!z10) {
                    qo3Var.m54765f("paidv2_creation_time");
                    qo3Var.m54765f("paidv2_id");
                    qo3Var.m54765f("vendor_scoped_gpid_v2_id");
                    qo3Var.m54765f("vendor_scoped_gpid_v2_creation_time");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m53966c() {
        boolean zM54764e;
        synchronized (oo3.class) {
            zM54764e = this.f54001a.m54764e("paidv2_publisher_option", true);
        }
        return zM54764e;
    }

    /* JADX INFO: renamed from: d */
    public final void m53967d(boolean z10) throws IOException {
        synchronized (oo3.class) {
            this.f54001a.m54761b("paidv2_user_option", Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m53968e() {
        boolean zM54764e;
        synchronized (oo3.class) {
            zM54764e = this.f54001a.m54764e("paidv2_user_option", true);
        }
        return zM54764e;
    }
}
