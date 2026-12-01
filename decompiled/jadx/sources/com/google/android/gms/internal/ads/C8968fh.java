package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.fh */
/* JADX INFO: loaded from: classes4.dex */
public final class C8968fh implements InterfaceC9266nh {

    /* JADX INFO: renamed from: a */
    public lv5 f47570a;

    /* JADX INFO: renamed from: b */
    public k63 f47571b;

    /* JADX INFO: renamed from: c */
    public InterfaceC9293o7 f47572c;

    public C8968fh(String str, String str2) {
        gt5 gt5Var = new gt5();
        gt5Var.m50020t0("video/mp2t");
        gt5Var.m50022u0(str);
        this.f47570a = gt5Var.m50013q();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9266nh
    /* JADX INFO: renamed from: b */
    public final void mo49262b(k63 k63Var, InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        this.f47571b = k63Var;
        c8857ci.m47787a();
        InterfaceC9293o7 interfaceC9293o7Mo46052y = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 5);
        this.f47572c = interfaceC9293o7Mo46052y;
        interfaceC9293o7Mo46052y.mo47478b(this.f47570a);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9266nh
    /* JADX INFO: renamed from: c */
    public final void mo49263c(rq2 rq2Var) {
        this.f47571b.getClass();
        String str = m93.f52494a;
        long jM51670b = this.f47571b.m51670b();
        long jM51671c = this.f47571b.m51671c();
        if (jM51670b == -9223372036854775807L || jM51671c == -9223372036854775807L) {
            return;
        }
        lv5 lv5Var = this.f47570a;
        if (jM51671c != lv5Var.f52286u) {
            gt5 gt5VarM52485a = lv5Var.m52485a();
            gt5VarM52485a.m50032z0(jM51671c);
            lv5 lv5VarM50013q = gt5VarM52485a.m50013q();
            this.f47570a = lv5VarM50013q;
            this.f47572c.mo47478b(lv5VarM50013q);
        }
        int iM55234C = rq2Var.m55234C();
        this.f47572c.mo49521a(rq2Var, iM55234C);
        this.f47572c.mo47479e(jM51670b, 1, iM55234C, 0, null);
    }
}
