package com.baidu.navcore.http;

import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.navcore.http.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4237a {

    /* JADX INFO: renamed from: a */
    private int f20935a;

    /* JADX INFO: renamed from: b */
    private byte[] f20936b;

    public C4237a(int i10) {
        if (i10 >= 0) {
            this.f20936b = new byte[i10];
        } else {
            C16412h0.m82600a("Buffer capacity may not be negative");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18685a(byte[] bArr, int i10, int i11) {
        int i12;
        if (bArr == null) {
            return;
        }
        if (i10 < 0 || i10 > bArr.length || i11 < 0 || (i12 = i10 + i11) < 0 || i12 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        if (i11 == 0) {
            return;
        }
        int i13 = this.f20935a + i11;
        if (i13 > this.f20936b.length) {
            m18684a(i13);
        }
        System.arraycopy(bArr, i10, this.f20936b, this.f20935a, i11);
        this.f20935a = i13;
    }

    /* JADX INFO: renamed from: a */
    private void m18684a(int i10) {
        byte[] bArr = new byte[Math.max(this.f20936b.length << 1, i10)];
        System.arraycopy(this.f20936b, 0, bArr, 0, this.f20935a);
        this.f20936b = bArr;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m18686a() {
        int i10 = this.f20935a;
        byte[] bArr = new byte[i10];
        if (i10 > 0) {
            System.arraycopy(this.f20936b, 0, bArr, 0, i10);
        }
        return bArr;
    }
}
