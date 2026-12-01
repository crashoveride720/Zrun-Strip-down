package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p515od.AbstractC16760m;
import p515od.C16766s;
import p577qd.AbstractC17654a;
import p658ue.BinderC19072b;
import p680vd.InterfaceC19457v2;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.hy */
/* JADX INFO: loaded from: classes4.dex */
public final class C9060hy extends AbstractC17654a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9208ly f49529a;

    /* JADX INFO: renamed from: b */
    public final AtomicReference f49530b;

    /* JADX INFO: renamed from: d */
    public AbstractC16760m f49532d;

    /* JADX INFO: renamed from: c */
    public final BinderC9096iy f49531c = new BinderC9096iy();

    /* JADX INFO: renamed from: e */
    public final AtomicLong f49533e = new AtomicLong();

    public C9060hy(InterfaceC9208ly interfaceC9208ly, String str) {
        this.f49529a = interfaceC9208ly;
        this.f49530b = new AtomicReference(str);
    }

    @Override // p577qd.AbstractC17654a
    /* JADX INFO: renamed from: a */
    public final C16766s mo50479a() {
        InterfaceC19457v2 interfaceC19457v2Mo51533e;
        try {
            interfaceC19457v2Mo51533e = this.f49529a.mo51533e();
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
            interfaceC19457v2Mo51533e = null;
        }
        return C16766s.m83929f(interfaceC19457v2Mo51533e);
    }

    @Override // p577qd.AbstractC17654a
    /* JADX INFO: renamed from: c */
    public final void mo50480c(AbstractC16760m abstractC16760m) {
        this.f49532d = abstractC16760m;
        this.f49531c.m50967a6(abstractC16760m);
    }

    @Override // p577qd.AbstractC17654a
    /* JADX INFO: renamed from: d */
    public final void mo50481d(Activity activity) {
        try {
            this.f49529a.mo51532C3(BinderC19072b.m92462n1(activity), this.f49531c);
        } catch (RemoteException e10) {
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }
}
