package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Base64;
import com.umeng.ccg.C11902a;
import java.util.Objects;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class a72 implements InterfaceC9714zi {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ b72 f42606a;

    public a72(b72 b72Var) {
        Objects.requireNonNull(b72Var);
        this.f42606a = b72Var;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9714zi
    /* JADX INFO: renamed from: a */
    public final void mo46056a(int i10) {
        C8784aj c8784ajM58143d;
        try {
            xb3 xb3VarM58184f0 = yb3.m58184f0();
            int i11 = 3;
            if (i10 != 0) {
                if (i10 == 1) {
                    i11 = 4;
                } else if (i10 != 2) {
                    i11 = i10 != 3 ? 7 : 6;
                } else {
                    i11 = 5;
                }
            }
            xb3VarM58184f0.m57793H(i11);
            if (i10 == 0 && (c8784ajM58143d = this.f42606a.m46858c().m58143d()) != null) {
                xb3VarM58184f0.m57787B(c8784ajM58143d.m46276b());
                xb3VarM58184f0.m57788C(c8784ajM58143d.m46277c());
                xb3VarM58184f0.m57789D(c8784ajM58143d.m46278d());
                xb3VarM58184f0.m57790E(c8784ajM58143d.m46279e());
                xb3VarM58184f0.m57791F(c8784ajM58143d.m46280f());
                if (!TextUtils.isEmpty(c8784ajM58143d.m46275a())) {
                    xb3VarM58184f0.m57786A(c8784ajM58143d.m46275a());
                }
                if (!TextUtils.isEmpty(c8784ajM58143d.m46281g())) {
                    xb3VarM58184f0.m57792G(c8784ajM58143d.m46281g());
                }
            }
            b72 b72Var = this.f42606a;
            b72Var.m46858c().m58142c();
            j22 j22VarM46859d = b72Var.m46859d();
            String strEncodeToString = Base64.encodeToString(((yb3) xb3VarM58184f0.m48133v()).m51687e(), 1);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43889f6)).booleanValue()) {
                i22 i22VarM51083a = j22VarM46859d.m51083a();
                i22VarM51083a.m50570c(C11902a.f67838w, "irda");
                i22VarM51083a.m50570c("irdd", strEncodeToString);
                i22VarM51083a.m50573f();
            }
            b72Var.m46860e().mo98938o(true);
        } catch (Exception e10) {
            boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43907g6)).booleanValue();
            b72 b72Var2 = this.f42606a;
            if (zBooleanValue) {
                if (b72Var2.f44348f == null) {
                    b72Var2.f44348f = al0.m46325e(b72Var2.m46857b());
                }
                b72Var2.f44348f.mo46331b(e10, "InstallReferrerUnsampled.onInstallReferrerSetupFinished");
            } else {
                if (b72Var2.f44347e == null) {
                    b72Var2.f44347e = al0.m46323c(b72Var2.m46857b());
                }
                b72Var2.f44347e.mo46331b(e10, "InstallReferrer.onInstallReferrerSetupFinished");
            }
        }
    }
}
