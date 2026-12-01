package com.artillery.wechat.diagnostics;

import kotlin.jvm.internal.C15526s;
import np.C16590f0;

/* JADX INFO: renamed from: com.artillery.wechat.diagnostics.h */
/* JADX INFO: loaded from: classes.dex */
public final class C2754h {

    /* JADX INFO: renamed from: a */
    public final boolean f13092a;

    /* JADX INFO: renamed from: b */
    public final long f13093b;

    /* JADX INFO: renamed from: c */
    public final C16590f0 f13094c;

    /* JADX INFO: renamed from: d */
    public final C2748b f13095d;

    /* JADX INFO: renamed from: e */
    public final C2750d f13096e;

    public C2754h(boolean z10, long j10, C16590f0 c16590f0, C2748b c2748b, C2750d c2750d) {
        c16590f0.getClass();
        c2748b.getClass();
        c2750d.getClass();
        this.f13092a = z10;
        this.f13093b = j10;
        this.f13094c = c16590f0;
        this.f13095d = c2748b;
        this.f13096e = c2750d;
    }

    /* JADX INFO: renamed from: a */
    public final C2748b m11906a() {
        return this.f13095d;
    }

    /* JADX INFO: renamed from: b */
    public final C2750d m11907b() {
        return this.f13096e;
    }

    /* JADX INFO: renamed from: c */
    public final long m11908c() {
        return this.f13093b;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11909d() {
        return this.f13092a;
    }

    /* JADX INFO: renamed from: e */
    public final C16590f0 m11910e() {
        return this.f13094c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2754h)) {
            return false;
        }
        C2754h c2754h = (C2754h) obj;
        return this.f13092a == c2754h.f13092a && this.f13093b == c2754h.f13093b && C15526s.m79938b(this.f13094c, c2754h.f13094c) && C15526s.m79938b(this.f13095d, c2754h.f13095d) && C15526s.m79938b(this.f13096e, c2754h.f13096e);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.f13092a) * 31) + Long.hashCode(this.f13093b)) * 31) + this.f13094c.hashCode()) * 31) + this.f13095d.hashCode()) * 31) + this.f13096e.hashCode();
    }

    public String toString() {
        return "DiagnosticRecord(debug=" + this.f13092a + ", createdAt=" + this.f13093b + ", detail=" + this.f13094c + ", account=" + this.f13095d + ", configuration=" + this.f13096e + ")";
    }
}
