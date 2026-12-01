package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Arrays;
import kotlin.jvm.internal.C15526s;
import p614rp.C18208a1;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cu */
/* JADX INFO: loaded from: classes3.dex */
public final class C8423cu {

    /* JADX INFO: renamed from: a */
    final int f41056a;

    /* JADX INFO: renamed from: b */
    byte[] f41057b;

    /* JADX INFO: renamed from: c */
    int f41058c;

    /* JADX INFO: renamed from: d */
    int f41059d;

    /* JADX INFO: renamed from: e */
    final boolean f41060e;

    /* JADX INFO: renamed from: f */
    private final a f41061f;

    /* JADX INFO: renamed from: g */
    private int f41062g;

    /* JADX INFO: renamed from: h */
    private final int f41063h;

    /* JADX INFO: renamed from: i */
    private final int f41064i;

    /* JADX INFO: renamed from: j */
    private final double f41065j;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cu$b */
    public static final class b implements InterfaceC8424cv {
        public b() {
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.InterfaceC8424cv
        /* JADX INFO: renamed from: a */
        public int mo44547a(int i10, byte[] bArr, int i11, byte[] bArr2, int i12) {
            bArr.getClass();
            bArr2.getClass();
            C8423cu c8423cu = C8423cu.this;
            return c8423cu.f41060e ? (c8423cu.m44541b(bArr, i11 * i10) > C8423cu.this.m44541b(bArr2, i12 * i10) ? 1 : (c8423cu.m44541b(bArr, i11 * i10) == C8423cu.this.m44541b(bArr2, i12 * i10) ? 0 : -1)) : C15526s.m79939c(c8423cu.m44538a(bArr, i11 * i10), C8423cu.this.m44538a(bArr2, i12 * i10));
        }
    }

    public C8423cu(int i10, boolean z10, int i11, double d10) {
        this.f41063h = i10;
        this.f41060e = z10;
        this.f41064i = i11;
        this.f41065j = d10;
        this.f41056a = i10 + (z10 ? 8 : 4);
        this.f41061f = new a();
    }

