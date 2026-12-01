package p771z2;

import android.util.SparseArray;
import androidx.media3.common.C1072a;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import p004a3.InterfaceC0122z;
import p321f3.C13499a0;
import p321f3.C13556x;
import p321f3.InterfaceC13505c0;
import p567q2.AbstractC17569k0;
import p567q2.C17550b;
import p567q2.C17557e0;
import p567q2.C17559f0;
import p567q2.C17572m;
import p567q2.C17577o0;
import p567q2.C17578p;
import p567q2.C17587t0;
import p567q2.C17590w;
import p567q2.C17592y;
import p567q2.C17593z;
import p567q2.InterfaceC17561g0;
import p618s2.C18339a;
import p618s2.C18341c;
import p631t2.C18598a;
import p745y2.C20434j;
import p745y2.C20440k;

/* JADX INFO: renamed from: z2.b */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20943b {

    /* JADX INFO: renamed from: z2.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f102163a;

        /* JADX INFO: renamed from: b */
        public final AbstractC17569k0 f102164b;

        /* JADX INFO: renamed from: c */
        public final int f102165c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC13505c0.b f102166d;

        /* JADX INFO: renamed from: e */
        public final long f102167e;

        /* JADX INFO: renamed from: f */
        public final AbstractC17569k0 f102168f;

        /* JADX INFO: renamed from: g */
        public final int f102169g;

        /* JADX INFO: renamed from: h */
        public final InterfaceC13505c0.b f102170h;

        /* JADX INFO: renamed from: i */
        public final long f102171i;

        /* JADX INFO: renamed from: j */
        public final long f102172j;

        public a(long j10, AbstractC17569k0 abstractC17569k0, int i10, InterfaceC13505c0.b bVar, long j11, AbstractC17569k0 abstractC17569k1, int i11, InterfaceC13505c0.b bVar2, long j12, long j13) {
            this.f102163a = j10;
            this.f102164b = abstractC17569k0;
            this.f102165c = i10;
            this.f102166d = bVar;
            this.f102167e = j11;
            this.f102168f = abstractC17569k1;
            this.f102169g = i11;
            this.f102170h = bVar2;
            this.f102171i = j12;
            this.f102172j = j13;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f102163a == aVar.f102163a && this.f102165c == aVar.f102165c && this.f102167e == aVar.f102167e && this.f102169g == aVar.f102169g && this.f102171i == aVar.f102171i && this.f102172j == aVar.f102172j && Objects.equals(this.f102164b, aVar.f102164b) && Objects.equals(this.f102166d, aVar.f102166d) && Objects.equals(this.f102168f, aVar.f102168f) && Objects.equals(this.f102170h, aVar.f102170h)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.f102163a), this.f102164b, Integer.valueOf(this.f102165c), this.f102166d, Long.valueOf(this.f102167e), this.f102168f, Integer.valueOf(this.f102169g), this.f102170h, Long.valueOf(this.f102171i), Long.valueOf(this.f102172j));
        }
    }

    /* JADX INFO: renamed from: z2.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C17578p f102173a;

        /* JADX INFO: renamed from: b */
        public final SparseArray<a> f102174b;

        public b(C17578p c17578p, SparseArray<a> sparseArray) {
            this.f102173a = c17578p;
            SparseArray<a> sparseArray2 = new SparseArray<>(c17578p.m85830c());
            for (int i10 = 0; i10 < c17578p.m85830c(); i10++) {
                int iM85829b = c17578p.m85829b(i10);
                sparseArray2.append(iM85829b, (a) C18598a.m90016e(sparseArray.get(iM85829b)));
            }
            this.f102174b = sparseArray2;
        }

        /* JADX INFO: renamed from: a */
        public boolean m98216a(int i10) {
            return this.f102173a.m85828a(i10);
        }

        /* JADX INFO: renamed from: b */
        public int m98217b(int i10) {
            return this.f102173a.m85829b(i10);
        }

        /* JADX INFO: renamed from: c */
        public a m98218c(int i10) {
            return (a) C18598a.m90016e(this.f102174b.get(i10));
        }

        /* JADX INFO: renamed from: d */
        public int m98219d() {
            return this.f102173a.m85830c();
        }
    }

    /* JADX INFO: renamed from: A */
    default void m98148A(a aVar, int i10) {
    }

    /* JADX INFO: renamed from: B */
    default void m98149B(a aVar, long j10, int i10) {
    }

    /* JADX INFO: renamed from: C */
    default void m98150C(a aVar, C1072a c1072a, C20440k c20440k) {
    }

    @Deprecated
    /* JADX INFO: renamed from: D */
    default void m98151D(a aVar, boolean z10) {
    }

    /* JADX INFO: renamed from: F */
    default void m98152F(a aVar, C17550b c17550b) {
    }

    /* JADX INFO: renamed from: G */
    default void m98153G(a aVar, Exception exc) {
    }

    /* JADX INFO: renamed from: H */
    default void m98154H(a aVar, boolean z10) {
    }

    /* JADX INFO: renamed from: I */
    default void m98155I(a aVar, C17593z c17593z) {
    }

    /* JADX INFO: renamed from: J */
    default void mo98156J(a aVar, C17587t0 c17587t0) {
    }

    @Deprecated
    /* JADX INFO: renamed from: K */
    default void m98157K(a aVar, int i10, int i11, int i12, float f10) {
    }

    /* JADX INFO: renamed from: L */
    default void m98158L(a aVar, C17572m c17572m) {
    }

    @Deprecated
    /* JADX INFO: renamed from: M */
    default void m98159M(a aVar) {
    }

    /* JADX INFO: renamed from: N */
    default void m98160N(a aVar, long j10) {
    }

    @Deprecated
    /* JADX INFO: renamed from: O */
    default void m98161O(a aVar, C13556x c13556x, C13499a0 c13499a0) {
    }

    /* JADX INFO: renamed from: P */
    default void mo98162P(a aVar, C13556x c13556x, C13499a0 c13499a0, IOException iOException, boolean z10) {
    }

    /* JADX INFO: renamed from: Q */
    default void m98163Q(a aVar, C13556x c13556x, C13499a0 c13499a0, int i10) {
    }

    /* JADX INFO: renamed from: R */
    default void m98164R(a aVar) {
    }

    /* JADX INFO: renamed from: S */
    default void m98165S(a aVar, C20434j c20434j) {
    }

    /* JADX INFO: renamed from: T */
    default void m98166T(a aVar, Exception exc) {
    }

    /* JADX INFO: renamed from: U */
    default void m98167U(a aVar, InterfaceC17561g0.b bVar) {
    }

    /* JADX INFO: renamed from: V */
    default void m98168V(a aVar, Exception exc) {
    }

    /* JADX INFO: renamed from: W */
    default void m98169W(a aVar, String str) {
    }

    /* JADX INFO: renamed from: X */
    default void m98170X(a aVar, boolean z10, int i10) {
    }

    /* JADX INFO: renamed from: Y */
    default void m98171Y(a aVar, int i10, int i11, boolean z10) {
    }

    /* JADX INFO: renamed from: Z */
    default void m98172Z(a aVar, int i10) {
    }

    /* JADX INFO: renamed from: a0 */
    default void m98173a0(a aVar, C18341c c18341c) {
    }

    /* JADX INFO: renamed from: b */
    default void mo98174b(a aVar, InterfaceC17561g0.e eVar, InterfaceC17561g0.e eVar2, int i10) {
    }

    /* JADX INFO: renamed from: b0 */
    default void m98175b0(a aVar, C13556x c13556x, C13499a0 c13499a0) {
    }

    /* JADX INFO: renamed from: c */
    default void m98176c(a aVar) {
    }

    /* JADX INFO: renamed from: c0 */
    default void mo98177c0(a aVar, C20434j c20434j) {
    }

    /* JADX INFO: renamed from: d */
    default void mo98178d(a aVar, int i10, long j10, long j11) {
    }

    /* JADX INFO: renamed from: d0 */
    default void mo98179d0(a aVar, C13499a0 c13499a0) {
    }

    /* JADX INFO: renamed from: e */
    default void m98180e(a aVar, int i10, long j10) {
    }

    /* JADX INFO: renamed from: e0 */
    default void m98181e0(a aVar, int i10) {
    }

    /* JADX INFO: renamed from: f */
    default void m98182f(a aVar) {
    }

    /* JADX INFO: renamed from: f0 */
    default void m98183f0(a aVar, C13556x c13556x, C13499a0 c13499a0) {
    }

    /* JADX INFO: renamed from: g */
    default void m98184g(a aVar, int i10) {
    }

    /* JADX INFO: renamed from: g0 */
    default void mo98185g0(a aVar, C17557e0 c17557e0) {
    }

    /* JADX INFO: renamed from: h */
    default void m98186h(a aVar, C17590w c17590w, int i10) {
    }

    /* JADX INFO: renamed from: h0 */
    default void m98187h0(a aVar, C1072a c1072a, C20440k c20440k) {
    }

    @Deprecated
    /* JADX INFO: renamed from: i0 */
    default void m98188i0(a aVar, int i10) {
    }

    /* JADX INFO: renamed from: j */
    default void m98189j(a aVar, C17559f0 c17559f0) {
    }

    /* JADX INFO: renamed from: j0 */
    default void m98190j0(a aVar, Exception exc) {
    }

    /* JADX INFO: renamed from: k */
    default void m98191k(a aVar, C17557e0 c17557e0) {
    }

    /* JADX INFO: renamed from: k0 */
    default void m98192k0(a aVar, int i10, boolean z10) {
    }

    /* JADX INFO: renamed from: l */
    default void m98193l(a aVar, float f10) {
    }

    /* JADX INFO: renamed from: l0 */
    default void m98194l0(a aVar, boolean z10) {
    }

    /* JADX INFO: renamed from: m */
    default void m98195m(a aVar, String str) {
    }

    /* JADX INFO: renamed from: m0 */
    default void m98196m0(a aVar, C20434j c20434j) {
    }

    /* JADX INFO: renamed from: n */
    default void m98197n(a aVar, int i10) {
    }

    @Deprecated
    /* JADX INFO: renamed from: n0 */
    default void m98198n0(a aVar, List<C18339a> list) {
    }

    /* JADX INFO: renamed from: o */
    default void m98199o(a aVar, InterfaceC0122z.a aVar2) {
    }

    /* JADX INFO: renamed from: o0 */
    default void m98200o0(a aVar, int i10, int i11) {
    }

    /* JADX INFO: renamed from: p */
    default void m98201p(a aVar, String str, long j10, long j11) {
    }

    /* JADX INFO: renamed from: p0 */
    default void m98202p0(a aVar, C17592y c17592y) {
    }

    /* JADX INFO: renamed from: q */
    default void m98203q(a aVar, InterfaceC0122z.a aVar2) {
    }

    /* JADX INFO: renamed from: q0 */
    default void m98204q0(a aVar, C20434j c20434j) {
    }

    @Deprecated
    /* JADX INFO: renamed from: r */
    default void m98205r(a aVar, boolean z10, int i10) {
    }

    /* JADX INFO: renamed from: r0 */
    default void m98206r0(a aVar, int i10, long j10, long j11) {
    }

    @Deprecated
    /* JADX INFO: renamed from: s */
    default void m98207s(a aVar, String str, long j10) {
    }

    /* JADX INFO: renamed from: s0 */
    default void m98208s0(a aVar) {
    }

    @Deprecated
    /* JADX INFO: renamed from: t */
    default void m98209t(a aVar, String str, long j10) {
    }

    /* JADX INFO: renamed from: t0 */
    default void mo98210t0(InterfaceC17561g0 interfaceC17561g0, b bVar) {
    }

    /* JADX INFO: renamed from: u */
    default void m98211u(a aVar) {
    }

    /* JADX INFO: renamed from: w */
    default void m98212w(a aVar, boolean z10) {
    }

    /* JADX INFO: renamed from: x */
    default void m98213x(a aVar, Object obj, long j10) {
    }

    /* JADX INFO: renamed from: y */
    default void m98214y(a aVar, String str, long j10, long j11) {
    }

    /* JADX INFO: renamed from: z */
    default void m98215z(a aVar, C17577o0 c17577o0) {
    }
}
