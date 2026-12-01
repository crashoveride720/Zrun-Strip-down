package mp;

import jp.C15114a;
import kotlin.jvm.internal.C15511k;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;

/* JADX INFO: renamed from: mp.b0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16253b0 extends AbstractC16315n2<Double, double[], C16248a0> implements InterfaceC14675b<double[]> {

    /* JADX INFO: renamed from: c */
    public static final C16253b0 f85425c = new C16253b0();

    public C16253b0() {
        super(C15114a.m78177x(C15511k.f83336a));
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo82192v(InterfaceC15833d interfaceC15833d, double[] dArr, int i10) {
        interfaceC15833d.getClass();
        dArr.getClass();
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC15833d.mo80925h(getDescriptor(), i11, dArr[i11]);
        }
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int mo82153f(double[] dArr) {
        dArr.getClass();
        return dArr.length;
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public double[] mo82191s() {
        return new double[0];
    }

    @Override // mp.AbstractC16353w, mp.AbstractC16247a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo82156i(InterfaceC15832c interfaceC15832c, int i10, C16248a0 c16248a0, boolean z10) {
        interfaceC15832c.getClass();
        c16248a0.getClass();
        c16248a0.m82163e(interfaceC15832c.mo80883C(getDescriptor(), i10));
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public C16248a0 mo82158l(double[] dArr) {
        dArr.getClass();
        return new C16248a0(dArr);
    }
}
