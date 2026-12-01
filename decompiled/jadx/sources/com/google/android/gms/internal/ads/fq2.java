package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class fq2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f47696a;

    /* JADX INFO: renamed from: b */
    public final VersionInfoParcel f47697b;

    public fq2(VersionInfoParcel versionInfoParcel, tf4 tf4Var) {
        this.f47697b = versionInfoParcel;
        this.f47696a = tf4Var;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ gq2 m49418a() {
        return gq2.m49836b(this.f47697b);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f47696a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.eq2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f47079a.m49418a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 54;
    }
}
