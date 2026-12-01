package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class cn3 extends d95 implements sa5 {
    public /* synthetic */ cn3(byte[] bArr) {
        super(dn3.zzb);
    }

    /* JADX INFO: renamed from: A */
    public final cn3 m47869A(String str) {
        Objects.requireNonNull(str);
        m48129r();
        ((dn3) this.f45781b).m48290j0().remove(str);
        return this;
    }

    /* JADX INFO: renamed from: B */
    public final Map m47870B() {
        return Collections.unmodifiableMap(((dn3) this.f45781b).m48289g0());
    }

    /* JADX INFO: renamed from: C */
    public final cn3 m47871C(String str, an3 an3Var) {
        Objects.requireNonNull(str);
        Objects.requireNonNull(an3Var);
        m48129r();
        ((dn3) this.f45781b).m48290j0().put(str, an3Var);
        return this;
    }

    public cn3() {
        throw null;
    }
}
