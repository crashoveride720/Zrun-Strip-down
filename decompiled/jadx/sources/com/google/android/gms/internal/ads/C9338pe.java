package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.pe */
/* JADX INFO: loaded from: classes4.dex */
public final class C9338pe implements InterfaceC8817be {

    /* JADX INFO: renamed from: a */
    public final rq2 f54430a = new rq2();

    /* JADX INFO: renamed from: b */
    public final rq2 f54431b = new rq2();

    /* JADX INFO: renamed from: c */
    public final C9300oe f54432c = new C9300oe();

    /* JADX INFO: renamed from: d */
    public Inflater f54433d;

    @Override // com.google.android.gms.internal.ads.InterfaceC8817be
    /* JADX INFO: renamed from: a */
    public final void mo46929a(byte[] bArr, int i10, int i11, C8779ae c8779ae, ev1 ev1Var) {
        rq2 rq2Var = this.f54430a;
        rq2Var.m55232A(bArr, i11 + i10);
        rq2Var.m55238G(i10);
        if (this.f54433d == null) {
            this.f54433d = new Inflater();
        }
        rq2 rq2Var2 = this.f54431b;
        if (m93.m52722q(rq2Var, rq2Var2, this.f54433d)) {
            rq2Var.m55232A(rq2Var2.m55239H(), rq2Var2.m55235D());
        }
        C9300oe c9300oe = this.f54432c;
        c9300oe.m53819b();
        ArrayList arrayList = new ArrayList();
        while (rq2Var.m55234C() >= 3) {
            int iM55235D = rq2Var.m55235D();
            int iM55249R = rq2Var.m55249R();
            int iM55250S = rq2Var.m55250S();
            int iM55237F = rq2Var.m55237F() + iM55250S;
            g81 g81VarM53818a = null;
            if (iM55237F > iM55235D) {
                rq2Var.m55238G(iM55235D);
            } else {
                if (iM55249R != 128) {
                    switch (iM55249R) {
                        case 20:
                            c9300oe.m53820c(rq2Var, iM55250S);
                            break;
                        case 21:
                            c9300oe.m53821d(rq2Var, iM55250S);
                            break;
                        case 22:
                            c9300oe.m53822e(rq2Var, iM55250S);
                            break;
                    }
                } else {
                    g81VarM53818a = c9300oe.m53818a();
                    c9300oe.m53819b();
                }
                rq2Var.m55238G(iM55237F);
            }
            if (g81VarM53818a != null) {
                arrayList.add(g81VarM53818a);
            }
        }
        ev1Var.mo48188a(new C9448sd(arrayList, -9223372036854775807L, -9223372036854775807L));
    }
}
