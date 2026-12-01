package mp;

import jp.C15114a;
import kotlin.jvm.internal.C15516m0;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p739xn.C20215b0;

/* JADX INFO: renamed from: mp.p3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16326p3 implements InterfaceC14675b<C20215b0> {

    /* JADX INFO: renamed from: a */
    public static final C16326p3 f85535a = new C16326p3();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85536b = C16338s0.m82420a("kotlin.UShort", C15114a.m78144B(C15516m0.f83340a));

    /* JADX INFO: renamed from: b */
    public short m82390b(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return C20215b0.m95574b(interfaceC15834e.mo80910x(getDescriptor()).mo80905r());
    }

    /* JADX INFO: renamed from: c */
    public void m82391c(InterfaceC15835f interfaceC15835f, short s10) {
        interfaceC15835f.getClass();
        interfaceC15835f.mo80937u(getDescriptor()).mo80934r(s10);
    }

    @Override // p399ip.InterfaceC14674a
    public /* bridge */ /* synthetic */ Object deserialize(InterfaceC15834e interfaceC15834e) {
        return C20215b0.m95573a(m82390b(interfaceC15834e));
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85536b;
    }

    @Override // p399ip.InterfaceC14685l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC15835f interfaceC15835f, Object obj) {
        m82391c(interfaceC15835f, ((C20215b0) obj).m95578f());
    }
}
