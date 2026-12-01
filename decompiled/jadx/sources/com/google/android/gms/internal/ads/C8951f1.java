package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.f1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8951f1 implements InterfaceC9659y0 {

    /* JADX INFO: renamed from: a */
    public int f47265a;

    /* JADX INFO: renamed from: b */
    public int f47266b;

    /* JADX INFO: renamed from: c */
    public int f47267c = 0;

    /* JADX INFO: renamed from: d */
    public C9584w0[] f47268d = new C9584w0[100];

    public C8951f1(boolean z10, int i10, int i11) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9659y0
    /* JADX INFO: renamed from: a */
    public final synchronized void mo49009a(InterfaceC9622x0 interfaceC9622x0) {
        while (interfaceC9622x0 != null) {
            C9584w0[] c9584w0Arr = this.f47268d;
            int i10 = this.f47267c;
            this.f47267c = i10 + 1;
            c9584w0Arr[i10] = interfaceC9622x0.mo57656j();
            this.f47266b--;
            interfaceC9622x0 = interfaceC9622x0.mo57655i();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9659y0
    /* JADX INFO: renamed from: b */
    public final synchronized void mo49010b(C9584w0 c9584w0) {
        C9584w0[] c9584w0Arr = this.f47268d;
        int i10 = this.f47267c;
        this.f47267c = i10 + 1;
        c9584w0Arr[i10] = c9584w0;
        this.f47266b--;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m49011c() {
        m49012d(0);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m49012d(int i10) {
        int i11 = this.f47265a;
        this.f47265a = i10;
        if (i10 < i11) {
            mo49015j();
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized int m49013e() {
        return this.f47266b * 65536;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized int m49014f() {
        return this.f47267c * 65536;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9659y0
    /* JADX INFO: renamed from: j */
    public final synchronized void mo49015j() {
        int i10 = this.f47265a;
        String str = m93.f52494a;
        int iMax = Math.max(0, ((i10 + 65535) / 65536) - this.f47266b);
        int i11 = this.f47267c;
        if (iMax >= i11) {
            return;
        }
        Arrays.fill(this.f47268d, iMax, i11, (Object) null);
        this.f47267c = iMax;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9659y0
    /* JADX INFO: renamed from: k */
    public final synchronized C9584w0 mo49016k() {
        C9584w0 c9584w0;
        try {
            this.f47266b++;
            int i10 = this.f47267c;
            if (i10 > 0) {
                C9584w0[] c9584w0Arr = this.f47268d;
                int i11 = i10 - 1;
                this.f47267c = i11;
                c9584w0 = c9584w0Arr[i11];
                if (c9584w0 == null) {
                    throw null;
                }
                c9584w0Arr[i11] = null;
            } else {
                c9584w0 = new C9584w0(new byte[65536], 0);
                int i12 = this.f47266b;
                C9584w0[] c9584w0Arr2 = this.f47268d;
                int length = c9584w0Arr2.length;
                if (i12 > length) {
                    this.f47268d = (C9584w0[]) Arrays.copyOf(c9584w0Arr2, length + length);
                    return c9584w0;
                }
            }
            return c9584w0;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
