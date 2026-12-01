package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p515od.AbstractC16752e;
import p515od.AbstractC16760m;
import p515od.C16761n;
import p515od.C16766s;
import p559pd.AbstractC17453c;
import p658ue.BinderC19072b;
import p680vd.BinderC19334b0;
import p680vd.BinderC19417o4;
import p680vd.C19356e3;
import p680vd.C19465w4;
import p680vd.C19466x;
import p680vd.InterfaceC19449u0;
import p680vd.InterfaceC19457v2;

/* JADX INFO: loaded from: classes4.dex */
public final class rd0 extends AbstractC17453c {

    /* JADX INFO: renamed from: a */
    public final Context f55545a;

    /* JADX INFO: renamed from: b */
    public final C19465w4 f55546b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC19449u0 f55547c;

    /* JADX INFO: renamed from: d */
    public final AtomicReference f55548d;

    /* JADX INFO: renamed from: e */
    public final ig0 f55549e;

    /* JADX INFO: renamed from: f */
    public final long f55550f;

    /* JADX INFO: renamed from: g */
    public AbstractC16760m f55551g;

    /* JADX INFO: renamed from: h */
    public final AtomicLong f55552h;

    public rd0(Context context, String str) {
        ig0 ig0Var = new ig0();
        this.f55549e = ig0Var;
        this.f55550f = System.currentTimeMillis();
        this.f55552h = new AtomicLong();
        this.f55545a = context;
        this.f55548d = new AtomicReference(str);
        this.f55546b = C19465w4.f97903a;
        this.f55547c = C19466x.m93623b().m93597b(context, new zzr(), str, ig0Var);
    }

    @Override // be.AbstractC1586a
    /* JADX INFO: renamed from: a */
    public final C16766s mo8274a() {
        InterfaceC19457v2 interfaceC19457v2Mo47530f = null;
        try {
            InterfaceC19449u0 interfaceC19449u0 = this.f55547c;
            if (interfaceC19449u0 != null) {
                interfaceC19457v2Mo47530f = interfaceC19449u0.mo47530f();
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
        return C16766s.m83929f(interfaceC19457v2Mo47530f);
    }

    @Override // be.AbstractC1586a
    /* JADX INFO: renamed from: c */
    public final void mo8275c(AbstractC16760m abstractC16760m) {
        try {
            this.f55551g = abstractC16760m;
            InterfaceC19449u0 interfaceC19449u0 = this.f55547c;
            if (interfaceC19449u0 != null) {
                interfaceC19449u0.mo47522Z3(new BinderC19334b0(abstractC16760m));
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // be.AbstractC1586a
    /* JADX INFO: renamed from: d */
    public final void mo8276d(boolean z10) {
        try {
            InterfaceC19449u0 interfaceC19449u0 = this.f55547c;
            if (interfaceC19449u0 != null) {
                interfaceC19449u0.mo47510I3(z10);
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // be.AbstractC1586a
    /* JADX INFO: renamed from: e */
    public final void mo8277e(Activity activity) {
        if (activity == null) {
            C0195o.m907f("The activity for show is null, will proceed with show using the context provided when loading the ad.");
        }
        try {
            InterfaceC19449u0 interfaceC19449u0 = this.f55547c;
            if (interfaceC19449u0 != null) {
                interfaceC19449u0.mo47519R2(BinderC19072b.m92462n1(activity));
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m55094f(C19356e3 c19356e3, AbstractC16752e abstractC16752e) {
        try {
            InterfaceC19449u0 interfaceC19449u0 = this.f55547c;
            if (interfaceC19449u0 != null) {
                c19356e3.m93522o(this.f55550f);
                interfaceC19449u0.mo47506C4(this.f55546b.m93621a(this.f55545a, c19356e3), new BinderC19417o4(abstractC16752e, this));
            }
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
            abstractC16752e.mo9348a(new C16761n(0, "Internal Error.", "com.google.android.gms.ads", null, null));
        }
    }
}
