package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.RemoteException;
import p604rd.C18092a;
import p658ue.BinderC19072b;

/* JADX INFO: loaded from: classes4.dex */
public final class l80 {

    /* JADX INFO: renamed from: a */
    public final k80 f51884a;

    public l80(k80 k80Var) {
        Context context;
        this.f51884a = k80Var;
        try {
            context = (Context) BinderC19072b.m92463z0(k80Var.mo50642M0());
        } catch (RemoteException | NullPointerException e10) {
            C0195o.m905d("", e10);
            context = null;
        }
        if (context != null) {
            try {
                this.f51884a.mo50643d0(BinderC19072b.m92462n1(new C18092a(context)));
            } catch (RemoteException e11) {
                C0195o.m905d("", e11);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final k80 m52161a() {
        return this.f51884a;
    }

    /* JADX INFO: renamed from: b */
    public final String m52162b() {
        try {
            return this.f51884a.mo50641H0();
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
            return null;
        }
    }
}
