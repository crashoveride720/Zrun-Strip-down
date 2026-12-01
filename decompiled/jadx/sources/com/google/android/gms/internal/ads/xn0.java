package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicLong;
import me.AbstractC15978a;
import me.AbstractC15979b;
import p515od.C16766s;
import p515od.InterfaceC16764q;
import p658ue.BinderC19072b;
import p680vd.C19356e3;
import p680vd.C19465w4;
import p680vd.C19466x;
import p680vd.InterfaceC19457v2;

/* JADX INFO: loaded from: classes4.dex */
public final class xn0 extends AbstractC15978a {

    /* JADX INFO: renamed from: a */
    public final String f59805a;

    /* JADX INFO: renamed from: b */
    public final en0 f59806b;

    /* JADX INFO: renamed from: c */
    public final Context f59807c;

    /* JADX INFO: renamed from: e */
    public final long f59809e = System.currentTimeMillis();

    /* JADX INFO: renamed from: f */
    public final AtomicLong f59810f = new AtomicLong();

    /* JADX INFO: renamed from: d */
    public final vn0 f59808d = new vn0();

    public xn0(Context context, String str) {
        this.f59805a = str;
        this.f59807c = context.getApplicationContext();
        this.f59806b = C19466x.m93623b().m93601f(context, str, new ig0());
    }

    @Override // me.AbstractC15978a
    /* JADX INFO: renamed from: a */
    public final C16766s mo57907a() {
        InterfaceC19457v2 interfaceC19457v2Mo47862K0 = null;
        try {
            en0 en0Var = this.f59806b;
            if (en0Var != null) {
                interfaceC19457v2Mo47862K0 = en0Var.mo47862K0();
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
        return C16766s.m83929f(interfaceC19457v2Mo47862K0);
    }

    @Override // me.AbstractC15978a
    /* JADX INFO: renamed from: c */
    public final void mo57908c(Activity activity, InterfaceC16764q interfaceC16764q) {
        vn0 vn0Var = this.f59808d;
        vn0Var.m57043a6(interfaceC16764q);
        try {
            en0 en0Var = this.f59806b;
            if (en0Var != null) {
                en0Var.mo47863T3(vn0Var);
                en0Var.mo47865n0(BinderC19072b.m92462n1(activity));
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m57909d(C19356e3 c19356e3, AbstractC15979b abstractC15979b) {
        try {
            en0 en0Var = this.f59806b;
            if (en0Var != null) {
                c19356e3.m93522o(this.f59809e);
                en0Var.mo47864e1(C19465w4.f97903a.m93621a(this.f59807c, c19356e3), new wn0(abstractC15979b, this));
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }
}
