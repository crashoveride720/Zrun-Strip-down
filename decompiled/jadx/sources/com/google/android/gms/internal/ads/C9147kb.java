package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.kb */
/* JADX INFO: loaded from: classes4.dex */
public final class C9147kb {

    /* JADX INFO: renamed from: a */
    public final int f51279a;

    /* JADX INFO: renamed from: b */
    public int f51280b;

    /* JADX INFO: renamed from: c */
    public int f51281c;

    /* JADX INFO: renamed from: d */
    public long f51282d;

    /* JADX INFO: renamed from: e */
    public final boolean f51283e;

    /* JADX INFO: renamed from: f */
    public final rq2 f51284f;

    /* JADX INFO: renamed from: g */
    public final rq2 f51285g;

    /* JADX INFO: renamed from: h */
    public int f51286h;

    /* JADX INFO: renamed from: i */
    public int f51287i;

    public C9147kb(rq2 rq2Var, rq2 rq2Var2, boolean z10) throws C8896dj {
        this.f51285g = rq2Var;
        this.f51284f = rq2Var2;
        this.f51283e = z10;
        rq2Var2.m55238G(12);
        this.f51279a = rq2Var2.m55264h();
        rq2Var.m55238G(12);
        this.f51287i = rq2Var.m55264h();
        C8957f6.m49062a(rq2Var.m55258b() == 1, "first_chunk must be 1");
        this.f51280b = -1;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m51758a() {
        int i10 = this.f51280b + 1;
        this.f51280b = i10;
        if (i10 == this.f51279a) {
            return false;
        }
        boolean z10 = this.f51283e;
        rq2 rq2Var = this.f51284f;
        this.f51282d = z10 ? rq2Var.m55266j() : rq2Var.m55256Y();
        if (this.f51280b == this.f51286h) {
            rq2 rq2Var2 = this.f51285g;
            this.f51281c = rq2Var2.m55264h();
            rq2Var2.m55241J(4);
            int i11 = this.f51287i - 1;
            this.f51287i = i11;
            this.f51286h = i11 > 0 ? (-1) + rq2Var2.m55264h() : -1;
        }
        return true;
    }
}
