package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import p604rd.AbstractC18094c;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class u70 extends AbstractC18094c {

    /* JADX INFO: renamed from: a */
    public final t70 f57801a;

    /* JADX INFO: renamed from: b */
    public final Drawable f57802b;

    /* JADX INFO: renamed from: c */
    public final Uri f57803c;

    /* JADX INFO: renamed from: d */
    public final double f57804d;

    /* JADX INFO: renamed from: e */
    public final int f57805e;

    /* JADX INFO: renamed from: f */
    public final int f57806f;

    public u70(t70 t70Var) {
        Drawable drawable;
        double dZzc;
        int iMo48578j;
        this.f57801a = t70Var;
        Uri uriMo48580p = null;
        try {
            InterfaceC19071a interfaceC19071aMo48579k = t70Var.mo48579k();
            drawable = interfaceC19071aMo48579k != null ? (Drawable) BinderC19072b.m92463z0(interfaceC19071aMo48579k) : null;
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
        }
        this.f57802b = drawable;
        try {
            uriMo48580p = this.f57801a.mo48580p();
        } catch (RemoteException e11) {
            C0195o.m905d("", e11);
        }
        this.f57803c = uriMo48580p;
        try {
            dZzc = this.f57801a.zzc();
        } catch (RemoteException e12) {
            C0195o.m905d("", e12);
            dZzc = 1.0d;
        }
        this.f57804d = dZzc;
        int iMo48577i = -1;
        try {
            iMo48578j = this.f57801a.mo48578j();
        } catch (RemoteException e13) {
            C0195o.m905d("", e13);
            iMo48578j = -1;
        }
        this.f57805e = iMo48578j;
        try {
            iMo48577i = this.f57801a.mo48577i();
        } catch (RemoteException e14) {
            C0195o.m905d("", e14);
        }
        this.f57806f = iMo48577i;
    }

    @Override // p604rd.AbstractC18094c
    /* JADX INFO: renamed from: a */
    public final Drawable mo56429a() {
        return this.f57802b;
    }

    @Override // p604rd.AbstractC18094c
    /* JADX INFO: renamed from: b */
    public final double mo56430b() {
        return this.f57804d;
    }

    @Override // p604rd.AbstractC18094c
    /* JADX INFO: renamed from: c */
    public final Uri mo56431c() {
        return this.f57803c;
    }

    @Override // p604rd.AbstractC18094c
    /* JADX INFO: renamed from: d */
    public final int mo56432d() {
        return this.f57805e;
    }

    @Override // p604rd.AbstractC18094c
    /* JADX INFO: renamed from: e */
    public final int mo56433e() {
        return this.f57806f;
    }
}
