package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Locale;
import p680vd.C19327a0;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class hf0 {

    /* JADX INFO: renamed from: a */
    public final Object f49238a = new Object();

    /* JADX INFO: renamed from: b */
    public final Object f49239b = new Object();

    /* JADX INFO: renamed from: c */
    public qf0 f49240c;

    /* JADX INFO: renamed from: d */
    public qf0 f49241d;

    /* JADX INFO: renamed from: d */
    public static final Context m50324d(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m50325e(Context context) {
        if (((Boolean) k60.f51181c.m53280e()).booleanValue()) {
            return false;
        }
        return C21148d2.m98810V(m50324d(context)).m99028a().toLowerCase(Locale.ROOT).equals("ru");
    }

    /* JADX INFO: renamed from: a */
    public final qf0 m50326a(Context context, VersionInfoParcel versionInfoParcel, kb3 kb3Var) {
        qf0 qf0Var;
        String str;
        synchronized (this.f49239b) {
            try {
                if (this.f49241d == null) {
                    Context contextM50324d = m50324d(context);
                    if (m50325e(context)) {
                        str = (String) C19327a0.m93451c().m58502d(b40.f43828c);
                    } else {
                        str = (String) p60.f54238a.m53280e();
                    }
                    this.f49241d = new qf0(contextM50324d, versionInfoParcel, str, kb3Var);
                }
                qf0Var = this.f49241d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return qf0Var;
    }

    /* JADX INFO: renamed from: b */
    public final qf0 m50327b(Context context, VersionInfoParcel versionInfoParcel, kb3 kb3Var) {
        qf0 qf0Var;
        String str;
        synchronized (this.f49238a) {
            try {
                if (this.f49240c == null) {
                    if (m50325e(context)) {
                        str = (String) C19327a0.m93451c().m58502d(b40.f43828c);
                    } else if (((Boolean) k60.f51186h.m53280e()).booleanValue()) {
                        str = (String) C19327a0.m93451c().m58502d(b40.f43792a);
                    } else {
                        str = (String) C19327a0.m93451c().m58502d(b40.f43810b);
                    }
                    this.f49240c = new qf0(m50324d(context), versionInfoParcel, str, kb3Var);
                }
                qf0Var = this.f49240c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return qf0Var;
    }

    /* JADX INFO: renamed from: c */
    public final void m50328c() {
        synchronized (this.f49238a) {
            try {
                qf0 qf0Var = this.f49240c;
                if (qf0Var != null) {
                    qf0Var.m54684c();
                    this.f49240c = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
