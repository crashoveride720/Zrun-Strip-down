package p640tb;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import com.jieli.jl_rcsp.constant.Command;
import com.umeng.analytics.pro.C11759a0;
import kg.AbstractC15407z;
import p456ld.C15678a;
import p456ld.C15680b;
import p456ld.C15703m0;
import sc.C18457c;

/* JADX INFO: renamed from: tb.l3 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC18809l3 implements InterfaceC18790i {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18809l3 f95536a = new a();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC18790i.a<AbstractC18809l3> f95537b = new InterfaceC18790i.a() { // from class: tb.k3
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return AbstractC18809l3.m91345b(bundle);
        }
    };

    /* JADX INFO: renamed from: tb.l3$a */
    public class a extends AbstractC18809l3 {
        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: f */
        public int mo88169f(Object obj) {
            return -1;
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: k */
        public b mo88086k(int i10, b bVar, boolean z10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: m */
        public int mo88172m() {
            return 0;
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: q */
        public Object mo88174q(int i10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: s */
        public d mo88087s(int i10, d dVar, long j10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: t */
        public int mo88175t() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: tb.l3$b */
    public static final class b implements InterfaceC18790i {

        /* JADX INFO: renamed from: h */
        public static final InterfaceC18790i.a<b> f95538h = new InterfaceC18790i.a() { // from class: tb.m3
            @Override // p640tb.InterfaceC18790i.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC18790i mo76066a(Bundle bundle) {
                return AbstractC18809l3.b.m91358c(bundle);
            }
        };

        /* JADX INFO: renamed from: a */
        public Object f95539a;

        /* JADX INFO: renamed from: b */
        public Object f95540b;

        /* JADX INFO: renamed from: c */
        public int f95541c;

        /* JADX INFO: renamed from: d */
        public long f95542d;

        /* JADX INFO: renamed from: e */
        public long f95543e;

        /* JADX INFO: renamed from: f */
        public boolean f95544f;

        /* JADX INFO: renamed from: g */
        public C18457c f95545g = C18457c.f94130g;

        /* JADX INFO: renamed from: c */
        public static b m91358c(Bundle bundle) {
            int i10 = bundle.getInt(m91359u(0), 0);
            long j10 = bundle.getLong(m91359u(1), -9223372036854775807L);
            long j11 = bundle.getLong(m91359u(2), 0L);
            boolean z10 = bundle.getBoolean(m91359u(3));
            Bundle bundle2 = bundle.getBundle(m91359u(4));
            C18457c c18457c = bundle2 != null ? (C18457c) C18457c.f94132i.mo76066a(bundle2) : C18457c.f94130g;
            b bVar = new b();
            bVar.m91378w(null, null, i10, j10, j11, c18457c, z10);
            return bVar;
        }

        /* JADX INFO: renamed from: u */
        private static String m91359u(int i10) {
            return Integer.toString(i10, 36);
        }

        /* JADX INFO: renamed from: d */
        public int m91360d(int i10) {
            return this.f95545g.m89589c(i10).f94141b;
        }

        /* JADX INFO: renamed from: e */
        public long m91361e(int i10, int i11) {
            C18457c.a aVarM89589c = this.f95545g.m89589c(i10);
            if (aVarM89589c.f94141b != -1) {
                return aVarM89589c.f94144e[i11];
            }
            return -9223372036854775807L;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class.equals(obj.getClass())) {
                b bVar = (b) obj;
                if (C15703m0.m80620c(this.f95539a, bVar.f95539a) && C15703m0.m80620c(this.f95540b, bVar.f95540b) && this.f95541c == bVar.f95541c && this.f95542d == bVar.f95542d && this.f95543e == bVar.f95543e && this.f95544f == bVar.f95544f && C15703m0.m80620c(this.f95545g, bVar.f95545g)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public int m91362f() {
            return this.f95545g.f94134b;
        }

        /* JADX INFO: renamed from: g */
        public int m91363g(long j10) {
            return this.f95545g.m89590d(j10, this.f95542d);
        }

        /* JADX INFO: renamed from: h */
        public int m91364h(long j10) {
            return this.f95545g.m89591e(j10, this.f95542d);
        }

        public int hashCode() {
            Object obj = this.f95539a;
            int iHashCode = (Command.CMD_GET_DEVICE_CONFIG_INFO + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f95540b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f95541c) * 31;
            long j10 = this.f95542d;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f95543e;
            return ((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f95544f ? 1 : 0)) * 31) + this.f95545g.hashCode();
        }

        /* JADX INFO: renamed from: i */
        public long m91365i(int i10) {
            return this.f95545g.m89589c(i10).f94140a;
        }

        /* JADX INFO: renamed from: j */
        public long m91366j() {
            return this.f95545g.f94135c;
        }

        /* JADX INFO: renamed from: k */
        public int m91367k(int i10, int i11) {
            C18457c.a aVarM89589c = this.f95545g.m89589c(i10);
            if (aVarM89589c.f94141b != -1) {
                return aVarM89589c.f94143d[i11];
            }
            return 0;
        }

        /* JADX INFO: renamed from: l */
        public long m91368l(int i10) {
            return this.f95545g.m89589c(i10).f94145f;
        }

        /* JADX INFO: renamed from: m */
        public long m91369m() {
            return this.f95542d;
        }

        /* JADX INFO: renamed from: n */
        public int m91370n(int i10) {
            return this.f95545g.m89589c(i10).m89598e();
        }

        /* JADX INFO: renamed from: o */
        public int m91371o(int i10, int i11) {
            return this.f95545g.m89589c(i10).m89599f(i11);
        }

        /* JADX INFO: renamed from: p */
        public long m91372p() {
            return C15703m0.m80602N0(this.f95543e);
        }

        /* JADX INFO: renamed from: q */
        public long m91373q() {
            return this.f95543e;
        }

        /* JADX INFO: renamed from: r */
        public int m91374r() {
            return this.f95545g.f94137e;
        }

        /* JADX INFO: renamed from: s */
        public boolean m91375s(int i10) {
            return !this.f95545g.m89589c(i10).m89600g();
        }

        /* JADX INFO: renamed from: t */
        public boolean m91376t(int i10) {
            return this.f95545g.m89589c(i10).f94146g;
        }

        /* JADX INFO: renamed from: v */
        public b m91377v(Object obj, Object obj2, int i10, long j10, long j11) {
            return m91378w(obj, obj2, i10, j10, j11, C18457c.f94130g, false);
        }

        /* JADX INFO: renamed from: w */
        public b m91378w(Object obj, Object obj2, int i10, long j10, long j11, C18457c c18457c, boolean z10) {
            this.f95539a = obj;
            this.f95540b = obj2;
            this.f95541c = i10;
            this.f95542d = j10;
            this.f95543e = j11;
            this.f95545g = c18457c;
            this.f95544f = z10;
            return this;
        }
    }

    /* JADX INFO: renamed from: tb.l3$c */
    public static final class c extends AbstractC18809l3 {

        /* JADX INFO: renamed from: c */
        public final AbstractC15407z<d> f95546c;

        /* JADX INFO: renamed from: d */
        public final AbstractC15407z<b> f95547d;

        /* JADX INFO: renamed from: e */
        public final int[] f95548e;

        /* JADX INFO: renamed from: f */
        public final int[] f95549f;

        public c(AbstractC15407z<d> abstractC15407z, AbstractC15407z<b> abstractC15407z2, int[] iArr) {
            C15678a.m80389a(abstractC15407z.size() == iArr.length);
            this.f95546c = abstractC15407z;
            this.f95547d = abstractC15407z2;
            this.f95548e = iArr;
            this.f95549f = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.f95549f[iArr[i10]] = i10;
            }
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: e */
        public int mo88168e(boolean z10) {
            if (m91354u()) {
                return -1;
            }
            if (z10) {
                return this.f95548e[0];
            }
            return 0;
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: f */
        public int mo88169f(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: g */
        public int mo88170g(boolean z10) {
            if (m91354u()) {
                return -1;
            }
            return z10 ? this.f95548e[mo88175t() - 1] : mo88175t() - 1;
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: i */
        public int mo88171i(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 != mo88170g(z10)) {
                return z10 ? this.f95548e[this.f95549f[i10] + 1] : i10 + 1;
            }
            if (i11 == 2) {
                return mo88168e(z10);
            }
            return -1;
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: k */
        public b mo88086k(int i10, b bVar, boolean z10) {
            b bVar2 = this.f95547d.get(i10);
            bVar.m91378w(bVar2.f95539a, bVar2.f95540b, bVar2.f95541c, bVar2.f95542d, bVar2.f95543e, bVar2.f95545g, bVar2.f95544f);
            return bVar;
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: m */
        public int mo88172m() {
            return this.f95547d.size();
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: p */
        public int mo88173p(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 != mo88168e(z10)) {
                return z10 ? this.f95548e[this.f95549f[i10] - 1] : i10 - 1;
            }
            if (i11 == 2) {
                return mo88170g(z10);
            }
            return -1;
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: q */
        public Object mo88174q(int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: s */
        public d mo88087s(int i10, d dVar, long j10) {
            d dVar2 = this.f95546c.get(i10);
            dVar.m91387i(dVar2.f95554a, dVar2.f95556c, dVar2.f95557d, dVar2.f95558e, dVar2.f95559f, dVar2.f95560g, dVar2.f95561h, dVar2.f95562i, dVar2.f95564k, dVar2.f95566m, dVar2.f95567n, dVar2.f95568o, dVar2.f95569p, dVar2.f95570q);
            dVar.f95565l = dVar2.f95565l;
            return dVar;
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: t */
        public int mo88175t() {
            return this.f95546c.size();
        }
    }

    /* JADX INFO: renamed from: tb.l3$d */
    public static final class d implements InterfaceC18790i {

        /* JADX INFO: renamed from: r */
        public static final Object f95550r = new Object();

        /* JADX INFO: renamed from: s */
        public static final Object f95551s = new Object();

        /* JADX INFO: renamed from: t */
        public static final C18863x1 f95552t = new C18863x1.c().m91613c("com.google.android.exoplayer2.Timeline").m91617g(Uri.EMPTY).m91611a();

        /* JADX INFO: renamed from: u */
        public static final InterfaceC18790i.a<d> f95553u = new InterfaceC18790i.a() { // from class: tb.n3
            @Override // p640tb.InterfaceC18790i.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC18790i mo76066a(Bundle bundle) {
                return AbstractC18809l3.d.m91380b(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        @Deprecated
        public Object f95555b;

        /* JADX INFO: renamed from: d */
        public Object f95557d;

        /* JADX INFO: renamed from: e */
        public long f95558e;

        /* JADX INFO: renamed from: f */
        public long f95559f;

        /* JADX INFO: renamed from: g */
        public long f95560g;

        /* JADX INFO: renamed from: h */
        public boolean f95561h;

        /* JADX INFO: renamed from: i */
        public boolean f95562i;

        /* JADX INFO: renamed from: j */
        @Deprecated
        public boolean f95563j;

        /* JADX INFO: renamed from: k */
        public C18863x1.g f95564k;

        /* JADX INFO: renamed from: l */
        public boolean f95565l;

        /* JADX INFO: renamed from: m */
        public long f95566m;

        /* JADX INFO: renamed from: n */
        public long f95567n;

        /* JADX INFO: renamed from: o */
        public int f95568o;

        /* JADX INFO: renamed from: p */
        public int f95569p;

        /* JADX INFO: renamed from: q */
        public long f95570q;

        /* JADX INFO: renamed from: a */
        public Object f95554a = f95550r;

        /* JADX INFO: renamed from: c */
        public C18863x1 f95556c = f95552t;

        /* JADX INFO: renamed from: b */
        public static d m91380b(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(m91381h(1));
            C18863x1 c18863x1 = bundle2 != null ? (C18863x1) C18863x1.f95801i.mo76066a(bundle2) : null;
            long j10 = bundle.getLong(m91381h(2), -9223372036854775807L);
            long j11 = bundle.getLong(m91381h(3), -9223372036854775807L);
            long j12 = bundle.getLong(m91381h(4), -9223372036854775807L);
            boolean z10 = bundle.getBoolean(m91381h(5), false);
            boolean z11 = bundle.getBoolean(m91381h(6), false);
            Bundle bundle3 = bundle.getBundle(m91381h(7));
            C18863x1.g gVar = bundle3 != null ? (C18863x1.g) C18863x1.g.f95853g.mo76066a(bundle3) : null;
            boolean z12 = bundle.getBoolean(m91381h(8), false);
            long j13 = bundle.getLong(m91381h(9), 0L);
            long j14 = bundle.getLong(m91381h(10), -9223372036854775807L);
            int i10 = bundle.getInt(m91381h(11), 0);
            int i11 = bundle.getInt(m91381h(12), 0);
            long j15 = bundle.getLong(m91381h(13), 0L);
            d dVar = new d();
            dVar.m91387i(f95551s, c18863x1, null, j10, j11, j12, z10, z11, gVar, j13, j14, i10, i11, j15);
            dVar.f95565l = z12;
            return dVar;
        }

        /* JADX INFO: renamed from: h */
        private static String m91381h(int i10) {
            return Integer.toString(i10, 36);
        }

        /* JADX INFO: renamed from: c */
        public long m91382c() {
            return C15703m0.m80611V(this.f95560g);
        }

        /* JADX INFO: renamed from: d */
        public long m91383d() {
            return C15703m0.m80602N0(this.f95566m);
        }

        /* JADX INFO: renamed from: e */
        public long m91384e() {
            return this.f95566m;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class.equals(obj.getClass())) {
                d dVar = (d) obj;
                if (C15703m0.m80620c(this.f95554a, dVar.f95554a) && C15703m0.m80620c(this.f95556c, dVar.f95556c) && C15703m0.m80620c(this.f95557d, dVar.f95557d) && C15703m0.m80620c(this.f95564k, dVar.f95564k) && this.f95558e == dVar.f95558e && this.f95559f == dVar.f95559f && this.f95560g == dVar.f95560g && this.f95561h == dVar.f95561h && this.f95562i == dVar.f95562i && this.f95565l == dVar.f95565l && this.f95566m == dVar.f95566m && this.f95567n == dVar.f95567n && this.f95568o == dVar.f95568o && this.f95569p == dVar.f95569p && this.f95570q == dVar.f95570q) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public long m91385f() {
            return C15703m0.m80602N0(this.f95567n);
        }

        /* JADX INFO: renamed from: g */
        public boolean m91386g() {
            C15678a.m80394f(this.f95563j == (this.f95564k != null));
            return this.f95564k != null;
        }

        public int hashCode() {
            int iHashCode = (((Command.CMD_GET_DEVICE_CONFIG_INFO + this.f95554a.hashCode()) * 31) + this.f95556c.hashCode()) * 31;
            Object obj = this.f95557d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            C18863x1.g gVar = this.f95564k;
            int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j10 = this.f95558e;
            int i10 = (iHashCode3 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f95559f;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f95560g;
            int i12 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f95561h ? 1 : 0)) * 31) + (this.f95562i ? 1 : 0)) * 31) + (this.f95565l ? 1 : 0)) * 31;
            long j13 = this.f95566m;
            int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.f95567n;
            int i14 = (((((i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.f95568o) * 31) + this.f95569p) * 31;
            long j15 = this.f95570q;
            return i14 + ((int) (j15 ^ (j15 >>> 32)));
        }

        /* JADX INFO: renamed from: i */
        public d m91387i(Object obj, C18863x1 c18863x1, Object obj2, long j10, long j11, long j12, boolean z10, boolean z11, C18863x1.g gVar, long j13, long j14, int i10, int i11, long j15) {
            C18863x1.h hVar;
            this.f95554a = obj;
            this.f95556c = c18863x1 != null ? c18863x1 : f95552t;
            this.f95555b = (c18863x1 == null || (hVar = c18863x1.f95803b) == null) ? null : hVar.f95871h;
            this.f95557d = obj2;
            this.f95558e = j10;
            this.f95559f = j11;
            this.f95560g = j12;
            this.f95561h = z10;
            this.f95562i = z11;
            this.f95563j = gVar != null;
            this.f95564k = gVar;
            this.f95566m = j13;
            this.f95567n = j14;
            this.f95568o = i10;
            this.f95569p = i11;
            this.f95570q = j15;
            this.f95565l = false;
            return this;
        }
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC18809l3 m91345b(Bundle bundle) {
        AbstractC15407z abstractC15407zM91346c = m91346c(d.f95553u, C15680b.m80417a(bundle, m91348w(0)));
        AbstractC15407z abstractC15407zM91346c2 = m91346c(b.f95538h, C15680b.m80417a(bundle, m91348w(1)));
        int[] intArray = bundle.getIntArray(m91348w(2));
        if (intArray == null) {
            intArray = m91347d(abstractC15407zM91346c.size());
        }
        return new c(abstractC15407zM91346c, abstractC15407zM91346c2, intArray);
    }

    /* JADX INFO: renamed from: c */
    public static <T extends InterfaceC18790i> AbstractC15407z<T> m91346c(InterfaceC18790i.a<T> aVar, IBinder iBinder) {
        if (iBinder == null) {
            return AbstractC15407z.m79719C();
        }
        AbstractC15407z.a aVar2 = new AbstractC15407z.a();
        AbstractC15407z<Bundle> abstractC15407zM91150a = BinderC18785h.m91150a(iBinder);
        for (int i10 = 0; i10 < abstractC15407zM91150a.size(); i10++) {
            aVar2.mo79454a(aVar.mo76066a(abstractC15407zM91150a.get(i10)));
        }
        return aVar2.m79747m();
    }

    /* JADX INFO: renamed from: d */
    public static int[] m91347d(int i10) {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = i11;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: w */
    private static String m91348w(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: e */
    public int mo88168e(boolean z10) {
        return m91354u() ? -1 : 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC18809l3)) {
            return false;
        }
        AbstractC18809l3 abstractC18809l3 = (AbstractC18809l3) obj;
        if (abstractC18809l3.mo88175t() != mo88175t() || abstractC18809l3.mo88172m() != mo88172m()) {
            return false;
        }
        d dVar = new d();
        b bVar = new b();
        d dVar2 = new d();
        b bVar2 = new b();
        for (int i10 = 0; i10 < mo88175t(); i10++) {
            if (!m91353r(i10, dVar).equals(abstractC18809l3.m91353r(i10, dVar2))) {
                return false;
            }
        }
        for (int i11 = 0; i11 < mo88172m(); i11++) {
            if (!mo88086k(i11, bVar, true).equals(abstractC18809l3.mo88086k(i11, bVar2, true))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public abstract int mo88169f(Object obj);

    /* JADX INFO: renamed from: g */
    public int mo88170g(boolean z10) {
        if (m91354u()) {
            return -1;
        }
        return mo88175t() - 1;
    }

    /* JADX INFO: renamed from: h */
    public final int m91349h(int i10, b bVar, d dVar, int i11, boolean z10) {
        int i12 = m91350j(i10, bVar).f95541c;
        if (m91353r(i12, dVar).f95569p != i10) {
            return i10 + 1;
        }
        int iMo88171i = mo88171i(i12, i11, z10);
        if (iMo88171i == -1) {
            return -1;
        }
        return m91353r(iMo88171i, dVar).f95568o;
    }

    public int hashCode() {
        d dVar = new d();
        b bVar = new b();
        int iMo88175t = Command.CMD_GET_DEVICE_CONFIG_INFO + mo88175t();
        for (int i10 = 0; i10 < mo88175t(); i10++) {
            iMo88175t = (iMo88175t * 31) + m91353r(i10, dVar).hashCode();
        }
        int iMo88172m = (iMo88175t * 31) + mo88172m();
        for (int i11 = 0; i11 < mo88172m(); i11++) {
            iMo88172m = (iMo88172m * 31) + mo88086k(i11, bVar, true).hashCode();
        }
        return iMo88172m;
    }

    /* JADX INFO: renamed from: i */
    public int mo88171i(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == mo88170g(z10)) {
                return -1;
            }
            return i10 + 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == mo88170g(z10) ? mo88168e(z10) : i10 + 1;
        }
        C11759a0.m64510a();
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public final b m91350j(int i10, b bVar) {
        return mo88086k(i10, bVar, false);
    }

    /* JADX INFO: renamed from: k */
    public abstract b mo88086k(int i10, b bVar, boolean z10);

    /* JADX INFO: renamed from: l */
    public b mo90918l(Object obj, b bVar) {
        return mo88086k(mo88169f(obj), bVar, true);
    }

    /* JADX INFO: renamed from: m */
    public abstract int mo88172m();

    /* JADX INFO: renamed from: n */
    public final Pair<Object, Long> m91351n(d dVar, b bVar, int i10, long j10) {
        return (Pair) C15678a.m80393e(m91352o(dVar, bVar, i10, j10, 0L));
    }

    /* JADX INFO: renamed from: o */
    public final Pair<Object, Long> m91352o(d dVar, b bVar, int i10, long j10, long j11) {
        C15678a.m80391c(i10, 0, mo88175t());
        mo88087s(i10, dVar, j11);
        if (j10 == -9223372036854775807L) {
            j10 = dVar.m91384e();
            if (j10 == -9223372036854775807L) {
                return null;
            }
        }
        int i11 = dVar.f95568o;
        m91350j(i11, bVar);
        while (i11 < dVar.f95569p && bVar.f95543e != j10) {
            int i12 = i11 + 1;
            if (m91350j(i12, bVar).f95543e > j10) {
                break;
            }
            i11 = i12;
        }
        mo88086k(i11, bVar, true);
        long jMin = j10 - bVar.f95543e;
        long j12 = bVar.f95542d;
        if (j12 != -9223372036854775807L) {
            jMin = Math.min(jMin, j12 - 1);
        }
        return Pair.create(C15678a.m80393e(bVar.f95540b), Long.valueOf(Math.max(0L, jMin)));
    }

    /* JADX INFO: renamed from: p */
    public int mo88173p(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == mo88168e(z10)) {
                return -1;
            }
            return i10 - 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == mo88168e(z10) ? mo88170g(z10) : i10 - 1;
        }
        C11759a0.m64510a();
        return 0;
    }

    /* JADX INFO: renamed from: q */
    public abstract Object mo88174q(int i10);

    /* JADX INFO: renamed from: r */
    public final d m91353r(int i10, d dVar) {
        return mo88087s(i10, dVar, 0L);
    }

    /* JADX INFO: renamed from: s */
    public abstract d mo88087s(int i10, d dVar, long j10);

    /* JADX INFO: renamed from: t */
    public abstract int mo88175t();

    /* JADX INFO: renamed from: u */
    public final boolean m91354u() {
        return mo88175t() == 0;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m91355v(int i10, b bVar, d dVar, int i11, boolean z10) {
        return m91349h(i10, bVar, dVar, i11, z10) == -1;
    }
}
