package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class pp0 {

    /* JADX INFO: renamed from: a */
    public long f54585a;

    /* JADX INFO: renamed from: b */
    public long f54586b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ qp0 f54587c;

    public pp0(qp0 qp0Var) {
        Objects.requireNonNull(qp0Var);
        this.f54587c = qp0Var;
        this.f54585a = -1L;
        this.f54586b = -1L;
    }

    /* JADX INFO: renamed from: a */
    public final long m54344a() {
        return this.f54586b;
    }

    /* JADX INFO: renamed from: b */
    public final void m54345b() {
        this.f54586b = this.f54587c.m54778k().mo89627a();
    }

    /* JADX INFO: renamed from: c */
    public final void m54346c() {
        this.f54585a = this.f54587c.m54778k().mo89627a();
    }

    /* JADX INFO: renamed from: d */
    public final Bundle m54347d() {
        Bundle bundle = new Bundle();
        bundle.putLong("topen", this.f54585a);
        bundle.putLong("tclose", this.f54586b);
        return bundle;
    }
}
