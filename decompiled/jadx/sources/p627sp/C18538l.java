package p627sp;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p614rp.C18238m0;

/* JADX INFO: renamed from: sp.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C18538l {

    /* JADX INFO: renamed from: a */
    public final C18238m0 f94309a;

    /* JADX INFO: renamed from: b */
    public final boolean f94310b;

    /* JADX INFO: renamed from: c */
    public final String f94311c;

    /* JADX INFO: renamed from: d */
    public final long f94312d;

    /* JADX INFO: renamed from: e */
    public final long f94313e;

    /* JADX INFO: renamed from: f */
    public final long f94314f;

    /* JADX INFO: renamed from: g */
    public final int f94315g;

    /* JADX INFO: renamed from: h */
    public final long f94316h;

    /* JADX INFO: renamed from: i */
    public final int f94317i;

    /* JADX INFO: renamed from: j */
    public final int f94318j;

    /* JADX INFO: renamed from: k */
    public final Long f94319k;

    /* JADX INFO: renamed from: l */
    public final Long f94320l;

    /* JADX INFO: renamed from: m */
    public final Long f94321m;

    /* JADX INFO: renamed from: n */
    public final Integer f94322n;

    /* JADX INFO: renamed from: o */
    public final Integer f94323o;

    /* JADX INFO: renamed from: p */
    public final Integer f94324p;

    /* JADX INFO: renamed from: q */
    public final List<C18238m0> f94325q;

    public /* synthetic */ C18538l(C18238m0 c18238m0, boolean z10, String str, long j10, long j11, long j12, int i10, long j13, int i11, int i12, Long l10, Long l11, Long l12, Integer num, Integer num2, Integer num3, int i13, C15509j c15509j) {
        this(c18238m0, (i13 & 2) != 0 ? false : z10, (i13 & 4) != 0 ? "" : str, (i13 & 8) != 0 ? -1L : j10, (i13 & 16) != 0 ? -1L : j11, (i13 & 32) != 0 ? -1L : j12, (i13 & 64) != 0 ? -1 : i10, (i13 & 128) == 0 ? j13 : -1L, (i13 & 256) != 0 ? -1 : i11, (i13 & 512) == 0 ? i12 : -1, (i13 & 1024) != 0 ? null : l10, (i13 & 2048) != 0 ? null : l11, (i13 & 4096) != 0 ? null : l12, (i13 & 8192) != 0 ? null : num, (i13 & 16384) != 0 ? null : num2, (i13 & 32768) != 0 ? null : num3);
    }

    /* JADX INFO: renamed from: a */
    public final C18538l m89891a(Integer num, Integer num2, Integer num3) {
        return new C18538l(this.f94309a, this.f94310b, this.f94311c, this.f94312d, this.f94313e, this.f94314f, this.f94315g, this.f94316h, this.f94317i, this.f94318j, this.f94319k, this.f94320l, this.f94321m, num, num2, num3);
    }

    /* JADX INFO: renamed from: b */
    public final C18238m0 m89892b() {
        return this.f94309a;
    }

    /* JADX INFO: renamed from: c */
    public final List<C18238m0> m89893c() {
        return this.f94325q;
    }

    /* JADX INFO: renamed from: d */
    public final long m89894d() {
        return this.f94313e;
    }

    /* JADX INFO: renamed from: e */
    public final int m89895e() {
        return this.f94315g;
    }

    /* JADX INFO: renamed from: f */
    public final Long m89896f() {
        Long l10 = this.f94321m;
        if (l10 != null) {
            return Long.valueOf(C18545s.m89910g(l10.longValue()));
        }
        Integer num = this.f94324p;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final Long m89897g() {
        Long l10 = this.f94320l;
        if (l10 != null) {
            return Long.valueOf(C18545s.m89910g(l10.longValue()));
        }
        Integer num = this.f94323o;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final Long m89898h() {
        Long l10 = this.f94319k;
        if (l10 != null) {
            return Long.valueOf(C18545s.m89910g(l10.longValue()));
        }
        Integer num = this.f94322n;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        int i10 = this.f94318j;
        if (i10 != -1) {
            return C18545s.m89909f(this.f94317i, i10);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final long m89899i() {
        return this.f94316h;
    }

    /* JADX INFO: renamed from: j */
    public final long m89900j() {
        return this.f94314f;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m89901k() {
        return this.f94310b;
    }

    public C18538l(C18238m0 c18238m0, boolean z10, String str, long j10, long j11, long j12, int i10, long j13, int i11, int i12, Long l10, Long l11, Long l12, Integer num, Integer num2, Integer num3) {
        c18238m0.getClass();
        str.getClass();
        this.f94309a = c18238m0;
        this.f94310b = z10;
        this.f94311c = str;
        this.f94312d = j10;
        this.f94313e = j11;
        this.f94314f = j12;
        this.f94315g = i10;
        this.f94316h = j13;
        this.f94317i = i11;
        this.f94318j = i12;
        this.f94319k = l10;
        this.f94320l = l11;
        this.f94321m = l12;
        this.f94322n = num;
        this.f94323o = num2;
        this.f94324p = num3;
        this.f94325q = new ArrayList();
    }
}
