package p567q2;

import android.net.Uri;
import android.util.Pair;
import com.jieli.jl_rcsp.constant.Command;
import com.umeng.analytics.pro.C11759a0;
import java.util.Objects;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: q2.k0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC17569k0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC17569k0 f89505a = new a();

    /* JADX INFO: renamed from: b */
    public static final String f89506b = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: c */
    public static final String f89507c = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: d */
    public static final String f89508d = C18643w0.m90449t0(2);

    /* JADX INFO: renamed from: q2.k0$a */
    public class a extends AbstractC17569k0 {
        @Override // p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: b */
        public int mo72297b(Object obj) {
            return -1;
        }

        @Override // p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: g */
        public b mo72298g(int i10, b bVar, boolean z10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: i */
        public int mo72299i() {
            return 0;
        }

        @Override // p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: m */
        public Object mo72300m(int i10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: o */
        public c mo72301o(int i10, c cVar, long j10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: p */
        public int mo72302p() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: q2.k0$b */
    public static final class b {

        /* JADX INFO: renamed from: h */
        public static final String f89509h = C18643w0.m90449t0(0);

        /* JADX INFO: renamed from: i */
        public static final String f89510i = C18643w0.m90449t0(1);

        /* JADX INFO: renamed from: j */
        public static final String f89511j = C18643w0.m90449t0(2);

        /* JADX INFO: renamed from: k */
        public static final String f89512k = C18643w0.m90449t0(3);

        /* JADX INFO: renamed from: l */
        public static final String f89513l = C18643w0.m90449t0(4);

        /* JADX INFO: renamed from: a */
        public Object f89514a;

        /* JADX INFO: renamed from: b */
        public Object f89515b;

        /* JADX INFO: renamed from: c */
        public int f89516c;

        /* JADX INFO: renamed from: d */
        public long f89517d;

        /* JADX INFO: renamed from: e */
        public long f89518e;

        /* JADX INFO: renamed from: f */
        public boolean f89519f;

        /* JADX INFO: renamed from: g */
        public C17548a f89520g = C17548a.f89363g;

        /* JADX INFO: renamed from: a */
        public int m85738a(int i10) {
            return this.f89520g.m85599a(i10).f89387b;
        }

        /* JADX INFO: renamed from: b */
        public long m85739b(int i10, int i11) {
            C17548a.a aVarM85599a = this.f89520g.m85599a(i10);
            if (aVarM85599a.f89387b != -1) {
                return aVarM85599a.f89392g[i11];
            }
            return -9223372036854775807L;
        }

        /* JADX INFO: renamed from: c */
        public int m85740c() {
            return this.f89520g.f89370b;
        }

        /* JADX INFO: renamed from: d */
        public int m85741d(long j10) {
            return this.f89520g.m85600b(j10, this.f89517d);
        }

        /* JADX INFO: renamed from: e */
        public int m85742e(long j10) {
            return this.f89520g.m85601c(j10, this.f89517d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class.equals(obj.getClass())) {
                b bVar = (b) obj;
                if (Objects.equals(this.f89514a, bVar.f89514a) && Objects.equals(this.f89515b, bVar.f89515b) && this.f89516c == bVar.f89516c && this.f89517d == bVar.f89517d && this.f89518e == bVar.f89518e && this.f89519f == bVar.f89519f && Objects.equals(this.f89520g, bVar.f89520g)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public long m85743f(int i10) {
            return this.f89520g.m85599a(i10).f89386a;
        }

        /* JADX INFO: renamed from: g */
        public long m85744g() {
            return this.f89520g.f89371c;
        }

        /* JADX INFO: renamed from: h */
        public int m85745h(int i10, int i11) {
            C17548a.a aVarM85599a = this.f89520g.m85599a(i10);
            if (aVarM85599a.f89387b != -1) {
                return aVarM85599a.f89391f[i11];
            }
            return 0;
        }

        public int hashCode() {
            Object obj = this.f89514a;
            int iHashCode = (Command.CMD_GET_DEVICE_CONFIG_INFO + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f89515b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f89516c) * 31;
            long j10 = this.f89517d;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f89518e;
            return ((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f89519f ? 1 : 0)) * 31) + this.f89520g.hashCode();
        }

        /* JADX INFO: renamed from: i */
        public long m85746i(int i10) {
            return this.f89520g.m85599a(i10).f89394i;
        }

        /* JADX INFO: renamed from: j */
        public long m85747j() {
            return this.f89517d;
        }

        /* JADX INFO: renamed from: k */
        public int m85748k(int i10) {
            return this.f89520g.m85599a(i10).m85606c();
        }

        /* JADX INFO: renamed from: l */
        public int m85749l(int i10, int i11) {
            return this.f89520g.m85599a(i10).m85607d(i11);
        }

        /* JADX INFO: renamed from: m */
        public long m85750m() {
            return C18643w0.m90425h1(this.f89518e);
        }

        /* JADX INFO: renamed from: n */
        public long m85751n() {
            return this.f89518e;
        }

        /* JADX INFO: renamed from: o */
        public int m85752o() {
            return this.f89520g.f89373e;
        }

        /* JADX INFO: renamed from: p */
        public boolean m85753p(int i10) {
            return !this.f89520g.m85599a(i10).m85608e();
        }

        /* JADX INFO: renamed from: q */
        public boolean m85754q(int i10) {
            return i10 == m85740c() - 1 && this.f89520g.m85602d(i10);
        }

        /* JADX INFO: renamed from: r */
        public boolean m85755r(int i10) {
            return this.f89520g.m85599a(i10).f89395j;
        }

        /* JADX INFO: renamed from: s */
        public b m85756s(Object obj, Object obj2, int i10, long j10, long j11) {
            return m85757t(obj, obj2, i10, j10, j11, C17548a.f89363g, false);
        }

        /* JADX INFO: renamed from: t */
        public b m85757t(Object obj, Object obj2, int i10, long j10, long j11, C17548a c17548a, boolean z10) {
            this.f89514a = obj;
            this.f89515b = obj2;
            this.f89516c = i10;
            this.f89517d = j10;
            this.f89518e = j11;
            this.f89520g = c17548a;
            this.f89519f = z10;
            return this;
        }
    }

    /* JADX INFO: renamed from: q2.k0$c */
    public static final class c {

        /* JADX INFO: renamed from: b */
        @Deprecated
        public Object f89538b;

        /* JADX INFO: renamed from: d */
        public Object f89540d;

        /* JADX INFO: renamed from: e */
        public long f89541e;

        /* JADX INFO: renamed from: f */
        public long f89542f;

        /* JADX INFO: renamed from: g */
        public long f89543g;

        /* JADX INFO: renamed from: h */
        public boolean f89544h;

        /* JADX INFO: renamed from: i */
        public boolean f89545i;

        /* JADX INFO: renamed from: j */
        public C17590w.g f89546j;

        /* JADX INFO: renamed from: k */
        public boolean f89547k;

        /* JADX INFO: renamed from: l */
        public long f89548l;

        /* JADX INFO: renamed from: m */
        public long f89549m;

        /* JADX INFO: renamed from: n */
        public int f89550n;

        /* JADX INFO: renamed from: o */
        public int f89551o;

        /* JADX INFO: renamed from: p */
        public long f89552p;

        /* JADX INFO: renamed from: q */
        public static final Object f89527q = new Object();

        /* JADX INFO: renamed from: r */
        public static final Object f89528r = new Object();

        /* JADX INFO: renamed from: s */
        public static final C17590w f89529s = new C17590w.c().m85847e("androidx.media3.common.Timeline").m85852j(Uri.EMPTY).m85843a();

        /* JADX INFO: renamed from: t */
        public static final String f89530t = C18643w0.m90449t0(1);

        /* JADX INFO: renamed from: u */
        public static final String f89531u = C18643w0.m90449t0(2);

        /* JADX INFO: renamed from: v */
        public static final String f89532v = C18643w0.m90449t0(3);

        /* JADX INFO: renamed from: w */
        public static final String f89533w = C18643w0.m90449t0(4);

        /* JADX INFO: renamed from: x */
        public static final String f89534x = C18643w0.m90449t0(5);

        /* JADX INFO: renamed from: y */
        public static final String f89535y = C18643w0.m90449t0(6);

        /* JADX INFO: renamed from: z */
        public static final String f89536z = C18643w0.m90449t0(7);

        /* JADX INFO: renamed from: A */
        public static final String f89521A = C18643w0.m90449t0(8);

        /* JADX INFO: renamed from: B */
        public static final String f89522B = C18643w0.m90449t0(9);

        /* JADX INFO: renamed from: C */
        public static final String f89523C = C18643w0.m90449t0(10);

        /* JADX INFO: renamed from: D */
        public static final String f89524D = C18643w0.m90449t0(11);

        /* JADX INFO: renamed from: E */
        public static final String f89525E = C18643w0.m90449t0(12);

        /* JADX INFO: renamed from: F */
        public static final String f89526F = C18643w0.m90449t0(13);

        /* JADX INFO: renamed from: a */
        public Object f89537a = f89527q;

        /* JADX INFO: renamed from: c */
        public C17590w f89539c = f89529s;

        /* JADX INFO: renamed from: a */
        public long m85758a() {
            return C18643w0.m90406b0(this.f89543g);
        }

        /* JADX INFO: renamed from: b */
        public long m85759b() {
            return C18643w0.m90425h1(this.f89548l);
        }

        /* JADX INFO: renamed from: c */
        public long m85760c() {
            return this.f89548l;
        }

        /* JADX INFO: renamed from: d */
        public long m85761d() {
            return C18643w0.m90425h1(this.f89549m);
        }

        /* JADX INFO: renamed from: e */
        public long m85762e() {
            return this.f89552p;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class.equals(obj.getClass())) {
                c cVar = (c) obj;
                if (Objects.equals(this.f89537a, cVar.f89537a) && Objects.equals(this.f89539c, cVar.f89539c) && Objects.equals(this.f89540d, cVar.f89540d) && Objects.equals(this.f89546j, cVar.f89546j) && this.f89541e == cVar.f89541e && this.f89542f == cVar.f89542f && this.f89543g == cVar.f89543g && this.f89544h == cVar.f89544h && this.f89545i == cVar.f89545i && this.f89547k == cVar.f89547k && this.f89548l == cVar.f89548l && this.f89549m == cVar.f89549m && this.f89550n == cVar.f89550n && this.f89551o == cVar.f89551o && this.f89552p == cVar.f89552p) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public boolean m85763f() {
            return this.f89546j != null;
        }

        /* JADX INFO: renamed from: g */
        public c m85764g(Object obj, C17590w c17590w, Object obj2, long j10, long j11, long j12, boolean z10, boolean z11, C17590w.g gVar, long j13, long j14, int i10, int i11, long j15) {
            C17590w.h hVar;
            this.f89537a = obj;
            this.f89539c = c17590w != null ? c17590w : f89529s;
            this.f89538b = (c17590w == null || (hVar = c17590w.f89736b) == null) ? null : hVar.f89838h;
            this.f89540d = obj2;
            this.f89541e = j10;
            this.f89542f = j11;
            this.f89543g = j12;
            this.f89544h = z10;
            this.f89545i = z11;
            this.f89546j = gVar;
            this.f89548l = j13;
            this.f89549m = j14;
            this.f89550n = i10;
            this.f89551o = i11;
            this.f89552p = j15;
            this.f89547k = false;
            return this;
        }

        public int hashCode() {
            int iHashCode = (((Command.CMD_GET_DEVICE_CONFIG_INFO + this.f89537a.hashCode()) * 31) + this.f89539c.hashCode()) * 31;
            Object obj = this.f89540d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            C17590w.g gVar = this.f89546j;
            int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j10 = this.f89541e;
            int i10 = (iHashCode3 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f89542f;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f89543g;
            int i12 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f89544h ? 1 : 0)) * 31) + (this.f89545i ? 1 : 0)) * 31) + (this.f89547k ? 1 : 0)) * 31;
            long j13 = this.f89548l;
            int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.f89549m;
            int i14 = (((((i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.f89550n) * 31) + this.f89551o) * 31;
            long j15 = this.f89552p;
            return i14 + ((int) (j15 ^ (j15 >>> 32)));
        }
    }

    /* JADX INFO: renamed from: a */
    public int mo72525a(boolean z10) {
        return m85736q() ? -1 : 0;
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo72297b(Object obj);

    /* JADX INFO: renamed from: c */
    public int mo72526c(boolean z10) {
        if (m85736q()) {
            return -1;
        }
        return mo72302p() - 1;
    }

    /* JADX INFO: renamed from: d */
    public final int m85731d(int i10, b bVar, c cVar, int i11, boolean z10) {
        int i12 = m85732f(i10, bVar).f89516c;
        if (m85735n(i12, cVar).f89551o != i10) {
            return i10 + 1;
        }
        int iMo72527e = mo72527e(i12, i11, z10);
        if (iMo72527e == -1) {
            return -1;
        }
        return m85735n(iMo72527e, cVar).f89550n;
    }

    /* JADX INFO: renamed from: e */
    public int mo72527e(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == mo72526c(z10)) {
                return -1;
            }
            return i10 + 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == mo72526c(z10) ? mo72525a(z10) : i10 + 1;
        }
        C11759a0.m64510a();
        return 0;
    }

    public boolean equals(Object obj) {
        int iMo72526c;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC17569k0)) {
            return false;
        }
        AbstractC17569k0 abstractC17569k0 = (AbstractC17569k0) obj;
        if (abstractC17569k0.mo72302p() != mo72302p() || abstractC17569k0.mo72299i() != mo72299i()) {
            return false;
        }
        c cVar = new c();
        b bVar = new b();
        c cVar2 = new c();
        b bVar2 = new b();
        for (int i10 = 0; i10 < mo72302p(); i10++) {
            if (!m85735n(i10, cVar).equals(abstractC17569k0.m85735n(i10, cVar2))) {
                return false;
            }
        }
        for (int i11 = 0; i11 < mo72299i(); i11++) {
            if (!mo72298g(i11, bVar, true).equals(abstractC17569k0.mo72298g(i11, bVar2, true))) {
                return false;
            }
        }
        int iMo72525a = mo72525a(true);
        if (iMo72525a != abstractC17569k0.mo72525a(true) || (iMo72526c = mo72526c(true)) != abstractC17569k0.mo72526c(true)) {
            return false;
        }
        while (iMo72525a != iMo72526c) {
            int iMo72527e = mo72527e(iMo72525a, 0, true);
            if (iMo72527e != abstractC17569k0.mo72527e(iMo72525a, 0, true)) {
                return false;
            }
            iMo72525a = iMo72527e;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final b m85732f(int i10, b bVar) {
        return mo72298g(i10, bVar, false);
    }

    /* JADX INFO: renamed from: g */
    public abstract b mo72298g(int i10, b bVar, boolean z10);

    /* JADX INFO: renamed from: h */
    public b mo72528h(Object obj, b bVar) {
        return mo72298g(mo72297b(obj), bVar, true);
    }

    public int hashCode() {
        c cVar = new c();
        b bVar = new b();
        int iMo72302p = Command.CMD_GET_DEVICE_CONFIG_INFO + mo72302p();
        for (int i10 = 0; i10 < mo72302p(); i10++) {
            iMo72302p = (iMo72302p * 31) + m85735n(i10, cVar).hashCode();
        }
        int iMo72299i = (iMo72302p * 31) + mo72299i();
        for (int i11 = 0; i11 < mo72299i(); i11++) {
            iMo72299i = (iMo72299i * 31) + mo72298g(i11, bVar, true).hashCode();
        }
        int iMo72525a = mo72525a(true);
        while (iMo72525a != -1) {
            iMo72299i = (iMo72299i * 31) + iMo72525a;
            iMo72525a = mo72527e(iMo72525a, 0, true);
        }
        return iMo72299i;
    }

    /* JADX INFO: renamed from: i */
    public abstract int mo72299i();

    /* JADX INFO: renamed from: j */
    public final Pair<Object, Long> m85733j(c cVar, b bVar, int i10, long j10) {
        return (Pair) C18598a.m90016e(m85734k(cVar, bVar, i10, j10, 0L));
    }

    /* JADX INFO: renamed from: k */
    public final Pair<Object, Long> m85734k(c cVar, b bVar, int i10, long j10, long j11) {
        C18598a.m90014c(i10, 0, mo72302p());
        mo72301o(i10, cVar, j11);
        if (j10 == -9223372036854775807L) {
            j10 = cVar.m85760c();
            if (j10 == -9223372036854775807L) {
                return null;
            }
        }
        int i11 = cVar.f89550n;
        m85732f(i11, bVar);
        while (i11 < cVar.f89551o && bVar.f89518e != j10) {
            int i12 = i11 + 1;
            if (m85732f(i12, bVar).f89518e > j10) {
                break;
            }
            i11 = i12;
        }
        mo72298g(i11, bVar, true);
        long jMin = j10 - bVar.f89518e;
        long j12 = bVar.f89517d;
        if (j12 != -9223372036854775807L) {
            jMin = Math.min(jMin, j12 - 1);
        }
        return Pair.create(C18598a.m90016e(bVar.f89515b), Long.valueOf(Math.max(0L, jMin)));
    }

    /* JADX INFO: renamed from: l */
    public int mo72529l(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == mo72525a(z10)) {
                return -1;
            }
            return i10 - 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == mo72525a(z10) ? mo72526c(z10) : i10 - 1;
        }
        C11759a0.m64510a();
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public abstract Object mo72300m(int i10);

    /* JADX INFO: renamed from: n */
    public final c m85735n(int i10, c cVar) {
        return mo72301o(i10, cVar, 0L);
    }

    /* JADX INFO: renamed from: o */
    public abstract c mo72301o(int i10, c cVar, long j10);

    /* JADX INFO: renamed from: p */
    public abstract int mo72302p();

    /* JADX INFO: renamed from: q */
    public final boolean m85736q() {
        return mo72302p() == 0;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m85737r(int i10, b bVar, c cVar, int i11, boolean z10) {
        return m85731d(i10, bVar, cVar, i11, z10) == -1;
    }
}
