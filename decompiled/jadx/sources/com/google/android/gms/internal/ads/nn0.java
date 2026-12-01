package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p457le.AbstractC15720c;
import p457le.AbstractC15721d;
import p515od.C16766s;
import p515od.InterfaceC16764q;
import p658ue.BinderC19072b;
import p680vd.C19356e3;
import p680vd.C19465w4;
import p680vd.C19466x;
import p680vd.InterfaceC19457v2;

/* JADX INFO: loaded from: classes4.dex */
public final class nn0 extends AbstractC15720c {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f53427a;

    /* JADX INFO: renamed from: b */
    public final en0 f53428b;

    /* JADX INFO: renamed from: c */
    public final Context f53429c;

    /* JADX INFO: renamed from: d */
    public final vn0 f53430d;

    /* JADX INFO: renamed from: e */
    public final long f53431e;

    /* JADX INFO: renamed from: f */
    public final AtomicLong f53432f;

    public nn0(Context context, String str, en0 en0Var) {
        this.f53431e = System.currentTimeMillis();
        this.f53432f = new AtomicLong();
        this.f53429c = context.getApplicationContext();
        this.f53427a = new AtomicReference(str);
        this.f53428b = en0Var;
        this.f53430d = new vn0();
    }

    @Override // p457le.AbstractC15720c
    /* JADX INFO: renamed from: a */
    public final C16766s mo53521a() {
        InterfaceC19457v2 interfaceC19457v2Mo47862K0 = null;
        try {
            en0 en0Var = this.f53428b;
            if (en0Var != null) {
                interfaceC19457v2Mo47862K0 = en0Var.mo47862K0();
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
        return C16766s.m83929f(interfaceC19457v2Mo47862K0);
    }

    @Override // p457le.AbstractC15720c
    /* JADX INFO: renamed from: c */
    public final void mo53522c(Activity activity, InterfaceC16764q interfaceC16764q) {
        vn0 vn0Var = this.f53430d;
        vn0Var.m57043a6(interfaceC16764q);
        if (activity == null) {
            C0195o.m907f("The activity for show is null, will proceed with show using the context provided when loading the ad.");
        }
        try {
            en0 en0Var = this.f53428b;
            if (en0Var != null) {
                en0Var.mo47863T3(vn0Var);
                en0Var.mo47865n0(BinderC19072b.m92462n1(activity));
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m53523d(C19356e3 c19356e3, AbstractC15721d abstractC15721d) {
        try {
            en0 en0Var = this.f53428b;
            if (en0Var != null) {
                c19356e3.m93522o(this.f53431e);
                en0Var.mo47866t1(C19465w4.f97903a.m93621a(this.f53429c, c19356e3), new rn0(abstractC15721d, this));
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    public nn0(Context context, String str) {
        this(context, str, C19466x.m93623b().m93601f(context, str, new ig0()));
    }
}
