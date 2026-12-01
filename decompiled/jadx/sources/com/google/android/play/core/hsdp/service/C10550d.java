package com.google.android.play.core.hsdp.service;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import bf.C1594f;
import com.google.android.play.core.hsdp.protocol.PrewarmRequest;
import com.google.android.play.core.hsdp.service.C10550d;
import gg.AbstractBinderC13953g;
import gg.InterfaceC13954h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p372hg.AbstractBinderC14328g;
import p372hg.AbstractC14318b;
import p372hg.C14333i0;
import p372hg.C14351r0;
import p372hg.InterfaceC14358v;
import p372hg.InterfaceC14360w;
import p372hg.InterfaceC14362x;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.play.core.hsdp.service.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C10550d implements InterfaceC10560n, InterfaceC14360w {

    /* JADX INFO: renamed from: a */
    public final Context f63989a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC14362x f63990b;

    /* JADX INFO: renamed from: c */
    public final ConcurrentMap f63991c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    public AbstractBinderC14328g f63992d;

    public C10550d(Intent intent, Context context) {
        this.f63989a = context;
        if (C1594f.m8287a(context)) {
            this.f63990b = new C14333i0(context.getApplicationContext(), "HsdpService", intent, new InterfaceC14358v() { // from class: hg.u0
                @Override // p372hg.InterfaceC14358v
                /* JADX INFO: renamed from: a */
                public final Object mo75115a(IBinder iBinder) {
                    return AbstractBinderC13953g.m73786X(iBinder);
                }
            });
        } else {
            C18248r0.m88772a("HSDP service is not available.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m61603e(C10550d c10550d) {
        Iterator it = c10550d.f63991c.values().iterator();
        while (it.hasNext()) {
            ((C10555i) it.next()).m61628d(4);
            it.remove();
        }
        Log.d("HsdpClientImpl", "HSDP overlays: empty");
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m61607i(C10550d c10550d, String str, int i10, Runnable runnable) {
        C10555i c10555i = (C10555i) c10550d.f63991c.get(str);
        if (c10555i == null || !c10555i.m61628d(i10) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10560n
    /* JADX INFO: renamed from: F */
    public final void mo61609F(String str) {
        if (((C10555i) this.f63991c.get(str)) == null) {
            Log.w("HsdpClientImpl", "No active overlay for target package: " + str + ". Please call show() first.");
            return;
        }
        final Bundle bundle = new Bundle();
        bundle.putString("callingPackage", this.f63989a.getPackageName());
        bundle.putString("targetPackage", str);
        bundle.putString("sdkVersion", "2.0.0");
        bundle.putLong("requestTimestampMs", SystemClock.elapsedRealtime());
        this.f63990b.mo75109b(new Runnable() { // from class: hg.w0
            @Override // java.lang.Runnable
            public final void run() {
                this.f79039a.m61619n(bundle);
            }
        });
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10560n
    /* JADX INFO: renamed from: G0 */
    public final boolean mo61610G0() {
        InterfaceC13954h interfaceC13954h = (InterfaceC13954h) this.f63990b.mo75112p();
        return interfaceC13954h != null && interfaceC13954h.asBinder().isBinderAlive();
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10560n
    /* JADX INFO: renamed from: J */
    public final boolean mo61611J(String str) {
        C10555i c10555i = (C10555i) this.f63991c.get(str);
        return c10555i != null && c10555i.m61627c();
    }

    @Override // p372hg.InterfaceC14360w
    /* JADX INFO: renamed from: N0 */
    public final void mo61612N0() {
        Log.i("HsdpClientImpl", "HSDP bound service connected");
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10560n
    /* JADX INFO: renamed from: a */
    public final void mo61613a(final List list, final InterfaceC10547a.b bVar) {
        this.f63990b.mo75109b(new Runnable() { // from class: hg.x0
            @Override // java.lang.Runnable
            public final void run() {
                this.f79041a.m61620o(list, bVar);
            }
        });
    }

    @Override // com.google.android.play.core.hsdp.service.InterfaceC10560n
    /* JADX INFO: renamed from: b */
    public final void mo61614b(final String str, final String str2, IBinder iBinder, int i10, int i11, boolean z10, InterfaceC10547a.a aVar) {
        C10555i c10555i = (C10555i) this.f63991c.putIfAbsent(str, new C10555i(str, aVar));
        if (c10555i != null) {
            c10555i.m61626b(aVar);
        }
        final Bundle bundle = new Bundle();
        bundle.putBinder("windowToken", iBinder);
        bundle.putInt("clientWindowWidthPx", i10);
        bundle.putInt("clientWindowHeightPx", i11);
        bundle.putString("sdkVersion", "2.0.0");
        bundle.putLong("requestTimestampMs", SystemClock.elapsedRealtime());
        bundle.putBoolean("autoTrigger", z10);
        this.f63990b.mo75109b(new Runnable() { // from class: hg.t0
            @Override // java.lang.Runnable
            public final void run() {
                this.f79027a.m61621p(str, str2, bundle);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final void m61615c() {
        this.f63990b.mo75110i();
    }

    /* JADX INFO: renamed from: k */
    public final void m61616k() {
        this.f63992d = new BinderC10549c(this);
        this.f63990b.mo75108a(this);
    }

    @Override // p372hg.InterfaceC14360w
    /* JADX INFO: renamed from: l */
    public final void mo61617l() {
        Log.i("HsdpClientImpl", "HSDP bound service disconnected");
        m61618m().post(new Runnable() { // from class: hg.y0
            @Override // java.lang.Runnable
            public final void run() {
                C10550d.m61603e(this.f79045a);
            }
        });
    }

    /* JADX INFO: renamed from: m */
    public final Handler m61618m() {
        return this.f63990b.mo75111k();
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m61619n(Bundle bundle) {
        try {
            InterfaceC13954h interfaceC13954h = (InterfaceC13954h) this.f63990b.mo75112p();
            if (interfaceC13954h == null) {
                return;
            }
            interfaceC13954h.mo73784X3(bundle, this.f63992d);
        } catch (DeadObjectException e10) {
            Log.e("HsdpClientImpl", "hsdpService is dead", e10);
        } catch (RemoteException e11) {
            Log.e("HsdpClientImpl", "Failed to call hsdpService.endSession", e11);
        }
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ void m61620o(List list, InterfaceC10547a.b bVar) {
        try {
            InterfaceC13954h interfaceC13954h = (InterfaceC13954h) this.f63990b.mo75112p();
            if (interfaceC13954h == null) {
                return;
            }
            String packageName = this.f63989a.getPackageName();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC14318b abstractC14318b = (AbstractC14318b) it.next();
                arrayList.add(new PrewarmRequest(abstractC14318b.mo75085d(), C14351r0.m75118c(abstractC14318b.mo75085d(), abstractC14318b.mo75084c(), abstractC14318b.mo75083b()).toString(), abstractC14318b.mo75086e(), null));
            }
            interfaceC13954h.mo73785l5(packageName, arrayList, new BinderC10548b(this, bVar));
        } catch (DeadObjectException e10) {
            Log.e("HsdpClientImpl", "hsdpService is dead", e10);
        } catch (RemoteException e11) {
            Log.e("HsdpClientImpl", "Failed to call hsdpService.prewarm", e11);
        }
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m61621p(String str, String str2, Bundle bundle) {
        try {
            InterfaceC13954h interfaceC13954h = (InterfaceC13954h) this.f63990b.mo75112p();
            if (interfaceC13954h == null) {
                return;
            }
            interfaceC13954h.mo73783L5(this.f63989a.getPackageName(), str, str2, bundle, this.f63992d);
        } catch (DeadObjectException e10) {
            Log.e("HsdpClientImpl", "hsdpService is dead", e10);
        } catch (RemoteException e11) {
            Log.e("HsdpClientImpl", "Failed to call hsdpService.show", e11);
        }
    }
}
