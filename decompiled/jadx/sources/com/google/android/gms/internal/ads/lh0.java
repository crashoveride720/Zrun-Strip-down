package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import java.util.Objects;
import p049ce.InterfaceC2176d;
import p515od.C16746b;

/* JADX INFO: loaded from: classes4.dex */
public final class lh0 implements InterfaceC2176d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ sg0 f51985a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ mh0 f51986b;

    public lh0(mh0 mh0Var, sg0 sg0Var) {
        this.f51985a = sg0Var;
        Objects.requireNonNull(mh0Var);
        this.f51986b = mh0Var;
    }

    @Override // p049ce.InterfaceC2176d
    /* JADX INFO: renamed from: a */
    public final void mo9227a(C16746b c16746b) {
        try {
            String canonicalName = this.f51986b.m52819e6().getClass().getCanonicalName();
            int iM83866a = c16746b.m83866a();
            String strM83868c = c16746b.m83868c();
            String strM83867b = c16746b.m83867b();
            StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 41 + String.valueOf(iM83866a).length() + 17 + String.valueOf(strM83868c).length() + 16 + String.valueOf(strM83867b).length());
            sb2.append(canonicalName);
            sb2.append("failed to load mediation ad: ErrorCode = ");
            sb2.append(iM83866a);
            sb2.append(". ErrorMessage = ");
            sb2.append(strM83868c);
            sb2.append(". ErrorDomain = ");
            sb2.append(strM83867b);
            C0195o.m902a(sb2.toString());
            sg0 sg0Var = this.f51985a;
            sg0Var.mo53498a1(c16746b.m83869d());
            sg0Var.mo53497V5(c16746b.m83866a(), c16746b.m83868c());
            sg0Var.mo53503r0(c16746b.m83866a());
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
        }
    }
}
