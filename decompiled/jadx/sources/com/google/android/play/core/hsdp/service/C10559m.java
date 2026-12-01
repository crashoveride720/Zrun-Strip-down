package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import bf.C1594f;
import com.google.android.play.core.hsdp.service.C10559m;
import gg.AbstractBinderC13948b;
import gg.AbstractBinderC13950d;
import gg.InterfaceC13949c;
import java.util.Map;
import p372hg.C14333i0;
import p372hg.C14351r0;
import p372hg.InterfaceC14358v;
import p372hg.InterfaceC14362x;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.play.core.hsdp.service.m */
/* JADX INFO: loaded from: classes4.dex */
public final class C10559m implements InterfaceC10557k {

    /* JADX INFO: renamed from: a */
    public final InterfaceC14362x f64026a;

    /* JADX INFO: renamed from: b */
    public final Activity f64027b;

    public C10559m(Intent intent, Activity activity) {
        this.f64027b = activity;
        if (C1594f.m8287a(activity)) {
            this.f64026a = new C14333i0(activity.getApplicationContext(), "HpoaService", intent, new InterfaceC14358v() { // from class: hg.l0
                @Override // p372hg.InterfaceC14358v
                /* JADX INFO: renamed from: a */
                public final Object mo75115a(IBinder iBinder) {
                    return AbstractBinderC13948b.m73781X(iBinder);
                }
            });
        } else {
            this.f64026a = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* bridge */ /* synthetic */ void m61638c(C10559m c10559m, String str, String str2, Map map) {
        Activity activity = c10559m.f64027b;
        Intent intentM75117b = C14351r0.m75117b(str, str2, activity.getPackageName(), map);
        intentM75117b.addFlags(536870912);
        if (activity.getPackageManager().resolveActivity(intentM75117b, 65536) != null) {
            activity.startActivityForResult(intentM75117b, 0);
        } else {
            activity.startActivity(C14351r0.m75116a(str, str2, map));
        }
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10557k
    /* JADX INFO: renamed from: a */
    public final void mo61629a(String str, int i10, int i11, InterfaceC10547a.a aVar, Map map) {
        Activity activity = this.f64027b;
        String packageName = activity.getPackageName();
        IBinder windowToken = activity.getWindow().getDecorView().getWindowToken();
        if (windowToken == null) {
            C18248r0.m88772a("Window token is null, cannot open HPOA service.");
            return;
        }
        final BinderC10558l binderC10558l = new BinderC10558l(this, str, packageName, windowToken, i10, i11, aVar, map);
        InterfaceC14362x interfaceC14362x = this.f64026a;
        if (interfaceC14362x == null) {
            Log.e("HpoaClientImpl", "HPOA service is not available");
            return;
        }
        final Bundle bundle = new Bundle();
        bundle.putString("appId", str);
        bundle.putString("callerId", packageName);
        bundle.putBinder("windowToken", windowToken);
        interfaceC14362x.mo75109b(new Runnable() { // from class: hg.m0
            @Override // java.lang.Runnable
            public final void run() {
                Bundle bundle2 = bundle;
                C10559m c10559m = this.f79005a;
                AbstractBinderC13950d abstractBinderC13950d = binderC10558l;
                try {
                    InterfaceC14362x interfaceC14362x2 = c10559m.f64026a;
                    if (interfaceC14362x2 == null) {
                        throw null;
                    }
                    InterfaceC13949c interfaceC13949c = (InterfaceC13949c) interfaceC14362x2.mo75112p();
                    if (interfaceC13949c == null) {
                        return;
                    }
                    interfaceC13949c.mo73780o4(bundle2, abstractBinderC13950d);
                } catch (RemoteException e10) {
                    Log.e("HpoaClientImpl", "Failed to call hpoaService.startSession", e10);
                }
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m61639b() {
        InterfaceC14362x interfaceC14362x = this.f64026a;
        if (interfaceC14362x != null) {
            interfaceC14362x.mo75110i();
        }
    }
}
