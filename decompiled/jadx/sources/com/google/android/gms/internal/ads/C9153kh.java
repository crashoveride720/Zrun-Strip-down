package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.kh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9153kh {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9227mg f51404a;

    /* JADX INFO: renamed from: b */
    public final k63 f51405b;

    /* JADX INFO: renamed from: c */
    public final gl2 f51406c = new gl2(new byte[64], 64);

    /* JADX INFO: renamed from: d */
    public final boolean f51407d;

    /* JADX INFO: renamed from: e */
    public boolean f51408e;

    /* JADX INFO: renamed from: f */
    public boolean f51409f;

    /* JADX INFO: renamed from: g */
    public boolean f51410g;

    /* JADX INFO: renamed from: h */
    public long f51411h;

    public /* synthetic */ C9153kh(InterfaceC9227mg interfaceC9227mg, k63 k63Var, boolean z10, byte[] bArr) {
        this.f51404a = interfaceC9227mg;
        this.f51405b = k63Var;
        this.f51407d = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m51801a() {
        this.f51410g = false;
        this.f51404a.mo46238k();
    }

    /* JADX INFO: renamed from: b */
    public final void m51802b(rq2 rq2Var) throws C8896dj {
        int iM55244M;
        char c10;
        gl2 gl2Var = this.f51406c;
        rq2Var.m55243L(gl2Var.f48403a, 0, 3);
        gl2Var.m49762f(0);
        gl2Var.m49764h(8);
        this.f51408e = gl2Var.m49765i();
        this.f51409f = gl2Var.m49765i();
        gl2Var.m49764h(6);
        rq2Var.m55243L(gl2Var.f48403a, 0, gl2Var.m49766j(8));
        gl2Var.m49762f(0);
        this.f51411h = 0L;
        if (this.f51408e) {
            gl2Var.m49764h(4);
            long jM49766j = gl2Var.m49766j(3);
            gl2Var.m49764h(1);
            int iM49766j = gl2Var.m49766j(15) << 15;
            gl2Var.m49764h(1);
            long jM49766j2 = gl2Var.m49766j(15);
            gl2Var.m49764h(1);
            if (this.f51410g || !this.f51409f) {
                c10 = 30;
            } else {
                gl2Var.m49764h(4);
                long jM49766j3 = ((long) gl2Var.m49766j(3)) << 30;
                gl2Var.m49764h(1);
                int iM49766j2 = gl2Var.m49766j(15) << 15;
                gl2Var.m49764h(1);
                long jM49766j4 = gl2Var.m49766j(15);
                gl2Var.m49764h(1);
                c10 = 30;
                this.f51405b.m51673e(jM49766j3 | ((long) iM49766j2) | jM49766j4);
                this.f51410g = true;
            }
            this.f51411h = this.f51405b.m51673e((jM49766j << c10) | ((long) iM49766j) | jM49766j2);
        }
        if (this.f51407d && rq2Var.m55234C() >= 4 && (((iM55244M = rq2Var.m55244M()) >= 128 && iM55244M <= 143) || (iM55244M >= 160 && iM55244M <= 167))) {
            rq2Var.m55241J(4);
        }
        InterfaceC9227mg interfaceC9227mg = this.f51404a;
        interfaceC9227mg.mo46236b(this.f51411h, 4);
        interfaceC9227mg.mo46235a(rq2Var);
        interfaceC9227mg.mo52281G0();
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m51803c() {
        this.f51404a.mo51791M0();
    }
}
