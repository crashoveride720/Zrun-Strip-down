package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.hsdp.InterfaceC8605c;
import java.util.Objects;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class qb0 extends InterfaceC8605c.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f54894a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ tb0 f54895b;

    public qb0(tb0 tb0Var, String str) {
        this.f54894a = str;
        Objects.requireNonNull(tb0Var);
        this.f54895b = tb0Var;
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.InterfaceC8605c
    /* JADX INFO: renamed from: E */
    public final void mo45565E(Bundle bundle) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43671Se)).booleanValue()) {
            this.f54895b.m56073g("hsdp_on_error", this.f54894a, bundle);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.InterfaceC8605c
    /* JADX INFO: renamed from: j0 */
    public final void mo45566j0(Bundle bundle) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43671Se)).booleanValue()) {
            this.f54895b.m56073g("hsdp_on_dismissed", this.f54894a, bundle);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.hsdp.InterfaceC8605c
    /* JADX INFO: renamed from: t0 */
    public final void mo45567t0(Bundle bundle) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43671Se)).booleanValue()) {
            this.f54895b.m56073g("hsdp_on_shown", this.f54894a, bundle);
        }
    }
}
