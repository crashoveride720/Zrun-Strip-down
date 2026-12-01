package p722x6;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: x6.q */
/* JADX INFO: loaded from: classes.dex */
public final class C20087q {

    /* JADX INFO: renamed from: a */
    public final int f99690a;

    /* JADX INFO: renamed from: b */
    public final long f99691b;

    /* JADX INFO: renamed from: c */
    public final long f99692c;

    /* JADX INFO: renamed from: d */
    public final C20084n f99693d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC20088r f99694e;

    /* JADX INFO: renamed from: f */
    public final Object f99695f;

    public /* synthetic */ C20087q(int i10, long j10, long j11, C20084n c20084n, InterfaceC20088r interfaceC20088r, Object obj, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 200 : i10, (i11 & 2) != 0 ? 0L : j10, (i11 & 4) != 0 ? 0L : j11, (i11 & 8) != 0 ? C20084n.f99683c : c20084n, (i11 & 16) != 0 ? null : interfaceC20088r, (i11 & 32) != 0 ? null : obj);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C20087q m95237b(C20087q c20087q, int i10, long j10, long j11, C20084n c20084n, InterfaceC20088r interfaceC20088r, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            i10 = c20087q.f99690a;
        }
        if ((i11 & 2) != 0) {
            j10 = c20087q.f99691b;
        }
        if ((i11 & 4) != 0) {
            j11 = c20087q.f99692c;
        }
        if ((i11 & 8) != 0) {
            c20084n = c20087q.f99693d;
        }
        if ((i11 & 16) != 0) {
            interfaceC20088r = c20087q.f99694e;
        }
        if ((i11 & 32) != 0) {
            obj = c20087q.f99695f;
        }
        Object obj3 = obj;
        C20084n c20084n2 = c20084n;
        long j12 = j11;
        return c20087q.m95238a(i10, j10, j12, c20084n2, interfaceC20088r, obj3);
    }

    /* JADX INFO: renamed from: a */
    public final C20087q m95238a(int i10, long j10, long j11, C20084n c20084n, InterfaceC20088r interfaceC20088r, Object obj) {
        return new C20087q(i10, j10, j11, c20084n, interfaceC20088r, obj);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC20088r m95239c() {
        return this.f99694e;
    }

    /* JADX INFO: renamed from: d */
    public final int m95240d() {
        return this.f99690a;
    }

    /* JADX INFO: renamed from: e */
    public final C20084n m95241e() {
        return this.f99693d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20087q)) {
            return false;
        }
        C20087q c20087q = (C20087q) obj;
        return this.f99690a == c20087q.f99690a && this.f99691b == c20087q.f99691b && this.f99692c == c20087q.f99692c && C15526s.m79938b(this.f99693d, c20087q.f99693d) && C15526s.m79938b(this.f99694e, c20087q.f99694e) && C15526s.m79938b(this.f99695f, c20087q.f99695f);
    }

    /* JADX INFO: renamed from: f */
    public final long m95242f() {
        return this.f99691b;
    }

    /* JADX INFO: renamed from: g */
    public final long m95243g() {
        return this.f99692c;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f99690a * 31) + Long.hashCode(this.f99691b)) * 31) + Long.hashCode(this.f99692c)) * 31) + this.f99693d.hashCode()) * 31;
        InterfaceC20088r interfaceC20088r = this.f99694e;
        int iHashCode2 = (iHashCode + (interfaceC20088r == null ? 0 : interfaceC20088r.hashCode())) * 31;
        Object obj = this.f99695f;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "NetworkResponse(code=" + this.f99690a + ", requestMillis=" + this.f99691b + ", responseMillis=" + this.f99692c + ", headers=" + this.f99693d + ", body=" + this.f99694e + ", delegate=" + this.f99695f + ')';
    }

    public C20087q(int i10, long j10, long j11, C20084n c20084n, InterfaceC20088r interfaceC20088r, Object obj) {
        this.f99690a = i10;
        this.f99691b = j10;
        this.f99692c = j11;
        this.f99693d = c20084n;
        this.f99694e = interfaceC20088r;
        this.f99695f = obj;
    }

    public C20087q() {
        this(0, 0L, 0L, null, null, null, 63, null);
    }
}
