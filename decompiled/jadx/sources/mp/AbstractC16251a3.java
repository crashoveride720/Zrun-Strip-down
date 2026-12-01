package mp;

import java.util.ArrayList;
import kp.InterfaceC15559f;
import no.InterfaceC16556a;
import p399ip.InterfaceC14674a;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15834e;
import p765yn.C20771a0;
import p765yn.C20803r;

/* JADX INFO: renamed from: mp.a3 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16251a3<Tag> implements InterfaceC15834e, InterfaceC15832c {

    /* JADX INFO: renamed from: b */
    public final ArrayList<Tag> f85423b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public boolean f85424c;

    /* JADX INFO: renamed from: J */
    public static Object m82166J(AbstractC16251a3 abstractC16251a3, InterfaceC14674a interfaceC14674a, Object obj) {
        return (interfaceC14674a.getDescriptor().mo79983b() || abstractC16251a3.mo80885E()) ? abstractC16251a3.m82168L(interfaceC14674a, obj) : abstractC16251a3.mo80899l();
    }

    /* JADX INFO: renamed from: K */
    public static Object m82167K(AbstractC16251a3 abstractC16251a3, InterfaceC14674a interfaceC14674a, Object obj) {
        return abstractC16251a3.m82168L(interfaceC14674a, obj);
    }

    @Override // p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: A */
    public final String mo80881A() {
        return mo82179W(m82183a0());
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: B */
    public final char mo80882B(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        return mo82171O(mo82181Y(interfaceC15559f, i10));
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: C */
    public final double mo80883C(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        return mo82172P(mo82181Y(interfaceC15559f, i10));
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: D */
    public final InterfaceC15834e mo80884D(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        return mo82175S(mo82181Y(interfaceC15559f, i10), interfaceC15559f.mo79989h(i10));
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: F */
    public final <T> T mo80886F(InterfaceC15559f interfaceC15559f, int i10, final InterfaceC14674a<? extends T> interfaceC14674a, final T t10) {
        interfaceC15559f.getClass();
        interfaceC14674a.getClass();
        return (T) m82185c0(mo82181Y(interfaceC15559f, i10), new InterfaceC16556a() { // from class: mp.y2
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return AbstractC16251a3.m82167K(this.f85594a, interfaceC14674a, t10);
            }
        });
    }

    @Override // p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: G */
    public final byte mo80887G() {
        return mo82170N(m82183a0());
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: H */
    public final String mo80888H(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        return mo82179W(mo82181Y(interfaceC15559f, i10));
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: I */
    public final <T> T mo80889I(InterfaceC15559f interfaceC15559f, int i10, final InterfaceC14674a<? extends T> interfaceC14674a, final T t10) {
        interfaceC15559f.getClass();
        interfaceC14674a.getClass();
        return (T) m82185c0(mo82181Y(interfaceC15559f, i10), new InterfaceC16556a() { // from class: mp.z2
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return AbstractC16251a3.m82166J(this.f85602a, interfaceC14674a, t10);
            }
        });
    }

    /* JADX INFO: renamed from: L */
    public <T> T m82168L(InterfaceC14674a<? extends T> interfaceC14674a, T t10) {
        interfaceC14674a.getClass();
        return (T) mo80903p(interfaceC14674a);
    }

    /* JADX INFO: renamed from: M */
    public abstract boolean mo82169M(Tag tag);

    /* JADX INFO: renamed from: N */
    public abstract byte mo82170N(Tag tag);

    /* JADX INFO: renamed from: O */
    public abstract char mo82171O(Tag tag);

    /* JADX INFO: renamed from: P */
    public abstract double mo82172P(Tag tag);

    /* JADX INFO: renamed from: Q */
    public abstract int mo82173Q(Tag tag, InterfaceC15559f interfaceC15559f);

    /* JADX INFO: renamed from: R */
    public abstract float mo82174R(Tag tag);

    /* JADX INFO: renamed from: S */
    public InterfaceC15834e mo82175S(Tag tag, InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        m82184b0(tag);
        return this;
    }

    /* JADX INFO: renamed from: T */
    public abstract int mo82176T(Tag tag);

    /* JADX INFO: renamed from: U */
    public abstract long mo82177U(Tag tag);

    /* JADX INFO: renamed from: V */
    public abstract short mo82178V(Tag tag);

    /* JADX INFO: renamed from: W */
    public abstract String mo82179W(Tag tag);

    /* JADX INFO: renamed from: X */
    public final Tag m82180X() {
        return (Tag) C20771a0.m97545k0(this.f85423b);
    }

    /* JADX INFO: renamed from: Y */
    public abstract Tag mo82181Y(InterfaceC15559f interfaceC15559f, int i10);

    /* JADX INFO: renamed from: Z */
    public final ArrayList<Tag> m82182Z() {
        return this.f85423b;
    }

    /* JADX INFO: renamed from: a0 */
    public final Tag m82183a0() {
        ArrayList<Tag> arrayList = this.f85423b;
        Tag tagRemove = arrayList.remove(C20803r.m97727n(arrayList));
        this.f85424c = true;
        return tagRemove;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m82184b0(Tag tag) {
        this.f85423b.add(tag);
    }

    /* JADX INFO: renamed from: c0 */
    public final <E> E m82185c0(Tag tag, InterfaceC16556a<? extends E> interfaceC16556a) {
        m82184b0(tag);
        E eInvoke = interfaceC16556a.invoke();
        if (!this.f85424c) {
            m82183a0();
        }
        this.f85424c = false;
        return eInvoke;
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: e */
    public final int mo80894e(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        return mo82176T(mo82181Y(interfaceC15559f, i10));
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: f */
    public int mo80895f(InterfaceC15559f interfaceC15559f) {
        return super.mo80895f(interfaceC15559f);
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: h */
    public final long mo80896h(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        return mo82177U(mo82181Y(interfaceC15559f, i10));
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: i */
    public final short mo80897i(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        return mo82178V(mo82181Y(interfaceC15559f, i10));
    }

    @Override // p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: k */
    public final int mo80898k() {
        return mo82176T(m82183a0());
    }

    @Override // p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: l */
    public final Void mo80899l() {
        return null;
    }

    @Override // p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: m */
    public final int mo80900m(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        return mo82173Q(m82183a0(), interfaceC15559f);
    }

    @Override // p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: n */
    public final long mo80901n() {
        return mo82177U(m82183a0());
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: o */
    public boolean mo80902o() {
        return super.mo80902o();
    }

    @Override // p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: p */
    public abstract <T> T mo80903p(InterfaceC14674a<? extends T> interfaceC14674a);

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: q */
    public final byte mo80904q(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        return mo82170N(mo82181Y(interfaceC15559f, i10));
    }

    @Override // p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: r */
    public final short mo80905r() {
        return mo82178V(m82183a0());
    }

    @Override // p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: s */
    public final float mo80906s() {
        return mo82174R(m82183a0());
    }

    @Override // p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: u */
    public final double mo80907u() {
        return mo82172P(m82183a0());
    }

    @Override // p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: v */
    public final boolean mo80908v() {
        return mo82169M(m82183a0());
    }

    @Override // p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: w */
    public final char mo80909w() {
        return mo82171O(m82183a0());
    }

    @Override // p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: x */
    public InterfaceC15834e mo80910x(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        return mo82175S(m82183a0(), interfaceC15559f);
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: y */
    public final float mo80911y(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        return mo82174R(mo82181Y(interfaceC15559f, i10));
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: z */
    public final boolean mo80912z(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        return mo82169M(mo82181Y(interfaceC15559f, i10));
    }
}
