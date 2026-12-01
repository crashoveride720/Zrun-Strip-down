package com.efs.sdk.memleaksdk.monitor.internal;

import p614rp.C18248r0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ch */
/* JADX INFO: loaded from: classes3.dex */
public final class C8410ch {

    /* JADX INFO: renamed from: a */
    private int f40916a;

    /* JADX INFO: renamed from: b */
    private final AbstractC8376ba.a.AbstractC21549a.b f40917b;

    /* JADX INFO: renamed from: c */
    private final int f40918c;

    public C8410ch(AbstractC8376ba.a.AbstractC21549a.b bVar, int i10) {
        bVar.getClass();
        this.f40917b = bVar;
        this.f40918c = i10;
    }

    /* JADX INFO: renamed from: b */
    private final long m44459b(int i10, byte[] bArr) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: c */
    private final long m44460c(int i10, byte[] bArr) {
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16);
        return (((long) bArr[i10 + 7]) & 255) | j10 | ((((long) bArr[i10 + 6]) & 255) << 8);
    }

    /* JADX INFO: renamed from: a */
    public final long m44461a() {
        long jM44458a;
        int i10 = this.f40918c;
        if (i10 == 1) {
            jM44458a = this.f40917b.f40667a[this.f40916a];
        } else if (i10 == 2) {
            jM44458a = m44458a(this.f40916a, this.f40917b.f40667a);
        } else if (i10 == 4) {
            jM44458a = m44459b(this.f40916a, this.f40917b.f40667a);
        } else {
            if (i10 != 8) {
                C18248r0.m88772a("ID Length must be 1, 2, 4, or 8");
                return 0L;
            }
            jM44458a = m44460c(this.f40916a, this.f40917b.f40667a);
        }
        this.f40916a += this.f40918c;
        return jM44458a;
    }

    /* JADX INFO: renamed from: a */
    public final void m44462a(int i10) {
        this.f40916a += i10;
    }

    /* JADX INFO: renamed from: a */
    private final long m44458a(int i10, byte[] bArr) {
        return ((bArr[i10] & 255) << 8) | (bArr[i10 + 1] & 255);
    }
}
