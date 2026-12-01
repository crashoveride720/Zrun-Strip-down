package p528op;

import java.util.List;
import kp.InterfaceC15559f;
import np.AbstractC16581b;
import np.AbstractC16597j;
import np.C16590f0;
import np.C16601l;
import p765yn.C20771a0;
import p765yn.C20795m0;

/* JADX INFO: renamed from: op.e0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17013e0 extends C17009c0 {

    /* JADX INFO: renamed from: l */
    public final C16590f0 f87593l;

    /* JADX INFO: renamed from: m */
    public final List<String> f87594m;

    /* JADX INFO: renamed from: n */
    public final int f87595n;

    /* JADX INFO: renamed from: o */
    public int f87596o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17013e0(AbstractC16581b abstractC16581b, C16590f0 c16590f0) {
        super(abstractC16581b, c16590f0, null, null, 12, null);
        abstractC16581b.getClass();
        c16590f0.getClass();
        this.f87593l = c16590f0;
        List<String> listM97515D0 = C20771a0.m97515D0(mo84536y0().keySet());
        this.f87594m = listM97515D0;
        this.f87595n = listM97515D0.size() * 2;
        this.f87596o = -1;
    }

    @Override // p528op.C17009c0, p528op.AbstractC17008c
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public C16590f0 mo84536y0() {
        return this.f87593l;
    }

    @Override // p528op.C17009c0, p528op.AbstractC17008c, p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: a */
    public void mo80892a(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
    }

    @Override // p528op.C17009c0, mp.AbstractC16324p1
    /* JADX INFO: renamed from: e0 */
    public String mo82383e0(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        return this.f87594m.get(i10 / 2);
    }

    @Override // p528op.C17009c0, p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: g */
    public int mo80945g(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        int i10 = this.f87596o;
        if (i10 >= this.f87595n - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f87596o = i11;
        return i11;
    }

    @Override // p528op.C17009c0, p528op.AbstractC17008c
    /* JADX INFO: renamed from: k0 */
    public AbstractC16597j mo84522k0(String str) {
        str.getClass();
        return this.f87596o % 2 == 0 ? C16601l.m83230c(str) : (AbstractC16597j) C20795m0.m97643i(mo84536y0(), str);
    }
}
