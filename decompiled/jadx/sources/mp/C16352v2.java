package mp;

import jp.C15114a;
import kotlin.jvm.internal.C15516m0;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;

/* JADX INFO: renamed from: mp.v2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16352v2 extends AbstractC16315n2<Short, short[], C16348u2> implements InterfaceC14675b<short[]> {

    /* JADX INFO: renamed from: c */
    public static final C16352v2 f85577c = new C16352v2();

    public C16352v2() {
        super(C15114a.m78144B(C15516m0.f83340a));
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo82192v(InterfaceC15833d interfaceC15833d, short[] sArr, int i10) {
        interfaceC15833d.getClass();
        sArr.getClass();
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC15833d.mo80927j(getDescriptor(), i11, sArr[i11]);
        }
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int mo82153f(short[] sArr) {
        sArr.getClass();
        return sArr.length;
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public short[] mo82191s() {
        return new short[0];
    }

    @Override // mp.AbstractC16353w, mp.AbstractC16247a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo82156i(InterfaceC15832c interfaceC15832c, int i10, C16348u2 c16348u2, boolean z10) {
        interfaceC15832c.getClass();
        c16348u2.getClass();
        c16348u2.m82429e(interfaceC15832c.mo80897i(getDescriptor(), i10));
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public C16348u2 mo82158l(short[] sArr) {
        sArr.getClass();
        return new C16348u2(sArr);
    }
}
