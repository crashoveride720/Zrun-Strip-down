package com.baidu.navisdk.b4nav.func.bindroute;

import com.baidu.navisdk.b4nav.framework.repository.C4370a;
import com.baidu.navisdk.framework.lifecycle.C4748b;

/* JADX INFO: renamed from: com.baidu.navisdk.b4nav.func.bindroute.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4376a extends C4370a {

    /* JADX INFO: renamed from: c */
    private C4748b f21411c;

    /* JADX INFO: renamed from: a */
    public void m19504a(boolean z10) {
        this.f21400b.m21121b("is_in_driving_mode", Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: b */
    public C4748b m19505b() {
        return this.f21411c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m19506c() {
        return ((Boolean) this.f21400b.m21118a("is_in_driving_mode", Boolean.FALSE)).booleanValue();
    }

    @Override // com.baidu.navisdk.b4nav.framework.repository.C4370a
    /* JADX INFO: renamed from: a */
    public void mo19436a() {
    }
}
