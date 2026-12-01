package p720x4;

import androidx.media3.common.C1072a;
import java.util.List;
import java.util.Objects;
import kg.AbstractC15407z;
import p567q2.C17564i;
import p567q2.C17590w;
import p631t2.C18598a;

/* JADX INFO: renamed from: x4.r1 */
/* JADX INFO: loaded from: classes.dex */
public final class C20017r1 {

    /* JADX INFO: renamed from: a */
    public final long f99341a;

    /* JADX INFO: renamed from: b */
    public final long f99342b;

    /* JADX INFO: renamed from: c */
    public final int f99343c;

    /* JADX INFO: renamed from: d */
    public final int f99344d;

    /* JADX INFO: renamed from: e */
    public final int f99345e;

    /* JADX INFO: renamed from: f */
    public final String f99346f;

    /* JADX INFO: renamed from: g */
    public final String f99347g;

    /* JADX INFO: renamed from: h */
    public final int f99348h;

    /* JADX INFO: renamed from: i */
    public final C17564i f99349i;

    /* JADX INFO: renamed from: j */
    public final int f99350j;

    /* JADX INFO: renamed from: k */
    public final int f99351k;

    /* JADX INFO: renamed from: l */
    public final int f99352l;

    /* JADX INFO: renamed from: m */
    public final String f99353m;

    /* JADX INFO: renamed from: n */
    public final String f99354n;

    /* JADX INFO: renamed from: o */
    public final int f99355o;

    /* JADX INFO: renamed from: p */
    public final C20013q1 f99356p;

    /* JADX INFO: renamed from: q */
    public final int f99357q;

    /* JADX INFO: renamed from: r */
    public final int f99358r;

    /* JADX INFO: renamed from: s */
    public final AbstractC15407z<c> f99359s;

    /* JADX INFO: renamed from: x4.r1$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public AbstractC15407z.a<c> f99360a;

        /* JADX INFO: renamed from: b */
        public long f99361b;

        /* JADX INFO: renamed from: c */
        public long f99362c;

        /* JADX INFO: renamed from: d */
        public int f99363d;

        /* JADX INFO: renamed from: e */
        public int f99364e;

        /* JADX INFO: renamed from: f */
        public int f99365f;

        /* JADX INFO: renamed from: g */
        public String f99366g;

        /* JADX INFO: renamed from: h */
        public String f99367h;

        /* JADX INFO: renamed from: i */
        public int f99368i;

        /* JADX INFO: renamed from: j */
        public C17564i f99369j;

        /* JADX INFO: renamed from: k */
        public int f99370k;

        /* JADX INFO: renamed from: l */
        public int f99371l;

        /* JADX INFO: renamed from: m */
        public int f99372m;

        /* JADX INFO: renamed from: n */
        public String f99373n;

        /* JADX INFO: renamed from: o */
        public String f99374o;

        /* JADX INFO: renamed from: p */
        public int f99375p;

        /* JADX INFO: renamed from: q */
        public C20013q1 f99376q;

        public b() {
            m95019c();
        }

