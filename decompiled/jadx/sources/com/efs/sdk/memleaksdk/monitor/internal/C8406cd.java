package com.efs.sdk.memleaksdk.monitor.internal;

import p614rp.C18208a1;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cd */
/* JADX INFO: loaded from: classes3.dex */
public final class C8406cd {

    /* JADX INFO: renamed from: a */
    private final int f40895a;

    /* JADX INFO: renamed from: b */
    private int f40896b;

    /* JADX INFO: renamed from: c */
    private final byte[] f40897c;

    /* JADX INFO: renamed from: d */
    private final int f40898d;

    /* JADX INFO: renamed from: e */
    private final boolean f40899e;

    public C8406cd(byte[] bArr, int i10, int i11, boolean z10) {
        bArr.getClass();
        this.f40897c = bArr;
        this.f40898d = i10;
        this.f40899e = z10;
        this.f40895a = i11 - 1;
    }

    /* JADX INFO: renamed from: a */
    public final long m44434a(int i10) {
        int i11 = this.f40896b;
        this.f40896b = i11 + i10;
        if (i11 < 0 || i11 > this.f40895a - (i10 - 1)) {
            C18208a1.m88517a("Index ", i11, " should be between 0 and ", this.f40895a - (i10 - 1));
            return 0L;
        }
        int i12 = this.f40898d + i11;
        byte[] bArr = this.f40897c;
        int i13 = (i10 - 1) * 8;
        long j10 = 0;
        while (i13 >= 8) {
            j10 |= (255 & ((long) bArr[i12])) << i13;
            i13 -= 8;
            i12++;
        }
        return (((long) bArr[i12]) & 255) | j10;
    }

    /* JADX INFO: renamed from: b */
    public final long m44435b() {
        return this.f40899e ? m44437d() : m44436c();
    }

    /* JADX INFO: renamed from: c */
    public final int m44436c() {
        int i10 = this.f40896b;
        this.f40896b = i10 + 4;
        if (i10 >= 0 && i10 <= this.f40895a - 3) {
            return C8407ce.m44439b(this.f40897c, this.f40898d + i10);
        }
        C18208a1.m88517a("Index ", i10, " should be between 0 and ", this.f40895a - 3);
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final long m44437d() {
        int i10 = this.f40896b;
        this.f40896b = i10 + 8;
        if (i10 >= 0 && i10 <= this.f40895a - 7) {
            return C8407ce.m44440c(this.f40897c, this.f40898d + i10);
        }
        C18208a1.m88517a("Index ", i10, " should be between 0 and ", this.f40895a - 7);
        return 0L;
    }

    /* JADX INFO: renamed from: a */
    public final byte m44433a() {
        int i10 = this.f40896b;
        this.f40896b = i10 + 1;
        int i11 = this.f40895a;
        if (i10 >= 0 && i11 >= i10) {
            return this.f40897c[this.f40898d + i10];
        }
        C18208a1.m88517a("Index ", i10, " should be between 0 and ", this.f40895a);
        return (byte) 0;
    }
}
