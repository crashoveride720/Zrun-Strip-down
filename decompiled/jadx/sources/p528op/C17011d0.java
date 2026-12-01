package p528op;

import kp.InterfaceC15559f;
import np.AbstractC16581b;
import np.AbstractC16597j;
import np.C16583c;

/* JADX INFO: renamed from: op.d0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17011d0 extends AbstractC17008c {

    /* JADX INFO: renamed from: h */
    public final C16583c f87589h;

    /* JADX INFO: renamed from: i */
    public final int f87590i;

    /* JADX INFO: renamed from: j */
    public int f87591j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17011d0(AbstractC16581b abstractC16581b, C16583c c16583c) {
        super(abstractC16581b, c16583c, null, 4, null);
        abstractC16581b.getClass();
        c16583c.getClass();
        this.f87589h = c16583c;
        this.f87590i = mo84536y0().size();
        this.f87591j = -1;
    }

    @Override // p528op.AbstractC17008c
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public C16583c mo84536y0() {
        return this.f87589h;
    }

    @Override // mp.AbstractC16324p1
    /* JADX INFO: renamed from: e0 */
    public String mo82383e0(InterfaceC15559f interfaceC15559f, int i10) {
        interfaceC15559f.getClass();
        return String.valueOf(i10);
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: g */
    public int mo80945g(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        int i10 = this.f87591j;
        if (i10 >= this.f87590i - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f87591j = i11;
        return i11;
    }

    @Override // p528op.AbstractC17008c
    /* JADX INFO: renamed from: k0 */
    public AbstractC16597j mo84522k0(String str) {
        str.getClass();
        return mo84536y0().get(Integer.parseInt(str));
    }
}
