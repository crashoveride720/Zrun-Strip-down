package p655ub;

import android.util.SparseArray;
import com.google.android.exoplayer2.metadata.Metadata;
import id.C14607u;
import id.C14612z;
import java.io.IOException;
import java.util.List;
import md.C15977z;
import p416jg.C14888k;
import p456ld.C15678a;
import p456ld.C15702m;
import p603rc.C18070l;
import p603rc.C18076o;
import p603rc.C18081q0;
import p603rc.InterfaceC18082r;
import p640tb.AbstractC18809l3;
import p640tb.C18758b2;
import p640tb.C18818n2;
import p640tb.C18822o1;
import p640tb.C18825p;
import p640tb.C18833q2;
import p640tb.C18834q3;
import p640tb.C18863x1;
import p640tb.InterfaceC18838r2;
import p679vb.C19292e;
import p701wb.C19690e;
import p701wb.C19694i;
import p755yc.C20609b;

/* JADX INFO: renamed from: ub.b */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC18986b {

    /* JADX INFO: renamed from: ub.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f96475a;

        /* JADX INFO: renamed from: b */
        public final AbstractC18809l3 f96476b;

        /* JADX INFO: renamed from: c */
        public final int f96477c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC18082r.b f96478d;

        /* JADX INFO: renamed from: e */
        public final long f96479e;

        /* JADX INFO: renamed from: f */
        public final AbstractC18809l3 f96480f;

        /* JADX INFO: renamed from: g */
        public final int f96481g;

        /* JADX INFO: renamed from: h */
        public final InterfaceC18082r.b f96482h;

        /* JADX INFO: renamed from: i */
        public final long f96483i;

        /* JADX INFO: renamed from: j */
        public final long f96484j;

        public a(long j10, AbstractC18809l3 abstractC18809l3, int i10, InterfaceC18082r.b bVar, long j11, AbstractC18809l3 abstractC18809l4, int i11, InterfaceC18082r.b bVar2, long j12, long j13) {
            this.f96475a = j10;
            this.f96476b = abstractC18809l3;
            this.f96477c = i10;
            this.f96478d = bVar;
            this.f96479e = j11;
            this.f96480f = abstractC18809l4;
            this.f96481g = i11;
            this.f96482h = bVar2;
            this.f96483i = j12;
            this.f96484j = j13;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f96475a == aVar.f96475a && this.f96477c == aVar.f96477c && this.f96479e == aVar.f96479e && this.f96481g == aVar.f96481g && this.f96483i == aVar.f96483i && this.f96484j == aVar.f96484j && C14888k.m77276a(this.f96476b, aVar.f96476b) && C14888k.m77276a(this.f96478d, aVar.f96478d) && C14888k.m77276a(this.f96480f, aVar.f96480f) && C14888k.m77276a(this.f96482h, aVar.f96482h)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return C14888k.m77277b(Long.valueOf(this.f96475a), this.f96476b, Integer.valueOf(this.f96477c), this.f96478d, Long.valueOf(this.f96479e), this.f96480f, Integer.valueOf(this.f96481g), this.f96482h, Long.valueOf(this.f96483i), Long.valueOf(this.f96484j));
        }
    }

    /* JADX INFO: renamed from: ub.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C15702m f96485a;

        /* JADX INFO: renamed from: b */
        public final SparseArray<a> f96486b;

        public b(C15702m c15702m, SparseArray<a> sparseArray) {
            this.f96485a = c15702m;
            SparseArray<a> sparseArray2 = new SparseArray<>(c15702m.m80569d());
            for (int i10 = 0; i10 < c15702m.m80569d(); i10++) {
                int iM80568c = c15702m.m80568c(i10);
                sparseArray2.append(iM80568c, (a) C15678a.m80393e(sparseArray.get(iM80568c)));
            }
            this.f96486b = sparseArray2;
        }
    }

    /* JADX INFO: renamed from: A */
    default void m92236A(a aVar, C18822o1 c18822o1, C19694i c19694i) {
    }

    /* JADX INFO: renamed from: B */
    default void m92237B(a aVar, int i10, int i11) {
    }

    /* JADX INFO: renamed from: C */
    default void m92238C(a aVar, InterfaceC18838r2.b bVar) {
    }

    /* JADX INFO: renamed from: D */
    default void m92239D(a aVar, Exception exc) {
    }

    /* JADX INFO: renamed from: E */
    default void m92240E(a aVar, boolean z10) {
    }

    /* JADX INFO: renamed from: F */
    default void m92241F(a aVar, Exception exc) {
    }

    /* JADX INFO: renamed from: G */
    default void m92242G(a aVar, C15977z c15977z) {
    }

    /* JADX INFO: renamed from: H */
    default void m92243H(a aVar, List<C20609b> list) {
    }

    /* JADX INFO: renamed from: I */
    default void m92244I(a aVar, C18758b2 c18758b2) {
    }

    /* JADX INFO: renamed from: J */
    default void m92245J(a aVar, boolean z10) {
    }

    @Deprecated
    /* JADX INFO: renamed from: K */
    default void m92246K(a aVar) {
    }

    /* JADX INFO: renamed from: L */
    default void m92247L(a aVar) {
    }

    /* JADX INFO: renamed from: M */
    default void m92248M(a aVar, C19690e c19690e) {
    }

    /* JADX INFO: renamed from: N */
    default void m92249N(a aVar, Object obj, long j10) {
    }

    /* JADX INFO: renamed from: O */
    default void m92250O(a aVar, C18070l c18070l, C18076o c18076o, IOException iOException, boolean z10) {
    }

    /* JADX INFO: renamed from: P */
    default void m92251P(a aVar, C18818n2 c18818n2) {
    }

    /* JADX INFO: renamed from: Q */
    default void m92252Q(a aVar, C18822o1 c18822o1, C19694i c19694i) {
    }

    @Deprecated
    /* JADX INFO: renamed from: R */
    default void m92253R(a aVar) {
    }

    /* JADX INFO: renamed from: S */
    default void m92254S(a aVar, int i10) {
    }

    /* JADX INFO: renamed from: T */
    default void m92255T(a aVar, long j10) {
    }

    /* JADX INFO: renamed from: U */
    default void m92256U(a aVar, String str, long j10, long j11) {
    }

    /* JADX INFO: renamed from: V */
    default void m92257V(a aVar, Metadata metadata) {
    }

    /* JADX INFO: renamed from: W */
    default void m92258W(a aVar, String str, long j10, long j11) {
    }

    /* JADX INFO: renamed from: X */
    default void m92259X(a aVar, C18863x1 c18863x1, int i10) {
    }

    @Deprecated
    /* JADX INFO: renamed from: Y */
    default void m92260Y(a aVar, int i10, String str, long j10) {
    }

    @Deprecated
    /* JADX INFO: renamed from: Z */
    default void m92261Z(a aVar, int i10, C18822o1 c18822o1) {
    }

    /* JADX INFO: renamed from: a */
    default void m92262a(a aVar, boolean z10) {
    }

    /* JADX INFO: renamed from: a0 */
    default void m92263a0(a aVar, int i10, boolean z10) {
    }

    /* JADX INFO: renamed from: b */
    default void m92264b(a aVar, C18825p c18825p) {
    }

    /* JADX INFO: renamed from: b0 */
    default void m92265b0(a aVar, String str) {
    }

    /* JADX INFO: renamed from: c */
    default void m92266c(a aVar, C19690e c19690e) {
    }

    /* JADX INFO: renamed from: c0 */
    default void m92267c0(a aVar, C18834q3 c18834q3) {
    }

    /* JADX INFO: renamed from: d */
    default void m92268d(a aVar, int i10) {
    }

    /* JADX INFO: renamed from: d0 */
    default void m92269d0(a aVar, C18833q2 c18833q2) {
    }

    /* JADX INFO: renamed from: e */
    default void m92270e(a aVar, String str) {
    }

    /* JADX INFO: renamed from: e0 */
    default void m92271e0(InterfaceC18838r2 interfaceC18838r2, b bVar) {
    }

    @Deprecated
    /* JADX INFO: renamed from: f */
    default void m92272f(a aVar, C18822o1 c18822o1) {
    }

    @Deprecated
    /* JADX INFO: renamed from: f0 */
    default void m92273f0(a aVar, boolean z10) {
    }

    /* JADX INFO: renamed from: g */
    default void m92274g(a aVar, C19690e c19690e) {
    }

    /* JADX INFO: renamed from: g0 */
    default void m92275g0(a aVar, Exception exc) {
    }

    /* JADX INFO: renamed from: h */
    default void m92276h(a aVar, Exception exc) {
    }

    /* JADX INFO: renamed from: h0 */
    default void m92277h0(a aVar, int i10) {
    }

    /* JADX INFO: renamed from: i */
    default void m92278i(a aVar, C18070l c18070l, C18076o c18076o) {
    }

    /* JADX INFO: renamed from: i0 */
    default void m92279i0(a aVar, long j10, int i10) {
    }

    /* JADX INFO: renamed from: j */
    default void m92280j(a aVar, C14612z c14612z) {
    }

    /* JADX INFO: renamed from: j0 */
    default void m92281j0(a aVar, int i10, long j10, long j11) {
    }

    /* JADX INFO: renamed from: k */
    default void m92282k(a aVar, int i10) {
    }

    /* JADX INFO: renamed from: k0 */
    default void m92283k0(a aVar, int i10, long j10, long j11) {
    }

    @Deprecated
    /* JADX INFO: renamed from: l */
    default void m92284l(a aVar, int i10, C19690e c19690e) {
    }

    @Deprecated
    /* JADX INFO: renamed from: l0 */
    default void m92285l0(a aVar, C18081q0 c18081q0, C14607u c14607u) {
    }

    /* JADX INFO: renamed from: m */
    default void m92286m(a aVar, C18818n2 c18818n2) {
    }

    /* JADX INFO: renamed from: m0 */
    default void m92287m0(a aVar) {
    }

    /* JADX INFO: renamed from: n */
    default void m92288n(a aVar, int i10) {
    }

    /* JADX INFO: renamed from: n0 */
    default void m92289n0(a aVar, boolean z10) {
    }

    /* JADX INFO: renamed from: o */
    default void m92290o(a aVar) {
    }

    @Deprecated
    /* JADX INFO: renamed from: o0 */
    default void m92291o0(a aVar, int i10, int i11, int i12, float f10) {
    }

    /* JADX INFO: renamed from: p */
    default void m92292p(a aVar, InterfaceC18838r2.e eVar, InterfaceC18838r2.e eVar2, int i10) {
    }

    @Deprecated
    /* JADX INFO: renamed from: p0 */
    default void m92293p0(a aVar, C18822o1 c18822o1) {
    }

    /* JADX INFO: renamed from: q */
    default void m92294q(a aVar, C18076o c18076o) {
    }

    /* JADX INFO: renamed from: q0 */
    default void m92295q0(a aVar, C19690e c19690e) {
    }

    /* JADX INFO: renamed from: r */
    default void m92296r(a aVar, C18070l c18070l, C18076o c18076o) {
    }

    @Deprecated
    /* JADX INFO: renamed from: r0 */
    default void m92297r0(a aVar, boolean z10, int i10) {
    }

    /* JADX INFO: renamed from: s */
    default void m92298s(a aVar, C18070l c18070l, C18076o c18076o) {
    }

    /* JADX INFO: renamed from: s0 */
    default void m92299s0(a aVar, int i10, long j10) {
    }

    @Deprecated
    /* JADX INFO: renamed from: t */
    default void m92300t(a aVar, int i10) {
    }

    /* JADX INFO: renamed from: t0 */
    default void m92301t0(a aVar, boolean z10, int i10) {
    }

    /* JADX INFO: renamed from: u */
    default void m92302u(a aVar) {
    }

    @Deprecated
    /* JADX INFO: renamed from: u0 */
    default void m92303u0(a aVar, String str, long j10) {
    }

    /* JADX INFO: renamed from: v */
    default void m92304v(a aVar, C19292e c19292e) {
    }

    @Deprecated
    /* JADX INFO: renamed from: w */
    default void m92305w(a aVar) {
    }

    @Deprecated
    /* JADX INFO: renamed from: x */
    default void m92306x(a aVar, String str, long j10) {
    }

    /* JADX INFO: renamed from: y */
    default void m92307y(a aVar) {
    }

    @Deprecated
    /* JADX INFO: renamed from: z */
    default void m92308z(a aVar, int i10, C19690e c19690e) {
    }
}
