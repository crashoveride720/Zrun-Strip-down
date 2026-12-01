package mp;

import jp.C15114a;
import kotlin.jvm.internal.C15529v;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;

/* JADX INFO: renamed from: mp.g1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16279g1 extends AbstractC16315n2<Long, long[], C16274f1> implements InterfaceC14675b<long[]> {

    /* JADX INFO: renamed from: c */
    public static final C16279g1 f85462c = new C16279g1();

    public C16279g1() {
        super(C15114a.m78143A(C15529v.f83350a));
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo82192v(InterfaceC15833d interfaceC15833d, long[] jArr, int i10) {
        interfaceC15833d.getClass();
        jArr.getClass();
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC15833d.mo80929l(getDescriptor(), i11, jArr[i11]);
        }
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int mo82153f(long[] jArr) {
        jArr.getClass();
        return jArr.length;
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public long[] mo82191s() {
        return new long[0];
    }

    @Override // mp.AbstractC16353w, mp.AbstractC16247a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo82156i(InterfaceC15832c interfaceC15832c, int i10, C16274f1 c16274f1, boolean z10) {
        interfaceC15832c.getClass();
        c16274f1.getClass();
        c16274f1.m82261e(interfaceC15832c.mo80896h(getDescriptor(), i10));
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public C16274f1 mo82158l(long[] jArr) {
        jArr.getClass();
        return new C16274f1(jArr);
    }
}
