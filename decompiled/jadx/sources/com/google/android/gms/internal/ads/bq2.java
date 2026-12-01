package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import java.util.Map;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class bq2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final Context f44632a;

    /* JADX INFO: renamed from: b */
    public final String f44633b;

    /* JADX INFO: renamed from: c */
    public final String f44634c;

    /* JADX INFO: renamed from: d */
    public final long f44635d;

    /* JADX INFO: renamed from: e */
    public final za1 f44636e;

    /* JADX INFO: renamed from: f */
    public final c73 f44637f;

    /* JADX INFO: renamed from: g */
    public final t53 f44638g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC21190o1 f44639h = C19070s.m92446l().m57519t();

    /* JADX INFO: renamed from: i */
    public final e22 f44640i;

    /* JADX INFO: renamed from: j */
    public final ob1 f44641j;

    public bq2(Context context, String str, String str2, za1 za1Var, c73 c73Var, t53 t53Var, e22 e22Var, ob1 ob1Var, long j10) {
        this.f44632a = context;
        this.f44633b = str;
        this.f44634c = str2;
        this.f44636e = za1Var;
        this.f44637f = c73Var;
        this.f44638g = t53Var;
        this.f44640i = e22Var;
        this.f44641j = ob1Var;
        this.f44635d = j10;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        Bundle bundle = new Bundle();
        e22 e22Var = this.f44640i;
        Map mapM48499c = e22Var.m48499c();
        String str = this.f44633b;
        mapM48499c.put("seq_num", str);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue()) {
            e22Var.m48500d("tsacc", String.valueOf(C19070s.m92449o().mo89628b() - this.f44635d));
            C19070s.m92441g();
            e22Var.m48500d("foreground", true != C21148d2.m98830j(this.f44632a) ? "1" : "0");
        }
        za1 za1Var = this.f44636e;
        t53 t53Var = this.f44638g;
        za1Var.m58583a(t53Var.f56827d);
        bundle.putAll(this.f44637f.m47669b());
        return jf4.m51318a(new cq2(this.f44632a, bundle, str, this.f44634c, this.f44639h, t53Var.f56830g, this.f44641j));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 12;
    }
}
