package mp;

import jp.C15114a;
import kotlin.jvm.internal.C15525r;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;

/* JADX INFO: renamed from: mp.v0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16350v0 extends AbstractC16315n2<Integer, int[], C16346u0> implements InterfaceC14675b<int[]> {

    /* JADX INFO: renamed from: c */
    public static final C16350v0 f85575c = new C16350v0();

    public C16350v0() {
        super(C15114a.m78179z(C15525r.f83349a));
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo82192v(InterfaceC15833d interfaceC15833d, int[] iArr, int i10) {
        interfaceC15833d.getClass();
        iArr.getClass();
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC15833d.mo80932o(getDescriptor(), i11, iArr[i11]);
        }
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int mo82153f(int[] iArr) {
        iArr.getClass();
        return iArr.length;
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public int[] mo82191s() {
        return new int[0];
    }

    @Override // mp.AbstractC16353w, mp.AbstractC16247a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo82156i(InterfaceC15832c interfaceC15832c, int i10, C16346u0 c16346u0, boolean z10) {
        interfaceC15832c.getClass();
        c16346u0.getClass();
        c16346u0.m82427e(interfaceC15832c.mo80894e(getDescriptor(), i10));
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public C16346u0 mo82158l(int[] iArr) {
        iArr.getClass();
        return new C16346u0(iArr);
    }
}
