package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.uh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9527uh implements InterfaceC9266nh {

    /* JADX INFO: renamed from: a */
    public final gl2 f57947a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9639xh f57948b;

    public C9527uh(C9639xh c9639xh) {
        Objects.requireNonNull(c9639xh);
        this.f57948b = c9639xh;
        this.f57947a = new gl2(new byte[4], 4);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9266nh
    /* JADX INFO: renamed from: b */
    public final void mo49262b(k63 k63Var, InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9266nh
    /* JADX INFO: renamed from: c */
    public final void mo49263c(rq2 rq2Var) {
        if (rq2Var.m55249R() == 0 && (rq2Var.m55249R() & 128) != 0) {
            rq2Var.m55241J(6);
            int iM55234C = rq2Var.m55234C() / 4;
            for (int i10 = 0; i10 < iM55234C; i10++) {
                gl2 gl2Var = this.f57947a;
                rq2Var.m55242K(gl2Var, 4);
                int iM49766j = gl2Var.m49766j(16);
                gl2Var.m49764h(3);
                if (iM49766j == 0) {
                    gl2Var.m49764h(13);
                } else {
                    int iM49766j2 = gl2Var.m49766j(13);
                    C9639xh c9639xh = this.f57948b;
                    if (c9639xh.m57852h().get(iM49766j2) == null) {
                        c9639xh.m57852h().put(iM49766j2, new C9303oh(new C9564vh(c9639xh, iM49766j2)));
                        c9639xh.m57857m(c9639xh.m57856l() + 1);
                    }
                }
            }
            this.f57948b.m57852h().remove(0);
        }
    }
}
