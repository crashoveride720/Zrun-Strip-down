package mp;

import jp.C15114a;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p739xn.C20243y;
import p739xn.C20244z;

/* JADX INFO: renamed from: mp.l3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16306l3 extends AbstractC16315n2<C20243y, C20244z, C16301k3> implements InterfaceC14675b<C20244z> {

    /* JADX INFO: renamed from: c */
    public static final C16306l3 f85516c = new C16306l3();

    public C16306l3() {
        super(C15114a.m78150H(C20243y.f100042b));
    }

    /* JADX INFO: renamed from: A */
    public void m82343A(InterfaceC15833d interfaceC15833d, long[] jArr, int i10) {
        interfaceC15833d.getClass();
        jArr.getClass();
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC15833d.mo80923f(getDescriptor(), i11).mo80931n(C20244z.m95687r(jArr, i11));
        }
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ int mo82153f(Object obj) {
        return m82344w(((C20244z) obj).m95696z());
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ Object mo82158l(Object obj) {
        return m82347z(((C20244z) obj).m95696z());
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: s */
    public /* bridge */ /* synthetic */ C20244z mo82191s() {
        return C20244z.m95681e(m82345x());
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: v */
    public /* bridge */ /* synthetic */ void mo82192v(InterfaceC15833d interfaceC15833d, C20244z c20244z, int i10) {
        m82343A(interfaceC15833d, c20244z.m95696z(), i10);
    }

    /* JADX INFO: renamed from: w */
    public int m82344w(long[] jArr) {
        jArr.getClass();
        return C20244z.m95688t(jArr);
    }

    /* JADX INFO: renamed from: x */
    public long[] m82345x() {
        return C20244z.m95682g(0);
    }

    @Override // mp.AbstractC16353w, mp.AbstractC16247a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo82156i(InterfaceC15832c interfaceC15832c, int i10, C16301k3 c16301k3, boolean z10) {
        interfaceC15832c.getClass();
        c16301k3.getClass();
        c16301k3.m82336e(C20243y.m95676b(interfaceC15832c.mo80884D(getDescriptor(), i10).mo80901n()));
    }

    /* JADX INFO: renamed from: z */
    public C16301k3 m82347z(long[] jArr) {
        jArr.getClass();
        return new C16301k3(jArr, null);
    }
}
