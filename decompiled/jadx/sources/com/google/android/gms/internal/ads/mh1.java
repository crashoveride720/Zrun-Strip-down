package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class mh1 extends vk1 {

    /* JADX INFO: renamed from: b */
    public boolean f52617b;

    public mh1(Set set) {
        super(set);
        this.f52617b = false;
    }

    /* JADX INFO: renamed from: k */
    public final synchronized void m52832k() {
        if (this.f52617b) {
            return;
        }
        m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.lh1
            @Override // com.google.android.gms.internal.ads.tk1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46264a(Object obj) {
                ((oh1) obj).mo48538J0();
            }
        });
        this.f52617b = true;
    }
}
