package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import p781zd.C21195q0;

/* JADX INFO: loaded from: classes4.dex */
public final class uh2 implements kf2 {

    /* JADX INFO: renamed from: a */
    public final Context f57950a;

    /* JADX INFO: renamed from: b */
    public final nq1 f57951b;

    /* JADX INFO: renamed from: c */
    public final Executor f57952c;

    public uh2(Context context, nq1 nq1Var, Executor executor) {
        this.f57950a = context;
        this.f57951b = nq1Var;
        this.f57952c = executor;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m56597c(l53 l53Var, int i10) {
        return l53Var.f51865a.f49108a.f56831h.contains(Integer.toString(i10));
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo47031a(l53 l53Var, z43 z43Var, hf2 hf2Var) throws wi2, a63 {
        gs1 gs1VarM49869H;
        s63 s63Var = (s63) hf2Var.f49243b;
        wg0 wg0VarM55529d = s63Var.m55529d();
        xg0 xg0VarM55530e = s63Var.m55530e();
        ah0 ah0VarM55551z = s63Var.m55551z();
        if (ah0VarM55551z != null && m56597c(l53Var, 6)) {
            gs1VarM49869H = gs1.m49868G(ah0VarM55551z);
        } else if (wg0VarM55529d != null && m56597c(l53Var, 6)) {
            gs1VarM49869H = gs1.m49871J(wg0VarM55529d);
        } else if (wg0VarM55529d != null && m56597c(l53Var, 2)) {
            gs1VarM49869H = gs1.m49870I(wg0VarM55529d);
        } else if (xg0VarM55530e != null && m56597c(l53Var, 6)) {
            gs1VarM49869H = gs1.m49872K(xg0VarM55530e);
        } else {
            if (xg0VarM55530e == null || !m56597c(l53Var, 1)) {
                throw new wi2(1, "No native ad mappers");
            }
            gs1VarM49869H = gs1.m49869H(xg0VarM55530e);
        }
        if (gs1VarM49869H != null) {
            t53 t53Var = l53Var.f51865a.f49108a;
            if (t53Var.f56831h.contains(Integer.toString(gs1VarM49869H.m49915k0()))) {
                is1 is1VarMo53602e = this.f57951b.mo53602e(new w91(l53Var, z43Var, hf2Var.f49242a), new rs1(gs1VarM49869H), new mu1(xg0VarM55530e, wg0VarM55529d, ah0VarM55551z));
                ((ug2) hf2Var.f49244c).m56591b6(is1VarMo53602e.mo47427f());
                is1VarMo53602e.mo47425a().m56994E0(new h41(s63Var), this.f57952c);
                return is1VarMo53602e.mo51061h();
            }
        }
        throw new wi2(1, "No corresponding native ad listener");
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: b */
    public final void mo47032b(l53 l53Var, z43 z43Var, hf2 hf2Var) throws a63 {
        s63 s63Var = (s63) hf2Var.f49243b;
        t53 t53Var = l53Var.f51865a.f49108a;
        String string = z43Var.f60783v.toString();
        String strM98963m = C21195q0.m98963m(z43Var.f60777s);
        s63Var.m55545t(this.f57950a, t53Var.f56827d, string, strM98963m, (sg0) hf2Var.f49244c, t53Var.f56833j, t53Var.f56831h);
    }
}
