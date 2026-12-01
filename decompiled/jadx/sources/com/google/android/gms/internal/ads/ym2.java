package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzt;
import java.util.concurrent.atomic.AtomicReference;
import p680vd.InterfaceC19415o2;

/* JADX INFO: loaded from: classes4.dex */
public final class ym2 implements kh1 {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f60352a = new AtomicReference();

    /* JADX INFO: renamed from: a */
    public final void m58282a(InterfaceC19415o2 interfaceC19415o2) {
        this.f60352a.set(interfaceC19415o2);
    }

    @Override // com.google.android.gms.internal.ads.kh1
    /* JADX INFO: renamed from: g */
    public final void mo47623g(final zzt zztVar) {
        c23.m47563a(this.f60352a, new b23() { // from class: com.google.android.gms.internal.ads.xm2
            @Override // com.google.android.gms.internal.ads.b23
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46018a(Object obj) throws RemoteException {
                ((InterfaceC19415o2) obj).mo93557p5(zztVar);
            }
        });
    }
}
