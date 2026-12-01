package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Objects;
import ke.AbstractC15331b;
import ke.C15330a;
import p680vd.C19434r3;

/* JADX INFO: loaded from: classes4.dex */
public final class tk0 extends cp0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC15331b f57055a;

    public tk0(uk0 uk0Var, AbstractC15331b abstractC15331b) {
        this.f57055a = abstractC15331b;
        Objects.requireNonNull(uk0Var);
    }

    @Override // com.google.android.gms.internal.ads.dp0
    /* JADX INFO: renamed from: K1 */
    public final void mo47184K1(String str, String str2, Bundle bundle) {
        this.f57055a.mo49057b(new C15330a(new C19434r3(str, bundle, str2)));
    }

    @Override // com.google.android.gms.internal.ads.dp0
    /* JADX INFO: renamed from: h */
    public final void mo47185h(String str) {
        this.f57055a.mo49056a(str);
    }
}
