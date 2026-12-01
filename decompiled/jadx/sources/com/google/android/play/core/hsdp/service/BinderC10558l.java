package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.play.core.hsdp.service.C10559m;
import gg.InterfaceC13949c;
import java.util.Map;
import java.util.Objects;
import p372hg.AbstractBinderC14347p0;
import p372hg.InterfaceC14362x;

/* JADX INFO: renamed from: com.google.android.play.core.hsdp.service.l */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC10558l extends AbstractBinderC14347p0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f64018a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f64019b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ IBinder f64020c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f64021d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f64022e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC10547a.a f64023f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Map f64024g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C10559m f64025h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC10558l(C10559m c10559m, String str, String str2, IBinder iBinder, int i10, int i11, InterfaceC10547a.a aVar, Map map) {
        super(null);
        this.f64018a = str;
        this.f64019b = str2;
        this.f64020c = iBinder;
        this.f64021d = i10;
        this.f64022e = i11;
        this.f64023f = aVar;
        this.f64024g = map;
        Objects.requireNonNull(c10559m);
        this.f64025h = c10559m;
    }

    @Override // p372hg.AbstractBinderC14347p0
    /* JADX INFO: renamed from: H0 */
    public final void mo61630H0() {
        Log.i("HpoaClientImpl", "HPOA session ended");
        this.f64025h.m61639b();
    }

    @Override // p372hg.AbstractBinderC14347p0
    /* JADX INFO: renamed from: I0 */
    public final void mo61631I0() {
        Log.i("HpoaClientImpl", "HPOA UI to be added");
    }

    @Override // p372hg.AbstractBinderC14347p0
    /* JADX INFO: renamed from: J0 */
    public final void mo61632J0() {
        Log.i("HpoaClientImpl", "HPOA UI to be removed");
    }

    @Override // p372hg.AbstractBinderC14347p0
    /* JADX INFO: renamed from: L0 */
    public final void mo61633L0() {
        Log.i("HpoaClientImpl", "HPOA session started");
        final C10559m c10559m = this.f64025h;
        InterfaceC14362x interfaceC14362x = c10559m.f64026a;
        if (interfaceC14362x == null) {
            Log.e("HpoaClientImpl", "HPOA service is not available");
            return;
        }
        int i10 = this.f64022e;
        int i11 = this.f64021d;
        IBinder iBinder = this.f64020c;
        String str = this.f64019b;
        String str2 = this.f64018a;
        final Bundle bundle = new Bundle();
        bundle.putString("appId", str2);
        bundle.putString("callerId", str);
        bundle.putBinder("windowToken", iBinder);
        bundle.putInt("clientWindowWidthPx", i11);
        bundle.putInt("clientWindowHeightPx", i10);
        interfaceC14362x.mo75109b(new Runnable() { // from class: hg.n0
            @Override // java.lang.Runnable
            public final void run() {
                C10559m c10559m2 = c10559m;
                Bundle bundle2 = bundle;
                try {
                    InterfaceC14362x interfaceC14362x2 = c10559m2.f64026a;
                    if (interfaceC14362x2 == null) {
                        throw null;
                    }
                    InterfaceC13949c interfaceC13949c = (InterfaceC13949c) interfaceC14362x2.mo75112p();
                    if (interfaceC13949c == null) {
                        return;
                    }
                    interfaceC13949c.mo73778R(bundle2);
                } catch (RemoteException e10) {
                    Log.e("HpoaClientImpl", "Failed to call hpoaService.show", e10);
                }
            }
        });
    }

    @Override // p372hg.AbstractBinderC14347p0
    /* JADX INFO: renamed from: c */
    public final void mo61634c(int i10) {
        Log.e("HpoaClientImpl", "HPOA error: " + i10);
        Bundle bundle = new Bundle();
        if (i10 == 9278) {
            bundle.putString("errorMessage", "HPOA internal error");
        } else if (i10 == 9279) {
            bundle.putString("errorMessage", "HPOA authentication error");
        } else if (i10 == 9280) {
            bundle.putString("errorMessage", "HPOA invalid parameter");
        } else {
            bundle.putString("errorMessage", "HPOA unknown error");
        }
        this.f64023f.mo61587E(bundle);
        this.f64025h.m61639b();
    }

    @Override // p372hg.AbstractBinderC14347p0
    /* JADX INFO: renamed from: e */
    public final void mo61635e() {
        Log.i("HpoaClientImpl", "HPOA service requests to be disconnected");
        final C10559m c10559m = this.f64025h;
        InterfaceC14362x interfaceC14362x = c10559m.f64026a;
        if (interfaceC14362x == null) {
            Log.e("HpoaClientImpl", "HPOA service is not available");
            return;
        }
        String str = this.f64019b;
        String str2 = this.f64018a;
        final Bundle bundle = new Bundle();
        bundle.putString("appId", str2);
        bundle.putString("callerId", str);
        interfaceC14362x.mo75109b(new Runnable() { // from class: hg.o0
            @Override // java.lang.Runnable
            public final void run() {
                C10559m c10559m2 = c10559m;
                Bundle bundle2 = bundle;
                try {
                    InterfaceC14362x interfaceC14362x2 = c10559m2.f64026a;
                    if (interfaceC14362x2 == null) {
                        throw null;
                    }
                    InterfaceC13949c interfaceC13949c = (InterfaceC13949c) interfaceC14362x2.mo75112p();
                    if (interfaceC13949c == null) {
                        return;
                    }
                    interfaceC13949c.mo73779U(bundle2);
                } catch (RemoteException e10) {
                    Log.e("HpoaClientImpl", "Failed to call hpoaService.endSession", e10);
                }
            }
        });
    }

    @Override // p372hg.AbstractBinderC14347p0
    /* JADX INFO: renamed from: i */
    public final void mo61636i() {
        Log.i("HpoaClientImpl", "HPOA UI detached");
        this.f64023f.mo61590c();
    }

    @Override // p372hg.AbstractBinderC14347p0
    /* JADX INFO: renamed from: j */
    public final void mo61637j() {
        C10559m.m61638c(this.f64025h, this.f64018a, this.f64019b, this.f64024g);
    }

    @Override // p372hg.AbstractBinderC14347p0
    public final void zzc() {
        Log.i("HpoaClientImpl", "HPOA UI attached");
        this.f64023f.mo61589b();
    }
}
