package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.Objects;
import p657ud.C19070s;
import p756yd.C20656y;

/* JADX INFO: loaded from: classes4.dex */
public final class zi0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AdOverlayInfoParcel f61083a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ zzbyy f61084b;

    public zi0(zzbyy zzbyyVar, AdOverlayInfoParcel adOverlayInfoParcel) {
        this.f61083a = adOverlayInfoParcel;
        Objects.requireNonNull(zzbyyVar);
        this.f61084b = zzbyyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C19070s.m92440f();
        C20656y.m97256a(this.f61084b.m58853a(), this.f61083a, true, null);
    }
}
