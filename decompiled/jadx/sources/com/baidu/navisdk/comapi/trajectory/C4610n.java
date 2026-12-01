package com.baidu.navisdk.comapi.trajectory;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.trajectory.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C4610n {

    /* JADX INFO: renamed from: a */
    private final String f22057a;

    /* JADX INFO: renamed from: b */
    private final long f22058b;

    public C4610n(String str, long j10) {
        this.f22057a = str;
        this.f22058b = j10;
    }

    /* JADX INFO: renamed from: a */
    public final long m20690a() {
        return this.f22058b;
    }

    /* JADX INFO: renamed from: b */
    public final String m20691b() {
        return this.f22057a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4610n)) {
            return false;
        }
        C4610n c4610n = (C4610n) obj;
        return C15526s.m79938b(this.f22057a, c4610n.f22057a) && this.f22058b == c4610n.f22058b;
    }

    public int hashCode() {
        return (this.f22057a.hashCode() * 31) + Long.hashCode(this.f22058b);
    }

    public String toString() {
        return "TrajectoryRecord(uuid=" + this.f22057a + ", timeMs=" + this.f22058b + ')';
    }
}
