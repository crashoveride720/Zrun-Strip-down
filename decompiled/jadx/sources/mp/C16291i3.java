package mp;

import jp.C15114a;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p739xn.C20241w;
import p739xn.C20242x;

/* JADX INFO: renamed from: mp.i3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16291i3 extends AbstractC16315n2<C20241w, C20242x, C16286h3> implements InterfaceC14675b<C20242x> {

    /* JADX INFO: renamed from: c */
    public static final C16291i3 f85493c = new C16291i3();

    public C16291i3() {
        super(C15114a.m78149G(C20241w.f100037b));
    }

    /* JADX INFO: renamed from: A */
    public void m82304A(InterfaceC15833d interfaceC15833d, int[] iArr, int i10) {
        interfaceC15833d.getClass();
        iArr.getClass();
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC15833d.mo80923f(getDescriptor(), i11).mo80916D(C20242x.m95664r(iArr, i11));
        }
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ int mo82153f(Object obj) {
        return m82305w(((C20242x) obj).m95673z());
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ Object mo82158l(Object obj) {
        return m82308z(((C20242x) obj).m95673z());
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: s */
    public /* bridge */ /* synthetic */ C20242x mo82191s() {
        return C20242x.m95658e(m82306x());
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: v */
    public /* bridge */ /* synthetic */ void mo82192v(InterfaceC15833d interfaceC15833d, C20242x c20242x, int i10) {
        m82304A(interfaceC15833d, c20242x.m95673z(), i10);
    }

    /* JADX INFO: renamed from: w */
    public int m82305w(int[] iArr) {
        iArr.getClass();
        return C20242x.m95665t(iArr);
    }

    /* JADX INFO: renamed from: x */
    public int[] m82306x() {
        return C20242x.m95659g(0);
    }

    @Override // mp.AbstractC16353w, mp.AbstractC16247a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo82156i(InterfaceC15832c interfaceC15832c, int i10, C16286h3 c16286h3, boolean z10) {
        interfaceC15832c.getClass();
        c16286h3.getClass();
        c16286h3.m82296e(C20241w.m95653b(interfaceC15832c.mo80884D(getDescriptor(), i10).mo80898k()));
    }

    /* JADX INFO: renamed from: z */
    public C16286h3 m82308z(int[] iArr) {
        iArr.getClass();
        return new C16286h3(iArr, null);
    }
}