    /* JADX INFO: renamed from: a */
    public final C8421cs m44539a() {
        if (this.f41059d == 0) {
            return new C8421cs(this.f41060e, this.f41063h, new byte[0]);
        }
        byte[] bArrCopyOf = this.f41057b;
        bArrCopyOf.getClass();
        C8425cw.f41068a.m44570a(bArrCopyOf, 0, this.f41059d, this.f41056a, new b());
        int length = bArrCopyOf.length;
        int i10 = this.f41059d;
        int i11 = this.f41056a;
        if (length > i10 * i11) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, i10 * i11);
        }
        this.f41057b = null;
        this.f41059d = 0;
        return new C8421cs(this.f41060e, this.f41063h, bArrCopyOf);
    }

    /* JADX INFO: renamed from: b */
    public final long m44541b(byte[] bArr, int i10) {
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16);
        return (((long) bArr[i10 + 7]) & 255) | j10 | ((((long) bArr[i10 + 6]) & 255) << 8);
    }

    public /* synthetic */ C8423cu(int i10, boolean z10, int i11, double d10, int i12) {
        this(i10, z10, (i12 & 4) != 0 ? 4 : i11, (i12 & 8) != 0 ? 2.0d : d10);
    }

    /* JADX INFO: renamed from: a */
    public final a m44540a(long j10) {
        if (this.f41057b == null) {
            int i10 = this.f41064i;
            this.f41062g = i10;
            this.f41057b = new byte[i10 * this.f41056a];
        } else {
            int i11 = this.f41062g;
            if (i11 == this.f41059d) {
                int i12 = (int) (((double) i11) * this.f41065j);
                m44537a(i12);
                this.f41062g = i12;
            }
        }
        this.f41059d++;
        this.f41058c = 0;
        this.f41061f.m44544a(j10);
        return this.f41061f;
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cu$a */
    public final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final void m44543a(int i10) {
            C8423cu c8423cu = C8423cu.this;
            int i11 = c8423cu.f41058c;
            c8423cu.f41058c = i11 + 4;
            if (i11 >= 0) {
                int i12 = c8423cu.f41056a;
                if (i11 <= i12 - 4) {
                    int i13 = ((c8423cu.f41059d - 1) * i12) + i11;
                    byte[] bArr = c8423cu.f41057b;
                    bArr.getClass();
                    bArr[i13] = (byte) ((i10 >>> 24) & 255);
                    bArr[i13 + 1] = (byte) ((i10 >>> 16) & 255);
                    bArr[i13 + 2] = (byte) ((i10 >>> 8) & 255);
                    bArr[i13 + 3] = (byte) (i10 & 255);
                    return;
                }
            }
            C18208a1.m88517a("Index ", i11, " should be between 0 and ", C8423cu.this.f41056a - 4);
        }

        /* JADX INFO: renamed from: b */
        public final void m44546b(long j10) {
            C8423cu c8423cu = C8423cu.this;
            int i10 = c8423cu.f41058c;
            c8423cu.f41058c = i10 + 8;
            if (i10 >= 0) {
                int i11 = c8423cu.f41056a;
                if (i10 <= i11 - 8) {
                    int i12 = ((c8423cu.f41059d - 1) * i11) + i10;
                    byte[] bArr = c8423cu.f41057b;
                    bArr.getClass();
                    bArr[i12] = (byte) ((j10 >>> 56) & 255);
                    bArr[i12 + 1] = (byte) ((j10 >>> 48) & 255);
                    bArr[i12 + 2] = (byte) ((j10 >>> 40) & 255);
                    bArr[i12 + 3] = (byte) ((j10 >>> 32) & 255);
                    bArr[i12 + 4] = (byte) ((j10 >>> 24) & 255);
                    bArr[i12 + 5] = (byte) ((j10 >>> 16) & 255);
                    bArr[i12 + 6] = (byte) ((j10 >>> 8) & 255);
                    bArr[i12 + 7] = (byte) (j10 & 255);
                    return;
                }
            }
            C18208a1.m88517a("Index ", i10, " should be between 0 and ", C8423cu.this.f41056a - 8);
        }

        /* JADX INFO: renamed from: a */
        public final void m44544a(long j10) {
            if (C8423cu.this.f41060e) {
                m44546b(j10);
            } else {
                m44543a((int) j10);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m44542a(byte b10) {
            C8423cu c8423cu = C8423cu.this;
            int i10 = c8423cu.f41058c;
            c8423cu.f41058c = i10 + 1;
            int i11 = c8423cu.f41056a;
            if (i10 >= 0 && i11 >= i10) {
                int i12 = ((c8423cu.f41059d - 1) * i11) + i10;
                byte[] bArr = c8423cu.f41057b;
                bArr.getClass();
                bArr[i12] = b10;
                return;
            }
            C18208a1.m88517a("Index ", i10, " should be between 0 and ", C8423cu.this.f41056a);
        }

        /* JADX INFO: renamed from: a */
        public final void m44545a(long j10, int i10) {
            C8423cu c8423cu = C8423cu.this;
            int i11 = c8423cu.f41058c;
            c8423cu.f41058c = i11 + i10;
            if (i11 >= 0) {
                int i12 = c8423cu.f41056a;
                if (i11 <= i12 - i10) {
                    int i13 = ((c8423cu.f41059d - 1) * i12) + i11;
                    byte[] bArr = c8423cu.f41057b;
                    bArr.getClass();
                    int i14 = (i10 - 1) * 8;
                    while (i14 >= 8) {
                        bArr[i13] = (byte) (255 & (j10 >>> i14));
                        i14 -= 8;
                        i13++;
                    }
                    bArr[i13] = (byte) (j10 & 255);
                    return;
                }
            }
            C18208a1.m88517a("Index ", i11, " should be between 0 and ", C8423cu.this.f41056a - i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m44538a(byte[] bArr, int i10) {
        int i11 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24);
        return (bArr[i10 + 3] & 255) | i11 | ((bArr[i10 + 2] & 255) << 8);
    }

    /* JADX INFO: renamed from: a */
    private final void m44537a(int i10) {
        int i11 = this.f41056a;
        byte[] bArr = new byte[i10 * i11];
        System.arraycopy(this.f41057b, 0, bArr, 0, this.f41059d * i11);
        this.f41057b = bArr;
    }
}
