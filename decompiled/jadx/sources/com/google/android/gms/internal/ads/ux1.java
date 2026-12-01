package com.google.android.gms.internal.ads;

import java.util.Objects;
import p680vd.C19327a0;
import p756yd.InterfaceC20629e;

/* JADX INFO: loaded from: classes4.dex */
public final class ux1 {

    /* JADX INFO: renamed from: a */
    public final pe1 f58219a;

    /* JADX INFO: renamed from: b */
    public final zf1 f58220b;

    /* JADX INFO: renamed from: c */
    public final mg1 f58221c;

    /* JADX INFO: renamed from: d */
    public final eh1 f58222d;

    /* JADX INFO: renamed from: e */
    public final ak1 f58223e;

    /* JADX INFO: renamed from: f */
    public final en1 f58224f;

    /* JADX INFO: renamed from: g */
    public final j22 f58225g;

    /* JADX INFO: renamed from: h */
    public final nd3 f58226h;

    /* JADX INFO: renamed from: i */
    public final qd2 f58227i;

    /* JADX INFO: renamed from: j */
    public final r41 f58228j;

    public ux1(pe1 pe1Var, zf1 zf1Var, mg1 mg1Var, eh1 eh1Var, ak1 ak1Var, en1 en1Var, j22 j22Var, nd3 nd3Var, qd2 qd2Var, r41 r41Var) {
        this.f58219a = pe1Var;
        this.f58220b = zf1Var;
        this.f58221c = mg1Var;
        this.f58222d = eh1Var;
        this.f58223e = ak1Var;
        this.f58224f = en1Var;
        this.f58225g = j22Var;
        this.f58226h = nd3Var;
        this.f58227i = qd2Var;
        this.f58228j = r41Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m56797a(vx1 vx1Var, sv0 sv0Var) throws Throwable {
        sx1 sx1VarM57186b = vx1Var.m57186b();
        final zf1 zf1Var = this.f58220b;
        Objects.requireNonNull(zf1Var);
        sx1VarM57186b.m55909e(this.f58219a, this.f58221c, this.f58222d, this.f58223e, new InterfaceC20629e() { // from class: com.google.android.gms.internal.ads.tx1
            @Override // p756yd.InterfaceC20629e
            /* JADX INFO: renamed from: K0 */
            public final /* synthetic */ void mo47974K0() {
                zf1Var.m58692R0();
            }
        }, this.f58224f);
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43719Vb)).booleanValue() || sv0Var == null || sv0Var.mo54418b0() == null) {
            return;
        }
        tx0 tx0VarMo54418b0 = sv0Var.mo54418b0();
        r41 r41Var = this.f58228j;
        qd2 qd2Var = this.f58227i;
        tx0VarMo54418b0.mo48927m1(r41Var, qd2Var, this.f58226h);
        tx0VarMo54418b0.mo48912Y(r41Var, qd2Var, this.f58225g);
    }
}
