package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class zc2 implements ja3 {

    /* JADX INFO: renamed from: a */
    public final mc2 f60999a;

    /* JADX INFO: renamed from: b */
    public final qc2 f61000b;

    public zc2(mc2 mc2Var, qc2 qc2Var) {
        this.f60999a = mc2Var;
        this.f61000b = qc2Var;
    }

    @Override // com.google.android.gms.internal.ads.ja3
    /* JADX INFO: renamed from: E */
    public final void mo51092E(ca3 ca3Var, String str) {
    }

    @Override // com.google.android.gms.internal.ads.ja3
    /* JADX INFO: renamed from: J */
    public final void mo51093J(ca3 ca3Var, String str) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44159u7)).booleanValue() && ca3.RENDERER == ca3Var) {
            mc2 mc2Var = this.f60999a;
            if (mc2Var.m52774h() != 0) {
                mc2Var.m52775i(C19070s.m92449o().mo89627a() - mc2Var.m52774h());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ja3
    /* JADX INFO: renamed from: K */
    public final void mo51094K(ca3 ca3Var, String str, Throwable th2) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44159u7)).booleanValue() && ca3.RENDERER == ca3Var) {
            mc2 mc2Var = this.f60999a;
            if (mc2Var.m52774h() != 0) {
                mc2Var.m52775i(C19070s.m92449o().mo89627a() - mc2Var.m52774h());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ja3
    /* JADX INFO: renamed from: n */
    public final void mo51096n(ca3 ca3Var, String str) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44159u7)).booleanValue()) {
            if (ca3.RENDERER == ca3Var) {
                this.f60999a.m52773g(C19070s.m92449o().mo89627a());
                return;
            }
            if (ca3.PRELOADED_LOADER == ca3Var || ca3.SERVER_TRANSACTION == ca3Var) {
                mc2 mc2Var = this.f60999a;
                mc2Var.m52767a(C19070s.m92449o().mo89627a());
                final qc2 qc2Var = this.f61000b;
                final long jM52768b = mc2Var.m52768b();
                qc2Var.f58409b.m50668a(new h93() { // from class: com.google.android.gms.internal.ads.pc2
                    @Override // com.google.android.gms.internal.ads.h93
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ Object mo48183a(Object obj) {
                        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                        if (qc2Var.m56925a()) {
                            return null;
                        }
                        long j10 = jM52768b;
                        j00 j00VarM50513K0 = i00.m50513K0();
                        j00VarM50513K0.m51045G(j10);
                        byte[] bArrM51687e = j00VarM50513K0.m48133v().m51687e();
                        xc2.m57809f(sQLiteDatabase, false, false);
                        xc2.m57808e(sQLiteDatabase, j10, bArrM51687e);
                        return null;
                    }
                });
            }
        }
    }
}
