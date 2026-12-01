package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class jf1 extends vk1 {

    /* JADX INFO: renamed from: b */
    public boolean f50782b;

    public jf1(Set set) {
        super(set);
        this.f50782b = false;
    }

    /* JADX INFO: renamed from: k */
    public final synchronized void m51305k() {
        if (this.f50782b) {
            return;
        }
        m56996O0(new tk1() { // from class: com.google.android.gms.internal.ads.if1
            @Override // com.google.android.gms.internal.ads.tk1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46264a(Object obj) {
                ((lf1) obj).mo46223F();
            }
        });
        this.f50782b = true;
    }
}
