package com.airbnb.lottie;

import java.util.Arrays;

/* JADX INFO: renamed from: com.airbnb.lottie.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2562q0<V> {

    /* JADX INFO: renamed from: a */
    public final V f12093a;

    /* JADX INFO: renamed from: b */
    public final Throwable f12094b;

    public C2562q0(V v10) {
        this.f12093a = v10;
        this.f12094b = null;
    }

    /* JADX INFO: renamed from: a */
    public Throwable m10870a() {
        return this.f12094b;
    }

    /* JADX INFO: renamed from: b */
    public V m10871b() {
        return this.f12093a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2562q0)) {
            return false;
        }
        C2562q0 c2562q0 = (C2562q0) obj;
        if (m10871b() != null && m10871b().equals(c2562q0.m10871b())) {
            return true;
        }
        if (m10870a() == null || c2562q0.m10870a() == null) {
            return false;
        }
        return m10870a().toString().equals(m10870a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{m10871b(), m10870a()});
    }

    public C2562q0(Throwable th2) {
        this.f12094b = th2;
        this.f12093a = null;
    }
}
