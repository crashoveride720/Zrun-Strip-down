package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import java.util.Objects;
import p049ce.AbstractC2173a;
import p049ce.InterfaceC2176d;
import p515od.C16746b;

/* JADX INFO: loaded from: classes4.dex */
public final class dh0 implements InterfaceC2176d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ sg0 f45948a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC2173a f45949b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ mh0 f45950c;

    public dh0(mh0 mh0Var, sg0 sg0Var, AbstractC2173a abstractC2173a) {
        this.f45948a = sg0Var;
        this.f45949b = abstractC2173a;
        Objects.requireNonNull(mh0Var);
        this.f45950c = mh0Var;
    }

    @Override // p049ce.InterfaceC2176d
    /* JADX INFO: renamed from: a */
    public final void mo9227a(C16746b c16746b) {
        try {
            String canonicalName = this.f45949b.getClass().getCanonicalName();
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
            sg0 sg0Var = this.f45948a;
            sg0Var.mo53498a1(c16746b.m83869d());
            sg0Var.mo53497V5(c16746b.m83866a(), c16746b.m83868c());
            sg0Var.mo53503r0(c16746b.m83866a());
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
        }
    }
}
