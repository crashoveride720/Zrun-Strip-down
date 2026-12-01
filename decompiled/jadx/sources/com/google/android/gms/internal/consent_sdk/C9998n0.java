package com.google.android.gms.internal.consent_sdk;

import android.util.Log;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p394ig.C14622e;
import p394ig.C14623f;
import p394ig.InterfaceC14619b;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.n0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9998n0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10256zi f61967a;

    /* JADX INFO: renamed from: b */
    public final Executor f61968b;

    /* JADX INFO: renamed from: c */
    public final AtomicReference f61969c = new AtomicReference();

    /* JADX INFO: renamed from: d */
    public final AtomicReference f61970d = new AtomicReference();

    public C9998n0(InterfaceC10256zi interfaceC10256zi, Executor executor) {
        this.f61967a = interfaceC10256zi;
        this.f61968b = executor;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m59208a(C9998n0 c9998n0, C9859g0 c9859g0) {
        final AtomicReference atomicReference = c9998n0.f61970d;
        Objects.requireNonNull(atomicReference);
        c9859g0.m59045g(new C14623f.b() { // from class: com.google.android.gms.internal.consent_sdk.j0
            @Override // p394ig.C14623f.b
            /* JADX INFO: renamed from: b */
            public final void mo58971b(InterfaceC14619b interfaceC14619b) {
                atomicReference.set(interfaceC14619b);
            }
        }, new C14623f.a() { // from class: com.google.android.gms.internal.consent_sdk.k0
            @Override // p394ig.C14623f.a
            /* JADX INFO: renamed from: a */
            public final void mo58970a(C14622e c14622e) {
                Log.e("UserMessagingPlatform", "Failed to load and cache a form, error=".concat(String.valueOf(c14622e.m76145a())));
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m59209b(C14623f.b bVar, C14623f.a aVar, boolean z10) {
        C10199x1.m59448a();
        C10038p0 c10038p0 = (C10038p0) this.f61969c.get();
        if (c10038p0 == null) {
            aVar.mo58970a(new C9759b5(3, "No available form can be built.").m58893a());
            return;
        }
        C9859g0 c9859g0Mo58859k = ((InterfaceC10237z) this.f61967a.mo58863p()).mo59167a(c10038p0).mo59168p().mo58859k();
        c9859g0Mo58859k.f61793n = z10;
        c9859g0Mo58859k.m59045g(bVar, aVar);
    }

    /* JADX INFO: renamed from: c */
    public final void m59210c() {
        C10038p0 c10038p0 = (C10038p0) this.f61969c.get();
        if (c10038p0 == null) {
            Log.e("UserMessagingPlatform", "Failed to load and cache a form due to null consent form resources.");
            return;
        }
        final C9859g0 c9859g0Mo58859k = ((InterfaceC10237z) this.f61967a.mo58863p()).mo59167a(c10038p0).mo59168p().mo58859k();
        c9859g0Mo58859k.f61792m = true;
        C10199x1.f62176a.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.i0
            @Override // java.lang.Runnable
            public final void run() {
                C9998n0.m59208a(this.f61847a, c9859g0Mo58859k);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final void m59211d(C10038p0 c10038p0) {
        this.f61969c.set(c10038p0);
    }
}
