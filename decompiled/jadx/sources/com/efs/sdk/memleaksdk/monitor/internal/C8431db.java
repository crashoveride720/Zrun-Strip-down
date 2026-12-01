package com.efs.sdk.memleaksdk.monitor.internal;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.db */
/* JADX INFO: loaded from: classes3.dex */
public final class C8431db<B> {

    /* JADX INFO: renamed from: a */
    public final long f41100a;

    /* JADX INFO: renamed from: b */
    public final B f41101b;

    public C8431db(long j10, B b10) {
        this.f41100a = j10;
        this.f41101b = b10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8431db)) {
            return false;
        }
        C8431db c8431db = (C8431db) obj;
        return this.f41100a == c8431db.f41100a && C15526s.m79938b(this.f41101b, c8431db.f41101b);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f41100a) * 31;
        B b10 = this.f41101b;
        return iHashCode + (b10 != null ? b10.hashCode() : 0);
    }

    public String toString() {
        return "LongObjectPair(first=" + this.f41100a + ", second=" + this.f41101b + ")";
    }
}
