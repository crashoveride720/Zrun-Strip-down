package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class so3 extends ro3 {

    /* JADX INFO: renamed from: i */
    public static so3 f56531i;

    public so3(Context context) {
        super(context, "paidv1_id", "paidv1_creation_time", "PaidV1LifecycleImpl");
    }

    /* JADX INFO: renamed from: i */
    public static final so3 m55756i(Context context) {
        so3 so3Var;
        synchronized (so3.class) {
            try {
                if (f56531i == null) {
                    f56531i = new so3(context);
                }
                so3Var = f56531i;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return so3Var;
    }

    /* JADX INFO: renamed from: j */
    public final no3 m55757j(long j10, boolean z10) throws IOException {
        no3 no3VarM55178a;
        synchronized (so3.class) {
            no3VarM55178a = m55178a(null, null, j10, z10);
        }
        return no3VarM55178a;
    }

    /* JADX INFO: renamed from: k */
    public final no3 m55758k(String str, String str2, long j10, boolean z10) throws IOException {
        no3 no3VarM55178a;
        synchronized (so3.class) {
            no3VarM55178a = m55178a(str, str2, j10, z10);
        }
        return no3VarM55178a;
    }

    /* JADX INFO: renamed from: l */
    public final void m55759l() throws IOException {
        synchronized (so3.class) {
            m55180c(false);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m55760m() throws IOException {
        synchronized (so3.class) {
            m55180c(true);
        }
    }
}
