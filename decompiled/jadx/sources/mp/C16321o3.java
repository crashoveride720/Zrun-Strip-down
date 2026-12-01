package mp;

import jp.C15114a;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p739xn.C20215b0;
import p739xn.C20217c0;

/* JADX INFO: renamed from: mp.o3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16321o3 extends AbstractC16315n2<C20215b0, C20217c0, C16316n3> implements InterfaceC14675b<C20217c0> {

    /* JADX INFO: renamed from: c */
    public static final C16321o3 f85531c = new C16321o3();

    public C16321o3() {
        super(C15114a.m78151I(C20215b0.f99998b));
    }

    /* JADX INFO: renamed from: A */
    public void m82375A(InterfaceC15833d interfaceC15833d, short[] sArr, int i10) {
        interfaceC15833d.getClass();
        sArr.getClass();
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC15833d.mo80923f(getDescriptor(), i11).mo80934r(C20217c0.m95586r(sArr, i11));
        }
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ int mo82153f(Object obj) {
        return m82376w(((C20217c0) obj).m95595z());
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ Object mo82158l(Object obj) {
        return m82379z(((C20217c0) obj).m95595z());
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: s */
    public /* bridge */ /* synthetic */ C20217c0 mo82191s() {
        return C20217c0.m95580e(m82377x());
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: v */
    public /* bridge */ /* synthetic */ void mo82192v(InterfaceC15833d interfaceC15833d, C20217c0 c20217c0, int i10) {
        m82375A(interfaceC15833d, c20217c0.m95595z(), i10);
    }

    /* JADX INFO: renamed from: w */
    public int m82376w(short[] sArr) {
        sArr.getClass();
        return C20217c0.m95587t(sArr);
    }

    /* JADX INFO: renamed from: x */
    public short[] m82377x() {
        return C20217c0.m95581g(0);
    }

    @Override // mp.AbstractC16353w, mp.AbstractC16247a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo82156i(InterfaceC15832c interfaceC15832c, int i10, C16316n3 c16316n3, boolean z10) {
        interfaceC15832c.getClass();
        c16316n3.getClass();
        c16316n3.m82362e(C20215b0.m95574b(interfaceC15832c.mo80884D(getDescriptor(), i10).mo80905r()));
    }

    /* JADX INFO: renamed from: z */
    public C16316n3 m82379z(short[] sArr) {
        sArr.getClass();
        return new C16316n3(sArr, null);
    }
}
