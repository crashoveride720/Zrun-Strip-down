package com.efs.sdk.memleaksdk.monitor.internal;

import com.umeng.analytics.pro.C11759a0;
import p614rp.C18246q0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.r */
/* JADX INFO: loaded from: classes3.dex */
final class C8449r {

    /* JADX INFO: renamed from: a */
    final byte[] f41145a;

    /* JADX INFO: renamed from: b */
    int f41146b;

    /* JADX INFO: renamed from: c */
    int f41147c;

    /* JADX INFO: renamed from: d */
    boolean f41148d;

    /* JADX INFO: renamed from: e */
    boolean f41149e;

    /* JADX INFO: renamed from: f */
    C8449r f41150f;

    /* JADX INFO: renamed from: g */
    C8449r f41151g;

    public C8449r() {
        this.f41145a = new byte[8192];
        this.f41149e = true;
        this.f41148d = false;
    }

    /* JADX INFO: renamed from: a */
    public void m44702a(C8449r c8449r, int i10) {
        if (!c8449r.f41149e) {
            C18246q0.m88765a();
            return;
        }
        int i11 = c8449r.f41147c;
        if (i11 + i10 > 8192) {
            if (c8449r.f41148d) {
                C18246q0.m88765a();
                return;
            }
            int i12 = c8449r.f41146b;
            if ((i11 + i10) - i12 > 8192) {
                C18246q0.m88765a();
                return;
            }
            byte[] bArr = c8449r.f41145a;
            System.arraycopy(bArr, i12, bArr, 0, i11 - i12);
            c8449r.f41147c -= c8449r.f41146b;
            c8449r.f41146b = 0;
        }
        System.arraycopy(this.f41145a, this.f41146b, c8449r.f41145a, c8449r.f41147c, i10);
        c8449r.f41147c += i10;
        this.f41146b += i10;
    }

    /* JADX INFO: renamed from: b */
    public C8449r m44703b() {
        C8449r c8449r = this.f41150f;
        C8449r c8449r2 = c8449r != this ? c8449r : null;
        C8449r c8449r3 = this.f41151g;
        c8449r3.f41150f = c8449r;
        this.f41150f.f41151g = c8449r3;
        this.f41150f = null;
        this.f41151g = null;
        return c8449r2;
    }

    /* JADX INFO: renamed from: c */
    public void m44704c() {
        C8449r c8449r = this.f41151g;
        if (c8449r == this) {
            C11759a0.m64510a();
            return;
        }
        if (c8449r.f41149e) {
            int i10 = this.f41147c - this.f41146b;
            if (i10 > (8192 - c8449r.f41147c) + (c8449r.f41148d ? 0 : c8449r.f41146b)) {
                return;
            }
            m44702a(c8449r, i10);
            m44703b();
            C8450s.m44706a(this);
        }
    }

    public C8449r(byte[] bArr, int i10, int i11, boolean z10, boolean z11) {
        this.f41145a = bArr;
        this.f41146b = i10;
        this.f41147c = i11;
        this.f41148d = z10;
        this.f41149e = z11;
    }

    /* JADX INFO: renamed from: a */
    public C8449r m44701a(C8449r c8449r) {
        c8449r.f41151g = this;
        c8449r.f41150f = this.f41150f;
        this.f41150f.f41151g = c8449r;
        this.f41150f = c8449r;
        return c8449r;
    }

    /* JADX INFO: renamed from: a */
    public C8449r m44700a(int i10) {
        C8449r c8449rM44705a;
        if (i10 > 0 && i10 <= this.f41147c - this.f41146b) {
            if (i10 >= 1024) {
                c8449rM44705a = m44699a();
            } else {
                c8449rM44705a = C8450s.m44705a();
                System.arraycopy(this.f41145a, this.f41146b, c8449rM44705a.f41145a, 0, i10);
            }
            c8449rM44705a.f41147c = c8449rM44705a.f41146b + i10;
            this.f41146b += i10;
            this.f41151g.m44701a(c8449rM44705a);
            return c8449rM44705a;
        }
        C18246q0.m88765a();
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C8449r m44699a() {
        this.f41148d = true;
        return new C8449r(this.f41145a, this.f41146b, this.f41147c, true, false);
    }
}
