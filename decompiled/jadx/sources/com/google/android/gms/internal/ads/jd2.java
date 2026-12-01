package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.database.sqlite.SQLiteDatabase;
import java.util.Objects;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class jd2 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ h93 f50726a;

    public jd2(qd2 qd2Var, h93 h93Var) {
        this.f50726a = h93Var;
        Objects.requireNonNull(qd2Var);
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        String strValueOf = String.valueOf(th2.getMessage());
        int i10 = C21183m1.f102850b;
        C0195o.m904c("Failed to get offline buffered ping database: ".concat(strValueOf));
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        try {
            this.f50726a.mo48183a((SQLiteDatabase) obj);
        } catch (Exception e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            int i10 = C21183m1.f102850b;
            C0195o.m904c("Error executing function on offline buffered ping database: ".concat(strValueOf));
        }
    }
}
