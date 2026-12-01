package p528op;

import kp.InterfaceC15559f;
import np.AbstractC16581b;
import p466lp.AbstractC15830a;
import p563pp.AbstractC17522c;
import p687vo.C19620j0;
import p687vo.C19622k0;

/* JADX INFO: renamed from: op.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C17034p extends AbstractC15830a {

    /* JADX INFO: renamed from: b */
    public final AbstractC17004a f87651b;

    /* JADX INFO: renamed from: c */
    public final AbstractC17522c f87652c;

    public C17034p(AbstractC17004a abstractC17004a, AbstractC16581b abstractC16581b) {
        abstractC17004a.getClass();
        abstractC16581b.getClass();
        this.f87651b = abstractC17004a;
        this.f87652c = abstractC16581b.m83166d();
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: G */
    public byte mo80887G() {
        AbstractC17004a abstractC17004a = this.f87651b;
        String strM84502s = abstractC17004a.m84502s();
        try {
            return C19622k0.m93949a(strM84502s);
        } catch (IllegalArgumentException unused) {
            AbstractC17004a.m84469z(abstractC17004a, "Failed to parse type 'UByte' for input '" + strM84502s + '\'', 0, null, 6, null);
            C19620j0.m93943a();
            return (byte) 0;
        }
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: b */
    public AbstractC17522c mo80944b() {
        return this.f87652c;
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: g */
    public int mo80945g(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        throw new IllegalStateException("unsupported");
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: k */
    public int mo80898k() {
        AbstractC17004a abstractC17004a = this.f87651b;
        String strM84502s = abstractC17004a.m84502s();
        try {
            return C19622k0.m93952d(strM84502s);
        } catch (IllegalArgumentException unused) {
            AbstractC17004a.m84469z(abstractC17004a, "Failed to parse type 'UInt' for input '" + strM84502s + '\'', 0, null, 6, null);
            C19620j0.m93943a();
            return 0;
        }
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: n */
    public long mo80901n() {
        AbstractC17004a abstractC17004a = this.f87651b;
        String strM84502s = abstractC17004a.m84502s();
        try {
            return C19622k0.m93955g(strM84502s);
        } catch (IllegalArgumentException unused) {
            AbstractC17004a.m84469z(abstractC17004a, "Failed to parse type 'ULong' for input '" + strM84502s + '\'', 0, null, 6, null);
            C19620j0.m93943a();
            return 0L;
        }
    }

    @Override // p466lp.AbstractC15830a, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: r */
    public short mo80905r() {
        AbstractC17004a abstractC17004a = this.f87651b;
        String strM84502s = abstractC17004a.m84502s();
        try {
            return C19622k0.m93958j(strM84502s);
        } catch (IllegalArgumentException unused) {
            AbstractC17004a.m84469z(abstractC17004a, "Failed to parse type 'UShort' for input '" + strM84502s + '\'', 0, null, 6, null);
            C19620j0.m93943a();
            return (short) 0;
        }
    }
}
