package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Set;
import p457le.InterfaceC15718a;

/* JADX INFO: loaded from: classes4.dex */
public final class mg1 extends vk1 implements t90 {

    /* JADX INFO: renamed from: b */
    public final Bundle f52596b;

    public mg1(Set set) {
        super(set);
        this.f52596b = new Bundle();
    }

    @Override // com.google.android.gms.internal.ads.t90
    /* JADX INFO: renamed from: H */
    public final synchronized void mo47973H(String str, Bundle bundle) {
        this.f52596b.putAll(bundle);
        m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.lg1
            @Override // com.google.android.gms.internal.ads.tk1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46264a(Object obj) {
                ((InterfaceC15718a) obj).mo47628n();
            }
        });
    }

    /* JADX INFO: renamed from: R0 */
    public final synchronized Bundle m52785R0() {
        return new Bundle(this.f52596b);
    }
}
