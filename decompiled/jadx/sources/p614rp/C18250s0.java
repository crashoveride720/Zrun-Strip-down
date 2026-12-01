package p614rp;

import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import p490n6.C16412h0;
import p765yn.C20792l;

/* JADX INFO: renamed from: rp.s0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C18250s0 {

    /* JADX INFO: renamed from: h */
    public static final a f93392h = new a(null);

    /* JADX INFO: renamed from: a */
    public final byte[] f93393a;

    /* JADX INFO: renamed from: b */
    public int f93394b;

    /* JADX INFO: renamed from: c */
    public int f93395c;

    /* JADX INFO: renamed from: d */
    public boolean f93396d;

    /* JADX INFO: renamed from: e */
    public boolean f93397e;

    /* JADX INFO: renamed from: f */
    public C18250s0 f93398f;

    /* JADX INFO: renamed from: g */
    public C18250s0 f93399g;

    public C18250s0(byte[] bArr, int i10, int i11, boolean z10, boolean z11) {
        bArr.getClass();
        this.f93393a = bArr;
        this.f93394b = i10;
        this.f93395c = i11;
        this.f93396d = z10;
        this.f93397e = z11;
    }

    /* JADX INFO: renamed from: a */
    public final void m88781a() {
        int i10;
        C18250s0 c18250s0 = this.f93399g;
        if (c18250s0 == this) {
            C18248r0.m88772a("cannot compact");
            return;
        }
        c18250s0.getClass();
        if (c18250s0.f93397e) {
            int i11 = this.f93395c - this.f93394b;
            C18250s0 c18250s1 = this.f93399g;
            c18250s1.getClass();
            int i12 = 8192 - c18250s1.f93395c;
            C18250s0 c18250s2 = this.f93399g;
            c18250s2.getClass();
            if (c18250s2.f93396d) {
                i10 = 0;
            } else {
                C18250s0 c18250s3 = this.f93399g;
                c18250s3.getClass();
                i10 = c18250s3.f93394b;
            }
            if (i11 > i12 + i10) {
                return;
            }
            C18250s0 c18250s4 = this.f93399g;
            c18250s4.getClass();
            m88787g(c18250s4, i11);
            m88782b();
            C18252t0.m88790b(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C18250s0 m88782b() {
        C18250s0 c18250s0 = this.f93398f;
        if (c18250s0 == this) {
            c18250s0 = null;
        }
        C18250s0 c18250s1 = this.f93399g;
        c18250s1.getClass();
        c18250s1.f93398f = this.f93398f;
        C18250s0 c18250s2 = this.f93398f;
        c18250s2.getClass();
        c18250s2.f93399g = this.f93399g;
        this.f93398f = null;
        this.f93399g = null;
        return c18250s0;
    }

    /* JADX INFO: renamed from: c */
    public final C18250s0 m88783c(C18250s0 c18250s0) {
        c18250s0.getClass();
        c18250s0.f93399g = this;
        c18250s0.f93398f = this.f93398f;
        C18250s0 c18250s1 = this.f93398f;
        c18250s1.getClass();
        c18250s1.f93399g = c18250s0;
        this.f93398f = c18250s0;
        return c18250s0;
    }

    /* JADX INFO: renamed from: d */
    public final C18250s0 m88784d() {
        this.f93396d = true;
        return new C18250s0(this.f93393a, this.f93394b, this.f93395c, true, false);
    }

    /* JADX INFO: renamed from: e */
    public final C18250s0 m88785e(int i10) {
        C18250s0 c18250s0M88791c;
        if (i10 <= 0 || i10 > this.f93395c - this.f93394b) {
            C16412h0.m82600a("byteCount out of range");
            return null;
        }
        if (i10 >= 1024) {
            c18250s0M88791c = m88784d();
        } else {
            c18250s0M88791c = C18252t0.m88791c();
            byte[] bArr = this.f93393a;
            byte[] bArr2 = c18250s0M88791c.f93393a;
            int i11 = this.f93394b;
            C20792l.m97621h(bArr, bArr2, 0, i11, i11 + i10, 2, null);
        }
        c18250s0M88791c.f93395c = c18250s0M88791c.f93394b + i10;
        this.f93394b += i10;
        C18250s0 c18250s0 = this.f93399g;
        c18250s0.getClass();
        c18250s0.m88783c(c18250s0M88791c);
        return c18250s0M88791c;
    }

    /* JADX INFO: renamed from: f */
    public final C18250s0 m88786f() {
        byte[] bArr = this.f93393a;
        return new C18250s0(Arrays.copyOf(bArr, bArr.length), this.f93394b, this.f93395c, false, true);
    }

    /* JADX INFO: renamed from: g */
    public final void m88787g(C18250s0 c18250s0, int i10) {
        c18250s0.getClass();
        if (!c18250s0.f93397e) {
            C18248r0.m88772a("only owner can write");
            return;
        }
        int i11 = c18250s0.f93395c;
        if (i11 + i10 > 8192) {
            if (c18250s0.f93396d) {
                C18246q0.m88765a();
                return;
            }
            int i12 = c18250s0.f93394b;
            if ((i11 + i10) - i12 > 8192) {
                C18246q0.m88765a();
                return;
            }
            byte[] bArr = c18250s0.f93393a;
            C20792l.m97621h(bArr, bArr, 0, i12, i11, 2, null);
            c18250s0.f93395c -= c18250s0.f93394b;
            c18250s0.f93394b = 0;
        }
        byte[] bArr2 = this.f93393a;
        byte[] bArr3 = c18250s0.f93393a;
        int i13 = c18250s0.f93395c;
        int i14 = this.f93394b;
        C20792l.m97617d(bArr2, bArr3, i13, i14, i14 + i10);
        c18250s0.f93395c += i10;
        this.f93394b += i10;
    }

    /* JADX INFO: renamed from: rp.s0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    public C18250s0() {
        this.f93393a = new byte[8192];
        this.f93397e = true;
        this.f93396d = false;
    }
}
