package mp;

import kp.AbstractC15558e;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p713wo.C19779a;

/* JADX INFO: renamed from: mp.d0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16263d0 implements InterfaceC14675b<C19779a> {

    /* JADX INFO: renamed from: a */
    public static final C16263d0 f85435a = new C16263d0();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85436b = new C16320o2("kotlin.time.Duration", AbstractC15558e.i.f83396a);

    /* JADX INFO: renamed from: b */
    public long m82237b(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return C19779a.f98543b.m94363c(interfaceC15834e.mo80881A());
    }

    /* JADX INFO: renamed from: c */
    public void m82238c(InterfaceC15835f interfaceC15835f, long j10) {
        interfaceC15835f.getClass();
        interfaceC15835f.mo80918G(C19779a.m94334H(j10));
    }

    @Override // p399ip.InterfaceC14674a
    public /* bridge */ /* synthetic */ Object deserialize(InterfaceC15834e interfaceC15834e) {
        return C19779a.m94342e(m82237b(interfaceC15834e));
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85436b;
    }

    @Override // p399ip.InterfaceC14685l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC15835f interfaceC15835f, Object obj) {
        m82238c(interfaceC15835f, ((C19779a) obj).m94359L());
    }
}
