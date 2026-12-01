package mp;

import jp.C15114a;
import kotlin.jvm.internal.C15525r;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p739xn.C20241w;

/* JADX INFO: renamed from: mp.j3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16296j3 implements InterfaceC14675b<C20241w> {

    /* JADX INFO: renamed from: a */
    public static final C16296j3 f85501a = new C16296j3();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85502b = C16338s0.m82420a("kotlin.UInt", C15114a.m78179z(C15525r.f83349a));

    /* JADX INFO: renamed from: b */
    public int m82323b(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return C20241w.m95653b(interfaceC15834e.mo80910x(getDescriptor()).mo80898k());
    }

    /* JADX INFO: renamed from: c */
    public void m82324c(InterfaceC15835f interfaceC15835f, int i10) {
        interfaceC15835f.getClass();
        interfaceC15835f.mo80937u(getDescriptor()).mo80916D(i10);
    }

    @Override // p399ip.InterfaceC14674a
    public /* bridge */ /* synthetic */ Object deserialize(InterfaceC15834e interfaceC15834e) {
        return C20241w.m95652a(m82323b(interfaceC15834e));
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85502b;
    }

    @Override // p399ip.InterfaceC14685l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC15835f interfaceC15835f, Object obj) {
        m82324c(interfaceC15835f, ((C20241w) obj).m95657f());
    }
}