        /* JADX INFO: renamed from: a */
        public b m95017a(List<c> list) {
            this.f99360a.m79745k(list);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public C20017r1 m95018b() {
            return new C20017r1(this.f99360a.m79747m(), this.f99361b, this.f99362c, this.f99363d, this.f99364e, this.f99365f, this.f99366g, this.f99367h, this.f99368i, this.f99369j, this.f99370k, this.f99371l, this.f99372m, this.f99373n, this.f99374o, this.f99375p, this.f99376q);
        }

        /* JADX INFO: renamed from: c */
        public void m95019c() {
            this.f99360a = new AbstractC15407z.a<>();
            this.f99361b = -9223372036854775807L;
            this.f99362c = -1L;
            this.f99363d = -2147483647;
            this.f99364e = -1;
            this.f99365f = -2147483647;
            this.f99366g = null;
            this.f99368i = -2147483647;
            this.f99369j = null;
            this.f99370k = -1;
            this.f99371l = -1;
            this.f99372m = 0;
            this.f99373n = null;
            this.f99375p = 0;
            this.f99376q = null;
        }

        /* JADX INFO: renamed from: d */
        public b m95020d(String str) {
            this.f99366g = str;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m95021e(String str) {
            this.f99367h = str;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m95022f(int i10) {
            C18598a.m90012a(i10 > 0 || i10 == -2147483647);
            this.f99363d = i10;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m95023g(int i10) {
            C18598a.m90012a(i10 > 0 || i10 == -2147483647);
            this.f99368i = i10;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m95024h(int i10) {
            C18598a.m90012a(i10 > 0 || i10 == -1);
            this.f99364e = i10;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public b m95025i(C17564i c17564i) {
            this.f99369j = c17564i;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public b m95026j(long j10) {
            C18598a.m90012a(j10 >= 0 || j10 == -9223372036854775807L);
            this.f99361b = j10;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public b m95027k(C20013q1 c20013q1) {
            this.f99376q = c20013q1;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public b m95028l(long j10) {
            C18598a.m90013b(j10 > 0 || j10 == -1, "Invalid file size = " + j10);
            this.f99362c = j10;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public b m95029m(int i10) {
            C18598a.m90012a(i10 > 0 || i10 == -1);
            this.f99370k = i10;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public b m95030n(int i10) {
            this.f99375p = i10;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public b m95031o(int i10) {
            C18598a.m90012a(i10 > 0 || i10 == -2147483647);
            this.f99365f = i10;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public b m95032p(String str) {
            this.f99373n = str;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public b m95033q(int i10) {
            C18598a.m90012a(i10 >= 0);
            this.f99372m = i10;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public b m95034r(String str) {
            this.f99374o = str;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public b m95035s(int i10) {
            C18598a.m90012a(i10 > 0 || i10 == -1);
            this.f99371l = i10;
            return this;
        }
    }

    /* JADX INFO: renamed from: x4.r1$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final C17590w f99377a;

        /* JADX INFO: renamed from: b */
        public final long f99378b;

        /* JADX INFO: renamed from: c */
        public final C1072a f99379c;

        /* JADX INFO: renamed from: d */
        public final C1072a f99380d;

        /* JADX INFO: renamed from: e */
        public final String f99381e;

        /* JADX INFO: renamed from: f */
        public final String f99382f;

        public c(C17590w c17590w, long j10, C1072a c1072a, C1072a c1072a2, String str, String str2) {
            this.f99377a = c17590w;
            this.f99378b = j10;
            this.f99379c = c1072a;
            this.f99380d = c1072a2;
            this.f99381e = str;
            this.f99382f = str2;
        }
    }

    public C20017r1(AbstractC15407z<c> abstractC15407z, long j10, long j11, int i10, int i11, int i12, String str, String str2, int i13, C17564i c17564i, int i14, int i15, int i16, String str3, String str4, int i17, C20013q1 c20013q1) {
        this.f99359s = abstractC15407z;
        this.f99341a = j10;
        this.f99342b = j11;
        this.f99343c = i10;
        this.f99344d = i11;
        this.f99345e = i12;
        this.f99346f = str;
        this.f99347g = str2;
        this.f99348h = i13;
        this.f99349i = c17564i;
        this.f99350j = i14;
        this.f99351k = i15;
        this.f99352l = i16;
        this.f99353m = str3;
        this.f99354n = str4;
        this.f99355o = i17;
        this.f99356p = c20013q1;
        this.f99358r = m95016a(str2, i17, abstractC15407z, 1);
        this.f99357q = m95016a(str4, i17, abstractC15407z, 2);
    }

    /* JADX INFO: renamed from: a */
    public static int m95016a(String str, int i10, List<c> list, int i11) {
        int i12 = 0;
        if (str == null) {
            return 0;
        }
        if (i10 == 1) {
            return i11 == 1 ? 2 : 3;
        }
        for (c cVar : list) {
            if ((i11 == 1 ? cVar.f99381e : cVar.f99382f) == null) {
                if (i12 == 1) {
                    return 3;
                }
                i12 = 2;
            } else {
                if (i12 == 2) {
                    return 3;
                }
                i12 = 1;
            }
        }
        return i12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20017r1)) {
            return false;
        }
        C20017r1 c20017r1 = (C20017r1) obj;
        return Objects.equals(this.f99359s, c20017r1.f99359s) && this.f99341a == c20017r1.f99341a && this.f99342b == c20017r1.f99342b && this.f99343c == c20017r1.f99343c && this.f99344d == c20017r1.f99344d && this.f99345e == c20017r1.f99345e && Objects.equals(this.f99346f, c20017r1.f99346f) && Objects.equals(this.f99347g, c20017r1.f99347g) && this.f99348h == c20017r1.f99348h && Objects.equals(this.f99349i, c20017r1.f99349i) && this.f99350j == c20017r1.f99350j && this.f99351k == c20017r1.f99351k && this.f99352l == c20017r1.f99352l && Objects.equals(this.f99353m, c20017r1.f99353m) && Objects.equals(this.f99354n, c20017r1.f99354n) && this.f99355o == c20017r1.f99355o && Objects.equals(this.f99356p, c20017r1.f99356p);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((Objects.hashCode(this.f99359s) * 31) + ((int) this.f99341a)) * 31) + ((int) this.f99342b)) * 31) + this.f99343c) * 31) + this.f99344d) * 31) + this.f99345e) * 31) + Objects.hashCode(this.f99346f)) * 31) + Objects.hashCode(this.f99347g)) * 31) + this.f99348h) * 31) + Objects.hashCode(this.f99349i)) * 31) + this.f99350j) * 31) + this.f99351k) * 31) + this.f99352l) * 31) + Objects.hashCode(this.f99353m)) * 31) + Objects.hashCode(this.f99354n)) * 31) + this.f99355o) * 31) + Objects.hashCode(this.f99356p);
    }
}
