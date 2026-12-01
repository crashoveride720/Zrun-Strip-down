package mp;

import jp.C15114a;
import kotlin.jvm.internal.C15513l;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;

/* JADX INFO: renamed from: mp.k0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16298k0 extends AbstractC16315n2<Float, float[], C16293j0> implements InterfaceC14675b<float[]> {

    /* JADX INFO: renamed from: c */
    public static final C16298k0 f85504c = new C16298k0();

    public C16298k0() {
        super(C15114a.m78178y(C15513l.f83339a));
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo82192v(InterfaceC15833d interfaceC15833d, float[] fArr, int i10) {
        interfaceC15833d.getClass();
        fArr.getClass();
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC15833d.mo80939w(getDescriptor(), i11, fArr[i11]);
        }
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int mo82153f(float[] fArr) {
        fArr.getClass();
        return fArr.length;
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public float[] mo82191s() {
        return new float[0];
    }

    @Override // mp.AbstractC16353w, mp.AbstractC16247a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo82156i(InterfaceC15832c interfaceC15832c, int i10, C16293j0 c16293j0, boolean z10) {
        interfaceC15832c.getClass();
        c16293j0.getClass();
        c16293j0.m82311e(interfaceC15832c.mo80911y(getDescriptor(), i10));
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public C16293j0 mo82158l(float[] fArr) {
        fArr.getClass();
        return new C16293j0(fArr);
    }
}
