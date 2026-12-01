package com.google.android.gms.internal.ads;

import android.content.Context;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class qs2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f55145a;

    /* JADX INFO: renamed from: b */
    public final bi5 f55146b;

    public qs2(bi5 bi5Var, bi5 bi5Var2) {
        this.f55145a = bi5Var;
        this.f55146b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static qs2 m54834a(bi5 bi5Var, bi5 bi5Var2) {
        return new qs2(bi5Var, bi5Var2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0030  */
    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        w94 w94VarM57299q;
        qt2 qt2VarMo45900p = ((st2) this.f55145a).mo45900p();
        Context contextM56801a = ((uy0) this.f55146b).m56801a();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43967jd)).booleanValue()) {
            C19070s.m92441g();
            if (C21148d2.m98820e(contextM56801a)) {
                w94VarM57299q = w94.m57300r(qt2VarMo45900p);
            } else {
                w94VarM57299q = w94.m57299q();
            }
        } else {
            w94VarM57299q = w94.m57299q();
        }
        ai5.m46273b(w94VarM57299q);
        return w94VarM57299q;
    }
}
