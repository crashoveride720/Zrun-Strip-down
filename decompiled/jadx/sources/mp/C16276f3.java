package mp;

import jp.C15114a;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p739xn.C20239u;
import p739xn.C20240v;

/* JADX INFO: renamed from: mp.f3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16276f3 extends AbstractC16315n2<C20239u, C20240v, C16271e3> implements InterfaceC14675b<C20240v> {

    /* JADX INFO: renamed from: c */
    public static final C16276f3 f85457c = new C16276f3();

    public C16276f3() {
        super(C15114a.m78148F(C20239u.f100032b));
    }

    /* JADX INFO: renamed from: A */
    public void m82263A(InterfaceC15833d interfaceC15833d, byte[] bArr, int i10) {
        interfaceC15833d.getClass();
        bArr.getClass();
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC15833d.mo80923f(getDescriptor(), i11).mo80924g(C20240v.m95641r(bArr, i11));
        }
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ int mo82153f(Object obj) {
        return m82264w(((C20240v) obj).m95650z());
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ Object mo82158l(Object obj) {
        return m82267z(((C20240v) obj).m95650z());
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: s */
    public /* bridge */ /* synthetic */ C20240v mo82191s() {
        return C20240v.m95635e(m82265x());
    }

    @Override // mp.AbstractC16315n2
    /* JADX INFO: renamed from: v */
    public /* bridge */ /* synthetic */ void mo82192v(InterfaceC15833d interfaceC15833d, C20240v c20240v, int i10) {
        m82263A(interfaceC15833d, c20240v.m95650z(), i10);
    }

    /* JADX INFO: renamed from: w */
    public int m82264w(byte[] bArr) {
        bArr.getClass();
        return C20240v.m95642t(bArr);
    }

    /* JADX INFO: renamed from: x */
    public byte[] m82265x() {
        return C20240v.m95636g(0);
    }

    @Override // mp.AbstractC16353w, mp.AbstractC16247a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void mo82156i(InterfaceC15832c interfaceC15832c, int i10, C16271e3 c16271e3, boolean z10) {
        interfaceC15832c.getClass();
        c16271e3.getClass();
        c16271e3.m82253e(C20239u.m95630b(interfaceC15832c.mo80884D(getDescriptor(), i10).mo80887G()));
    }

    /* JADX INFO: renamed from: z */
    public C16271e3 m82267z(byte[] bArr) {
        bArr.getClass();
        return new C16271e3(bArr, null);
    }
}
