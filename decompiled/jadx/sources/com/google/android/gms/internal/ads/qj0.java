package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import p515od.C16766s;
import p680vd.AbstractBinderC19349d2;
import p680vd.C19361f2;
import p680vd.InterfaceC19355e2;
import p680vd.InterfaceC19457v2;

/* JADX INFO: loaded from: classes4.dex */
public final class qj0 extends NativeAd {

    /* JADX INFO: renamed from: a */
    public final j90 f55020a;

    /* JADX INFO: renamed from: c */
    public final pj0 f55022c;

    /* JADX INFO: renamed from: d */
    public final NativeAd.AbstractC8606a f55023d;

    /* JADX INFO: renamed from: b */
    public final List f55021b = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final List f55024e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final AtomicLong f55025f = new AtomicLong();

    public qj0(j90 j90Var) {
        pj0 pj0Var;
        this.f55020a = j90Var;
        oj0 oj0Var = null;
        try {
            List listMo50253G0 = j90Var.mo50253G0();
            if (listMo50253G0 != null) {
                for (Object obj : listMo50253G0) {
                    t70 t70VarM55552a6 = obj instanceof IBinder ? s70.m55552a6((IBinder) obj) : null;
                    if (t70VarM55552a6 != null) {
                        this.f55021b.add(new pj0(t70VarM55552a6));
                    }
                }
            }
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
        }
        try {
            List listMo50265q = this.f55020a.mo50265q();
            if (listMo50265q != null) {
                for (Object obj2 : listMo50265q) {
                    InterfaceC19355e2 interfaceC19355e2M93479a6 = obj2 instanceof IBinder ? AbstractBinderC19349d2.m93479a6((IBinder) obj2) : null;
                    if (interfaceC19355e2M93479a6 != null) {
                        this.f55024e.add(new C19361f2(interfaceC19355e2M93479a6));
                    }
                }
            }
        } catch (RemoteException e11) {
            C0195o.m905d("", e11);
        }
        try {
            t70 t70VarMo50254H0 = this.f55020a.mo50254H0();
            pj0Var = t70VarMo50254H0 != null ? new pj0(t70VarMo50254H0) : null;
        } catch (RemoteException e12) {
            C0195o.m905d("", e12);
        }
        this.f55022c = pj0Var;
        try {
            if (this.f55020a.mo50260N0() != null) {
                oj0Var = new oj0(this.f55020a.mo50260N0());
            }
        } catch (RemoteException e13) {
            C0195o.m905d("", e13);
        }
        this.f55023d = oj0Var;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    /* JADX INFO: renamed from: a */
    public final String mo45571a() {
        try {
            return this.f55020a.mo50262e();
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    /* JADX INFO: renamed from: b */
    public final String mo45572b() {
        try {
            return this.f55020a.mo50263i();
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    /* JADX INFO: renamed from: c */
    public final C16766s mo45573c() {
        InterfaceC19457v2 interfaceC19457v2Mo50252C;
        try {
            interfaceC19457v2Mo50252C = this.f55020a.mo50252C();
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
            interfaceC19457v2Mo50252C = null;
        }
        return C16766s.m83928e(interfaceC19457v2Mo50252C);
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ Object mo45574d() {
        try {
            return this.f55020a.mo50264m();
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
            return null;
        }
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd
    public final void recordEvent(Bundle bundle) {
        try {
            this.f55020a.mo50266w2(bundle);
        } catch (RemoteException e10) {
            C0195o.m905d("Failed to record native event", e10);
        }
    }
}
