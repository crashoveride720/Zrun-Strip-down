package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import p394ig.C14621d;
import p394ig.InterfaceC14620c;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.c8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9783c8 implements InterfaceC14620c {

    /* JADX INFO: renamed from: a */
    public final C10077r f61679a;

    /* JADX INFO: renamed from: b */
    public final C9794cj f61680b;

    /* JADX INFO: renamed from: c */
    public final C9998n0 f61681c;

    /* JADX INFO: renamed from: f */
    public final C10039p1 f61684f;

    /* JADX INFO: renamed from: d */
    public final Object f61682d = new Object();

    /* JADX INFO: renamed from: e */
    public final Object f61683e = new Object();

    /* JADX INFO: renamed from: g */
    public boolean f61685g = false;

    /* JADX INFO: renamed from: h */
    public boolean f61686h = false;

    /* JADX INFO: renamed from: i */
    public C14621d f61687i = new C14621d.a().m76144a();

    public C9783c8(C10077r c10077r, C9794cj c9794cj, C9998n0 c9998n0, C10039p1 c10039p1) {
        this.f61679a = c10077r;
        this.f61680b = c9794cj;
        this.f61681c = c9998n0;
        this.f61684f = c10039p1;
    }

    @Override // p394ig.InterfaceC14620c
    /* JADX INFO: renamed from: a */
    public final int mo58929a() {
        if (m58932d()) {
            return this.f61679a.m59300a();
        }
        return 0;
    }

    @Override // p394ig.InterfaceC14620c
    /* JADX INFO: renamed from: b */
    public final void mo58930b(Activity activity, C14621d c14621d, InterfaceC14620c.b bVar, InterfaceC14620c.a aVar) {
        synchronized (this.f61682d) {
            this.f61685g = true;
        }
        this.f61687i = c14621d;
        this.f61684f.m59240h();
        this.f61680b.m58944c(activity, c14621d, bVar, aVar);
    }

    @Override // p394ig.InterfaceC14620c
    /* JADX INFO: renamed from: c */
    public final boolean mo58931c() {
        C10077r c10077r = this.f61679a;
        if (!c10077r.m59308i()) {
            int iM59300a = !m58932d() ? 0 : c10077r.m59300a();
            if (iM59300a != 1 && iM59300a != 3) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m58932d() {
        boolean z10;
        synchronized (this.f61682d) {
            z10 = this.f61685g;
        }
        return z10;
    }
}
