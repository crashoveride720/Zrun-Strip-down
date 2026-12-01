package mp;

import jp.C15114a;
import kotlin.jvm.internal.C15495c;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;

/* JADX INFO: renamed from: mp.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C16282h extends AbstractC16315n2<Boolean, boolean[], C16277g> implements InterfaceC14675b<boolean[]> {

    /* JADX INFO: renamed from: c */
    public static final C16282h f85466c = new C16282h();

    public C16282h() {
        super(C15114a.m78174u(C15495c.f83323a));
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo82192v(InterfaceC15833d interfaceC15833d, boolean[] zArr, int i10) {
        interfaceC15833d.getClass();
        zArr.getClass();
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC15833d.mo80915C(getDescriptor(), i11, zArr[i11]);
        }
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int mo82153f(boolean[] zArr) {
        zArr.getClass();
        return zArr.length;
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public boolean[] mo82191s() {
        return new boolean[0];
    }

    @Override // mp.AbstractC16353w, mp.AbstractC16247a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo82156i(InterfaceC15832c interfaceC15832c, int i10, C16277g c16277g, boolean z10) {
        interfaceC15832c.getClass();
        c16277g.getClass();
        c16277g.m82268e(interfaceC15832c.mo80912z(getDescriptor(), i10));
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public C16277g mo82158l(boolean[] zArr) {
        zArr.getClass();
        return new C16277g(zArr);
    }
}
