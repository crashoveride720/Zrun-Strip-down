package p640tb;

import android.util.Pair;
import p456ld.C15678a;
import p603rc.InterfaceC18069k0;

/* JADX INFO: renamed from: tb.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC18750a extends AbstractC18809l3 {

    /* JADX INFO: renamed from: c */
    public final int f95198c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC18069k0 f95199d;

    /* JADX INFO: renamed from: e */
    public final boolean f95200e;

    public AbstractC18750a(boolean z10, InterfaceC18069k0 interfaceC18069k0) {
        this.f95200e = z10;
        this.f95199d = interfaceC18069k0;
        this.f95198c = interfaceC18069k0.getLength();
    }

    /* JADX INFO: renamed from: A */
    public static Object m90909A(Object obj) {
        return ((Pair) obj).second;
    }

    /* JADX INFO: renamed from: B */
    public static Object m90910B(Object obj) {
        return ((Pair) obj).first;
    }

    /* JADX INFO: renamed from: D */
    public static Object m90911D(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    /* JADX INFO: renamed from: C */
    public abstract Object mo90912C(int i10);

    /* JADX INFO: renamed from: E */
    public abstract int mo90913E(int i10);

    /* JADX INFO: renamed from: F */
    public abstract int mo90914F(int i10);

    /* JADX INFO: renamed from: G */
    public final int m90915G(int i10, boolean z10) {
        if (z10) {
            return this.f95199d.mo88179c(i10);
        }
        if (i10 < this.f95198c - 1) {
            return i10 + 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: H */
    public final int m90916H(int i10, boolean z10) {
        if (z10) {
            return this.f95199d.mo88178b(i10);
        }
        if (i10 > 0) {
            return i10 - 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: I */
    public abstract AbstractC18809l3 mo90917I(int i10);

    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: e */
    public int mo88168e(boolean z10) {
        if (this.f95198c == 0) {
            return -1;
        }
        if (this.f95200e) {
            z10 = false;
        }
        int iMo88182f = z10 ? this.f95199d.mo88182f() : 0;
        while (mo90917I(iMo88182f).m91354u()) {
            iMo88182f = m90915G(iMo88182f, z10);
            if (iMo88182f == -1) {
                return -1;
            }
        }
        return mo90914F(iMo88182f) + mo90917I(iMo88182f).mo88168e(z10);
    }

    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: f */
    public final int mo88169f(Object obj) {
        int iMo88169f;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objM90910B = m90910B(obj);
        Object objM90909A = m90909A(obj);
        int iMo90919x = mo90919x(objM90910B);
        if (iMo90919x == -1 || (iMo88169f = mo90917I(iMo90919x).mo88169f(objM90909A)) == -1) {
            return -1;
        }
        return mo90913E(iMo90919x) + iMo88169f;
    }

    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: g */
    public int mo88170g(boolean z10) {
        int i10 = this.f95198c;
        if (i10 == 0) {
            return -1;
        }
        if (this.f95200e) {
            z10 = false;
        }
        int iMo88180d = z10 ? this.f95199d.mo88180d() : i10 - 1;
        while (mo90917I(iMo88180d).m91354u()) {
            iMo88180d = m90916H(iMo88180d, z10);
            if (iMo88180d == -1) {
                return -1;
            }
        }
        return mo90914F(iMo88180d) + mo90917I(iMo88180d).mo88170g(z10);
    }

    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: i */
    public int mo88171i(int i10, int i11, boolean z10) {
        if (this.f95200e) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        int iMo90921z = mo90921z(i10);
        int iMo90914F = mo90914F(iMo90921z);
        int iMo88171i = mo90917I(iMo90921z).mo88171i(i10 - iMo90914F, i11 != 2 ? i11 : 0, z10);
        if (iMo88171i != -1) {
            return iMo90914F + iMo88171i;
        }
        int iM90915G = m90915G(iMo90921z, z10);
        while (iM90915G != -1 && mo90917I(iM90915G).m91354u()) {
            iM90915G = m90915G(iM90915G, z10);
        }
        if (iM90915G != -1) {
            return mo90914F(iM90915G) + mo90917I(iM90915G).mo88168e(z10);
        }
        if (i11 == 2) {
            return mo88168e(z10);
        }
        return -1;
    }

    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: k */
    public final AbstractC18809l3.b mo88086k(int i10, AbstractC18809l3.b bVar, boolean z10) {
        int iMo90920y = mo90920y(i10);
        int iMo90914F = mo90914F(iMo90920y);
        mo90917I(iMo90920y).mo88086k(i10 - mo90913E(iMo90920y), bVar, z10);
        bVar.f95541c += iMo90914F;
        if (z10) {
            bVar.f95540b = m90911D(mo90912C(iMo90920y), C15678a.m80393e(bVar.f95540b));
        }
        return bVar;
    }

    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: l */
    public final AbstractC18809l3.b mo90918l(Object obj, AbstractC18809l3.b bVar) {
        Object objM90910B = m90910B(obj);
        Object objM90909A = m90909A(obj);
        int iMo90919x = mo90919x(objM90910B);
        int iMo90914F = mo90914F(iMo90919x);
        mo90917I(iMo90919x).mo90918l(objM90909A, bVar);
        bVar.f95541c += iMo90914F;
        bVar.f95540b = obj;
        return bVar;
    }

    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: p */
    public int mo88173p(int i10, int i11, boolean z10) {
        if (this.f95200e) {
            if (i11 == 1) {
                i11 = 2;
            }
            z10 = false;
        }
        int iMo90921z = mo90921z(i10);
        int iMo90914F = mo90914F(iMo90921z);
        int iMo88173p = mo90917I(iMo90921z).mo88173p(i10 - iMo90914F, i11 != 2 ? i11 : 0, z10);
        if (iMo88173p != -1) {
            return iMo90914F + iMo88173p;
        }
        int iM90916H = m90916H(iMo90921z, z10);
        while (iM90916H != -1 && mo90917I(iM90916H).m91354u()) {
            iM90916H = m90916H(iM90916H, z10);
        }
        if (iM90916H != -1) {
            return mo90914F(iM90916H) + mo90917I(iM90916H).mo88170g(z10);
        }
        if (i11 == 2) {
            return mo88170g(z10);
        }
        return -1;
    }

    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: q */
    public final Object mo88174q(int i10) {
        int iMo90920y = mo90920y(i10);
        return m90911D(mo90912C(iMo90920y), mo90917I(iMo90920y).mo88174q(i10 - mo90913E(iMo90920y)));
    }

    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: s */
    public final AbstractC18809l3.d mo88087s(int i10, AbstractC18809l3.d dVar, long j10) {
        int iMo90921z = mo90921z(i10);
        int iMo90914F = mo90914F(iMo90921z);
        int iMo90913E = mo90913E(iMo90921z);
        mo90917I(iMo90921z).mo88087s(i10 - iMo90914F, dVar, j10);
        Object objMo90912C = mo90912C(iMo90921z);
        if (!AbstractC18809l3.d.f95550r.equals(dVar.f95554a)) {
            objMo90912C = m90911D(objMo90912C, dVar.f95554a);
        }
        dVar.f95554a = objMo90912C;
        dVar.f95568o += iMo90913E;
        dVar.f95569p += iMo90913E;
        return dVar;
    }

    /* JADX INFO: renamed from: x */
    public abstract int mo90919x(Object obj);

    /* JADX INFO: renamed from: y */
    public abstract int mo90920y(int i10);

    /* JADX INFO: renamed from: z */
    public abstract int mo90921z(int i10);
}
